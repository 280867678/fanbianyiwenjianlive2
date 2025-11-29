package com.qq.ssw.v2.nidongde.miehuoguan.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MieHuoGuanVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanVideoDetail */
/* loaded from: classes.dex */
public final class MieHuoGuanVideoDetail {

    /* renamed from: id */
    private final String f2886id;
    private final String player_url;
    private final String poster_large;
    private final String title;

    public MieHuoGuanVideoDetail(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "title", str3, "poster_large", str4, "player_url");
        this.f2886id = str;
        this.title = str2;
        this.poster_large = str3;
        this.player_url = str4;
    }

    public static /* synthetic */ MieHuoGuanVideoDetail copy$default(MieHuoGuanVideoDetail mieHuoGuanVideoDetail, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mieHuoGuanVideoDetail.f2886id;
        }
        if ((i & 2) != 0) {
            str2 = mieHuoGuanVideoDetail.title;
        }
        if ((i & 4) != 0) {
            str3 = mieHuoGuanVideoDetail.poster_large;
        }
        if ((i & 8) != 0) {
            str4 = mieHuoGuanVideoDetail.player_url;
        }
        return mieHuoGuanVideoDetail.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2886id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.poster_large;
    }

    public final String component4() {
        return this.player_url;
    }

    public final MieHuoGuanVideoDetail copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "poster_large");
        C5964j.m2153e(str4, "player_url");
        return new MieHuoGuanVideoDetail(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MieHuoGuanVideoDetail)) {
            return false;
        }
        MieHuoGuanVideoDetail mieHuoGuanVideoDetail = (MieHuoGuanVideoDetail) obj;
        return C5964j.m2157a(this.f2886id, mieHuoGuanVideoDetail.f2886id) && C5964j.m2157a(this.title, mieHuoGuanVideoDetail.title) && C5964j.m2157a(this.poster_large, mieHuoGuanVideoDetail.poster_large) && C5964j.m2157a(this.player_url, mieHuoGuanVideoDetail.player_url);
    }

    public final String getId() {
        return this.f2886id;
    }

    public final String getPlayer_url() {
        return this.player_url;
    }

    public final String getPoster_large() {
        return this.poster_large;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.player_url.hashCode() + outline.m3647S(this.poster_large, outline.m3647S(this.title, this.f2886id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MieHuoGuanVideoDetail(id=");
        T.append(this.f2886id);
        T.append(", title=");
        T.append(this.title);
        T.append(", poster_large=");
        T.append(this.poster_large);
        T.append(", player_url=");
        return outline.m3654L(T, this.player_url, ')');
    }
}
