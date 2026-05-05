package model;

public class GameDisk {
    private Long id;
    private String title;
    private String genre;
    private Integer quantity;
    private String coverImage;

    public GameDisk(Long id, String title, String genre, Integer quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }
    public GameDisk(){};

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}

