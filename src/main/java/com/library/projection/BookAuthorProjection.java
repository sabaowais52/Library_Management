package com.library.projection;

public interface BookAuthorProjection {
    Long getId();
    String getTitle();
    String getAuthorName();
    String getIsbn();
    Integer getPublicationYear();
}
