package com.cxw.hv_hjt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ActorDetailEntity {
    public final String address;
    public final int age;
    public final List<BgImg> bgImgs;

    /* renamed from: bu */
    public final int f388bu;
    public final String bust;
    public final String cityName;
    public final String contactDtl;
    public final String createdAt;
    public final String domain;
    public final int freeNum;
    public final int heightNum;
    public final String info;
    public final boolean isAttention;
    public final boolean isUnlock;
    public final int lockNum;
    public final String logo;
    public final int meetType;
    public final int meetUserId;
    public final String nickName;
    public final int nightPrice;
    public final int price;
    public final String provinceName;
    public final List<String> serviceTags;
    public final int unlockGold;
    public final boolean videoCert;

    /* loaded from: classes4.dex */
    public static final class BgImg {
        public final int type;
        public final String url;

        public BgImg(int i, String str) {
            C1907tw.OooO0o0(str, "url");
            this.type = i;
            this.url = str;
        }

        public static /* synthetic */ BgImg copy$default(BgImg bgImg, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = bgImg.type;
            }
            if ((i2 & 2) != 0) {
                str = bgImg.url;
            }
            return bgImg.copy(i, str);
        }

        public final int component1() {
            return this.type;
        }

        public final String component2() {
            return this.url;
        }

        public final BgImg copy(int i, String str) {
            C1907tw.OooO0o0(str, "url");
            return new BgImg(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BgImg)) {
                return false;
            }
            BgImg bgImg = (BgImg) obj;
            return this.type == bgImg.type && C1907tw.OooO00o(this.url, bgImg.url);
        }

        public final int getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i = this.type * 31;
            String str = this.url;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "BgImg(type=" + this.type + ", url=" + this.url + ")";
        }
    }

    public ActorDetailEntity(String str, int i, List<BgImg> list, int i2, String str2, String str3, String str4, String str5, String str6, int i3, int i4, String str7, boolean z, boolean z2, int i5, String str8, int i6, int i7, String str9, int i8, int i9, String str10, List<String> list2, int i10, boolean z3) {
        C1907tw.OooO0o0(str, "address");
        C1907tw.OooO0o0(list, "bgImgs");
        C1907tw.OooO0o0(str2, "bust");
        C1907tw.OooO0o0(str3, "cityName");
        C1907tw.OooO0o0(str4, "contactDtl");
        C1907tw.OooO0o0(str5, "createdAt");
        C1907tw.OooO0o0(str6, "domain");
        C1907tw.OooO0o0(str7, "info");
        C1907tw.OooO0o0(str8, "logo");
        C1907tw.OooO0o0(str9, "nickName");
        C1907tw.OooO0o0(str10, "provinceName");
        C1907tw.OooO0o0(list2, "serviceTags");
        this.address = str;
        this.age = i;
        this.bgImgs = list;
        this.f388bu = i2;
        this.bust = str2;
        this.cityName = str3;
        this.contactDtl = str4;
        this.createdAt = str5;
        this.domain = str6;
        this.freeNum = i3;
        this.heightNum = i4;
        this.info = str7;
        this.isAttention = z;
        this.isUnlock = z2;
        this.lockNum = i5;
        this.logo = str8;
        this.meetType = i6;
        this.meetUserId = i7;
        this.nickName = str9;
        this.nightPrice = i8;
        this.price = i9;
        this.provinceName = str10;
        this.serviceTags = list2;
        this.unlockGold = i10;
        this.videoCert = z3;
    }

    public final String component1() {
        return this.address;
    }

    public final int component10() {
        return this.freeNum;
    }

    public final int component11() {
        return this.heightNum;
    }

    public final String component12() {
        return this.info;
    }

    public final boolean component13() {
        return this.isAttention;
    }

    public final boolean component14() {
        return this.isUnlock;
    }

    public final int component15() {
        return this.lockNum;
    }

    public final String component16() {
        return this.logo;
    }

    public final int component17() {
        return this.meetType;
    }

    public final int component18() {
        return this.meetUserId;
    }

    public final String component19() {
        return this.nickName;
    }

    public final int component2() {
        return this.age;
    }

    public final int component20() {
        return this.nightPrice;
    }

    public final int component21() {
        return this.price;
    }

    public final String component22() {
        return this.provinceName;
    }

    public final List<String> component23() {
        return this.serviceTags;
    }

    public final int component24() {
        return this.unlockGold;
    }

    public final boolean component25() {
        return this.videoCert;
    }

    public final List<BgImg> component3() {
        return this.bgImgs;
    }

    public final int component4() {
        return this.f388bu;
    }

    public final String component5() {
        return this.bust;
    }

    public final String component6() {
        return this.cityName;
    }

    public final String component7() {
        return this.contactDtl;
    }

    public final String component8() {
        return this.createdAt;
    }

    public final String component9() {
        return this.domain;
    }

    public final ActorDetailEntity copy(String str, int i, List<BgImg> list, int i2, String str2, String str3, String str4, String str5, String str6, int i3, int i4, String str7, boolean z, boolean z2, int i5, String str8, int i6, int i7, String str9, int i8, int i9, String str10, List<String> list2, int i10, boolean z3) {
        C1907tw.OooO0o0(str, "address");
        C1907tw.OooO0o0(list, "bgImgs");
        C1907tw.OooO0o0(str2, "bust");
        C1907tw.OooO0o0(str3, "cityName");
        C1907tw.OooO0o0(str4, "contactDtl");
        C1907tw.OooO0o0(str5, "createdAt");
        C1907tw.OooO0o0(str6, "domain");
        C1907tw.OooO0o0(str7, "info");
        C1907tw.OooO0o0(str8, "logo");
        C1907tw.OooO0o0(str9, "nickName");
        C1907tw.OooO0o0(str10, "provinceName");
        C1907tw.OooO0o0(list2, "serviceTags");
        return new ActorDetailEntity(str, i, list, i2, str2, str3, str4, str5, str6, i3, i4, str7, z, z2, i5, str8, i6, i7, str9, i8, i9, str10, list2, i10, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorDetailEntity)) {
            return false;
        }
        ActorDetailEntity actorDetailEntity = (ActorDetailEntity) obj;
        return C1907tw.OooO00o(this.address, actorDetailEntity.address) && this.age == actorDetailEntity.age && C1907tw.OooO00o(this.bgImgs, actorDetailEntity.bgImgs) && this.f388bu == actorDetailEntity.f388bu && C1907tw.OooO00o(this.bust, actorDetailEntity.bust) && C1907tw.OooO00o(this.cityName, actorDetailEntity.cityName) && C1907tw.OooO00o(this.contactDtl, actorDetailEntity.contactDtl) && C1907tw.OooO00o(this.createdAt, actorDetailEntity.createdAt) && C1907tw.OooO00o(this.domain, actorDetailEntity.domain) && this.freeNum == actorDetailEntity.freeNum && this.heightNum == actorDetailEntity.heightNum && C1907tw.OooO00o(this.info, actorDetailEntity.info) && this.isAttention == actorDetailEntity.isAttention && this.isUnlock == actorDetailEntity.isUnlock && this.lockNum == actorDetailEntity.lockNum && C1907tw.OooO00o(this.logo, actorDetailEntity.logo) && this.meetType == actorDetailEntity.meetType && this.meetUserId == actorDetailEntity.meetUserId && C1907tw.OooO00o(this.nickName, actorDetailEntity.nickName) && this.nightPrice == actorDetailEntity.nightPrice && this.price == actorDetailEntity.price && C1907tw.OooO00o(this.provinceName, actorDetailEntity.provinceName) && C1907tw.OooO00o(this.serviceTags, actorDetailEntity.serviceTags) && this.unlockGold == actorDetailEntity.unlockGold && this.videoCert == actorDetailEntity.videoCert;
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getAge() {
        return this.age;
    }

    public final List<BgImg> getBgImgs() {
        return this.bgImgs;
    }

    public final int getBu() {
        return this.f388bu;
    }

    public final String getBust() {
        return this.bust;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getContactDtl() {
        return this.contactDtl;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getFreeNum() {
        return this.freeNum;
    }

    public final int getHeightNum() {
        return this.heightNum;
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

    public final String getProvinceName() {
        return this.provinceName;
    }

    public final List<String> getServiceTags() {
        return this.serviceTags;
    }

    public final int getUnlockGold() {
        return this.unlockGold;
    }

    public final boolean getVideoCert() {
        return this.videoCert;
    }

    public int hashCode() {
        String str = this.address;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.age) * 31;
        List<BgImg> list = this.bgImgs;
        int hashCode2 = (((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.f388bu) * 31;
        String str2 = this.bust;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cityName;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.contactDtl;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.createdAt;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.domain;
        int hashCode7 = (((((hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.freeNum) * 31) + this.heightNum) * 31;
        String str7 = this.info;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        boolean z = this.isAttention;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode8 + i3) * 31;
        boolean z2 = this.isUnlock;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (((i5 + i6) * 31) + this.lockNum) * 31;
        String str8 = this.logo;
        int hashCode9 = (((((i8 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.meetType) * 31) + this.meetUserId) * 31;
        String str9 = this.nickName;
        int hashCode10 = (((((hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.nightPrice) * 31) + this.price) * 31;
        String str10 = this.provinceName;
        int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
        List<String> list2 = this.serviceTags;
        if (list2 != null) {
            i = list2.hashCode();
        }
        int i9 = (((hashCode11 + i) * 31) + this.unlockGold) * 31;
        boolean z3 = this.videoCert;
        if (!z3) {
            i2 = z3 ? 1 : 0;
        }
        return i9 + i2;
    }

    public final boolean isAttention() {
        return this.isAttention;
    }

    public final boolean isUnlock() {
        return this.isUnlock;
    }

    public String toString() {
        return "ActorDetailEntity(address=" + this.address + ", age=" + this.age + ", bgImgs=" + this.bgImgs + ", bu=" + this.f388bu + ", bust=" + this.bust + ", cityName=" + this.cityName + ", contactDtl=" + this.contactDtl + ", createdAt=" + this.createdAt + ", domain=" + this.domain + ", freeNum=" + this.freeNum + ", heightNum=" + this.heightNum + ", info=" + this.info + ", isAttention=" + this.isAttention + ", isUnlock=" + this.isUnlock + ", lockNum=" + this.lockNum + ", logo=" + this.logo + ", meetType=" + this.meetType + ", meetUserId=" + this.meetUserId + ", nickName=" + this.nickName + ", nightPrice=" + this.nightPrice + ", price=" + this.price + ", provinceName=" + this.provinceName + ", serviceTags=" + this.serviceTags + ", unlockGold=" + this.unlockGold + ", videoCert=" + this.videoCert + ")";
    }
}
