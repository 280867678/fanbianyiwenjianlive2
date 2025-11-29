package com.qq.ssw.v2.nidongde.qiyou.api.model.request;

import tencent.p474og.KSSignUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: QiYouRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest */
/* loaded from: classes.dex */
public final class QiYouRequest {
    private final String data;

    public QiYouRequest(String str) {
        C5964j.m2153e(str, "data");
        this.data = str;
    }

    public static /* synthetic */ QiYouRequest copy$default(QiYouRequest qiYouRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiYouRequest.data;
        }
        return qiYouRequest.copy(str);
    }

    public final String component1() {
        return this.data;
    }

    public final QiYouRequest copy(String str) {
        C5964j.m2153e(str, "data");
        return new QiYouRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouRequest) && C5964j.m2157a(this.data, ((QiYouRequest) obj).data);
    }

    public final String getData() {
        return this.data;
    }

    public final String getSign() {
        String str = this.data;
        long timestamp = getTimestamp();
        String b = KSSignUtil.m5326b(KSSignUtil.m5327a("data=" + str + "&timestamp=" + timestamp + "132f1537f85sjdptt59f7e518b9epa51"));
        C5964j.m2154d(b, "signQiYou(data, timestamp)");
        return b;
    }

    public final long getTimestamp() {
        return System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("QiYouRequest(data="), this.data, ')');
    }
}
