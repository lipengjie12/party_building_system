package com.my.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 测验记录表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("quiz_result")
public class QuizResultDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 答题记录ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 题目ID
     */
    private Long questionId;

    /**
     * 党员ID
     */
    private Long memberId;

    /**
     * 作答
     */
    private String answer;

    /**
     * 是否正确
     */
    private Boolean isCorrect;

    /**
     * 得分
     */
    private Integer score;

    /**
     * 答题时间
     */
    private Date testTime;


}
