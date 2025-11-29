package com.amap.api.p215b.p225j;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.j.c */
/* loaded from: classes.dex */
public class PoiItemExtension implements Parcelable {
    public static final Parcelable.Creator<PoiItemExtension> CREATOR = new Parcelable.Creator<PoiItemExtension>() { // from class: com.amap.api.b.j.c.1
        /* renamed from: a */
        public PoiItemExtension createFromParcel(Parcel parcel) {
            return new PoiItemExtension(parcel);
        }

        /* renamed from: a */
        public PoiItemExtension[] newArray(int i) {
            return new PoiItemExtension[i];
        }
    };

    /* renamed from: a */
    private String f11556a;

    /* renamed from: b */
    private String f11557b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiItemExtension(String str, String str2) {
        this.f11556a = str;
        this.f11557b = str2;
    }

    protected PoiItemExtension(Parcel parcel) {
        this.f11556a = parcel.readString();
        this.f11557b = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11556a);
        parcel.writeString(this.f11557b);
    }
}
