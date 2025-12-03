package co.mithrus.todoz;


public record Todo(Long id, String title, String description, Status status) {

    @Override
    public String toString() {
        return "Todo[" +
                "id=" + id + ", " +
                "title=" + title + ", " +
                "description=" + description + ", " +
                "status=" + status + ']';
    }

}
