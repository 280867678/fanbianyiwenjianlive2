package com.amap.api.maps.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class BitmapDescriptor implements Parcelable, Cloneable {
    public static final BitmapDescriptorCreator CREATOR = new BitmapDescriptorCreator();

    /* renamed from: a */
    int f11988a;

    /* renamed from: b */
    int f11989b;

    /* renamed from: c */
    Bitmap f11990c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BitmapDescriptor(Bitmap bitmap) {
        this.f11988a = 0;
        this.f11989b = 0;
        if (bitmap != null) {
            this.f11988a = bitmap.getWidth();
            this.f11989b = bitmap.getHeight();
            if (bitmap.getConfig() == null) {
                this.f11990c = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            } else {
                this.f11990c = bitmap.copy(bitmap.getConfig(), true);
            }
        }
    }

    private BitmapDescriptor(Bitmap bitmap, int i, int i2) {
        this.f11988a = 0;
        this.f11989b = 0;
        this.f11988a = i;
        this.f11989b = i2;
        this.f11990c = bitmap;
    }

    public BitmapDescriptor clone() {
        try {
            return new BitmapDescriptor(this.f11990c.copy(this.f11990c.getConfig(), true), this.f11988a, this.f11989b);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Bitmap getBitmap() {
        return this.f11990c;
    }

    public int getWidth() {
        return this.f11988a;
    }

    public int getHeight() {
        return this.f11989b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11990c, i);
        parcel.writeInt(this.f11988a);
        parcel.writeInt(this.f11989b);
    }

    public void recycle() {
        Bitmap bitmap = this.f11990c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f11990c.recycle();
            this.f11990c = null;
        }
    }

    public boolean equals(Object obj) {
        BitmapDescriptor bitmapDescriptor;
        Bitmap bitmap;
        Bitmap bitmap2 = this.f11990c;
        if (bitmap2 == null || bitmap2.isRecycled() || obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass() || (bitmap = (bitmapDescriptor = (BitmapDescriptor) obj).f11990c) == null || bitmap.isRecycled() || this.f11988a != bitmapDescriptor.getWidth() || this.f11989b != bitmapDescriptor.getHeight()) {
            return false;
        }
        try {
            return this.f11990c.sameAs(bitmapDescriptor.f11990c);
        } catch (Throwable unused) {
            return false;
        }
    }

    public int hashCode() {
        return super.hashCode();
    }
}
