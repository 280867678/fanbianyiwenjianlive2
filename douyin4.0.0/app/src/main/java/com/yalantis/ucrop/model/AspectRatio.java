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
    private final String f35048a;

    /* renamed from: b */
    private final float f35049b;

    /* renamed from: c */
    private final float f35050c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AspectRatio(@Nullable String str, float f, float f2) {
        this.f35048a = str;
        this.f35049b = f;
        this.f35050c = f2;
    }

    protected AspectRatio(Parcel parcel) {
        this.f35048a = parcel.readString();
        this.f35049b = parcel.readFloat();
        this.f35050c = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f35048a);
        parcel.writeFloat(this.f35049b);
        parcel.writeFloat(this.f35050c);
    }

    @Nullable
    /* renamed from: a */
    public String m4116a() {
        return this.f35048a;
    }

    /* renamed from: b */
    public float m4115b() {
        return this.f35049b;
    }

    /* renamed from: c */
    public float m4114c() {
        return this.f35050c;
    }
}
