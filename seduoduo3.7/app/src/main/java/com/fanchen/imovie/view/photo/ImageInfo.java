package com.fanchen.imovie.view.photo;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class ImageInfo implements Parcelable {
    public static final Parcelable.Creator<ImageInfo> CREATOR = new Parcelable.Creator<ImageInfo>() { // from class: com.fanchen.imovie.view.photo.ImageInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageInfo createFromParcel(Parcel parcel) {
            return new ImageInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageInfo[] newArray(int i) {
            return new ImageInfo[i];
        }
    };

    /* renamed from: a */
    public RectF f13091a;

    /* renamed from: b */
    public RectF f13092b;

    /* renamed from: c */
    public RectF f13093c;

    /* renamed from: d */
    public RectF f13094d;

    /* renamed from: e */
    public float f13095e;

    /* renamed from: f */
    public float f13096f;

    /* renamed from: g */
    public ImageView.ScaleType f13097g;

    public ImageInfo(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4, float f, float f2, ImageView.ScaleType scaleType) {
        this.f13091a = new RectF();
        this.f13092b = new RectF();
        this.f13093c = new RectF();
        this.f13094d = new RectF();
        this.f13091a.set(rectF);
        this.f13092b.set(rectF2);
        this.f13093c.set(rectF3);
        this.f13094d.set(rectF4);
        this.f13095e = f;
        this.f13097g = scaleType;
        this.f13096f = f2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f13091a, i);
        parcel.writeParcelable(this.f13092b, i);
        parcel.writeParcelable(this.f13093c, i);
        parcel.writeParcelable(this.f13094d, i);
        parcel.writeFloat(this.f13095e);
        parcel.writeFloat(this.f13096f);
    }

    public ImageInfo(Parcel parcel) {
        this.f13091a = new RectF();
        this.f13092b = new RectF();
        this.f13093c = new RectF();
        this.f13094d = new RectF();
        this.f13091a = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.f13092b = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.f13093c = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.f13094d = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.f13095e = parcel.readFloat();
        this.f13096f = parcel.readFloat();
    }
}
