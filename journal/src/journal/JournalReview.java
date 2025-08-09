package journal;

import javafx.beans.property.*;

public class JournalReview {
    private final IntegerProperty id;
    private final StringProperty title;
    private final StringProperty author;
    private final StringProperty review;

    public JournalReview(int id, String title, String author, String review) {
        this.id = new SimpleIntegerProperty(id);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.review = new SimpleStringProperty(review);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }

    public String getTitle() { return title.get(); }
    public StringProperty titleProperty() { return title; }

    public String getAuthor() { return author.get(); }
    public StringProperty authorProperty() { return author; }

    public String getReview() { return review.get(); }
    public StringProperty reviewProperty() { return review; }
}
