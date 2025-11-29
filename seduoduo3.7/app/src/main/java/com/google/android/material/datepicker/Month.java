package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes.dex */
public final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new Parcelable.Creator<Month>() { // from class: com.google.android.material.datepicker.Month.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public Month createFromParcel(@NonNull Parcel parcel) {
            return Month.m20957a(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public Month[] newArray(int i) {
            return new Month[i];
        }
    };
    @NonNull

    /* renamed from: a */
    public final Calendar f22745a;

    /* renamed from: b */
    public final int f22746b;

    /* renamed from: c */
    public final int f22747c;

    /* renamed from: d */
    public final int f22748d;

    /* renamed from: e */
    public final int f22749e;

    /* renamed from: f */
    public final long f22750f;
    @Nullable

    /* renamed from: g */
    public String f22751g;

    public Month(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        this.f22745a = UtcDates.m20893a(calendar);
        this.f22746b = this.f22745a.get(2);
        this.f22747c = this.f22745a.get(1);
        this.f22748d = this.f22745a.getMaximum(7);
        this.f22749e = this.f22745a.getActualMaximum(5);
        this.f22750f = this.f22745a.getTimeInMillis();
    }

    @NonNull
    /* renamed from: a */
    public static Month m20957a(int i, int i2) {
        Calendar f = UtcDates.m20882f();
        f.set(1, i);
        f.set(2, i2);
        return new Month(f);
    }

    @NonNull
    /* renamed from: c */
    public static Month m20953c(long j) {
        Calendar f = UtcDates.m20882f();
        f.setTimeInMillis(j);
        return new Month(f);
    }

    /* renamed from: b */
    public int m20954b(@NonNull Month month) {
        if (this.f22745a instanceof GregorianCalendar) {
            return ((month.f22747c - this.f22747c) * 12) + (month.f22746b - this.f22746b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    /* renamed from: d */
    public int m20951d(long j) {
        Calendar a = UtcDates.m20893a(this.f22745a);
        a.setTimeInMillis(j);
        return a.get(5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f22746b == month.f22746b && this.f22747c == month.f22747c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22746b), Integer.valueOf(this.f22747c)});
    }

    /* renamed from: k */
    public int m20950k() {
        int firstDayOfWeek = this.f22745a.get(7) - this.f22745a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f22748d : firstDayOfWeek;
    }

    /* renamed from: p */
    public long m20949p() {
        return this.f22745a.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.f22747c);
        parcel.writeInt(this.f22746b);
    }

    @NonNull
    /* renamed from: b */
    public Month m20955b(int i) {
        Calendar a = UtcDates.m20893a(this.f22745a);
        a.add(2, i);
        return new Month(a);
    }

    @NonNull
    /* renamed from: c */
    public String m20952c(Context context) {
        if (this.f22751g == null) {
            this.f22751g = DateStrings.m21023a(context, this.f22745a.getTimeInMillis());
        }
        return this.f22751g;
    }

    @NonNull
    /* renamed from: a */
    public static Month m20959a() {
        return new Month(UtcDates.m20886d());
    }

    /* renamed from: a */
    public int compareTo(@NonNull Month month) {
        return this.f22745a.compareTo(month.f22745a);
    }

    /* renamed from: a */
    public long m20958a(int i) {
        Calendar a = UtcDates.m20893a(this.f22745a);
        a.set(5, i);
        return a.getTimeInMillis();
    }
}
