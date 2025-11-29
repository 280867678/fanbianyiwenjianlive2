package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.C4777a;
import java.util.Arrays;

/* renamed from: com.google.android.material.datepicker.f */
/* loaded from: classes.dex */
public class C4785f implements C4777a.AbstractC4780c {
    public static final Parcelable.Creator<C4785f> CREATOR = new C4786a();

    /* renamed from: a */
    private final long f18582a;

    /* renamed from: com.google.android.material.datepicker.f$a */
    /* loaded from: classes.dex */
    static class C4786a implements Parcelable.Creator<C4785f> {
        C4786a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4785f createFromParcel(Parcel parcel) {
            return new C4785f(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4785f[] newArray(int i) {
            return new C4785f[i];
        }
    }

    private C4785f(long j) {
        this.f18582a = j;
    }

    /* synthetic */ C4785f(long j, C4786a c4786a) {
        this(j);
    }

    /* renamed from: l */
    public static C4785f m9727l(long j) {
        return new C4785f(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4785f) && this.f18582a == ((C4785f) obj).f18582a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f18582a)});
    }

    @Override // com.google.android.material.datepicker.C4777a.AbstractC4780c
    /* renamed from: q */
    public boolean mo9726q(long j) {
        return j >= this.f18582a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f18582a);
    }
}
