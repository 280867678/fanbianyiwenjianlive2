package com.tencent.cos.xml.common;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* loaded from: classes2.dex */
public enum ServerEncryptType {
    NONE(NetInfoModule.CONNECTION_TYPE_NONE),
    SSE_C("SSE-C"),
    SSE_COS("SSE-COS"),
    SSE_KMS("SSE-KMS");
    
    public String type;

    ServerEncryptType(String str) {
        this.type = str;
    }

    public static ServerEncryptType fromString(String str) {
        ServerEncryptType[] values;
        for (ServerEncryptType serverEncryptType : values()) {
            if (serverEncryptType.type.equalsIgnoreCase(str)) {
                return serverEncryptType;
            }
        }
        return null;
    }

    public String getType() {
        return this.type;
    }
}
