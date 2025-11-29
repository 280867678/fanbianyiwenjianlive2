package com;

import android.os.Parcel;
import android.os.Parcelable;
import arm.e1;

/* compiled from: ۖۢۖۖۖۖۖۖۢۢۢۢۖۢۖۢۖۖۢۖۢۖۢۢۢۢۢۖۖۢ */
/* renamed from: com.di */
/* loaded from: classes6.dex */
public final class C4528di implements Parcelable {
    public static final Parcelable.Creator<e1> CREATOR = new C4494dh();

    /* renamed from: a */
    public C4575ec[] f13187a;

    /* renamed from: b */
    public int[] f13188b;

    /* renamed from: c */
    public C8516nC[] f13189c;

    /* renamed from: d */
    public int f13190d;

    /* renamed from: e */
    public int f13191e;

    public C4528di() {
        this.f13190d = -1;
    }

    public C4528di(Parcel parcel) {
        this.f13190d = -1;
        this.f13187a = (C4575ec[]) parcel.createTypedArray(C4575ec.CREATOR);
        this.f13188b = parcel.createIntArray();
        this.f13189c = (C8516nC[]) parcel.createTypedArray(C8516nC.CREATOR);
        this.f13190d = parcel.readInt();
        this.f13191e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.f13187a, i);
        parcel.writeIntArray(this.f13188b);
        parcel.writeTypedArray(this.f13189c, i);
        parcel.writeInt(this.f13190d);
        parcel.writeInt(this.f13191e);
    }
}
