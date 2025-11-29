package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.core.util.IOUtils;

/* loaded from: classes2.dex */
public class LocationConstraint {
    public String location;

    public String toString() {
        return "{LocationConstraint:\nLocation:" + this.location + IOUtils.LINE_SEPARATOR_UNIX + "}";
    }
}
