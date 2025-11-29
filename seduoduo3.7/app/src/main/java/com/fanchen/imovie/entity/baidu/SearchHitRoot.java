package com.fanchen.imovie.entity.baidu;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class SearchHitRoot implements Parcelable {
    public static final Parcelable.Creator<SearchHitRoot> CREATOR = new Parcelable.Creator<SearchHitRoot>() { // from class: com.fanchen.imovie.entity.baidu.SearchHitRoot.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHitRoot createFromParcel(Parcel parcel) {
            return new SearchHitRoot(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHitRoot[] newArray(int i) {
            return new SearchHitRoot[i];
        }
    };

    /* renamed from: bs */
    public String f12828bs;
    public String csor;

    /* renamed from: g */
    public List<SearchHit> f12829g;

    /* renamed from: p */
    public boolean f12830p;

    /* renamed from: q */
    public String f12831q;

    /* renamed from: s */
    public List<String> f12832s;

    public SearchHitRoot() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBs() {
        return this.f12828bs;
    }

    public String getCsor() {
        return this.csor;
    }

    public List<SearchHit> getG() {
        return this.f12829g;
    }

    public String getQ() {
        return this.f12831q;
    }

    public List<String> getS() {
        return this.f12832s;
    }

    public boolean isP() {
        return this.f12830p;
    }

    public void setBs(String str) {
        this.f12828bs = str;
    }

    public void setCsor(String str) {
        this.csor = str;
    }

    public void setG(List<SearchHit> list) {
        this.f12829g = list;
    }

    public void setP(boolean z) {
        this.f12830p = z;
    }

    public void setQ(String str) {
        this.f12831q = str;
    }

    public void setS(List<String> list) {
        this.f12832s = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12831q);
        parcel.writeByte(this.f12830p ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12828bs);
        parcel.writeString(this.csor);
        parcel.writeStringList(this.f12832s);
        parcel.writeTypedList(this.f12829g);
    }

    public SearchHitRoot(Parcel parcel) {
        this.f12831q = parcel.readString();
        this.f12830p = parcel.readByte() != 0;
        this.f12828bs = parcel.readString();
        this.csor = parcel.readString();
        this.f12832s = parcel.createStringArrayList();
        this.f12829g = parcel.createTypedArrayList(SearchHit.CREATOR);
    }
}
