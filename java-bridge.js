const { spawn } = require('child_process');
const path = require('path');

class JavaBridge {
    constructor() {
        this.javaClassPath = path.join(__dirname, 'target', 'classes') + path.delimiter + path.join(__dirname, 'lib', 'postgresql-42.6.0.jar');
    }

    /**
     * Add a new participant
     */
    async addParticipant(participantData) {
        return new Promise((resolve, reject) => {
            const { name, theoryMark1, theoryMark2, practicalMark1, practicalMark2, sportsQuotaPresent } = participantData;
            
            // Validate input data
            if (!name || name.trim().length < 2) {
                resolve({
                    success: false,
                    message: 'Invalid Data in Input'
                });
                return;
            }

            if (theoryMark1 < 0 || theoryMark1 > 50 || theoryMark2 < 0 || theoryMark2 > 50) {
                resolve({
                    success: false,
                    message: 'Invalid Data in Input'
                });
                return;
            }

            if (practicalMark1 < 0 || practicalMark1 > 100 || practicalMark2 < 0 || practicalMark2 > 100) {
                resolve({
                    success: false,
                    message: 'Invalid Data in Input'
                });
                return;
            }

            if (!sportsQuotaPresent || (sportsQuotaPresent !== 'Yes' && sportsQuotaPresent !== 'No')) {
                resolve({
                    success: false,
                    message: 'Invalid Data in Input'
                });
                return;
            }

            // Create Java process to add participant
            const javaProcess = spawn('java', [
                '-cp', this.javaClassPath,
                'com.oracle.participant.service.ParticipantProcessor',
                'add',
                name,
                theoryMark1.toString(),
                theoryMark2.toString(),
                practicalMark1.toString(),
                practicalMark2.toString(),
                sportsQuotaPresent
            ]);

            let output = '';
            let errorOutput = '';

            javaProcess.stdout.on('data', (data) => {
                output += data.toString();
            });

            javaProcess.stderr.on('data', (data) => {
                errorOutput += data.toString();
            });

            javaProcess.on('close', (code) => {
                if (code === 0) {
                    const result = output.trim();
                    if (result === 'Invalid Data in Input') {
                        resolve({
                            success: false,
                            message: result
                        });
                    } else if (result.includes(':')) {
                        const [id, status] = result.split(':');
                        resolve({
                            success: true,
                            message: `Participant ${status.toLowerCase()} successfully`,
                            participantId: id,
                            result: status,
                            fullResult: result
                        });
                    } else {
                        resolve({
                            success: false,
                            message: 'Failed to add participant'
                        });
                    }
                } else {
                    console.error('Java process error:', errorOutput);
                    resolve({
                        success: false,
                        message: 'Internal server error'
                    });
                }
            });

            javaProcess.on('error', (error) => {
                console.error('Failed to start Java process:', error);
                reject(error);
            });
        });
    }

    /**
     * Get all participants
     */
    async getAllParticipants() {
        return new Promise((resolve, reject) => {
            const javaProcess = spawn('java', [
                '-cp', this.javaClassPath,
                'com.oracle.participant.service.ParticipantProcessor',
                'getAll'
            ]);

            let output = '';
            let errorOutput = '';

            javaProcess.stdout.on('data', (data) => {
                output += data.toString();
            });

            javaProcess.stderr.on('data', (data) => {
                errorOutput += data.toString();
            });

            javaProcess.on('close', (code) => {
                if (code === 0) {
                    try {
                        const participants = JSON.parse(output.trim() || '[]');
                        resolve({
                            success: true,
                            participants: participants
                        });
                    } catch (e) {
                        resolve({
                            success: true,
                            participants: []
                        });
                    }
                } else {
                    console.error('Java process error:', errorOutput);
                    resolve({
                        success: false,
                        message: 'Failed to fetch participants'
                    });
                }
            });

            javaProcess.on('error', (error) => {
                console.error('Failed to start Java process:', error);
                reject(error);
            });
        });
    }

    /**
     * Get participant by ID
     */
    async getParticipantById(id) {
        return new Promise((resolve, reject) => {
            const javaProcess = spawn('java', [
                '-cp', this.javaClassPath,
                'com.oracle.participant.service.ParticipantProcessor',
                'getById',
                id
            ]);

            let output = '';
            let errorOutput = '';

            javaProcess.stdout.on('data', (data) => {
                output += data.toString();
            });

            javaProcess.stderr.on('data', (data) => {
                errorOutput += data.toString();
            });

            javaProcess.on('close', (code) => {
                if (code === 0) {
                    try {
                        const participant = JSON.parse(output.trim());
                        resolve({
                            success: true,
                            participant: participant
                        });
                    } catch (e) {
                        resolve({
                            success: false,
                            message: 'Participant not found'
                        });
                    }
                } else {
                    console.error('Java process error:', errorOutput);
                    resolve({
                        success: false,
                        message: 'Failed to fetch participant'
                    });
                }
            });

            javaProcess.on('error', (error) => {
                console.error('Failed to start Java process:', error);
                reject(error);
            });
        });
    }

    /**
     * Test database connection
     */
    async testConnection() {
        return new Promise((resolve, reject) => {
            const javaProcess = spawn('java', [
                '-cp', this.javaClassPath,
                'com.oracle.participant.service.ParticipantProcessor',
                'testConnection'
            ]);

            let output = '';
            let errorOutput = '';

            javaProcess.stdout.on('data', (data) => {
                output += data.toString();
            });

            javaProcess.stderr.on('data', (data) => {
                errorOutput += data.toString();
            });

            javaProcess.on('close', (code) => {
                const result = output.trim();
                resolve({
                    success: result === 'true',
                    message: result === 'true' ? 'Database connection successful' : 'Database connection failed'
                });
            });

            javaProcess.on('error', (error) => {
                console.error('Failed to start Java process:', error);
                resolve({
                    success: false,
                    message: 'Failed to test connection'
                });
            });
        });
    }
}

module.exports = JavaBridge;
