package com.qq.ssw.v2.nidongde.qiukui.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: QiuKuiVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideoImg */
/* loaded from: classes.dex */
public final class QiuKuiVideoImg {
    private final String url;

    public QiuKuiVideoImg(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
    }

    public static /* synthetic */ QiuKuiVideoImg copy$default(QiuKuiVideoImg qiuKuiVideoImg, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiuKuiVideoImg.url;
        }
        return qiuKuiVideoImg.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final QiuKuiVideoImg copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new QiuKuiVideoImg(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiuKuiVideoImg) && C5964j.m2157a(this.url, ((QiuKuiVideoImg) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("QiuKuiVideoImg(url="), this.url, ')');
    }
}
