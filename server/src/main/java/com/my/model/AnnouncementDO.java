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
 * 新闻公告表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("announcement")
public class AnnouncementDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 公告ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 分类
     */
    private String category;

    /**
     * 内容
     */
    private String content;

    /**
     * 附件链接
     */
    private String attachment;

    /**
     * 发布时间
     */
    private Date publishDate;

    /**
     * 发布人ID
     */
    private Long publisherId;


}
