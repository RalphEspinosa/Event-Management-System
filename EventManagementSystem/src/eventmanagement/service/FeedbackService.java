package eventmanagement.service;

import eventmanagement.dao.FeedbackDao;
import eventmanagement.model.Attendee;
import eventmanagement.model.Feedback;

public class FeedbackService {
    private final FeedbackDao feedbackDao = new FeedbackDao();

    public String submitFeedback(Attendee attendee, int rating, String comments) {
        if (attendee == null) {
            return "Select an attendee first.";
        }
        if (!attendee.isCheckedIn()) {
            return "Only checked-in attendees can submit feedback.";
        }
        if (rating < 1 || rating > 5) {
            return "Rating must be between 1 and 5.";
        }
        String cleaned = comments == null ? "" : comments.trim();
        if(cleaned.length() > 500){
            return "Comments must be 500 characters or fewer.";
        }
        if (feedbackDao.hasFeedback(attendee.getEventId(), attendee.getId())) {
            return "This attendee has already submitted feedback for this event.";
        }

        Feedback feedback = new Feedback(0, attendee.getEventId(), attendee.getId(),
                attendee.getName(), rating, comments);
        if (!feedbackDao.addFeedback(feedback)) {
            return "Could not save feedback.";
        }
        return "Feedback submitted successfully.";
    }
}
