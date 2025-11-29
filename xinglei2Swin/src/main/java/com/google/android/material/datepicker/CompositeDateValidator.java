package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.CalendarConstraints.DateValidator;
import java.util.List;

public final class CompositeDateValidator implements DateValidator {
    public static final Creator<CompositeDateValidator> CREATOR = new CompositeDateValidator$1();
    @NonNull
    private final List<DateValidator> validators;

    public int describeContents() {
        return 0;
    }

    private CompositeDateValidator(@NonNull List<DateValidator> list) {
        this.validators = list;
    }

    @NonNull
    public static DateValidator allOf(@NonNull List<DateValidator> list) {
        return new CompositeDateValidator(list);
    }

    public boolean isValid(long j) {
        for (DateValidator dateValidator : this.validators) {
            if (dateValidator != null) {
                if (!dateValidator.isValid(j)) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeList(this.validators);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return null;
        }
        return this.validators.equals(((CompositeDateValidator) obj).validators);
    }

    public int hashCode() {
        return this.validators.hashCode();
    }
}
