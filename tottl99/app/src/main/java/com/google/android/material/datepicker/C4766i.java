package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.i */
/* loaded from: classes.dex */
public final class C4766i implements Comparable<C4766i>, Parcelable {
    public static final Parcelable.Creator<C4766i> CREATOR = new C4767a();

    /* renamed from: a */
    private final Calendar f18574a;

    /* renamed from: b */
    final int f18575b;

    /* renamed from: c */
    final int f18576c;

    /* renamed from: d */
    final int f18577d;

    /* renamed from: e */
    final int f18578e;

    /* renamed from: f */
    final long f18579f;

    /* renamed from: g */
    private String f18580g;

    /* renamed from: com.google.android.material.datepicker.i$a */
    /* loaded from: classes.dex */
    static class C4767a implements Parcelable.Creator<C4766i> {
        C4767a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4766i createFromParcel(Parcel parcel) {
            return C4766i.m21240C(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4766i[] newArray(int i) {
            return new C4766i[i];
        }
    }

    private C4766i(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m21284d = C4777p.m21284d(calendar);
        this.f18574a = m21284d;
        this.f18575b = m21284d.get(2);
        this.f18576c = m21284d.get(1);
        this.f18577d = m21284d.getMaximum(7);
        this.f18578e = m21284d.getActualMaximum(5);
        this.f18579f = m21284d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static C4766i m21240C(int i, int i2) {
        Calendar m21291k = C4777p.m21291k();
        m21291k.set(1, i);
        m21291k.set(2, i2);
        return new C4766i(m21291k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public static C4766i m21241D(long j) {
        Calendar m21291k = C4777p.m21291k();
        m21291k.setTimeInMillis(j);
        return new C4766i(m21291k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public static C4766i m21242E() {
        return new C4766i(C4777p.m21289i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public int mo17117F() {
        int firstDayOfWeek = this.f18574a.get(7) - this.f18574a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f18577d : firstDayOfWeek;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public long mo17118G(int i) {
        Calendar m21284d = C4777p.m21284d(this.f18574a);
        m21284d.set(5, i);
        return m21284d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public int mo17119H(long j) {
        Calendar m21284d = C4777p.m21284d(this.f18574a);
        m21284d.setTimeInMillis(j);
        return m21284d.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public String mo17120I(Context context) {
        if (this.f18580g == null) {
            this.f18580g = C4761e.m21230c(context, this.f18574a.getTimeInMillis());
        }
        return this.f18580g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public long mo17121J() {
        return this.f18574a.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public C4766i mo17122K(int i) {
        Calendar m21284d = C4777p.m21284d(this.f18574a);
        m21284d.add(2, i);
        return new C4766i(m21284d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int mo17123L(C4766i c4766i) {
        if (this.f18574a instanceof GregorianCalendar) {
            return ((c4766i.f18576c - this.f18576c) * 12) + (c4766i.f18575b - this.f18575b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4766i)) {
            return false;
        }
        C4766i c4766i = (C4766i) obj;
        return this.f18575b == c4766i.f18575b && this.f18576c == c4766i.f18576c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18575b), Integer.valueOf(this.f18576c)});
    }

    @Override // java.lang.Comparable
    /* renamed from: l */
    public int compareTo(C4766i c4766i) {
        return this.f18574a.compareTo(c4766i.f18574a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18576c);
        parcel.writeInt(this.f18575b);
    }
}
