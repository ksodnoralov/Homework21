package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {
    // Метод получения термина поиска //
    String getSearchTerm();

    // Метод получения типа контента //
    String getContentType();

    // Метод получения имени объекта //
    String getName();

    // Метод преобразования объекта в строку //
    default String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }

    // Добавление Айди в качестве идентификаторов //
    UUID getId();
}
