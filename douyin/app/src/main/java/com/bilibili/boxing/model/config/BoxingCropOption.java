package com.bilibili.boxing.model.config;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class BoxingCropOption implements Parcelable {
    public static final Parcelable.Creator<BoxingCropOption> CREATOR = new a();
    private Uri o0;
    private float p0;
    private float q0;
    private int r0;
    private int s0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<BoxingCropOption> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxingCropOption createFromParcel(Parcel parcel) {
            return new BoxingCropOption(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxingCropOption[] newArray(int i) {
            return new BoxingCropOption[i];
        }
    }

    public BoxingCropOption(Uri uri) {
        this.o0 = uri;
    }

    public static BoxingCropOption a(@NonNull Uri uri) {
        return new BoxingCropOption(uri);
    }

    public float b() {
        return this.q0;
    }

    public Uri c() {
        return this.o0;
    }

    public int d() {
        return this.s0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.r0;
    }

    public BoxingCropOption f() {
        this.p0 = 0.0f;
        this.q0 = 0.0f;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.o0, i);
        parcel.writeFloat(this.p0);
        parcel.writeFloat(this.q0);
        parcel.writeInt(this.r0);
        parcel.writeInt(this.s0);
    }

    public BoxingCropOption a(float f, float f2) {
        this.p0 = f;
        this.q0 = f2;
        return this;
    }

    BoxingCropOption(Parcel parcel) {
        this.o0 = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.p0 = parcel.readFloat();
        this.q0 = parcel.readFloat();
        this.r0 = parcel.readInt();
        this.s0 = parcel.readInt();
    }

    public BoxingCropOption a(int i, int i2) {
        this.r0 = i;
        this.s0 = i2;
        return this;
    }

    public float a() {
        return this.p0;
    }
}
