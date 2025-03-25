package com.itheima.mp.domain.po;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName address
 */
@TableName(value ="address")
@Data
public class Address implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 省
     */
    @TableField(value = "province")
    private String province;

    /**
     * 市
     */
    @TableField(value = "city")
    private String city;

    /**
     * 县/区
     */
    @TableField(value = "town")
    private String town;

    /**
     * 手机
     */
    @TableField(value = "mobile")
    private String mobile;

    /**
     * 详细地址
     */
    @TableField(value = "street")
    private String street;

    /**
     * 联系人
     */
    @TableField(value = "contact")
    private String contact;

    /**
     * 是否是默认 1默认 0否
     */
    @TableField(value = "is_default")
    private Boolean isDefault;

    /**
     * 备注
     */
    @TableField(value = "notes")
    private String notes;

    /**
     * 逻辑删除
     */
    @TableField(value = "deleted")
    // @TableLogic(value = "0", delval = "1") //注解实现逻辑删除
    private Boolean deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}