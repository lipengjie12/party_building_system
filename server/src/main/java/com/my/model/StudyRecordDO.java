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
 * 学习记录表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("study_record")
public class StudyRecordDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 资料ID
     */
    private Long materialId;

    /**
     * 党员ID
     */
    private Long memberId;

    /**
     * 学习状态
     */
    private String status;

    /**
     * 完成时间
     */
    private Date completeTime;


}
