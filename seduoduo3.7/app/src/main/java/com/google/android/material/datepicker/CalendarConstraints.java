package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new Parcelable.Creator<CalendarConstraints>() { // from class: com.google.android.material.datepicker.CalendarConstraints.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public CalendarConstraints createFromParcel(@NonNull Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public CalendarConstraints[] newArray(int i) {
            return new CalendarConstraints[i];
        }
    };
    @NonNull

    /* renamed from: a */
    public final Month f22648a;
    @NonNull

    /* renamed from: b */
    public final Month f22649b;
    @NonNull

    /* renamed from: c */
    public final DateValidator f22650c;
    @Nullable

    /* renamed from: d */
    public Month f22651d;

    /* renamed from: e */
    public final int f22652e;

    /* renamed from: f */
    public final int f22653f;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public static final long f22654a = UtcDates.m20898a(Month.m20957a(1900, 0).f22750f);

        /* renamed from: b */
        public static final long f22655b = UtcDates.m20898a(Month.m20957a(2100, 11).f22750f);

        /* renamed from: c */
        public long f22656c;

        /* renamed from: d */
        public long f22657d;

        /* renamed from: e */
        public Long f22658e;

        /* renamed from: f */
        public DateValidator f22659f;

        public Builder() {
            this.f22656c = f22654a;
            this.f22657d = f22655b;
            this.f22659f = DateValidatorPointForward.m21012b(Long.MIN_VALUE);
        }

        @NonNull
        /* renamed from: a */
        public Builder m21039a(long j) {
            this.f22658e = Long.valueOf(j);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public CalendarConstraints m21040a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f22659f);
            Month c = Month.m20953c(this.f22656c);
            Month c2 = Month.m20953c(this.f22657d);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f22658e;
            return new CalendarConstraints(c, c2, dateValidator, l == null ? null : Month.m20953c(l.longValue()));
        }

        public Builder(@NonNull CalendarConstraints calendarConstraints) {
            this.f22656c = f22654a;
            this.f22657d = f22655b;
            this.f22659f = DateValidatorPointForward.m21012b(Long.MIN_VALUE);
            this.f22656c = calendarConstraints.f22648a.f22750f;
            this.f22657d = calendarConstraints.f22649b.f22750f;
            this.f22658e = Long.valueOf(calendarConstraints.f22651d.f22750f);
            this.f22659f = calendarConstraints.f22650c;
        }
    }

    /* loaded from: classes.dex */
    public interface DateValidator extends Parcelable {
        /* renamed from: a */
        boolean mo21013a(long j);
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
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f22648a.equals(calendarConstraints.f22648a) && this.f22649b.equals(calendarConstraints.f22649b) && ObjectsCompat.m39792a(this.f22651d, calendarConstraints.f22651d) && this.f22650c.equals(calendarConstraints.f22650c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22648a, this.f22649b, this.f22651d, this.f22650c});
    }

    /* renamed from: k */
    public int m21044k() {
        return this.f22653f;
    }

    @Nullable
    /* renamed from: l */
    public Month m21043l() {
        return this.f22651d;
    }

    @NonNull
    /* renamed from: m */
    public Month m21042m() {
        return this.f22648a;
    }

    /* renamed from: n */
    public int m21041n() {
        return this.f22652e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f22648a, 0);
        parcel.writeParcelable(this.f22649b, 0);
        parcel.writeParcelable(this.f22651d, 0);
        parcel.writeParcelable(this.f22650c, 0);
    }

    public CalendarConstraints(@NonNull Month month, @NonNull Month month2, @NonNull DateValidator dateValidator, @Nullable Month month3) {
        this.f22648a = month;
        this.f22649b = month2;
        this.f22651d = month3;
        this.f22650c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (month3 == null || month3.compareTo(month2) <= 0) {
            this.f22653f = month.m20954b(month2) + 1;
            this.f22652e = (month2.f22747c - month.f22747c) + 1;
        } else {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
    }

    /* renamed from: a */
    public DateValidator m21052a() {
        return this.f22650c;
    }

    @NonNull
    /* renamed from: b */
    public Month m21049b() {
        return this.f22649b;
    }

    /* renamed from: c */
    public boolean m21047c(long j) {
        if (this.f22648a.m20958a(1) <= j) {
            Month month = this.f22649b;
            if (j <= month.m20958a(month.f22749e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public Month m21050a(Month month) {
        if (month.compareTo(this.f22648a) < 0) {
            return this.f22648a;
        }
        return month.compareTo(this.f22649b) > 0 ? this.f22649b : month;
    }
}
