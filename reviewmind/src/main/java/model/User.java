package model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {

    //Идентификатор
    private Long id;

    //Имя пользователя
    private String name;

    //Почта пользователя, мб удалю
    private String email;

    //Флаг для отключения коммента от LLM
    private boolean locked;
}