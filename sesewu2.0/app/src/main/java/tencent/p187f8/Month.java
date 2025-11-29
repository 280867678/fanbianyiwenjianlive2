package tencent.p187f8;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* renamed from: tencent.f8.s */
/* loaded from: classes.dex */
public final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new C1926a();

    /* renamed from: a */
    public final Calendar f9116a;

    /* renamed from: b */
    public final int f9117b;

    /* renamed from: c */
    public final int f9118c;

    /* renamed from: d */
    public final int f9119d;

    /* renamed from: e */
    public final int f9120e;

    /* renamed from: f */
    public final long f9121f;

    /* renamed from: g */
    public String f9122g;

    /* compiled from: Month.java */
    /* renamed from: tencent.f8.s$a */
    /* loaded from: classes.dex */
    public static class C1926a implements Parcelable.Creator<Month> {
        @Override // android.os.Parcelable.Creator
        public Month createFromParcel(Parcel parcel) {
            return Month.m8624b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public Month[] newArray(int i) {
            return new Month[i];
        }
    }

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar b = UtcDates.m8653b(calendar);
        this.f9116a = b;
        this.f9117b = b.get(2);
        this.f9118c = b.get(1);
        this.f9119d = b.getMaximum(7);
        this.f9120e = b.getActualMaximum(5);
        this.f9121f = b.getTimeInMillis();
    }

    /* renamed from: b */
    public static Month m8624b(int i, int i2) {
        Calendar e = UtcDates.m8650e();
        e.set(1, i);
        e.set(2, i2);
        return new Month(e);
    }

    /* renamed from: k */
    public static Month m8623k(long j) {
        Calendar e = UtcDates.m8650e();
        e.setTimeInMillis(j);
        return new Month(e);
    }

    /* renamed from: a */
    public int compareTo(Month sVar) {
        return this.f9116a.compareTo(sVar.f9116a);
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
        Month sVar = (Month) obj;
        return this.f9117b == sVar.f9117b && this.f9118c == sVar.f9118c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9117b), Integer.valueOf(this.f9118c)});
    }

    /* renamed from: n */
    public int m8622n() {
        int firstDayOfWeek = this.f9116a.get(7) - this.f9116a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f9119d : firstDayOfWeek;
    }

    /* renamed from: t */
    public String m8621t(Context context) {
        if (this.f9122g == null) {
            long timeInMillis = this.f9116a.getTimeInMillis();
            this.f9122g = DateUtils.formatDateTime(context, timeInMillis - TimeZone.getDefault().getOffset(timeInMillis), 36);
        }
        return this.f9122g;
    }

    /* renamed from: w */
    public Month m8620w(int i) {
        Calendar b = UtcDates.m8653b(this.f9116a);
        b.add(2, i);
        return new Month(b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9118c);
        parcel.writeInt(this.f9117b);
    }

    /* renamed from: x */
    public int m8619x(Month sVar) {
        if (this.f9116a instanceof GregorianCalendar) {
            return (sVar.f9117b - this.f9117b) + ((sVar.f9118c - this.f9118c) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }
}
