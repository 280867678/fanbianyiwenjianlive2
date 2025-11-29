package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.C4850a;
import java.util.Arrays;

/* renamed from: com.google.android.material.datepicker.f */
/* loaded from: classes.dex */
public class C4858f implements C4850a.AbstractC4853c {
    public static final Parcelable.Creator<C4858f> CREATOR = new C4859a();

    /* renamed from: a */
    private final long f18755a;

    /* renamed from: com.google.android.material.datepicker.f$a */
    /* loaded from: classes.dex */
    static class C4859a implements Parcelable.Creator<C4858f> {
        C4859a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4858f createFromParcel(Parcel parcel) {
            return new C4858f(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4858f[] newArray(int i) {
            return new C4858f[i];
        }
    }

    private C4858f(long j) {
        this.f18755a = j;
    }

    /* synthetic */ C4858f(long j, C4859a c4859a) {
        this(j);
    }

    /* renamed from: n */
    public static C4858f m10637n(long j) {
        return new C4858f(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4858f) && this.f18755a == ((C4858f) obj).f18755a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f18755a)});
    }

    @Override // com.google.android.material.datepicker.C4850a.AbstractC4853c
    /* renamed from: q */
    public boolean mo10636q(long j) {
        return j >= this.f18755a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f18755a);
    }
}
