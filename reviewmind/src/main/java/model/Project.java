package model;

import lombok.Data;

@Data
public class Project {

    //Идентификатор
    Long id;

    //Название проекта\репозитория
    String name;

    //Ссылка на репозиторий (Может сделать ссылку на MR?)
    String web_url;

    //Название платформы [GitHub, GitLab], мейби будет энамкой
    String platform;
}