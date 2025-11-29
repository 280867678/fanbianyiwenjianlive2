package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends PickerFragment<S> {
    @StyleRes

    /* renamed from: ca */
    public int f22742ca;
    @Nullable

    /* renamed from: da */
    public DateSelector<S> f22743da;
    @Nullable

    /* renamed from: ea */
    public CalendarConstraints f22744ea;

    @NonNull
    /* renamed from: a */
    public static <T> MaterialTextInputPicker<T> m20960a(DateSelector<T> dateSelector, @StyleRes int i, @NonNull CalendarConstraints calendarConstraints) {
        MaterialTextInputPicker<T> materialTextInputPicker = new MaterialTextInputPicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        materialTextInputPicker.m38703m(bundle);
        return materialTextInputPicker;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        if (bundle == null) {
            bundle = m38714j();
        }
        this.f22742ca = bundle.getInt("THEME_RES_ID_KEY");
        this.f22743da = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f22744ea = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: e */
    public void mo14763e(@NonNull Bundle bundle) {
        super.mo14763e(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f22742ca);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f22743da);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f22744ea);
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: a */
    public View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return this.f22743da.mo20916a(layoutInflater.cloneInContext(new ContextThemeWrapper(m38707l(), this.f22742ca)), viewGroup, bundle, this.f22744ea, new OnSelectionChangedListener<S>() { // from class: com.google.android.material.datepicker.MaterialTextInputPicker.1
            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* renamed from: a */
            public void mo20930a(S s) {
                Iterator<OnSelectionChangedListener<S>> it = MaterialTextInputPicker.this.f22766ba.iterator();
                while (it.hasNext()) {
                    it.next().mo20930a(s);
                }
            }

            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* renamed from: a */
            public void mo20931a() {
                Iterator<OnSelectionChangedListener<S>> it = MaterialTextInputPicker.this.f22766ba.iterator();
                while (it.hasNext()) {
                    it.next().mo20931a();
                }
            }
        });
    }
}
