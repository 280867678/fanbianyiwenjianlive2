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
    private Uri f12031a;

    /* renamed from: b */
    private float f12032b;

    /* renamed from: c */
    private float f12033c;

    /* renamed from: d */
    private int f12034d;

    /* renamed from: e */
    private int f12035e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BoxingCropOption(Uri uri) {
        this.f12031a = uri;
    }

    /* renamed from: a */
    public static BoxingCropOption m31805a(@NonNull Uri uri) {
        return new BoxingCropOption(uri);
    }

    /* renamed from: a */
    public BoxingCropOption m31807a(float f, float f2) {
        this.f12032b = f;
        this.f12033c = f2;
        return this;
    }

    /* renamed from: a */
    public BoxingCropOption m31808a() {
        this.f12032b = 0.0f;
        this.f12033c = 0.0f;
        return this;
    }

    /* renamed from: a */
    public BoxingCropOption m31806a(int i, int i2) {
        this.f12034d = i;
        this.f12035e = i2;
        return this;
    }

    /* renamed from: b */
    public float m31804b() {
        return this.f12032b;
    }

    /* renamed from: c */
    public float m31803c() {
        return this.f12033c;
    }

    /* renamed from: d */
    public int m31802d() {
        return this.f12035e;
    }

    /* renamed from: e */
    public int m31801e() {
        return this.f12034d;
    }

    /* renamed from: f */
    public Uri m31800f() {
        return this.f12031a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f12031a, i);
        parcel.writeFloat(this.f12032b);
        parcel.writeFloat(this.f12033c);
        parcel.writeInt(this.f12034d);
        parcel.writeInt(this.f12035e);
    }

    BoxingCropOption(Parcel parcel) {
        this.f12031a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f12032b = parcel.readFloat();
        this.f12033c = parcel.readFloat();
        this.f12034d = parcel.readInt();
        this.f12035e = parcel.readInt();
    }
}
