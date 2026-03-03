package com.xm.system.sdk.models;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import javax.management.Query;
import java.awt.*;
import java.io.Serializable;
import java.nio.file.Path;

@Data
public class MenuTreeModel implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    @Alias("name_en")
    private String nameEn;
    private String icon;
    private String path;
    private Boolean hidden;
    private String redirect;
    private String component;
    private String query;
    @Alias("always_show")
    private Boolean alwaysShow;
    private java.util.List<MenuTreeModel> children;

}
