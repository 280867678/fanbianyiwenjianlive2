package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuImg */
/* loaded from: classes.dex */
public final class XiaoZhuImg {
    private final String data_url;

    public XiaoZhuImg(String str) {
        C5964j.m2153e(str, "data_url");
        this.data_url = str;
    }

    public static /* synthetic */ XiaoZhuImg copy$default(XiaoZhuImg xiaoZhuImg, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiaoZhuImg.data_url;
        }
        return xiaoZhuImg.copy(str);
    }

    public final String component1() {
        return this.data_url;
    }

    public final XiaoZhuImg copy(String str) {
        C5964j.m2153e(str, "data_url");
        return new XiaoZhuImg(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuImg) && C5964j.m2157a(this.data_url, ((XiaoZhuImg) obj).data_url);
    }

    public final String getData_url() {
        return this.data_url;
    }

    public int hashCode() {
        return this.data_url.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XiaoZhuImg(data_url="), this.data_url, ')');
    }
}
