package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouPlayUrl.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouPlayUrl */
/* loaded from: classes.dex */
public final class QiYouPlayUrl {
    private final String playUrl;

    public QiYouPlayUrl(String str) {
        C5964j.m2153e(str, "playUrl");
        this.playUrl = str;
    }

    public static /* synthetic */ QiYouPlayUrl copy$default(QiYouPlayUrl qiYouPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiYouPlayUrl.playUrl;
        }
        return qiYouPlayUrl.copy(str);
    }

    public final String component1() {
        return this.playUrl;
    }

    public final QiYouPlayUrl copy(String str) {
        C5964j.m2153e(str, "playUrl");
        return new QiYouPlayUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouPlayUrl) && C5964j.m2157a(this.playUrl, ((QiYouPlayUrl) obj).playUrl);
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public int hashCode() {
        return this.playUrl.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("QiYouPlayUrl(playUrl="), this.playUrl, ')');
    }
}
