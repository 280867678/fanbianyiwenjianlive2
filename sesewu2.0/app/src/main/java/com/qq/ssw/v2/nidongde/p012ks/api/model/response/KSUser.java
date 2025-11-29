package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSUser.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSUser */
/* loaded from: classes.dex */
public final class KSUser {
    private final String nickname;
    private final String thumb;
    private final int uid;

    public KSUser(int i, String str, String str2) {
        C5964j.m2153e(str, "thumb");
        C5964j.m2153e(str2, "nickname");
        this.uid = i;
        this.thumb = str;
        this.nickname = str2;
    }

    public static /* synthetic */ KSUser copy$default(KSUser kSUser, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kSUser.uid;
        }
        if ((i2 & 2) != 0) {
            str = kSUser.thumb;
        }
        if ((i2 & 4) != 0) {
            str2 = kSUser.nickname;
        }
        return kSUser.copy(i, str, str2);
    }

    public final int component1() {
        return this.uid;
    }

    public final String component2() {
        return this.thumb;
    }

    public final String component3() {
        return this.nickname;
    }

    public final KSUser copy(int i, String str, String str2) {
        C5964j.m2153e(str, "thumb");
        C5964j.m2153e(str2, "nickname");
        return new KSUser(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSUser)) {
            return false;
        }
        KSUser kSUser = (KSUser) obj;
        return this.uid == kSUser.uid && C5964j.m2157a(this.thumb, kSUser.thumb) && C5964j.m2157a(this.nickname, kSUser.nickname);
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.nickname.hashCode() + outline.m3647S(this.thumb, Integer.hashCode(this.uid) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSUser(uid=");
        T.append(this.uid);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", nickname=");
        return outline.m3654L(T, this.nickname, ')');
    }
}
