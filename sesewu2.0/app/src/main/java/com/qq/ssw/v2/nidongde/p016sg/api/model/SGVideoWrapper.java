package com.qq.ssw.v2.nidongde.p016sg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: SGVideoWrapper.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.api.model.SGVideoWrapper */
/* loaded from: classes.dex */
public final class SGVideoWrapper {
    private final String cover;

    /* renamed from: id */
    private final int f2948id;
    private final String url;
    private final String videoName;

    public SGVideoWrapper(int i, String str, String str2, String str3) {
        outline.m3612n0(str, "videoName", str2, "cover", str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f2948id = i;
        this.videoName = str;
        this.cover = str2;
        this.url = str3;
    }

    public static /* synthetic */ SGVideoWrapper copy$default(SGVideoWrapper sGVideoWrapper, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGVideoWrapper.f2948id;
        }
        if ((i2 & 2) != 0) {
            str = sGVideoWrapper.videoName;
        }
        if ((i2 & 4) != 0) {
            str2 = sGVideoWrapper.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = sGVideoWrapper.url;
        }
        return sGVideoWrapper.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f2948id;
    }

    public final String component2() {
        return this.videoName;
    }

    public final String component3() {
        return this.cover;
    }

    public final String component4() {
        return this.url;
    }

    public final SGVideoWrapper copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "videoName");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new SGVideoWrapper(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideoWrapper)) {
            return false;
        }
        SGVideoWrapper sGVideoWrapper = (SGVideoWrapper) obj;
        return this.f2948id == sGVideoWrapper.f2948id && C5964j.m2157a(this.videoName, sGVideoWrapper.videoName) && C5964j.m2157a(this.cover, sGVideoWrapper.cover) && C5964j.m2157a(this.url, sGVideoWrapper.url);
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f2948id;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoName() {
        return this.videoName;
    }

    public int hashCode() {
        return this.url.hashCode() + outline.m3647S(this.cover, outline.m3647S(this.videoName, Integer.hashCode(this.f2948id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGVideoWrapper(id=");
        T.append(this.f2948id);
        T.append(", videoName=");
        T.append(this.videoName);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", url=");
        return outline.m3654L(T, this.url, ')');
    }

    public /* synthetic */ SGVideoWrapper(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker fVar) {
        this(i, str, str2, (i2 & 8) != 0 ? "" : str3);
    }
}
