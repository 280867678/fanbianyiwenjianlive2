package com.cxw.hv_dxj.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class NavEntity extends ArrayList<NavEntityItem> {

    /* loaded from: classes3.dex */
    public static final class NavEntityItem implements Parcelable {
        public static final Parcelable.Creator<NavEntityItem> CREATOR = new Creator();
        public final String des;

        /* renamed from: id */
        public final int f292id;
        public final int parentid;
        public final String title;

        /* loaded from: classes3.dex */
        public static class Creator implements Parcelable.Creator<NavEntityItem> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NavEntityItem createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new NavEntityItem(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NavEntityItem[] newArray(int i) {
                return new NavEntityItem[i];
            }
        }

        public NavEntityItem(String str, int i, int i2, String str2) {
            C1907tw.OooO0o0(str, "des");
            C1907tw.OooO0o0(str2, "title");
            this.des = str;
            this.f292id = i;
            this.parentid = i2;
            this.title = str2;
        }

        public static /* synthetic */ NavEntityItem copy$default(NavEntityItem navEntityItem, String str, int i, int i2, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = navEntityItem.des;
            }
            if ((i3 & 2) != 0) {
                i = navEntityItem.f292id;
            }
            if ((i3 & 4) != 0) {
                i2 = navEntityItem.parentid;
            }
            if ((i3 & 8) != 0) {
                str2 = navEntityItem.title;
            }
            return navEntityItem.copy(str, i, i2, str2);
        }

        public final String component1() {
            return this.des;
        }

        public final int component2() {
            return this.f292id;
        }

        public final int component3() {
            return this.parentid;
        }

        public final String component4() {
            return this.title;
        }

        public final NavEntityItem copy(String str, int i, int i2, String str2) {
            C1907tw.OooO0o0(str, "des");
            C1907tw.OooO0o0(str2, "title");
            return new NavEntityItem(str, i, i2, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NavEntityItem)) {
                return false;
            }
            NavEntityItem navEntityItem = (NavEntityItem) obj;
            return C1907tw.OooO00o(this.des, navEntityItem.des) && this.f292id == navEntityItem.f292id && this.parentid == navEntityItem.parentid && C1907tw.OooO00o(this.title, navEntityItem.title);
        }

        public final String getDes() {
            return this.des;
        }

        public final int getId() {
            return this.f292id;
        }

        public final int getParentid() {
            return this.parentid;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.des;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.f292id) * 31) + this.parentid) * 31;
            String str2 = this.title;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "NavEntityItem(des=" + this.des + ", id=" + this.f292id + ", parentid=" + this.parentid + ", title=" + this.title + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.des);
            parcel.writeInt(this.f292id);
            parcel.writeInt(this.parentid);
            parcel.writeString(this.title);
        }
    }

    public /* bridge */ boolean contains(NavEntityItem navEntityItem) {
        return super.contains((Object) navEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(NavEntityItem navEntityItem) {
        return super.indexOf((Object) navEntityItem);
    }

    public /* bridge */ int lastIndexOf(NavEntityItem navEntityItem) {
        return super.lastIndexOf((Object) navEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ NavEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ NavEntityItem removeAt(int i) {
        return (NavEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof NavEntityItem) {
            return contains((NavEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof NavEntityItem) {
            return indexOf((NavEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof NavEntityItem) {
            return lastIndexOf((NavEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(NavEntityItem navEntityItem) {
        return super.remove((Object) navEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof NavEntityItem) {
            return remove((NavEntityItem) obj);
        }
        return false;
    }
}
