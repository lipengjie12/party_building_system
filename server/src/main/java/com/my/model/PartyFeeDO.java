package com.my.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 党费记录表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_fee")
public class PartyFeeDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 缴费记录ID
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
     * 月份
     */
    private Integer month;

    /**
     * 应缴金额
     */
    private BigDecimal dueAmount;

    /**
     * 实缴金额
     */
    private BigDecimal paidAmount;

    /**
     * 缴纳时间
     */
    private Date payDate;

    /**
     * 状态
     */
    private String status;


}
