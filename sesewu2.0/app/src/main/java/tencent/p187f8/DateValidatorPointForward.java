package tencent.p187f8;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p187f8.CalendarConstraints;

/* renamed from: tencent.f8.e */
/* loaded from: classes.dex */
public class DateValidatorPointForward implements CalendarConstraints.AbstractC1905c {
    public static final Parcelable.Creator<DateValidatorPointForward> CREATOR = new C1908a();

    /* renamed from: a */
    public final long f9069a;

    /* compiled from: DateValidatorPointForward.java */
    /* renamed from: tencent.f8.e$a */
    /* loaded from: classes.dex */
    public static class C1908a implements Parcelable.Creator<DateValidatorPointForward> {
        @Override // android.os.Parcelable.Creator
        public DateValidatorPointForward createFromParcel(Parcel parcel) {
            return new DateValidatorPointForward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        public DateValidatorPointForward[] newArray(int i) {
            return new DateValidatorPointForward[i];
        }
    }

    public DateValidatorPointForward(long j) {
        this.f9069a = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DateValidatorPointForward) && this.f9069a == ((DateValidatorPointForward) obj).f9069a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f9069a)});
    }

    @Override // tencent.p187f8.CalendarConstraints.AbstractC1905c
    /* renamed from: j */
    public boolean mo8637j(long j) {
        return j >= this.f9069a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9069a);
    }

    public DateValidatorPointForward(long j, C1908a aVar) {
        this.f9069a = j;
    }
}
