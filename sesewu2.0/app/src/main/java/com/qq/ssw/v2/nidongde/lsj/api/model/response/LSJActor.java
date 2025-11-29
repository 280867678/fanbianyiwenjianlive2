package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p127dc.C1547p;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJActorsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJActor */
/* loaded from: classes.dex */
public final class LSJActor {
    private final String logo;
    private final String nickName;
    private final int userId;

    public LSJActor(int i, String str, String str2) {
        C5964j.m2153e(str, "nickName");
        C5964j.m2153e(str2, "logo");
        this.userId = i;
        this.nickName = str;
        this.logo = str2;
    }

    public static /* synthetic */ LSJActor copy$default(LSJActor lSJActor, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lSJActor.userId;
        }
        if ((i2 & 2) != 0) {
            str = lSJActor.nickName;
        }
        if ((i2 & 4) != 0) {
            str2 = lSJActor.logo;
        }
        return lSJActor.copy(i, str, str2);
    }

    public final int component1() {
        return this.userId;
    }

    public final String component2() {
        return this.nickName;
    }

    public final String component3() {
        return this.logo;
    }

    public final LSJActor copy(int i, String str, String str2) {
        C5964j.m2153e(str, "nickName");
        C5964j.m2153e(str2, "logo");
        return new LSJActor(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJActor)) {
            return false;
        }
        LSJActor lSJActor = (LSJActor) obj;
        return this.userId == lSJActor.userId && C5964j.m2157a(this.nickName, lSJActor.nickName) && C5964j.m2157a(this.logo, lSJActor.logo);
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLogoUrl() {
        StringBuilder T = outline.m3646T("LSJ_IMG:");
        T.append((Object) C1547p.f7679f);
        T.append('/');
        return outline.m3653M(T, this.logo, "?m=1&w=600");
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final int getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.logo.hashCode() + outline.m3647S(this.nickName, Integer.hashCode(this.userId) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJActor(userId=");
        T.append(this.userId);
        T.append(", nickName=");
        T.append(this.nickName);
        T.append(", logo=");
        return outline.m3654L(T, this.logo, ')');
    }
}
