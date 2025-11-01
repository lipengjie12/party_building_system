package com.my.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 测验题库表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("quiz_question")
public class QuizQuestionDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 题目ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 题干
     */
    private String question;

    private String optionA;

    private String optionB;

    private String optionC;

    private String optionD;

    /**
     * 正确答案
     */
    private String answer;


}
