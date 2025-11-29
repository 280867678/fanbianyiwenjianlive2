package com.cxw.hv_sg.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class SgEntity {
    public final String created_at;
    public final Object deleted_at;
    public final int gender;

    /* renamed from: id */
    public final int f894id;
    public final int level;
    public final String name;
    public final String phone;
    public final String picture;
    public final int status;
    public final String token;
    public final String updated_at;
    public final String uuid;
    public final int vip;

    public SgEntity(String str, Object obj, int i, int i2, int i3, String str2, String str3, String str4, int i4, String str5, String str6, String str7, int i5) {
        C1907tw.OooO0o0(str, "created_at");
        C1907tw.OooO0o0(obj, "deleted_at");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "phone");
        C1907tw.OooO0o0(str4, "picture");
        C1907tw.OooO0o0(str5, "token");
        C1907tw.OooO0o0(str6, "updated_at");
        C1907tw.OooO0o0(str7, "uuid");
        this.created_at = str;
        this.deleted_at = obj;
        this.gender = i;
        this.f894id = i2;
        this.level = i3;
        this.name = str2;
        this.phone = str3;
        this.picture = str4;
        this.status = i4;
        this.token = str5;
        this.updated_at = str6;
        this.uuid = str7;
        this.vip = i5;
    }

    public final String component1() {
        return this.created_at;
    }

    public final String component10() {
        return this.token;
    }

    public final String component11() {
        return this.updated_at;
    }

    public final String component12() {
        return this.uuid;
    }

    public final int component13() {
        return this.vip;
    }

    public final Object component2() {
        return this.deleted_at;
    }

    public final int component3() {
        return this.gender;
    }

    public final int component4() {
        return this.f894id;
    }

    public final int component5() {
        return this.level;
    }

    public final String component6() {
        return this.name;
    }

    public final String component7() {
        return this.phone;
    }

    public final String component8() {
        return this.picture;
    }

    public final int component9() {
        return this.status;
    }

    public final SgEntity copy(String str, Object obj, int i, int i2, int i3, String str2, String str3, String str4, int i4, String str5, String str6, String str7, int i5) {
        C1907tw.OooO0o0(str, "created_at");
        C1907tw.OooO0o0(obj, "deleted_at");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "phone");
        C1907tw.OooO0o0(str4, "picture");
        C1907tw.OooO0o0(str5, "token");
        C1907tw.OooO0o0(str6, "updated_at");
        C1907tw.OooO0o0(str7, "uuid");
        return new SgEntity(str, obj, i, i2, i3, str2, str3, str4, i4, str5, str6, str7, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SgEntity)) {
            return false;
        }
        SgEntity sgEntity = (SgEntity) obj;
        return C1907tw.OooO00o(this.created_at, sgEntity.created_at) && C1907tw.OooO00o(this.deleted_at, sgEntity.deleted_at) && this.gender == sgEntity.gender && this.f894id == sgEntity.f894id && this.level == sgEntity.level && C1907tw.OooO00o(this.name, sgEntity.name) && C1907tw.OooO00o(this.phone, sgEntity.phone) && C1907tw.OooO00o(this.picture, sgEntity.picture) && this.status == sgEntity.status && C1907tw.OooO00o(this.token, sgEntity.token) && C1907tw.OooO00o(this.updated_at, sgEntity.updated_at) && C1907tw.OooO00o(this.uuid, sgEntity.uuid) && this.vip == sgEntity.vip;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final Object getDeleted_at() {
        return this.deleted_at;
    }

    public final int getGender() {
        return this.gender;
    }

    public final int getId() {
        return this.f894id;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPicture() {
        return this.picture;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final int getVip() {
        return this.vip;
    }

    public int hashCode() {
        String str = this.created_at;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Object obj = this.deleted_at;
        int hashCode2 = (((((((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.gender) * 31) + this.f894id) * 31) + this.level) * 31;
        String str2 = this.name;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.phone;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.picture;
        int hashCode5 = (((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.status) * 31;
        String str5 = this.token;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.updated_at;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.uuid;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return ((hashCode7 + i) * 31) + this.vip;
    }

    public String toString() {
        return "SgEntity(created_at=" + this.created_at + ", deleted_at=" + this.deleted_at + ", gender=" + this.gender + ", id=" + this.f894id + ", level=" + this.level + ", name=" + this.name + ", phone=" + this.phone + ", picture=" + this.picture + ", status=" + this.status + ", token=" + this.token + ", updated_at=" + this.updated_at + ", uuid=" + this.uuid + ", vip=" + this.vip + ")";
    }
}
