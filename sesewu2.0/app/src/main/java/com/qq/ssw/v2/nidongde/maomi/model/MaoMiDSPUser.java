package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPUser */
/* loaded from: classes.dex */
public final class MaoMiDSPUser {

    /* renamed from: id */
    private final int f2877id;
    private final String nickname;
    private final String photo;

    public MaoMiDSPUser(int i, String str, String str2) {
        C5964j.m2153e(str, "photo");
        C5964j.m2153e(str2, "nickname");
        this.f2877id = i;
        this.photo = str;
        this.nickname = str2;
    }

    public static /* synthetic */ MaoMiDSPUser copy$default(MaoMiDSPUser maoMiDSPUser, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiDSPUser.f2877id;
        }
        if ((i2 & 2) != 0) {
            str = maoMiDSPUser.photo;
        }
        if ((i2 & 4) != 0) {
            str2 = maoMiDSPUser.nickname;
        }
        return maoMiDSPUser.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2877id;
    }

    public final String component2() {
        return this.photo;
    }

    public final String component3() {
        return this.nickname;
    }

    public final MaoMiDSPUser copy(int i, String str, String str2) {
        C5964j.m2153e(str, "photo");
        C5964j.m2153e(str2, "nickname");
        return new MaoMiDSPUser(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiDSPUser)) {
            return false;
        }
        MaoMiDSPUser maoMiDSPUser = (MaoMiDSPUser) obj;
        return this.f2877id == maoMiDSPUser.f2877id && C5964j.m2157a(this.photo, maoMiDSPUser.photo) && C5964j.m2157a(this.nickname, maoMiDSPUser.nickname);
    }

    public final int getId() {
        return this.f2877id;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPhoto() {
        return this.photo;
    }

    public int hashCode() {
        return this.nickname.hashCode() + outline.m3647S(this.photo, Integer.hashCode(this.f2877id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiDSPUser(id=");
        T.append(this.f2877id);
        T.append(", photo=");
        T.append(this.photo);
        T.append(", nickname=");
        return outline.m3654L(T, this.nickname, ')');
    }
}
