const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');
const path = require('path');
const JavaBridge = require('./java-bridge');

const app = express();
const PORT = process.env.PORT || 3000;

// Middleware
app.use(cors());
app.use(bodyParser.json());
app.use(express.static('frontend'));

// Initialize Java Bridge
const javaBridge = new JavaBridge();

// API Routes for Participant Operations
app.post('/api/participant/add', async (req, res) => {
    try {
        const { name, theoryMark1, theoryMark2, practicalMark1, practicalMark2, sportsQuotaPresent } = req.body;
        
        // Validate input
        if (!name || theoryMark1 === undefined || theoryMark2 === undefined || 
            practicalMark1 === undefined || practicalMark2 === undefined || !sportsQuotaPresent) {
            return res.status(400).json({
                success: false,
                message: 'All fields are required'
            });
        }
        
        // Call Java backend to add participant
        const result = await javaBridge.addParticipant({
            name: name.trim(),
            theoryMark1: parseInt(theoryMark1),
            theoryMark2: parseInt(theoryMark2),
            practicalMark1: parseInt(practicalMark1),
            practicalMark2: parseInt(practicalMark2),
            sportsQuotaPresent
        });
        
        if (result.success) {
            res.json({
                success: true,
                message: result.message,
                participantId: result.participantId,
                result: result.result,
                fullResult: result.fullResult
            });
        } else {
            res.status(400).json({
                success: false,
                message: result.message
            });
        }
        
    } catch (error) {
        res.status(500).json({
            success: false,
            message: 'Internal server error: ' + error.message
        });
    }
});

app.get('/api/participants', async (req, res) => {
    try {
        const result = await javaBridge.getAllParticipants();
        
        if (result.success) {
            res.json({
                success: true,
                participants: result.participants
            });
        } else {
            res.status(500).json({
                success: false,
                message: result.message
            });
        }
        
    } catch (error) {
        res.status(500).json({
            success: false,
            message: 'Error fetching participants: ' + error.message
        });
    }
});

app.get('/api/participant/:id', async (req, res) => {
    try {
        const { id } = req.params;
        const result = await javaBridge.getParticipantById(id);
        
        if (result.success) {
            res.json({
                success: true,
                participant: result.participant
            });
        } else {
            res.status(404).json({
                success: false,
                message: result.message
            });
        }
        
    } catch (error) {
        res.status(500).json({
            success: false,
            message: 'Error fetching participant: ' + error.message
        });
    }
});

// Test database connection endpoint
app.get('/api/test-connection', async (req, res) => {
    try {
        const result = await javaBridge.testConnection();
        res.json(result);
    } catch (error) {
        res.status(500).json({
            success: false,
            message: 'Error testing connection: ' + error.message
        });
    }
});

// Serve frontend
app.get('/', (req, res) => {
    res.sendFile(path.join(__dirname, 'frontend', 'index.html'));
});

// Health check endpoint
app.get('/health', (req, res) => {
    res.json({
        status: 'OK',
        message: 'Participant Management System is running',
        timestamp: new Date().toISOString()
    });
});

// Start server
app.listen(PORT, () => {
    console.log(`🎓 Participant Management System`);
    console.log(`🚀 Server running on http://localhost:${PORT}`);
    console.log(`📋 API endpoints:`);
    console.log(`   POST /api/participant/add - Add new participant`);
    console.log(`   GET /api/participants - Get all participants`);
    console.log(`   GET /api/participant/:id - Get participant by ID`);
    console.log(`   GET /api/test-connection - Test database connection`);
    console.log(`💻 Frontend available at http://localhost:${PORT}`);
    console.log(`📝 Now using REAL Java backend integration!`);
    console.log(`   - Web interface calls actual Java classes`);
    console.log(`   - PostgreSQL database connectivity`);
    console.log(`   - Exception handling for invalid operations`);
});

module.exports = app;
