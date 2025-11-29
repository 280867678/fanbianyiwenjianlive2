package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.AttentionData */
/* loaded from: classes.dex */
public final class AttentionData {
    private final String avatar;
    private boolean isAttention;
    private final String p_id;
    private final String p_username;
    private final Integer sex;

    public AttentionData(String str, String str2, Integer num, String str3, boolean z) {
        C7234l.m30617e(str, "p_username");
        C7234l.m30617e(str2, "p_id");
        this.p_username = str;
        this.p_id = str2;
        this.sex = num;
        this.avatar = str3;
        this.isAttention = z;
    }

    public static /* synthetic */ AttentionData copy$default(AttentionData attentionData, String str, String str2, Integer num, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attentionData.p_username;
        }
        if ((i & 2) != 0) {
            str2 = attentionData.p_id;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            num = attentionData.sex;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            str3 = attentionData.avatar;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            z = attentionData.isAttention;
        }
        return attentionData.copy(str, str4, num2, str5, z);
    }

    public final String component1() {
        return this.p_username;
    }

    public final String component2() {
        return this.p_id;
    }

    public final Integer component3() {
        return this.sex;
    }

    public final String component4() {
        return this.avatar;
    }

    public final boolean component5() {
        return this.isAttention;
    }

    public final AttentionData copy(String str, String str2, Integer num, String str3, boolean z) {
        C7234l.m30617e(str, "p_username");
        C7234l.m30617e(str2, "p_id");
        return new AttentionData(str, str2, num, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttentionData)) {
            return false;
        }
        AttentionData attentionData = (AttentionData) obj;
        return C7234l.m30613a(this.p_username, attentionData.p_username) && C7234l.m30613a(this.p_id, attentionData.p_id) && C7234l.m30613a(this.sex, attentionData.sex) && C7234l.m30613a(this.avatar, attentionData.avatar) && this.isAttention == attentionData.isAttention;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getP_id() {
        return this.p_id;
    }

    public final String getP_username() {
        return this.p_username;
    }

    public final Integer getSex() {
        return this.sex;
    }

    public int hashCode() {
        int hashCode = ((this.p_username.hashCode() * 31) + this.p_id.hashCode()) * 31;
        Integer num = this.sex;
        int i = 0;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.avatar;
        if (str != null) {
            i = str.hashCode();
        }
        int i2 = (hashCode2 + i) * 31;
        boolean z = this.isAttention;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        return i2 + i3;
    }

    public final boolean isAttention() {
        return this.isAttention;
    }

    public final void setAttention(boolean z) {
        this.isAttention = z;
    }

    public String toString() {
        return "AttentionData(p_username=" + this.p_username + ", p_id=" + this.p_id + ", sex=" + this.sex + ", avatar=" + ((Object) this.avatar) + ", isAttention=" + this.isAttention + ')';
    }
}
