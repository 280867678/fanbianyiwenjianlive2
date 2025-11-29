package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: MMNovelModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMNovelModel */
/* loaded from: classes.dex */
public final class MMNovelModel {
    private final String thumb;
    private final String title;
    private final String url;

    public MMNovelModel(String str, String str2, String str3) {
        outline.m3612n0(str, "title", str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str3, "thumb");
        this.title = str;
        this.url = str2;
        this.thumb = str3;
    }

    public static /* synthetic */ MMNovelModel copy$default(MMNovelModel mMNovelModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mMNovelModel.title;
        }
        if ((i & 2) != 0) {
            str2 = mMNovelModel.url;
        }
        if ((i & 4) != 0) {
            str3 = mMNovelModel.thumb;
        }
        return mMNovelModel.copy(str, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.thumb;
    }

    public final MMNovelModel copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(str3, "thumb");
        return new MMNovelModel(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMNovelModel)) {
            return false;
        }
        MMNovelModel mMNovelModel = (MMNovelModel) obj;
        return C5964j.m2157a(this.title, mMNovelModel.title) && C5964j.m2157a(this.url, mMNovelModel.url) && C5964j.m2157a(this.thumb, mMNovelModel.thumb);
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.thumb.hashCode() + outline.m3647S(this.url, this.title.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MMNovelModel(title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", thumb=");
        return outline.m3654L(T, this.thumb, ')');
    }
}
