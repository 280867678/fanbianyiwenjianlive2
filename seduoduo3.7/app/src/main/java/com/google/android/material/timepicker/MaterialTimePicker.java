package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.C3162R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.timepicker.TimePickerView;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment {
    @DrawableRes

    /* renamed from: Aa */
    public int f23923Aa;
    @DrawableRes

    /* renamed from: Ba */
    public int f23924Ba;

    /* renamed from: Da */
    public String f23926Da;

    /* renamed from: Ea */
    public MaterialButton f23927Ea;

    /* renamed from: Ga */
    public TimeModel f23929Ga;

    /* renamed from: va */
    public TimePickerView f23935va;

    /* renamed from: wa */
    public ViewStub f23936wa;
    @Nullable

    /* renamed from: xa */
    public TimePickerClockPresenter f23937xa;
    @Nullable

    /* renamed from: ya */
    public TimePickerTextInputPresenter f23938ya;
    @Nullable

    /* renamed from: za */
    public TimePickerPresenter f23939za;

    /* renamed from: ra */
    public final Set<View.OnClickListener> f23931ra = new LinkedHashSet();

    /* renamed from: sa */
    public final Set<View.OnClickListener> f23932sa = new LinkedHashSet();

    /* renamed from: ta */
    public final Set<DialogInterface.OnCancelListener> f23933ta = new LinkedHashSet();

    /* renamed from: ua */
    public final Set<DialogInterface.OnDismissListener> f23934ua = new LinkedHashSet();

    /* renamed from: Ca */
    public int f23925Ca = 0;

    /* renamed from: Fa */
    public int f23928Fa = 0;

    /* renamed from: Ha */
    public int f23930Ha = 0;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public TimeModel f23940a = new TimeModel();

        /* renamed from: b */
        public int f23941b = 0;

        /* renamed from: c */
        public int f23942c = 0;
    }

    /* renamed from: Oa */
    public final int m19489Oa() {
        int i = this.f23930Ha;
        if (i != 0) {
            return i;
        }
        TypedValue a = MaterialAttributes.m20262a(m38810Ea(), C3162R.attr.materialTimePickerTheme);
        if (a == null) {
            return 0;
        }
        return a.data;
    }

    /* renamed from: f */
    public final TimePickerPresenter m19479f(int i) {
        if (i == 0) {
            TimePickerClockPresenter timePickerClockPresenter = this.f23937xa;
            if (timePickerClockPresenter == null) {
                timePickerClockPresenter = new TimePickerClockPresenter(this.f23935va, this.f23929Ga);
            }
            this.f23937xa = timePickerClockPresenter;
            return this.f23937xa;
        }
        if (this.f23938ya == null) {
            this.f23938ya = new TimePickerTextInputPresenter((LinearLayout) this.f23936wa.inflate(), this.f23929Ga);
        }
        this.f23938ya.m19443b();
        return this.f23938ya;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* renamed from: n */
    public final Dialog mo363n(@Nullable Bundle bundle) {
        Dialog dialog = new Dialog(m38810Ea(), m19489Oa());
        Context context = dialog.getContext();
        int a = MaterialAttributes.m20260a(context, C3162R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, C3162R.attr.materialTimePickerStyle, C3162R.C3169style.Widget_MaterialComponents_TimePicker);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C3162R.styleable.MaterialTimePicker, C3162R.attr.materialTimePickerStyle, C3162R.C3169style.Widget_MaterialComponents_TimePicker);
        this.f23924Ba = obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialTimePicker_clockIcon, 0);
        this.f23923Aa = obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialTimePicker_keyboardIcon, 0);
        obtainStyledAttributes.recycle();
        materialShapeDrawable.m20202a(context);
        materialShapeDrawable.m20200a(ColorStateList.valueOf(a));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(materialShapeDrawable);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        for (DialogInterface.OnCancelListener onCancelListener : this.f23933ta) {
            onCancelListener.onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        for (DialogInterface.OnDismissListener onDismissListener : this.f23934ua) {
            onDismissListener.onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    /* renamed from: p */
    public final void m19478p(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.f23929Ga = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
            if (this.f23929Ga == null) {
                this.f23929Ga = new TimeModel();
            }
            this.f23928Fa = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
            this.f23925Ca = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
            this.f23926Da = bundle.getString("TIME_PICKER_TITLE_TEXT");
            this.f23930Ha = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: qa */
    public void mo19477qa() {
        super.mo19477qa();
        this.f23939za = null;
        this.f23937xa = null;
        this.f23938ya = null;
        this.f23935va = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        if (bundle == null) {
            bundle = m38714j();
        }
        m19478p(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: e */
    public void mo14763e(@NonNull Bundle bundle) {
        super.mo14763e(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f23929Ga);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f23928Fa);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f23925Ca);
        bundle.putString("TIME_PICKER_TITLE_TEXT", this.f23926Da);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.f23930Ha);
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: a */
    public final View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C3162R.C3168layout.material_timepicker_dialog, viewGroup);
        this.f23935va = (TimePickerView) viewGroup2.findViewById(C3162R.C3166id.material_timepicker_view);
        this.f23935va.m19433a(new TimePickerView.OnDoubleTapListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.1
            @Override // com.google.android.material.timepicker.TimePickerView.OnDoubleTapListener
            /* renamed from: a */
            public void mo19417a() {
                MaterialTimePicker.this.f23928Fa = 1;
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                materialTimePicker.m19488a(materialTimePicker.f23927Ea);
                MaterialTimePicker.this.f23938ya.m19440e();
            }
        });
        this.f23936wa = (ViewStub) viewGroup2.findViewById(C3162R.C3166id.material_textinput_timepicker);
        this.f23927Ea = (MaterialButton) viewGroup2.findViewById(C3162R.C3166id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(C3162R.C3166id.header_title);
        if (!TextUtils.isEmpty(this.f23926Da)) {
            textView.setText(this.f23926Da);
        }
        int i = this.f23925Ca;
        if (i != 0) {
            textView.setText(i);
        }
        m19488a(this.f23927Ea);
        ((Button) viewGroup2.findViewById(C3162R.C3166id.material_timepicker_ok_button)).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                for (View.OnClickListener onClickListener : MaterialTimePicker.this.f23931ra) {
                    onClickListener.onClick(view);
                }
                MaterialTimePicker.this.m38834Ia();
            }
        });
        ((Button) viewGroup2.findViewById(C3162R.C3166id.material_timepicker_cancel_button)).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                for (View.OnClickListener onClickListener : MaterialTimePicker.this.f23932sa) {
                    onClickListener.onClick(view);
                }
                MaterialTimePicker.this.m38834Ia();
            }
        });
        this.f23927Ea.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                materialTimePicker.f23928Fa = materialTimePicker.f23928Fa == 0 ? 1 : 0;
                MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
                materialTimePicker2.m19488a(materialTimePicker2.f23927Ea);
            }
        });
        return viewGroup2;
    }

    /* renamed from: e */
    public final Pair<Integer, Integer> m19481e(int i) {
        if (i == 0) {
            return new Pair<>(Integer.valueOf(this.f23923Aa), Integer.valueOf(C3162R.string.material_timepicker_text_input_mode_description));
        }
        if (i == 1) {
            return new Pair<>(Integer.valueOf(this.f23924Ba), Integer.valueOf(C3162R.string.material_timepicker_clock_mode_description));
        }
        throw new IllegalArgumentException("no icon for mode: " + i);
    }

    /* renamed from: a */
    public final void m19488a(MaterialButton materialButton) {
        TimePickerPresenter timePickerPresenter = this.f23939za;
        if (timePickerPresenter != null) {
            timePickerPresenter.hide();
        }
        this.f23939za = m19479f(this.f23928Fa);
        this.f23939za.show();
        this.f23939za.invalidate();
        Pair<Integer, Integer> e = m19481e(this.f23928Fa);
        materialButton.setIconResource(((Integer) e.first).intValue());
        materialButton.setContentDescription(m38807G().getString(((Integer) e.second).intValue()));
    }
}
