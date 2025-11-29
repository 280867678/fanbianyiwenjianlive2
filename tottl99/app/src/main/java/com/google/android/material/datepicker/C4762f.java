package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.C4754a;
import java.util.Arrays;

/* renamed from: com.google.android.material.datepicker.f */
/* loaded from: classes.dex */
public class C4762f implements C4754a.AbstractC4757c {
    public static final Parcelable.Creator<C4762f> CREATOR = new C4763a();

    /* renamed from: a */
    private final long f18569a;

    /* renamed from: com.google.android.material.datepicker.f$a */
    /* loaded from: classes.dex */
    static class C4763a implements Parcelable.Creator<C4762f> {
        C4763a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4762f createFromParcel(Parcel parcel) {
            return new C4762f(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4762f[] newArray(int i) {
            return new C4762f[i];
        }
    }

    private C4762f(long j) {
        this.f18569a = j;
    }

    /* synthetic */ C4762f(long j, C4763a c4763a) {
        this(j);
    }

    /* renamed from: l */
    public static C4762f m21233l(long j) {
        return new C4762f(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4762f) && this.f18569a == ((C4762f) obj).f18569a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f18569a)});
    }

    @Override // com.google.android.material.datepicker.C4754a.AbstractC4757c
    /* renamed from: q */
    public boolean mo17091q(long j) {
        return j >= this.f18569a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f18569a);
    }
}
