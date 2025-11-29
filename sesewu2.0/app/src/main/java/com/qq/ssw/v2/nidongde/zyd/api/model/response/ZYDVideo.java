package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideo */
/* loaded from: classes.dex */
public final class ZYDVideo {

    /* renamed from: id */
    private final int f3098id;
    private final String path;
    private final String thumb;
    private final String title;
    private final String total_time;

    public ZYDVideo(int i, String str, String str2, String str3, String str4) {
        outline.m3612n0(str, "title", str2, "thumb", str3, "path");
        this.f3098id = i;
        this.title = str;
        this.thumb = str2;
        this.path = str3;
        this.total_time = str4;
    }

    public static /* synthetic */ ZYDVideo copy$default(ZYDVideo zYDVideo, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = zYDVideo.f3098id;
        }
        if ((i2 & 2) != 0) {
            str = zYDVideo.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = zYDVideo.thumb;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = zYDVideo.path;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = zYDVideo.total_time;
        }
        return zYDVideo.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.f3098id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.thumb;
    }

    public final String component4() {
        return this.path;
    }

    public final String component5() {
        return this.total_time;
    }

    public final ZYDVideo copy(int i, String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "path");
        return new ZYDVideo(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDVideo)) {
            return false;
        }
        ZYDVideo zYDVideo = (ZYDVideo) obj;
        return this.f3098id == zYDVideo.f3098id && C5964j.m2157a(this.title, zYDVideo.title) && C5964j.m2157a(this.thumb, zYDVideo.thumb) && C5964j.m2157a(this.path, zYDVideo.path) && C5964j.m2157a(this.total_time, zYDVideo.total_time);
    }

    public final int getId() {
        return this.f3098id;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTotal_time() {
        return this.total_time;
    }

    public int hashCode() {
        int S = outline.m3647S(this.path, outline.m3647S(this.thumb, outline.m3647S(this.title, Integer.hashCode(this.f3098id) * 31, 31), 31), 31);
        String str = this.total_time;
        return S + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDVideo(id=");
        T.append(this.f3098id);
        T.append(", title=");
        T.append(this.title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", path=");
        T.append(this.path);
        T.append(", total_time=");
        T.append((Object) this.total_time);
        T.append(')');
        return T.toString();
    }
}
