package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeFetchUserInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeFetchUserInfoResponse */
/* loaded from: classes.dex */
public final class RiYeFetchUserInfoResponse {

    /* renamed from: id */
    private final int f2938id;
    private final int re_today_view_times;
    private final int today_view_times;
    private final String token;

    public RiYeFetchUserInfoResponse(int i, String str, int i2, int i3) {
        C5964j.m2153e(str, "token");
        this.f2938id = i;
        this.token = str;
        this.today_view_times = i2;
        this.re_today_view_times = i3;
    }

    public static /* synthetic */ RiYeFetchUserInfoResponse copy$default(RiYeFetchUserInfoResponse riYeFetchUserInfoResponse, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = riYeFetchUserInfoResponse.f2938id;
        }
        if ((i4 & 2) != 0) {
            str = riYeFetchUserInfoResponse.token;
        }
        if ((i4 & 4) != 0) {
            i2 = riYeFetchUserInfoResponse.today_view_times;
        }
        if ((i4 & 8) != 0) {
            i3 = riYeFetchUserInfoResponse.re_today_view_times;
        }
        return riYeFetchUserInfoResponse.copy(i, str, i2, i3);
    }

    public final int component1() {
        return this.f2938id;
    }

    public final String component2() {
        return this.token;
    }

    public final int component3() {
        return this.today_view_times;
    }

    public final int component4() {
        return this.re_today_view_times;
    }

    public final RiYeFetchUserInfoResponse copy(int i, String str, int i2, int i3) {
        C5964j.m2153e(str, "token");
        return new RiYeFetchUserInfoResponse(i, str, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeFetchUserInfoResponse)) {
            return false;
        }
        RiYeFetchUserInfoResponse riYeFetchUserInfoResponse = (RiYeFetchUserInfoResponse) obj;
        return this.f2938id == riYeFetchUserInfoResponse.f2938id && C5964j.m2157a(this.token, riYeFetchUserInfoResponse.token) && this.today_view_times == riYeFetchUserInfoResponse.today_view_times && this.re_today_view_times == riYeFetchUserInfoResponse.re_today_view_times;
    }

    public final int getId() {
        return this.f2938id;
    }

    public final int getRe_today_view_times() {
        return this.re_today_view_times;
    }

    public final int getToday_view_times() {
        return this.today_view_times;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return Integer.hashCode(this.re_today_view_times) + outline.m3637b(this.today_view_times, outline.m3647S(this.token, Integer.hashCode(this.f2938id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeFetchUserInfoResponse(id=");
        T.append(this.f2938id);
        T.append(", token=");
        T.append(this.token);
        T.append(", today_view_times=");
        T.append(this.today_view_times);
        T.append(", re_today_view_times=");
        return outline.m3658H(T, this.re_today_view_times, ')');
    }
}
