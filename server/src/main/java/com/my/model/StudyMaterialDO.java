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
 * 学习资料表
 * </p>
 *
 * @author lpj
 * @since 2025-11-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("study_material")
public class StudyMaterialDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 资料ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容或链接
     */
    private String content;

    /**
     * 类型：文档/视频
     */
    private String type;

    /**
     * 上传时间
     */
    private Date uploadTime;


}
