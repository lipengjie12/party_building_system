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
 * 党员信息表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_member")
public class PartyMemberDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 党员ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 民族
     */
    private String ethnicity;

    /**
     * 出生日期
     */
    private Date birthDate;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 入党时间
     */
    private Date joinDate;

    /**
     * 转正时间
     */
    private Date confirmDate;

    /**
     * 学历
     */
    private String education;

    /**
     * 工作单位
     */
    private String unit;

    /**
     * 职务
     */
    private String position;

    /**
     * 所属支部ID
     */
    private Long branchId;

    /**
     * 证件照片
     */
    private String photo;


}
