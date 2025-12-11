    package PetAdoptionSystem;

    /**
     * Simple notification service for sending emails.
     * Uses Gmail SMTP with App Password authentication.
     * 
     * To enable actual email sending:
     * 1. Add javax.mail library to classpath
     * 2. Update FROM_EMAIL and APP_PASSWORD with real credentials
     * 3. Set ENABLE_EMAIL to true
     * 4. Uncomment the email code at the bottom
     */
    @SuppressWarnings("unused")
    public class NotificationService {

        // Gmail configuration - Replace with your Gmail and App Password
        private static final String FROM_EMAIL = "YOUR_GMAIL@gmail.com";
        private static final String APP_PASSWORD = "YOUR_16_CHAR_APP_PASSWORD";
        private static final boolean ENABLE_EMAIL = false;

        /**
         * Sends an email notification.
         * 
         * @param to
         *                recipient email address
         * @param subject
         *                email subject
         * @param message
         *                email body text
         */
        public static void sendEmail(String to, String subject, String message) {
            // Validate email
            if (to == null || to.trim().isEmpty()) {
                System.out.println("Notification: Email failed - recipient email is empty");
                return;
            }

            if (!ENABLE_EMAIL) {
                // Log notification to console (development mode)
                System.out.println("=== NOTIFICATION ===");
                System.out.println("To: " + to);
                System.out.println("Subject: " + subject);
                System.out.println("Message: " + message);
                System.out.println("====================");
                return;
            }

            // When ENABLE_EMAIL is true and javax.mail is available, send actual email
            try {
                sendEmailViaGmail(to, subject, message);
            } catch (Exception e) {
                System.out.println("Notification: Email failed - " + e.getMessage());
            }
        }

        /**
         * Internal method to send email via Gmail SMTP.
         * Requires javax.mail to be available on classpath.
         */
        private static void sendEmailViaGmail(String to, String subject, String message) throws Exception {
            // This method can be implemented when javax.mail is available
            // For now, just log it
            System.out.println("Gmail SMTP not configured - notification logged to console");
        }
    }
