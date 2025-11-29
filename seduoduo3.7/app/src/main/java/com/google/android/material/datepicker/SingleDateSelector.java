package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new Parcelable.Creator<SingleDateSelector>() { // from class: com.google.android.material.datepicker.SingleDateSelector.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public SingleDateSelector createFromParcel(@NonNull Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f22779a = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public SingleDateSelector[] newArray(int i) {
            return new SingleDateSelector[i];
        }
    };
    @Nullable

    /* renamed from: a */
    public Long f22779a;

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: b */
    public void mo20913b(long j) {
        this.f22779a = Long.valueOf(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: e */
    public Collection<Pair<Long, Long>> mo20911e() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: f */
    public boolean mo20910f() {
        return this.f22779a != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: g */
    public Collection<Long> mo20909g() {
        ArrayList arrayList = new ArrayList();
        Long l = this.f22779a;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeValue(this.f22779a);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: b */
    public String mo20912b(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l = this.f22779a;
        if (l == null) {
            return resources.getString(C3162R.string.mtrl_picker_date_header_unselected);
        }
        return resources.getString(C3162R.string.mtrl_picker_date_header_selected, DateStrings.m21016d(l.longValue()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @Nullable
    /* renamed from: h */
    public Long mo20908h() {
        return this.f22779a;
    }

    /* renamed from: a */
    public final void m20918a() {
        this.f22779a = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public View mo20916a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, CalendarConstraints calendarConstraints, @NonNull final OnSelectionChangedListener<Long> onSelectionChangedListener) {
        View inflate = layoutInflater.inflate(C3162R.C3168layout.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(C3162R.C3166id.mtrl_picker_text_input_date);
        EditText editText = textInputLayout.getEditText();
        if (ManufacturerUtils.m20583a()) {
            editText.setInputType(17);
        }
        SimpleDateFormat a = UtcDates.m20900a();
        String a2 = UtcDates.m20897a(inflate.getResources(), a);
        textInputLayout.setPlaceholderText(a2);
        Long l = this.f22779a;
        if (l != null) {
            editText.setText(a.format(l));
        }
        editText.addTextChangedListener(new DateFormatTextWatcher(a2, a, textInputLayout, calendarConstraints) { // from class: com.google.android.material.datepicker.SingleDateSelector.1
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20906a(@Nullable Long l2) {
                if (l2 == null) {
                    SingleDateSelector.this.m20918a();
                } else {
                    SingleDateSelector.this.mo20913b(l2.longValue());
                }
                onSelectionChangedListener.mo20930a(SingleDateSelector.this.mo20908h());
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20907a() {
                onSelectionChangedListener.mo20931a();
            }
        });
        ViewUtils.m20472g(editText);
        return inflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public int mo20917a(Context context) {
        return MaterialAttributes.m20260a(context, C3162R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
    }
}
