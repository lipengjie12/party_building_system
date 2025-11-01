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
 * 年度考核表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("annual_assessment")
public class AnnualAssessmentDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 考核ID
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
     * 分数
     */
    private Integer score;

    /**
     * 评语
     */
    private String remark;

    /**
     * 记录时间
     */
    private Date recordTime;


}
