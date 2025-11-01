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
 * 活动参与记录表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("event_participation")
public class EventParticipationDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 参与记录ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 活动ID
     */
    private Long eventId;

    /**
     * 党员ID
     */
    private Long memberId;

    /**
     * 报名时间
     */
    private Date signUpTime;

    /**
     * 状态：已报名/已签到/缺席
     */
    private String status;

    /**
     * 签到时间
     */
    private Date checkInTime;


}
