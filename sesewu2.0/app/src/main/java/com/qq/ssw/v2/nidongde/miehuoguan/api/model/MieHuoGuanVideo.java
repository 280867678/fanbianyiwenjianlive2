package com.qq.ssw.v2.nidongde.miehuoguan.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MieHuoGuanVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanVideo */
/* loaded from: classes.dex */
public final class MieHuoGuanVideo {

    /* renamed from: id */
    private final String f2885id;
    private final String poster_small;
    private final String title;
    private final String update_time;

    public MieHuoGuanVideo(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "title", str3, "poster_small", str4, "update_time");
        this.f2885id = str;
        this.title = str2;
        this.poster_small = str3;
        this.update_time = str4;
    }

    public static /* synthetic */ MieHuoGuanVideo copy$default(MieHuoGuanVideo mieHuoGuanVideo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mieHuoGuanVideo.f2885id;
        }
        if ((i & 2) != 0) {
            str2 = mieHuoGuanVideo.title;
        }
        if ((i & 4) != 0) {
            str3 = mieHuoGuanVideo.poster_small;
        }
        if ((i & 8) != 0) {
            str4 = mieHuoGuanVideo.update_time;
        }
        return mieHuoGuanVideo.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2885id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.poster_small;
    }

    public final String component4() {
        return this.update_time;
    }

    public final MieHuoGuanVideo copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "poster_small");
        C5964j.m2153e(str4, "update_time");
        return new MieHuoGuanVideo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MieHuoGuanVideo)) {
            return false;
        }
        MieHuoGuanVideo mieHuoGuanVideo = (MieHuoGuanVideo) obj;
        return C5964j.m2157a(this.f2885id, mieHuoGuanVideo.f2885id) && C5964j.m2157a(this.title, mieHuoGuanVideo.title) && C5964j.m2157a(this.poster_small, mieHuoGuanVideo.poster_small) && C5964j.m2157a(this.update_time, mieHuoGuanVideo.update_time);
    }

    public final String getId() {
        return this.f2885id;
    }

    public final String getPoster_small() {
        return this.poster_small;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public int hashCode() {
        return this.update_time.hashCode() + outline.m3647S(this.poster_small, outline.m3647S(this.title, this.f2885id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MieHuoGuanVideo(id=");
        T.append(this.f2885id);
        T.append(", title=");
        T.append(this.title);
        T.append(", poster_small=");
        T.append(this.poster_small);
        T.append(", update_time=");
        return outline.m3654L(T, this.update_time, ')');
    }
}
