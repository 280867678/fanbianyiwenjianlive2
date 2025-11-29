package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.stx.xhb.xbanner.p371h.AbstractC6668a;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class AdDataItem extends AbstractC6668a implements Parcelable {
    public static final Parcelable.Creator<AdDataItem> CREATOR = new Creator();

    /* renamed from: id */
    private String f23075id;
    private String pic;
    private String restriction;
    private String title;
    private String url;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<AdDataItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final AdDataItem mo27679createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            return new AdDataItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final AdDataItem[] mo27680newArray(int i) {
            return new AdDataItem[i];
        }
    }

    public AdDataItem(String str, String str2, String str3, String str4, String str5) {
        this.f23075id = str;
        this.title = str2;
        this.url = str3;
        this.pic = str4;
        this.restriction = str5;
    }

    public static /* synthetic */ AdDataItem copy$default(AdDataItem adDataItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adDataItem.f23075id;
        }
        if ((i & 2) != 0) {
            str2 = adDataItem.title;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = adDataItem.url;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = adDataItem.pic;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = adDataItem.restriction;
        }
        return adDataItem.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.f23075id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.pic;
    }

    public final String component5() {
        return this.restriction;
    }

    public final AdDataItem copy(String str, String str2, String str3, String str4, String str5) {
        return new AdDataItem(str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdDataItem)) {
            return false;
        }
        AdDataItem adDataItem = (AdDataItem) obj;
        return C7603l.m1984a(this.f23075id, adDataItem.f23075id) && C7603l.m1984a(this.title, adDataItem.title) && C7603l.m1984a(this.url, adDataItem.url) && C7603l.m1984a(this.pic, adDataItem.pic) && C7603l.m1984a(this.restriction, adDataItem.restriction);
    }

    public final String getId() {
        return this.f23075id;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getRestriction() {
        return this.restriction;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public String getXBannerUrl() {
        return this.pic;
    }

    public int hashCode() {
        String str = this.f23075id;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pic;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.restriction;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    public final void setId(String str) {
        this.f23075id = str;
    }

    public final void setPic(String str) {
        this.pic = str;
    }

    public final void setRestriction(String str) {
        this.restriction = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "AdDataItem(id=" + ((Object) this.f23075id) + ", title=" + ((Object) this.title) + ", url=" + ((Object) this.url) + ", pic=" + ((Object) this.pic) + ", restriction=" + ((Object) this.restriction) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeString(this.f23075id);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.pic);
        parcel.writeString(this.restriction);
    }
}
