package tencent.p523q3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import tencent.p554r3.IVideo;

/* renamed from: tencent.q3.b */
/* loaded from: classes.dex */
public class Video implements IVideo, Parcelable {
    public static final Parcelable.Creator<Video> CREATOR = new C4454a();

    /* renamed from: a */
    public String f17651a;

    /* renamed from: b */
    public String f17652b;

    /* renamed from: c */
    public String f17653c;

    /* renamed from: d */
    public String f17654d;

    /* renamed from: e */
    public String f17655e;

    /* renamed from: f */
    public String f17656f;

    /* renamed from: g */
    public Map<String, String> f17657g;

    /* compiled from: Video.java */
    /* renamed from: tencent.q3.b$a */
    /* loaded from: classes.dex */
    public class C4454a implements Parcelable.Creator<Video> {
        @Override // android.os.Parcelable.Creator
        public Video createFromParcel(Parcel parcel) {
            return new Video(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Video[] newArray(int i) {
            return new Video[i];
        }
    }

    public Video() {
        this.f17656f = "";
        this.f17657g = new HashMap();
    }

    /* renamed from: a */
    public void m4735a(Map<String, String> map) {
        if (map.size() != 0) {
            this.f17657g.clear();
            this.f17657g.putAll(map);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // tencent.p554r3.IVideo
    public String getId() {
        return this.f17651a;
    }

    @Override // tencent.p554r3.IVideo
    public String getTitle() {
        return this.f17652b;
    }

    @Override // tencent.p554r3.IVideo
    public String getUrl() {
        return this.f17654d;
    }

    @Override // tencent.p554r3.IVideo
    /* renamed from: q */
    public String mo4440q() {
        return this.f17656f;
    }

    @Override // tencent.p554r3.IVideo
    /* renamed from: u */
    public String mo4439u() {
        return this.f17655e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17656f);
        parcel.writeString(this.f17652b);
        parcel.writeString(this.f17654d);
        parcel.writeString(this.f17651a);
        parcel.writeString(this.f17655e);
        parcel.writeString(this.f17653c);
    }

    public Video(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f17656f = "";
        this.f17657g = new HashMap();
        this.f17651a = str;
        this.f17652b = str2;
        this.f17653c = str3;
        this.f17654d = str4;
        this.f17655e = str5;
        this.f17656f = str6;
    }

    public Video(Parcel parcel) {
        this.f17656f = "";
        this.f17657g = new HashMap();
        this.f17656f = parcel.readString();
        this.f17652b = parcel.readString();
        this.f17654d = parcel.readString();
        this.f17651a = parcel.readString();
        this.f17655e = parcel.readString();
        this.f17653c = parcel.readString();
    }
}
