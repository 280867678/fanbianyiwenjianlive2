package com.tencent.cos.xml.model.tag.eventstreaming;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* loaded from: classes2.dex */
public enum FileHeaderInfo {
    USE("USE"),
    IGNORE("IGNORE"),
    NONE(NetInfoModule.CONNECTION_TYPE_NONE);
    
    public final String headerInfo;

    FileHeaderInfo(String str) {
        this.headerInfo = str;
    }

    public static FileHeaderInfo fromValue(String str) {
        FileHeaderInfo[] values;
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        for (FileHeaderInfo fileHeaderInfo : values()) {
            if (fileHeaderInfo.toString().equals(str)) {
                return fileHeaderInfo;
            }
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.headerInfo;
    }
}
