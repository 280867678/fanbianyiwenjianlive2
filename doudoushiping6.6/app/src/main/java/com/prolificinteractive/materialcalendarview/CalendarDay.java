package com.prolificinteractive.materialcalendarview;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes4.dex */
public final class CalendarDay implements Parcelable {
    public static final Parcelable.Creator<CalendarDay> CREATOR = new Parcelable.Creator<CalendarDay>() { // from class: com.prolificinteractive.materialcalendarview.CalendarDay.1
        /* renamed from: a */
        public CalendarDay createFromParcel(Parcel parcel) {
            return new CalendarDay(parcel);
        }

        /* renamed from: a */
        public CalendarDay[] newArray(int i) {
            return new CalendarDay[i];
        }
    };

    /* renamed from: a */
    private final int f38717a;

    /* renamed from: b */
    private final int f38718b;

    /* renamed from: c */
    private final int f38719c;

    /* renamed from: d */
    private transient Calendar f38720d;

    /* renamed from: e */
    private transient Date f38721e;

    /* renamed from: b */
    private static int m33946b(int i, int i2, int i3) {
        return (i * 10000) + (i2 * 100) + i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @AbstractC0208af
    /* renamed from: a */
    public static CalendarDay m33953a() {
        return m33949a(C11344d.m33797a());
    }

    @AbstractC0208af
    /* renamed from: a */
    public static CalendarDay m33952a(int i, int i2, int i3) {
        return new CalendarDay(i, i2, i3);
    }

    /* renamed from: a */
    public static CalendarDay m33949a(@AbstractC0209ag Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return m33952a(C11344d.m33793b(calendar), C11344d.m33792c(calendar), C11344d.m33791d(calendar));
    }

    /* renamed from: a */
    public static CalendarDay m33948a(@AbstractC0209ag Date date) {
        if (date == null) {
            return null;
        }
        return m33949a(C11344d.m33794a(date));
    }

    @Deprecated
    public CalendarDay() {
        this(C11344d.m33797a());
    }

    @Deprecated
    public CalendarDay(Calendar calendar) {
        this(C11344d.m33793b(calendar), C11344d.m33792c(calendar), C11344d.m33791d(calendar));
    }

    @Deprecated
    public CalendarDay(int i, int i2, int i3) {
        this.f38717a = i;
        this.f38718b = i2;
        this.f38719c = i3;
    }

    @Deprecated
    public CalendarDay(Date date) {
        this(C11344d.m33794a(date));
    }

    /* renamed from: b */
    public int m33947b() {
        return this.f38717a;
    }

    /* renamed from: c */
    public int m33943c() {
        return this.f38718b;
    }

    /* renamed from: d */
    public int m33941d() {
        return this.f38719c;
    }

    @AbstractC0208af
    /* renamed from: e */
    public Date m33940e() {
        if (this.f38721e == null) {
            this.f38721e = m33939f().getTime();
        }
        return this.f38721e;
    }

    @AbstractC0208af
    /* renamed from: f */
    public Calendar m33939f() {
        if (this.f38720d == null) {
            this.f38720d = C11344d.m33797a();
            m33942c(this.f38720d);
        }
        return this.f38720d;
    }

    /* renamed from: b */
    void m33944b(@AbstractC0208af Calendar calendar) {
        calendar.clear();
        calendar.set(this.f38717a, this.f38718b, 1);
    }

    /* renamed from: c */
    public void m33942c(@AbstractC0208af Calendar calendar) {
        calendar.clear();
        calendar.set(this.f38717a, this.f38718b, this.f38719c);
    }

    /* renamed from: a */
    public boolean m33950a(@AbstractC0209ag CalendarDay calendarDay, @AbstractC0209ag CalendarDay calendarDay2) {
        return (calendarDay == null || !calendarDay.m33945b(this)) && (calendarDay2 == null || !calendarDay2.m33951a(this));
    }

    /* renamed from: a */
    public boolean m33951a(@AbstractC0208af CalendarDay calendarDay) {
        if (calendarDay != null) {
            int i = this.f38717a;
            int i2 = calendarDay.f38717a;
            if (i != i2) {
                return i < i2;
            }
            int i3 = this.f38718b;
            int i4 = calendarDay.f38718b;
            if (i3 == i4) {
                if (this.f38719c < calendarDay.f38719c) {
                    return true;
                }
            } else if (i3 < i4) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("other cannot be null");
    }

    /* renamed from: b */
    public boolean m33945b(@AbstractC0208af CalendarDay calendarDay) {
        if (calendarDay != null) {
            int i = this.f38717a;
            int i2 = calendarDay.f38717a;
            if (i != i2) {
                return i > i2;
            }
            int i3 = this.f38718b;
            int i4 = calendarDay.f38718b;
            if (i3 == i4) {
                if (this.f38719c > calendarDay.f38719c) {
                    return true;
                }
            } else if (i3 > i4) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("other cannot be null");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CalendarDay calendarDay = (CalendarDay) obj;
        return this.f38719c == calendarDay.f38719c && this.f38718b == calendarDay.f38718b && this.f38717a == calendarDay.f38717a;
    }

    public int hashCode() {
        return m33946b(this.f38717a, this.f38718b, this.f38719c);
    }

    public String toString() {
        return "CalendarDay{" + this.f38717a + C16737c.f52603s + this.f38718b + C16737c.f52603s + this.f38719c + C2794j.f5766d;
    }

    public CalendarDay(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f38717a);
        parcel.writeInt(this.f38718b);
        parcel.writeInt(this.f38719c);
    }
}
