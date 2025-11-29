package com.cxw.hv_hjt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ActorEntity {
    public final List<Info> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Info {
        public final String address;
        public final int age;

        /* renamed from: bu */
        public final int f389bu;
        public final String cityName;
        public final String createdAt;
        public final int indemnityPrice;
        public final String info;
        public final int lockNum;
        public final String logo;
        public final int meetType;
        public final int meetUserId;
        public final String nickName;
        public final int nightPrice;
        public final int price;
        public final String priceDel;
        public final String provinceName;
        public final int realLockNum;
        public final List<String> serviceTags;
        public final int status;
        public final boolean top;
        public final boolean videoCert;

        public Info(String str, int i, int i2, String str2, String str3, int i3, String str4, int i4, String str5, int i5, int i6, String str6, int i7, int i8, String str7, String str8, int i9, List<String> list, int i10, boolean z, boolean z2) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "cityName");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "logo");
            C1907tw.OooO0o0(str6, "nickName");
            C1907tw.OooO0o0(str7, "priceDel");
            C1907tw.OooO0o0(str8, "provinceName");
            C1907tw.OooO0o0(list, "serviceTags");
            this.address = str;
            this.age = i;
            this.f389bu = i2;
            this.cityName = str2;
            this.createdAt = str3;
            this.indemnityPrice = i3;
            this.info = str4;
            this.lockNum = i4;
            this.logo = str5;
            this.meetType = i5;
            this.meetUserId = i6;
            this.nickName = str6;
            this.nightPrice = i7;
            this.price = i8;
            this.priceDel = str7;
            this.provinceName = str8;
            this.realLockNum = i9;
            this.serviceTags = list;
            this.status = i10;
            this.top = z;
            this.videoCert = z2;
        }

        public final String component1() {
            return this.address;
        }

        public final int component10() {
            return this.meetType;
        }

        public final int component11() {
            return this.meetUserId;
        }

        public final String component12() {
            return this.nickName;
        }

        public final int component13() {
            return this.nightPrice;
        }

        public final int component14() {
            return this.price;
        }

        public final String component15() {
            return this.priceDel;
        }

        public final String component16() {
            return this.provinceName;
        }

        public final int component17() {
            return this.realLockNum;
        }

        public final List<String> component18() {
            return this.serviceTags;
        }

        public final int component19() {
            return this.status;
        }

        public final int component2() {
            return this.age;
        }

        public final boolean component20() {
            return this.top;
        }

        public final boolean component21() {
            return this.videoCert;
        }

        public final int component3() {
            return this.f389bu;
        }

        public final String component4() {
            return this.cityName;
        }

        public final String component5() {
            return this.createdAt;
        }

        public final int component6() {
            return this.indemnityPrice;
        }

        public final String component7() {
            return this.info;
        }

        public final int component8() {
            return this.lockNum;
        }

        public final String component9() {
            return this.logo;
        }

        public final Info copy(String str, int i, int i2, String str2, String str3, int i3, String str4, int i4, String str5, int i5, int i6, String str6, int i7, int i8, String str7, String str8, int i9, List<String> list, int i10, boolean z, boolean z2) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "cityName");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "logo");
            C1907tw.OooO0o0(str6, "nickName");
            C1907tw.OooO0o0(str7, "priceDel");
            C1907tw.OooO0o0(str8, "provinceName");
            C1907tw.OooO0o0(list, "serviceTags");
            return new Info(str, i, i2, str2, str3, i3, str4, i4, str5, i5, i6, str6, i7, i8, str7, str8, i9, list, i10, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Info)) {
                return false;
            }
            Info info = (Info) obj;
            return C1907tw.OooO00o(this.address, info.address) && this.age == info.age && this.f389bu == info.f389bu && C1907tw.OooO00o(this.cityName, info.cityName) && C1907tw.OooO00o(this.createdAt, info.createdAt) && this.indemnityPrice == info.indemnityPrice && C1907tw.OooO00o(this.info, info.info) && this.lockNum == info.lockNum && C1907tw.OooO00o(this.logo, info.logo) && this.meetType == info.meetType && this.meetUserId == info.meetUserId && C1907tw.OooO00o(this.nickName, info.nickName) && this.nightPrice == info.nightPrice && this.price == info.price && C1907tw.OooO00o(this.priceDel, info.priceDel) && C1907tw.OooO00o(this.provinceName, info.provinceName) && this.realLockNum == info.realLockNum && C1907tw.OooO00o(this.serviceTags, info.serviceTags) && this.status == info.status && this.top == info.top && this.videoCert == info.videoCert;
        }

        public final String getAddress() {
            return this.address;
        }

        public final int getAge() {
            return this.age;
        }

        public final int getBu() {
            return this.f389bu;
        }

        public final String getCityName() {
            return this.cityName;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final int getIndemnityPrice() {
            return this.indemnityPrice;
        }

        public final String getInfo() {
            return this.info;
        }

        public final int getLockNum() {
            return this.lockNum;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final int getMeetType() {
            return this.meetType;
        }

        public final int getMeetUserId() {
            return this.meetUserId;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final int getNightPrice() {
            return this.nightPrice;
        }

        public final int getPrice() {
            return this.price;
        }

        public final String getPriceDel() {
            return this.priceDel;
        }

        public final String getProvinceName() {
            return this.provinceName;
        }

        public final int getRealLockNum() {
            return this.realLockNum;
        }

        public final List<String> getServiceTags() {
            return this.serviceTags;
        }

        public final int getStatus() {
            return this.status;
        }

        public final boolean getTop() {
            return this.top;
        }

        public final boolean getVideoCert() {
            return this.videoCert;
        }

        public int hashCode() {
            String str = this.address;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.age) * 31) + this.f389bu) * 31;
            String str2 = this.cityName;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.createdAt;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.indemnityPrice) * 31;
            String str4 = this.info;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.lockNum) * 31;
            String str5 = this.logo;
            int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.meetType) * 31) + this.meetUserId) * 31;
            String str6 = this.nickName;
            int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.nightPrice) * 31) + this.price) * 31;
            String str7 = this.priceDel;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.provinceName;
            int hashCode8 = (((hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.realLockNum) * 31;
            List<String> list = this.serviceTags;
            if (list != null) {
                i = list.hashCode();
            }
            int i2 = (((hashCode8 + i) * 31) + this.status) * 31;
            boolean z = this.top;
            int i3 = 1;
            if (z) {
                z = true;
            }
            int i4 = z ? 1 : 0;
            int i5 = z ? 1 : 0;
            int i6 = (i2 + i4) * 31;
            boolean z2 = this.videoCert;
            if (!z2) {
                i3 = z2 ? 1 : 0;
            }
            return i6 + i3;
        }

        public String toString() {
            return "Info(address=" + this.address + ", age=" + this.age + ", bu=" + this.f389bu + ", cityName=" + this.cityName + ", createdAt=" + this.createdAt + ", indemnityPrice=" + this.indemnityPrice + ", info=" + this.info + ", lockNum=" + this.lockNum + ", logo=" + this.logo + ", meetType=" + this.meetType + ", meetUserId=" + this.meetUserId + ", nickName=" + this.nickName + ", nightPrice=" + this.nightPrice + ", price=" + this.price + ", priceDel=" + this.priceDel + ", provinceName=" + this.provinceName + ", realLockNum=" + this.realLockNum + ", serviceTags=" + this.serviceTags + ", status=" + this.status + ", top=" + this.top + ", videoCert=" + this.videoCert + ")";
        }
    }

    public ActorEntity(List<Info> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActorEntity copy$default(ActorEntity actorEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = actorEntity.data;
        }
        if ((i & 2) != 0) {
            str = actorEntity.domain;
        }
        return actorEntity.copy(list, str);
    }

    public final List<Info> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final ActorEntity copy(List<Info> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new ActorEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorEntity)) {
            return false;
        }
        ActorEntity actorEntity = (ActorEntity) obj;
        return C1907tw.OooO00o(this.data, actorEntity.data) && C1907tw.OooO00o(this.domain, actorEntity.domain);
    }

    public final List<Info> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Info> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ActorEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}
