package tencent.p187f8;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: tencent.f8.a */
/* loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new C1903a();

    /* renamed from: a */
    public final Month f9039a;

    /* renamed from: b */
    public final Month f9040b;

    /* renamed from: c */
    public final AbstractC1905c f9041c;

    /* renamed from: d */
    public Month f9042d;

    /* renamed from: e */
    public final int f9043e;

    /* renamed from: f */
    public final int f9044f;

    /* compiled from: CalendarConstraints.java */
    /* renamed from: tencent.f8.a$a */
    /* loaded from: classes.dex */
    public static class C1903a implements Parcelable.Creator<CalendarConstraints> {
        @Override // android.os.Parcelable.Creator
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (AbstractC1905c) parcel.readParcelable(AbstractC1905c.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public CalendarConstraints[] newArray(int i) {
            return new CalendarConstraints[i];
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* renamed from: tencent.f8.a$b */
    /* loaded from: classes.dex */
    public static final class C1904b {

        /* renamed from: e */
        public static final long f9045e = UtcDates.m8654a(Month.m8624b(1900, 0).f9121f);

        /* renamed from: f */
        public static final long f9046f = UtcDates.m8654a(Month.m8624b(2100, 11).f9121f);

        /* renamed from: a */
        public long f9047a;

        /* renamed from: b */
        public long f9048b;

        /* renamed from: c */
        public Long f9049c;

        /* renamed from: d */
        public AbstractC1905c f9050d;

        public C1904b(CalendarConstraints aVar) {
            this.f9047a = f9045e;
            this.f9048b = f9046f;
            this.f9050d = new DateValidatorPointForward(Long.MIN_VALUE);
            this.f9047a = aVar.f9039a.f9121f;
            this.f9048b = aVar.f9040b.f9121f;
            this.f9049c = Long.valueOf(aVar.f9042d.f9121f);
            this.f9050d = aVar.f9041c;
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* renamed from: tencent.f8.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC1905c extends Parcelable {
        /* renamed from: j */
        boolean mo8637j(long j);
    }

    public CalendarConstraints(Month sVar, Month sVar2, AbstractC1905c cVar, Month sVar3, C1903a aVar) {
        this.f9039a = sVar;
        this.f9040b = sVar2;
        this.f9042d = sVar3;
        this.f9041c = cVar;
        if (sVar3 != null && sVar.f9116a.compareTo(sVar3.f9116a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (sVar3 == null || sVar3.f9116a.compareTo(sVar2.f9116a) <= 0) {
            this.f9044f = sVar.m8619x(sVar2) + 1;
            this.f9043e = (sVar2.f9118c - sVar.f9118c) + 1;
        } else {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints aVar = (CalendarConstraints) obj;
        return this.f9039a.equals(aVar.f9039a) && this.f9040b.equals(aVar.f9040b) && Objects.equals(this.f9042d, aVar.f9042d) && this.f9041c.equals(aVar.f9041c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9039a, this.f9040b, this.f9042d, this.f9041c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9039a, 0);
        parcel.writeParcelable(this.f9040b, 0);
        parcel.writeParcelable(this.f9042d, 0);
        parcel.writeParcelable(this.f9041c, 0);
    }
}
