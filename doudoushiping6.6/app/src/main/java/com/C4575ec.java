package com;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import arm.f1;

/* compiled from: ۖۢۖۢۢۢۢۖۢۖۢۖۢۢۖۢۢۖۢۖۖۢۢۖۢۢۖۖۖۖ */
/* renamed from: com.ec */
/* loaded from: classes6.dex */
public final class C4575ec implements Parcelable {
    public static final Parcelable.Creator<f1> CREATOR = new C4574eb();

    /* renamed from: a */
    public final String f13297a;

    /* renamed from: b */
    public final int f13298b;

    /* renamed from: c */
    public final boolean f13299c;

    /* renamed from: d */
    public final int f13300d;

    /* renamed from: e */
    public final int f13301e;

    /* renamed from: f */
    public final String f13302f;

    /* renamed from: g */
    public final boolean f13303g;

    /* renamed from: h */
    public final boolean f13304h;

    /* renamed from: i */
    public final Bundle f13305i;

    /* renamed from: j */
    public final boolean f13306j;

    /* renamed from: k */
    public Bundle f13307k;

    /* renamed from: l */
    public ComponentCallbacksC4668fJ f13308l;

    public C4575ec(Parcel parcel) {
        this.f13297a = parcel.readString();
        this.f13298b = parcel.readInt();
        boolean z = true;
        this.f13299c = parcel.readInt() != 0;
        this.f13300d = parcel.readInt();
        this.f13301e = parcel.readInt();
        this.f13302f = parcel.readString();
        this.f13303g = parcel.readInt() != 0;
        this.f13304h = parcel.readInt() != 0;
        this.f13305i = parcel.readBundle();
        this.f13306j = parcel.readInt() == 0 ? false : z;
        this.f13307k = parcel.readBundle();
    }

    public C4575ec(ComponentCallbacksC4668fJ fJVar) {
        this.f13297a = fJVar.getClass().getName();
        this.f13298b = fJVar.f13597e;
        this.f13299c = fJVar.f13605m;
        this.f13300d = fJVar.f13616x;
        this.f13301e = fJVar.f13617y;
        this.f13302f = fJVar.f13618z;
        this.f13303g = fJVar.f13573C;
        this.f13304h = fJVar.f13572B;
        this.f13305i = fJVar.f13599g;
        this.f13306j = fJVar.f13571A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13297a);
        parcel.writeInt(this.f13298b);
        parcel.writeInt(this.f13299c ? 1 : 0);
        parcel.writeInt(this.f13300d);
        parcel.writeInt(this.f13301e);
        parcel.writeString(this.f13302f);
        parcel.writeInt(this.f13303g ? 1 : 0);
        parcel.writeInt(this.f13304h ? 1 : 0);
        parcel.writeBundle(this.f13305i);
        parcel.writeInt(this.f13306j ? 1 : 0);
        parcel.writeBundle(this.f13307k);
    }
}
