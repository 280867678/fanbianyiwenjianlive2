package com.bilibili.boxing.model.config;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class BoxingCropOption implements Parcelable {
    public static final Parcelable.Creator<BoxingCropOption> CREATOR = new Parcelable.Creator<BoxingCropOption>() { // from class: com.bilibili.boxing.model.config.BoxingCropOption.1
        /* renamed from: a */
        public BoxingCropOption createFromParcel(Parcel parcel) {
            return new BoxingCropOption(parcel);
        }

        /* renamed from: a */
        public BoxingCropOption[] newArray(int i) {
            return new BoxingCropOption[i];
        }
    };

    /* renamed from: a */
    private Uri f10499a;

    /* renamed from: b */
    private float f10500b;

    /* renamed from: c */
    private float f10501c;

    /* renamed from: d */
    private int f10502d;

    /* renamed from: e */
    private int f10503e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BoxingCropOption(Uri uri) {
        this.f10499a = uri;
    }

    /* renamed from: a */
    public static BoxingCropOption m27959a(@NonNull Uri uri) {
        return new BoxingCropOption(uri);
    }

    /* renamed from: a */
    public BoxingCropOption m27961a(float f, float f2) {
        this.f10500b = f;
        this.f10501c = f2;
        return this;
    }

    /* renamed from: a */
    public BoxingCropOption m27962a() {
        this.f10500b = 0.0f;
        this.f10501c = 0.0f;
        return this;
    }

    /* renamed from: a */
    public BoxingCropOption m27960a(int i, int i2) {
        this.f10502d = i;
        this.f10503e = i2;
        return this;
    }

    /* renamed from: b */
    public float m27958b() {
        return this.f10500b;
    }

    /* renamed from: c */
    public float m27957c() {
        return this.f10501c;
    }

    /* renamed from: d */
    public int m27956d() {
        return this.f10503e;
    }

    /* renamed from: e */
    public int m27955e() {
        return this.f10502d;
    }

    /* renamed from: f */
    public Uri m27954f() {
        return this.f10499a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f10499a, i);
        parcel.writeFloat(this.f10500b);
        parcel.writeFloat(this.f10501c);
        parcel.writeInt(this.f10502d);
        parcel.writeInt(this.f10503e);
    }

    BoxingCropOption(Parcel parcel) {
        this.f10499a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f10500b = parcel.readFloat();
        this.f10501c = parcel.readFloat();
        this.f10502d = parcel.readInt();
        this.f10503e = parcel.readInt();
    }
}
