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
public final class C4862i implements Comparable<C4862i>, Parcelable {
    public static final Parcelable.Creator<C4862i> CREATOR = new C4863a();

    /* renamed from: a */
    private final Calendar f18760a;

    /* renamed from: b */
    final int f18761b;

    /* renamed from: c */
    final int f18762c;

    /* renamed from: d */
    final int f18763d;

    /* renamed from: e */
    final int f18764e;

    /* renamed from: f */
    final long f18765f;

    /* renamed from: g */
    private String f18766g;

    /* renamed from: com.google.android.material.datepicker.i$a */
    /* loaded from: classes.dex */
    static class C4863a implements Parcelable.Creator<C4862i> {
        C4863a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4862i createFromParcel(Parcel parcel) {
            return C4862i.m10630C(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4862i[] newArray(int i) {
            return new C4862i[i];
        }
    }

    private C4862i(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m10587d = C4873p.m10587d(calendar);
        this.f18760a = m10587d;
        this.f18761b = m10587d.get(2);
        this.f18762c = m10587d.get(1);
        this.f18763d = m10587d.getMaximum(7);
        this.f18764e = m10587d.getActualMaximum(5);
        this.f18765f = m10587d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static C4862i m10630C(int i, int i2) {
        Calendar m10580k = C4873p.m10580k();
        m10580k.set(1, i);
        m10580k.set(2, i2);
        return new C4862i(m10580k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public static C4862i m10629D(long j) {
        Calendar m10580k = C4873p.m10580k();
        m10580k.setTimeInMillis(j);
        return new C4862i(m10580k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public static C4862i m10628E() {
        return new C4862i(C4873p.m10582i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public int m10627F() {
        int firstDayOfWeek = this.f18760a.get(7) - this.f18760a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f18763d : firstDayOfWeek;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public long m10626G(int i) {
        Calendar m10587d = C4873p.m10587d(this.f18760a);
        m10587d.set(5, i);
        return m10587d.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public int m10625H(long j) {
        Calendar m10587d = C4873p.m10587d(this.f18760a);
        m10587d.setTimeInMillis(j);
        return m10587d.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public String m10624I(Context context) {
        if (this.f18766g == null) {
            this.f18766g = C4857e.m10640c(context, this.f18760a.getTimeInMillis());
        }
        return this.f18766g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public long m10623J() {
        return this.f18760a.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public C4862i m10622K(int i) {
        Calendar m10587d = C4873p.m10587d(this.f18760a);
        m10587d.add(2, i);
        return new C4862i(m10587d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int m10621L(C4862i c4862i) {
        if (this.f18760a instanceof GregorianCalendar) {
            return ((c4862i.f18762c - this.f18762c) * 12) + (c4862i.f18761b - this.f18761b);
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
        if (!(obj instanceof C4862i)) {
            return false;
        }
        C4862i c4862i = (C4862i) obj;
        return this.f18761b == c4862i.f18761b && this.f18762c == c4862i.f18762c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18761b), Integer.valueOf(this.f18762c)});
    }

    @Override // java.lang.Comparable
    /* renamed from: n */
    public int compareTo(C4862i c4862i) {
        return this.f18760a.compareTo(c4862i.f18760a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18762c);
        parcel.writeInt(this.f18761b);
    }
}
