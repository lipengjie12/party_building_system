package com.my.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 党支部表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_branch")
public class PartyBranchDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 党支部ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 党支部名称
     */
    private String name;

    /**
     * 书记姓名
     */
    private String secretary;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 地址
     */
    private String address;


}
