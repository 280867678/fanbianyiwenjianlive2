package com.tencent.cos.xml.common;

/* loaded from: classes2.dex */
public enum Permission {
    READ("READ"),
    WRITE("WRITE"),
    FULL_CONTROL("FULL_CONTROL");
    
    public String permission;

    Permission(String str) {
        this.permission = str;
    }

    public static Permission fromValue(String str) {
        Permission[] values;
        for (Permission permission : values()) {
            if (permission.permission.equalsIgnoreCase(str)) {
                return permission;
            }
        }
        return null;
    }

    public String getPermission() {
        return this.permission;
    }
}
