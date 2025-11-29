package com.fanchen.imovie.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanchen.imovie.entity.face.IVideo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Video implements IVideo, Parcelable {
    public static final Parcelable.Creator<Video> CREATOR = new Parcelable.Creator<Video>() { // from class: com.fanchen.imovie.entity.Video.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Video createFromParcel(Parcel parcel) {
            return new Video(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Video[] newArray(int i) {
            return new Video[i];
        }
    };

    /* renamed from: a */
    public String f12810a;

    /* renamed from: b */
    public String f12811b;

    /* renamed from: c */
    public String f12812c;

    /* renamed from: d */
    public String f12813d;

    /* renamed from: e */
    public String f12814e;

    /* renamed from: f */
    public String f12815f;

    /* renamed from: g */
    public Map<String, String> f12816g;

    public Video() {
        this.f12815f = "";
        this.f12816g = new HashMap();
    }

    /* renamed from: a */
    public void m31576a(String str) {
        this.f12812c = str;
    }

    /* renamed from: b */
    public void m31574b(String str) {
        this.f12815f = str;
    }

    /* renamed from: c */
    public void m31573c(String str) {
        this.f12810a = str;
    }

    /* renamed from: d */
    public void m31572d(String str) {
        this.f12814e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public void m31571e(String str) {
        this.f12811b = str;
    }

    /* renamed from: f */
    public void m31570f(String str) {
        this.f12813d = str;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    public String getExtras() {
        return this.f12815f;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    public String getId() {
        return this.f12810a;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    public String getTitle() {
        return this.f12811b;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    public String getUrl() {
        return this.f12813d;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    /* renamed from: i */
    public String mo31559i() {
        return this.f12814e;
    }

    @Override // com.fanchen.imovie.entity.face.IVideo
    /* renamed from: j */
    public String mo31558j() {
        return this.f12812c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12815f);
        parcel.writeString(this.f12811b);
        parcel.writeString(this.f12813d);
        parcel.writeString(this.f12810a);
        parcel.writeString(this.f12814e);
        parcel.writeString(this.f12812c);
    }

    /* renamed from: a */
    public void m31575a(Map<String, String> map) {
        if (map.size() != 0) {
            this.f12816g.clear();
            this.f12816g.putAll(map);
        }
    }

    public Video(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f12815f = "";
        this.f12816g = new HashMap();
        this.f12810a = str;
        this.f12811b = str2;
        this.f12812c = str3;
        this.f12813d = str4;
        this.f12814e = str5;
        this.f12815f = str6;
    }

    /* renamed from: a */
    public Map<String, String> m31577a() {
        return this.f12816g;
    }

    public Video(Parcel parcel) {
        this.f12815f = "";
        this.f12816g = new HashMap();
        this.f12815f = parcel.readString();
        this.f12811b = parcel.readString();
        this.f12813d = parcel.readString();
        this.f12810a = parcel.readString();
        this.f12814e = parcel.readString();
        this.f12812c = parcel.readString();
    }
}
