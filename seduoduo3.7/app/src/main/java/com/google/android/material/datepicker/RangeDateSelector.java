package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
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
public class RangeDateSelector implements DateSelector<Pair<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new Parcelable.Creator<RangeDateSelector>() { // from class: com.google.android.material.datepicker.RangeDateSelector.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public RangeDateSelector createFromParcel(@NonNull Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f22769c = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f22770d = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NonNull
        public RangeDateSelector[] newArray(int i) {
            return new RangeDateSelector[i];
        }
    };

    /* renamed from: a */
    public String f22767a;

    /* renamed from: b */
    public final String f22768b = " ";
    @Nullable

    /* renamed from: c */
    public Long f22769c = null;
    @Nullable

    /* renamed from: d */
    public Long f22770d = null;
    @Nullable

    /* renamed from: e */
    public Long f22771e = null;
    @Nullable

    /* renamed from: f */
    public Long f22772f = null;

    /* renamed from: a */
    public final boolean m20927a(long j, long j2) {
        return j <= j2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: e */
    public Collection<Pair<Long, Long>> mo20911e() {
        if (this.f22769c == null || this.f22770d == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(this.f22769c, this.f22770d));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: f */
    public boolean mo20910f() {
        Long l = this.f22769c;
        return (l == null || this.f22770d == null || !m20927a(l.longValue(), this.f22770d.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: g */
    public Collection<Long> mo20909g() {
        ArrayList arrayList = new ArrayList();
        Long l = this.f22769c;
        if (l != null) {
            arrayList.add(l);
        }
        Long l2 = this.f22770d;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeValue(this.f22769c);
        parcel.writeValue(this.f22770d);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: b */
    public void mo20913b(long j) {
        Long l = this.f22769c;
        if (l == null) {
            this.f22769c = Long.valueOf(j);
        } else if (this.f22770d != null || !m20927a(l.longValue(), j)) {
            this.f22770d = null;
            this.f22769c = Long.valueOf(j);
        } else {
            this.f22770d = Long.valueOf(j);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: h */
    public Pair<Long, Long> mo20908h() {
        return new Pair<>(this.f22769c, this.f22770d);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public int mo20917a(@NonNull Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return MaterialAttributes.m20260a(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(C3162R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? C3162R.attr.materialCalendarTheme : C3162R.attr.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: b */
    public String mo20912b(@NonNull Context context) {
        Resources resources = context.getResources();
        if (this.f22769c == null && this.f22770d == null) {
            return resources.getString(C3162R.string.mtrl_picker_range_header_unselected);
        }
        Long l = this.f22770d;
        if (l == null) {
            return resources.getString(C3162R.string.mtrl_picker_range_header_only_start_selected, DateStrings.m21026a(this.f22769c.longValue()));
        }
        Long l2 = this.f22769c;
        if (l2 == null) {
            return resources.getString(C3162R.string.mtrl_picker_range_header_only_end_selected, DateStrings.m21026a(l.longValue()));
        }
        Pair<String, String> a = DateStrings.m21022a(l2, l);
        return resources.getString(C3162R.string.mtrl_picker_range_header_selected, a.f3516a, a.f3517b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public View mo20916a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, CalendarConstraints calendarConstraints, @NonNull final OnSelectionChangedListener<Pair<Long, Long>> onSelectionChangedListener) {
        View inflate = layoutInflater.inflate(C3162R.C3168layout.mtrl_picker_text_input_date_range, viewGroup, false);
        final TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(C3162R.C3166id.mtrl_picker_text_input_range_start);
        final TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(C3162R.C3166id.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (ManufacturerUtils.m20583a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f22767a = inflate.getResources().getString(C3162R.string.mtrl_picker_invalid_range);
        SimpleDateFormat a = UtcDates.m20900a();
        Long l = this.f22769c;
        if (l != null) {
            editText.setText(a.format(l));
            this.f22771e = this.f22769c;
        }
        Long l2 = this.f22770d;
        if (l2 != null) {
            editText2.setText(a.format(l2));
            this.f22772f = this.f22770d;
        }
        String a2 = UtcDates.m20897a(inflate.getResources(), a);
        textInputLayout.setPlaceholderText(a2);
        textInputLayout2.setPlaceholderText(a2);
        editText.addTextChangedListener(new DateFormatTextWatcher(a2, a, textInputLayout, calendarConstraints) { // from class: com.google.android.material.datepicker.RangeDateSelector.1
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20906a(@Nullable Long l3) {
                RangeDateSelector.this.f22771e = l3;
                RangeDateSelector.this.m20923a(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20907a() {
                RangeDateSelector.this.f22771e = null;
                RangeDateSelector.this.m20923a(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }
        });
        editText2.addTextChangedListener(new DateFormatTextWatcher(a2, a, textInputLayout2, calendarConstraints) { // from class: com.google.android.material.datepicker.RangeDateSelector.2
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20906a(@Nullable Long l3) {
                RangeDateSelector.this.f22772f = l3;
                RangeDateSelector.this.m20923a(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* renamed from: a */
            public void mo20907a() {
                RangeDateSelector.this.f22772f = null;
                RangeDateSelector.this.m20923a(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }
        });
        ViewUtils.m20472g(editText);
        return inflate;
    }

    /* renamed from: b */
    public final void m20921b(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f22767a);
        textInputLayout2.setError(" ");
    }

    /* renamed from: a */
    public final void m20923a(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull OnSelectionChangedListener<Pair<Long, Long>> onSelectionChangedListener) {
        Long l = this.f22771e;
        if (l == null || this.f22772f == null) {
            m20924a(textInputLayout, textInputLayout2);
            onSelectionChangedListener.mo20931a();
        } else if (m20927a(l.longValue(), this.f22772f.longValue())) {
            this.f22769c = this.f22771e;
            this.f22770d = this.f22772f;
            onSelectionChangedListener.mo20930a(mo20908h());
        } else {
            m20921b(textInputLayout, textInputLayout2);
            onSelectionChangedListener.mo20931a();
        }
    }

    /* renamed from: a */
    public final void m20924a(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f22767a.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
            textInputLayout2.setError(null);
        }
    }
}
