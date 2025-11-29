package com.tencent.cos.xml.model.tag.eventstreaming;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* loaded from: classes2.dex */
public enum CompressionType {
    NONE(NetInfoModule.CONNECTION_TYPE_NONE),
    GZIP("GZIP"),
    BZIP2("BZIP2");
    
    public final String compressionType;

    CompressionType(String str) {
        this.compressionType = str;
    }

    public static CompressionType fromValue(String str) {
        CompressionType[] values;
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        for (CompressionType compressionType : values()) {
            if (compressionType.toString().equals(str)) {
                return compressionType;
            }
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.compressionType;
    }
}
