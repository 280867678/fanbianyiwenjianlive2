package com.cxw.hv_lf.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.OooO0OO;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class LfEntity extends ArrayList<ActorInfoItem> {

    /* loaded from: classes4.dex */
    public static final class ActorInfoItem implements Parcelable {
        public static final Parcelable.Creator<ActorInfoItem> CREATOR = new Creator();
        public final String address;
        public final String age;
        public final String city;
        public final long createdTime;
        public final String descd;
        public final String faceLevel;

        /* renamed from: id */
        public final int f521id;
        public final long paTime;
        public final String phone;
        public final String photo;
        public final String photoUrl;
        public final String price;

        /* renamed from: qq */
        public final String f522qq;
        public final String serverList;
        public final String source;
        public final String title;
        public final String wechat;

        /* loaded from: classes4.dex */
        public static class Creator implements Parcelable.Creator<ActorInfoItem> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ActorInfoItem createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new ActorInfoItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ActorInfoItem[] newArray(int i) {
                return new ActorInfoItem[i];
            }
        }

        public ActorInfoItem() {
            this(null, null, null, 0L, null, null, 0, 0L, null, null, null, null, null, null, null, null, null, 131071, null);
        }

        public ActorInfoItem(String str, String str2, String str3, long j, String str4, String str5, int i, long j2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "city");
            C1907tw.OooO0o0(str4, "descd");
            C1907tw.OooO0o0(str5, "faceLevel");
            C1907tw.OooO0o0(str6, "phone");
            C1907tw.OooO0o0(str7, "photo");
            C1907tw.OooO0o0(str8, "photoUrl");
            C1907tw.OooO0o0(str9, "price");
            C1907tw.OooO0o0(str10, "qq");
            C1907tw.OooO0o0(str11, "serverList");
            C1907tw.OooO0o0(str12, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
            C1907tw.OooO0o0(str13, "title");
            C1907tw.OooO0o0(str14, "wechat");
            this.address = str;
            this.age = str2;
            this.city = str3;
            this.createdTime = j;
            this.descd = str4;
            this.faceLevel = str5;
            this.f521id = i;
            this.paTime = j2;
            this.phone = str6;
            this.photo = str7;
            this.photoUrl = str8;
            this.price = str9;
            this.f522qq = str10;
            this.serverList = str11;
            this.source = str12;
            this.title = str13;
            this.wechat = str14;
        }

        public final String component1() {
            return this.address;
        }

        public final String component10() {
            return this.photo;
        }

        public final String component11() {
            return this.photoUrl;
        }

        public final String component12() {
            return this.price;
        }

        public final String component13() {
            return this.f522qq;
        }

        public final String component14() {
            return this.serverList;
        }

        public final String component15() {
            return this.source;
        }

        public final String component16() {
            return this.title;
        }

        public final String component17() {
            return this.wechat;
        }

        public final String component2() {
            return this.age;
        }

        public final String component3() {
            return this.city;
        }

        public final long component4() {
            return this.createdTime;
        }

        public final String component5() {
            return this.descd;
        }

        public final String component6() {
            return this.faceLevel;
        }

        public final int component7() {
            return this.f521id;
        }

        public final long component8() {
            return this.paTime;
        }

        public final String component9() {
            return this.phone;
        }

        public final ActorInfoItem copy(String str, String str2, String str3, long j, String str4, String str5, int i, long j2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "city");
            C1907tw.OooO0o0(str4, "descd");
            C1907tw.OooO0o0(str5, "faceLevel");
            C1907tw.OooO0o0(str6, "phone");
            C1907tw.OooO0o0(str7, "photo");
            C1907tw.OooO0o0(str8, "photoUrl");
            C1907tw.OooO0o0(str9, "price");
            C1907tw.OooO0o0(str10, "qq");
            C1907tw.OooO0o0(str11, "serverList");
            C1907tw.OooO0o0(str12, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
            C1907tw.OooO0o0(str13, "title");
            C1907tw.OooO0o0(str14, "wechat");
            return new ActorInfoItem(str, str2, str3, j, str4, str5, i, j2, str6, str7, str8, str9, str10, str11, str12, str13, str14);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActorInfoItem)) {
                return false;
            }
            ActorInfoItem actorInfoItem = (ActorInfoItem) obj;
            return C1907tw.OooO00o(this.address, actorInfoItem.address) && C1907tw.OooO00o(this.age, actorInfoItem.age) && C1907tw.OooO00o(this.city, actorInfoItem.city) && this.createdTime == actorInfoItem.createdTime && C1907tw.OooO00o(this.descd, actorInfoItem.descd) && C1907tw.OooO00o(this.faceLevel, actorInfoItem.faceLevel) && this.f521id == actorInfoItem.f521id && this.paTime == actorInfoItem.paTime && C1907tw.OooO00o(this.phone, actorInfoItem.phone) && C1907tw.OooO00o(this.photo, actorInfoItem.photo) && C1907tw.OooO00o(this.photoUrl, actorInfoItem.photoUrl) && C1907tw.OooO00o(this.price, actorInfoItem.price) && C1907tw.OooO00o(this.f522qq, actorInfoItem.f522qq) && C1907tw.OooO00o(this.serverList, actorInfoItem.serverList) && C1907tw.OooO00o(this.source, actorInfoItem.source) && C1907tw.OooO00o(this.title, actorInfoItem.title) && C1907tw.OooO00o(this.wechat, actorInfoItem.wechat);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getAge() {
            return this.age;
        }

        public final String getCity() {
            return this.city;
        }

        public final long getCreatedTime() {
            return this.createdTime;
        }

        public final String getDescd() {
            return this.descd;
        }

        public final String getFaceLevel() {
            return this.faceLevel;
        }

        public final int getId() {
            return this.f521id;
        }

        public final long getPaTime() {
            return this.paTime;
        }

        public final String getPhone() {
            return this.phone;
        }

        public final String getPhoto() {
            return this.photo;
        }

        public final String getPhotoUrl() {
            return this.photoUrl;
        }

        public final String getPrice() {
            return this.price;
        }

        public final String getQq() {
            return this.f522qq;
        }

        public final String getServerList() {
            return this.serverList;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getWechat() {
            return this.wechat;
        }

        public int hashCode() {
            String str = this.address;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.age;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.city;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.createdTime)) * 31;
            String str4 = this.descd;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.faceLevel;
            int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f521id) * 31) + OooO0OO.OooO00o(this.paTime)) * 31;
            String str6 = this.phone;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.photo;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.photoUrl;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.price;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.f522qq;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.serverList;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.source;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.title;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.wechat;
            if (str14 != null) {
                i = str14.hashCode();
            }
            return hashCode13 + i;
        }

        public String toString() {
            return "ActorInfoItem(address=" + this.address + ", age=" + this.age + ", city=" + this.city + ", createdTime=" + this.createdTime + ", descd=" + this.descd + ", faceLevel=" + this.faceLevel + ", id=" + this.f521id + ", paTime=" + this.paTime + ", phone=" + this.phone + ", photo=" + this.photo + ", photoUrl=" + this.photoUrl + ", price=" + this.price + ", qq=" + this.f522qq + ", serverList=" + this.serverList + ", source=" + this.source + ", title=" + this.title + ", wechat=" + this.wechat + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.address);
            parcel.writeString(this.age);
            parcel.writeString(this.city);
            parcel.writeLong(this.createdTime);
            parcel.writeString(this.descd);
            parcel.writeString(this.faceLevel);
            parcel.writeInt(this.f521id);
            parcel.writeLong(this.paTime);
            parcel.writeString(this.phone);
            parcel.writeString(this.photo);
            parcel.writeString(this.photoUrl);
            parcel.writeString(this.price);
            parcel.writeString(this.f522qq);
            parcel.writeString(this.serverList);
            parcel.writeString(this.source);
            parcel.writeString(this.title);
            parcel.writeString(this.wechat);
        }

        public /* synthetic */ ActorInfoItem(String str, String str2, String str3, long j, String str4, String str5, int i, long j2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i2, C1728ow owVar) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? 0 : i, (i2 & 128) == 0 ? j2 : 0L, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & 2048) != 0 ? "" : str9, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) != 0 ? "" : str11, (i2 & 16384) != 0 ? "" : str12, (i2 & 32768) != 0 ? "" : str13, (i2 & 65536) != 0 ? "" : str14);
        }
    }

    public /* bridge */ boolean contains(ActorInfoItem actorInfoItem) {
        return super.contains((Object) actorInfoItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(ActorInfoItem actorInfoItem) {
        return super.indexOf((Object) actorInfoItem);
    }

    public /* bridge */ int lastIndexOf(ActorInfoItem actorInfoItem) {
        return super.lastIndexOf((Object) actorInfoItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ActorInfoItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ ActorInfoItem removeAt(int i) {
        return (ActorInfoItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ActorInfoItem) {
            return contains((ActorInfoItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ActorInfoItem) {
            return indexOf((ActorInfoItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ActorInfoItem) {
            return lastIndexOf((ActorInfoItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(ActorInfoItem actorInfoItem) {
        return super.remove((Object) actorInfoItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ActorInfoItem) {
            return remove((ActorInfoItem) obj);
        }
        return false;
    }
}
