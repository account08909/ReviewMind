package model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MergeRequest {

    //Идентификатор
    private Long id;

    //Название MRа
    private String title;

    //Результат работы от LLM, который нужно опубликовать в MRе
    private String description;

    //Язык программирования
    private String language; //or Enum

    //Дельта кода между коммитами
    private String codeSnippet;

    //Status MRа, пока хз энам или стринга
    private String status; // or Enum

    //Хэш последнего коммита для вычисления дельты
    private String lastCommitHash;

    //Хэш нового коммита для вычисления дельты
    private String newCommitHash;

    //Айдишник коммента, который будет меняться
    // и где будет публиковаться описание от ллм
    private String comment_id;

    //Дата закрытия MRа для очистки базы
    private LocalDateTime closedAt;

}