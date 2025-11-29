package com.cxw.hv_livebox.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class LiveListEntity implements Parcelable {
    public static final Parcelable.Creator<LiveListEntity> CREATOR = new Creator();
    public final List<Zhubo> zhubo;

    /* loaded from: classes4.dex */
    public static class Creator implements Parcelable.Creator<LiveListEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LiveListEntity createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add(Zhubo.CREATOR.createFromParcel(parcel));
                readInt--;
            }
            return new LiveListEntity(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LiveListEntity[] newArray(int i) {
            return new LiveListEntity[i];
        }
    }

    /* loaded from: classes4.dex */
    public static final class Zhubo implements Parcelable {
        public static final Parcelable.Creator<Zhubo> CREATOR = new Creator();
        public final String address;
        public final String img;
        public final String title;

        /* loaded from: classes4.dex */
        public static class Creator implements Parcelable.Creator<Zhubo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Zhubo createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new Zhubo(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Zhubo[] newArray(int i) {
                return new Zhubo[i];
            }
        }

        public Zhubo(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "img");
            C1907tw.OooO0o0(str3, "title");
            this.address = str;
            this.img = str2;
            this.title = str3;
        }

        public static /* synthetic */ Zhubo copy$default(Zhubo zhubo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = zhubo.address;
            }
            if ((i & 2) != 0) {
                str2 = zhubo.img;
            }
            if ((i & 4) != 0) {
                str3 = zhubo.title;
            }
            return zhubo.copy(str, str2, str3);
        }

        public final String component1() {
            return this.address;
        }

        public final String component2() {
            return this.img;
        }

        public final String component3() {
            return this.title;
        }

        public final Zhubo copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "address");
            C1907tw.OooO0o0(str2, "img");
            C1907tw.OooO0o0(str3, "title");
            return new Zhubo(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Zhubo)) {
                return false;
            }
            Zhubo zhubo = (Zhubo) obj;
            return C1907tw.OooO00o(this.address, zhubo.address) && C1907tw.OooO00o(this.img, zhubo.img) && C1907tw.OooO00o(this.title, zhubo.title);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.address;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.img;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Zhubo(address=" + this.address + ", img=" + this.img + ", title=" + this.title + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.address);
            parcel.writeString(this.img);
            parcel.writeString(this.title);
        }
    }

    public LiveListEntity(List<Zhubo> list) {
        C1907tw.OooO0o0(list, "zhubo");
        this.zhubo = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveListEntity copy$default(LiveListEntity liveListEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = liveListEntity.zhubo;
        }
        return liveListEntity.copy(list);
    }

    public final List<Zhubo> component1() {
        return this.zhubo;
    }

    public final LiveListEntity copy(List<Zhubo> list) {
        C1907tw.OooO0o0(list, "zhubo");
        return new LiveListEntity(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof LiveListEntity) && C1907tw.OooO00o(this.zhubo, ((LiveListEntity) obj).zhubo);
        }
        return true;
    }

    public final List<Zhubo> getZhubo() {
        return this.zhubo;
    }

    public int hashCode() {
        List<Zhubo> list = this.zhubo;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "LiveListEntity(zhubo=" + this.zhubo + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        List<Zhubo> list = this.zhubo;
        parcel.writeInt(list.size());
        for (Zhubo zhubo : list) {
            zhubo.writeToParcel(parcel, 0);
        }
    }
}
