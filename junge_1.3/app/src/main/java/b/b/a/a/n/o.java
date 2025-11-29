package b.b.a.a.n;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* loaded from: classes.dex */
public final class o implements Comparable<o>, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final Calendar f2182b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2183c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2184d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2185e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2186f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2187g;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<o> {
        @Override // android.os.Parcelable.Creator
        public o createFromParcel(Parcel parcel) {
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            Calendar d2 = w.d();
            d2.set(1, readInt);
            d2.set(2, readInt2);
            return new o(d2);
        }

        @Override // android.os.Parcelable.Creator
        public o[] newArray(int i) {
            return new o[i];
        }
    }

    public o(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a2 = w.a(calendar);
        this.f2182b = a2;
        this.f2184d = a2.get(2);
        this.f2185e = a2.get(1);
        this.f2186f = a2.getMaximum(7);
        this.f2187g = a2.getActualMaximum(5);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(w.b());
        this.f2183c = simpleDateFormat.format(a2.getTime());
        a2.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2184d == oVar.f2184d && this.f2185e == oVar.f2185e;
    }

    /* renamed from: f */
    public int compareTo(o oVar) {
        return this.f2182b.compareTo(oVar.f2182b);
    }

    public int g() {
        int firstDayOfWeek = this.f2182b.get(7) - this.f2182b.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f2186f : firstDayOfWeek;
    }

    public o h(int i) {
        Calendar a2 = w.a(this.f2182b);
        a2.add(2, i);
        return new o(a2);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2184d), Integer.valueOf(this.f2185e)});
    }

    public int i(o oVar) {
        if (this.f2182b instanceof GregorianCalendar) {
            return (oVar.f2184d - this.f2184d) + ((oVar.f2185e - this.f2185e) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2185e);
        parcel.writeInt(this.f2184d);
    }
}
