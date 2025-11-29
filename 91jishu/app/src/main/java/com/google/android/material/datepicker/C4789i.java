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
public final class C4789i implements Comparable<C4789i>, Parcelable {
    public static final Parcelable.Creator<C4789i> CREATOR = new C4790a();

    /* renamed from: a */
    private final Calendar f18587a;

    /* renamed from: b */
    final int f18588b;

    /* renamed from: c */
    final int f18589c;

    /* renamed from: d */
    final int f18590d;

    /* renamed from: e */
    final int f18591e;

    /* renamed from: f */
    final long f18592f;

    /* renamed from: g */
    private String f18593g;

    /* renamed from: com.google.android.material.datepicker.i$a */
    /* loaded from: classes.dex */
    static class C4790a implements Parcelable.Creator<C4789i> {
        C4790a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4789i createFromParcel(Parcel parcel) {
            return C4789i.m9720C(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4789i[] newArray(int i) {
            return new C4789i[i];
        }
    }

    private C4789i(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m9677d = C4800p.m9677d(calendar);
        this.f18587a = m9677d;
        this.f18588b = m9677d.get(2);
        this.f18589c = m9677d.get(1);
        this.f18590d = m9677d.getMaximum(7);
        this.f18591e = m9677d.getActualMaximum(5);
        this.f18592f = m9677d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static C4789i m9720C(int i, int i2) {
        Calendar m9670k = C4800p.m9670k();
        m9670k.set(1, i);
        m9670k.set(2, i2);
        return new C4789i(m9670k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public static C4789i m9719D(long j) {
        Calendar m9670k = C4800p.m9670k();
        m9670k.setTimeInMillis(j);
        return new C4789i(m9670k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public static C4789i m9718E() {
        return new C4789i(C4800p.m9672i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public int m9717F() {
        int firstDayOfWeek = this.f18587a.get(7) - this.f18587a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f18590d : firstDayOfWeek;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public long m9716G(int i) {
        Calendar m9677d = C4800p.m9677d(this.f18587a);
        m9677d.set(5, i);
        return m9677d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public int m9715H(long j) {
        Calendar m9677d = C4800p.m9677d(this.f18587a);
        m9677d.setTimeInMillis(j);
        return m9677d.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public String m9714I(Context context) {
        if (this.f18593g == null) {
            this.f18593g = C4784e.m9730c(context, this.f18587a.getTimeInMillis());
        }
        return this.f18593g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public long m9713J() {
        return this.f18587a.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public C4789i m9712K(int i) {
        Calendar m9677d = C4800p.m9677d(this.f18587a);
        m9677d.add(2, i);
        return new C4789i(m9677d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int m9711L(C4789i c4789i) {
        if (this.f18587a instanceof GregorianCalendar) {
            return ((c4789i.f18589c - this.f18589c) * 12) + (c4789i.f18588b - this.f18588b);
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
        if (!(obj instanceof C4789i)) {
            return false;
        }
        C4789i c4789i = (C4789i) obj;
        return this.f18588b == c4789i.f18588b && this.f18589c == c4789i.f18589c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18588b), Integer.valueOf(this.f18589c)});
    }

    @Override // java.lang.Comparable
    /* renamed from: l */
    public int compareTo(C4789i c4789i) {
        return this.f18587a.compareTo(c4789i.f18587a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18589c);
        parcel.writeInt(this.f18588b);
    }
}
