//ريم سعيد عبدالعزيز السرساوي
//220220656

package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {

    private static int nextId = 1;

    private int id;
    private String title;
    private String status;
    private String addedBy;
    private LocalDate creationDate;

    public Task(int id, String title, String status, String addedBy, LocalDate creationDate) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.addedBy = addedBy;
        this.creationDate = creationDate;

        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    public Task(String title, String status, String addedBy, LocalDate creationDate) {
        this.id = nextId++;
        this.title = title;
        this.status = status;
        this.addedBy = addedBy;
        this.creationDate = creationDate;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public String getAddedBy() { return addedBy; }
    public LocalDate getCreationDate() { return creationDate; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return "[" + id + "] " + title + " | " + status +
                " | " + addedBy + " | " + creationDate.format(f);
    }

    public String toCSV() {
        return id + "," + title + "," + status + "," + addedBy + "," + creationDate;
    }
}