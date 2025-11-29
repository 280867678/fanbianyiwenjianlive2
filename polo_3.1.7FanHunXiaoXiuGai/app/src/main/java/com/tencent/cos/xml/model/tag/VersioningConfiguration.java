package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.core.util.IOUtils;

/* loaded from: classes2.dex */
public class VersioningConfiguration {
    public String status;

    public String toString() {
        return "{VersioningConfiguration:\nStatus:" + this.status + IOUtils.LINE_SEPARATOR_UNIX + "}";
    }
}
