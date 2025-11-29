package com.yalantis.ucrop.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* loaded from: classes2.dex */
public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator<AspectRatio> CREATOR = new Parcelable.Creator<AspectRatio>() { // from class: com.yalantis.ucrop.model.AspectRatio.1
        /* renamed from: a */
        public AspectRatio createFromParcel(Parcel parcel) {
            return new AspectRatio(parcel);
        }

        /* renamed from: a */
        public AspectRatio[] newArray(int i) {
            return new AspectRatio[i];
        }
    };
    @Nullable

    /* renamed from: a */
    private final String f31422a;

    /* renamed from: b */
    private final float f31423b;

    /* renamed from: c */
    private final float f31424c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AspectRatio(@Nullable String str, float f, float f2) {
        this.f31422a = str;
        this.f31423b = f;
        this.f31424c = f2;
    }

    protected AspectRatio(Parcel parcel) {
        this.f31422a = parcel.readString();
        this.f31423b = parcel.readFloat();
        this.f31424c = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f31422a);
        parcel.writeFloat(this.f31423b);
        parcel.writeFloat(this.f31424c);
    }

    @Nullable
    /* renamed from: a */
    public String m4189a() {
        return this.f31422a;
    }

    /* renamed from: b */
    public float m4188b() {
        return this.f31423b;
    }

    /* renamed from: c */
    public float m4187c() {
        return this.f31424c;
    }
}
