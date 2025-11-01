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
 * 民主评议表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("democratic_evaluation")
public class DemocraticEvaluationDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 评议ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 党员ID
     */
    private Long memberId;

    /**
     * 年份
     */
    private Integer year;

    /**
     * 评议等级
     */
    private String level;

    /**
     * 评议内容
     */
    private String comments;

    /**
     * 记录时间
     */
    private Date recordTime;


}
