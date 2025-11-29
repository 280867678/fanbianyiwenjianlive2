package com.qq.ssw.v2.nidongde.regou.api.model.response;

import tencent.p127dc.C1526e0;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouDSPVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouPlayUrl */
/* loaded from: classes.dex */
public final class ReGouPlayUrl {
    private final String playUrl;

    public ReGouPlayUrl(String str) {
        C5964j.m2153e(str, "playUrl");
        this.playUrl = str;
    }

    public static /* synthetic */ ReGouPlayUrl copy$default(ReGouPlayUrl reGouPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reGouPlayUrl.playUrl;
        }
        return reGouPlayUrl.copy(str);
    }

    public final String component1() {
        return this.playUrl;
    }

    public final ReGouPlayUrl copy(String str) {
        C5964j.m2153e(str, "playUrl");
        return new ReGouPlayUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReGouPlayUrl) && C5964j.m2157a(this.playUrl, ((ReGouPlayUrl) obj).playUrl);
    }

    public final String fetchPlayUrl() {
        return C5964j.m2149i(C1526e0.f7558a, this.playUrl);
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public int hashCode() {
        return this.playUrl.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ReGouPlayUrl(playUrl="), this.playUrl, ')');
    }
}
