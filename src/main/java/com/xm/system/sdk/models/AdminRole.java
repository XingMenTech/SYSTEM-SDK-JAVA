package com.xm.system.sdk.models;

import lombok.Data;

import java.io.Serializable;

@Data
public class AdminRole implements Serializable {
    private static final long serialVersionUID = 0L;

    private Long roleId;
    private String roleName;
}
