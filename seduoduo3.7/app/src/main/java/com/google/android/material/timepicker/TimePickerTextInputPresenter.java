package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import com.google.android.material.C3162R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.timepicker.TimePickerView;
import java.lang.reflect.Field;
import java.util.Locale;

/* loaded from: classes.dex */
public class TimePickerTextInputPresenter implements TimePickerView.OnSelectionChange, TimePickerPresenter {

    /* renamed from: a */
    public final LinearLayout f23966a;

    /* renamed from: b */
    public final TimeModel f23967b;

    /* renamed from: c */
    public final TextWatcher f23968c = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.1
        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.f23967b.m19464c(0);
                    return;
                }
                TimePickerTextInputPresenter.this.f23967b.m19464c(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    };

    /* renamed from: d */
    public final TextWatcher f23969d = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.2
        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.f23967b.m19465b(0);
                    return;
                }
                TimePickerTextInputPresenter.this.f23967b.m19465b(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    };

    /* renamed from: e */
    public final ChipTextInputComboView f23970e;

    /* renamed from: f */
    public final ChipTextInputComboView f23971f;

    /* renamed from: g */
    public final TimePickerTextInputKeyController f23972g;

    /* renamed from: h */
    public final EditText f23973h;

    /* renamed from: i */
    public final EditText f23974i;

    /* renamed from: j */
    public MaterialButtonToggleGroup f23975j;

    public TimePickerTextInputPresenter(LinearLayout linearLayout, TimeModel timeModel) {
        this.f23966a = linearLayout;
        this.f23967b = timeModel;
        Resources resources = linearLayout.getResources();
        this.f23970e = (ChipTextInputComboView) linearLayout.findViewById(C3162R.C3166id.material_minute_text_input);
        this.f23971f = (ChipTextInputComboView) linearLayout.findViewById(C3162R.C3166id.material_hour_text_input);
        ((TextView) this.f23970e.findViewById(C3162R.C3166id.material_label)).setText(resources.getString(C3162R.string.material_timepicker_minute));
        ((TextView) this.f23971f.findViewById(C3162R.C3166id.material_label)).setText(resources.getString(C3162R.string.material_timepicker_hour));
        this.f23970e.setTag(C3162R.C3166id.selection_type, 12);
        this.f23971f.setTag(C3162R.C3166id.selection_type, 10);
        if (timeModel.f23949c == 0) {
            m19439f();
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TimePickerTextInputPresenter.this.mo19415a(((Integer) view.getTag(C3162R.C3166id.selection_type)).intValue());
            }
        };
        this.f23971f.setOnClickListener(onClickListener);
        this.f23970e.setOnClickListener(onClickListener);
        this.f23971f.m19520a(timeModel.m19466b());
        this.f23970e.m19520a(timeModel.m19462k());
        this.f23973h = this.f23971f.m19521a().getEditText();
        this.f23974i = this.f23970e.m19521a().getEditText();
        if (Build.VERSION.SDK_INT < 21) {
            int a = MaterialColors.m21056a(linearLayout, C3162R.attr.colorPrimary);
            m19446a(this.f23973h, a);
            m19446a(this.f23974i, a);
        }
        this.f23972g = new TimePickerTextInputKeyController(this.f23971f, this.f23970e, timeModel);
        this.f23971f.m19519a(new ClickActionDelegate(linearLayout.getContext(), C3162R.string.material_hour_selection));
        this.f23970e.m19519a(new ClickActionDelegate(linearLayout.getContext(), C3162R.string.material_minute_selection));
        m19442c();
    }

    /* renamed from: b */
    public void m19443b() {
        this.f23970e.setChecked(false);
        this.f23971f.setChecked(false);
    }

    /* renamed from: c */
    public void m19442c() {
        m19447a();
        m19445a(this.f23967b);
        this.f23972g.m19451a();
    }

    /* renamed from: d */
    public final void m19441d() {
        this.f23973h.removeTextChangedListener(this.f23969d);
        this.f23974i.removeTextChangedListener(this.f23968c);
    }

    /* renamed from: e */
    public void m19440e() {
        boolean z = true;
        this.f23970e.setChecked(this.f23967b.f23952f == 12);
        ChipTextInputComboView chipTextInputComboView = this.f23971f;
        if (this.f23967b.f23952f != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
    }

    /* renamed from: f */
    public final void m19439f() {
        this.f23975j = (MaterialButtonToggleGroup) this.f23966a.findViewById(C3162R.C3166id.material_clock_period_toggle);
        this.f23975j.m21367a(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.4
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            /* renamed from: a */
            public void mo19418a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
                TimePickerTextInputPresenter.this.f23967b.m19463d(i == C3162R.C3166id.material_clock_period_pm_button ? 1 : 0);
            }
        });
        this.f23975j.setVisibility(0);
        m19438g();
    }

    /* renamed from: g */
    public final void m19438g() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f23975j;
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.m21371a(this.f23967b.f23953g == 0 ? C3162R.C3166id.material_clock_period_am_button : C3162R.C3166id.material_clock_period_pm_button);
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void hide() {
        View focusedChild = this.f23966a.getFocusedChild();
        if (focusedChild == null) {
            this.f23966a.setVisibility(8);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.m40147a(this.f23966a.getContext(), InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        this.f23966a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        m19445a(this.f23967b);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.f23966a.setVisibility(0);
    }

    /* renamed from: a */
    public final void m19447a() {
        this.f23973h.addTextChangedListener(this.f23969d);
        this.f23974i.addTextChangedListener(this.f23968c);
    }

    /* renamed from: a */
    public final void m19445a(TimeModel timeModel) {
        m19441d();
        Locale locale = this.f23966a.getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(timeModel.f23951e));
        String format2 = String.format(locale, "%02d", Integer.valueOf(timeModel.m19470a()));
        this.f23970e.m19514b(format);
        this.f23971f.m19514b(format2);
        m19447a();
        m19438g();
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    /* renamed from: a */
    public void mo19415a(int i) {
        this.f23967b.f23952f = i;
        boolean z = true;
        this.f23970e.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f23971f;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        m19438g();
    }

    /* renamed from: a */
    public static void m19446a(EditText editText, @ColorInt int i) {
        try {
            Context context = editText.getContext();
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable c = AppCompatResources.m42475c(context, i2);
            c.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{c, c});
        } catch (Throwable unused) {
        }
    }
}
