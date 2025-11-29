package com.qq.ssw.v2.nidongde.engine.maomi.model.novel;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: Data.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.novel.Data */
/* loaded from: classes.dex */
public final class Data {
    private final int cate_id;
    private final String create_at;

    /* renamed from: id */
    private final int f2744id;
    private final boolean is_collect;
    private final String thumb;
    private final String title;
    private final String update_at;
    private final String url;

    public Data(int i, String str, int i2, boolean z, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "create_at");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "title");
        C5964j.m2153e(str4, "update_at");
        C5964j.m2153e(str5, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.cate_id = i;
        this.create_at = str;
        this.f2744id = i2;
        this.is_collect = z;
        this.thumb = str2;
        this.title = str3;
        this.update_at = str4;
        this.url = str5;
    }

    public final int component1() {
        return this.cate_id;
    }

    public final String component2() {
        return this.create_at;
    }

    public final int component3() {
        return this.f2744id;
    }

    public final boolean component4() {
        return this.is_collect;
    }

    public final String component5() {
        return this.thumb;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.update_at;
    }

    public final String component8() {
        return this.url;
    }

    public final Data copy(int i, String str, int i2, boolean z, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "create_at");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "title");
        C5964j.m2153e(str4, "update_at");
        C5964j.m2153e(str5, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new Data(i, str, i2, z, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.cate_id == data.cate_id && C5964j.m2157a(this.create_at, data.create_at) && this.f2744id == data.f2744id && this.is_collect == data.is_collect && C5964j.m2157a(this.thumb, data.thumb) && C5964j.m2157a(this.title, data.title) && C5964j.m2157a(this.update_at, data.update_at) && C5964j.m2157a(this.url, data.url);
    }

    public final int getCate_id() {
        return this.cate_id;
    }

    public final String getCreate_at() {
        return this.create_at;
    }

    public final int getId() {
        return this.f2744id;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdate_at() {
        return this.update_at;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int b = outline.m3637b(this.f2744id, outline.m3647S(this.create_at, Integer.hashCode(this.cate_id) * 31, 31), 31);
        boolean z = this.is_collect;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.url.hashCode() + outline.m3647S(this.update_at, outline.m3647S(this.title, outline.m3647S(this.thumb, (b + i) * 31, 31), 31), 31);
    }

    public final boolean is_collect() {
        return this.is_collect;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Data(cate_id=");
        T.append(this.cate_id);
        T.append(", create_at=");
        T.append(this.create_at);
        T.append(", id=");
        T.append(this.f2744id);
        T.append(", is_collect=");
        T.append(this.is_collect);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", title=");
        T.append(this.title);
        T.append(", update_at=");
        T.append(this.update_at);
        T.append(", url=");
        return outline.m3654L(T, this.url, ')');
    }
}
