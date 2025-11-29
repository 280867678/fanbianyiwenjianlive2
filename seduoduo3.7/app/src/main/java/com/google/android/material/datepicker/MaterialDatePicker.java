package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.C3162R;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.dialog.InsetDialogOnTouchListener;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* renamed from: ra */
    public static final Object f22719ra = "CONFIRM_BUTTON_TAG";

    /* renamed from: sa */
    public static final Object f22720sa = "CANCEL_BUTTON_TAG";

    /* renamed from: ta */
    public static final Object f22721ta = "TOGGLE_BUTTON_TAG";

    /* renamed from: Aa */
    public PickerFragment<S> f22722Aa;
    @Nullable

    /* renamed from: Ba */
    public CalendarConstraints f22723Ba;

    /* renamed from: Ca */
    public MaterialCalendar<S> f22724Ca;
    @StringRes

    /* renamed from: Da */
    public int f22725Da;

    /* renamed from: Ea */
    public CharSequence f22726Ea;

    /* renamed from: Fa */
    public boolean f22727Fa;

    /* renamed from: Ga */
    public int f22728Ga;

    /* renamed from: Ha */
    public TextView f22729Ha;

    /* renamed from: Ia */
    public CheckableImageButton f22730Ia;
    @Nullable

    /* renamed from: Ja */
    public MaterialShapeDrawable f22731Ja;

    /* renamed from: Ka */
    public Button f22732Ka;

    /* renamed from: ua */
    public final LinkedHashSet<MaterialPickerOnPositiveButtonClickListener<? super S>> f22733ua = new LinkedHashSet<>();

    /* renamed from: va */
    public final LinkedHashSet<View.OnClickListener> f22734va = new LinkedHashSet<>();

    /* renamed from: wa */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f22735wa = new LinkedHashSet<>();

    /* renamed from: xa */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f22736xa = new LinkedHashSet<>();
    @StyleRes

    /* renamed from: ya */
    public int f22737ya;
    @Nullable

    /* renamed from: za */
    public DateSelector<S> f22738za;

    /* loaded from: classes.dex */
    public static final class Builder<S> {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface InputMode {
    }

    /* renamed from: h */
    public static boolean m20963h(@NonNull Context context) {
        return m20979a(context, C3162R.attr.nestedScrollable);
    }

    /* renamed from: Oa */
    public String m20983Oa() {
        return this.f22738za.mo20912b(m38707l());
    }

    @Nullable
    /* renamed from: Pa */
    public final S m20982Pa() {
        return this.f22738za.mo20908h();
    }

    /* renamed from: Qa */
    public final void m20981Qa() {
        int e = m20969e(m38810Ea());
        this.f22724Ca = MaterialCalendar.m21002a(this.f22738za, e, this.f22723Ba);
        this.f22722Aa = this.f22730Ia.isChecked() ? MaterialTextInputPicker.m20960a(this.f22738za, e, this.f22723Ba) : this.f22724Ca;
        m20980Ra();
        FragmentTransaction b = m38711k().m38549b();
        b.m38373b(C3162R.C3166id.mtrl_calendar_frame, this.f22722Aa);
        b.mo38370c();
        this.f22722Aa.mo20928a(new OnSelectionChangedListener<S>() { // from class: com.google.android.material.datepicker.MaterialDatePicker.3
            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* renamed from: a */
            public void mo20930a(S s) {
                MaterialDatePicker.this.m20980Ra();
                MaterialDatePicker.this.f22732Ka.setEnabled(MaterialDatePicker.this.f22738za.mo20910f());
            }

            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* renamed from: a */
            public void mo20931a() {
                MaterialDatePicker.this.f22732Ka.setEnabled(false);
            }
        });
    }

    /* renamed from: Ra */
    public final void m20980Ra() {
        String Oa = m20983Oa();
        this.f22729Ha.setContentDescription(String.format(m38759b(C3162R.string.mtrl_picker_announce_current_selection), Oa));
        this.f22729Ha.setText(Oa);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* renamed from: n */
    public final Dialog mo363n(@Nullable Bundle bundle) {
        Dialog dialog = new Dialog(m38810Ea(), m20969e(m38810Ea()));
        Context context = dialog.getContext();
        this.f22727Fa = m20965g(context);
        int a = MaterialAttributes.m20260a(context, C3162R.attr.colorSurface, MaterialDatePicker.class.getCanonicalName());
        this.f22731Ja = new MaterialShapeDrawable(context, null, C3162R.attr.materialCalendarStyle, C3162R.C3169style.Widget_MaterialComponents_MaterialCalendar);
        this.f22731Ja.m20202a(context);
        this.f22731Ja.m20200a(ColorStateList.valueOf(a));
        this.f22731Ja.m20185b(ViewCompat.m39596m(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f22735wa.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f22736xa.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m38794R();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: pa */
    public void mo20962pa() {
        super.mo20962pa();
        Window window = m38830Na().getWindow();
        if (this.f22727Fa) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f22731Ja);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m38807G().getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f22731Ja, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(m38830Na(), rect));
        }
        m20981Qa();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: qa */
    public void mo19477qa() {
        this.f22722Aa.m20929Ia();
        super.mo19477qa();
    }

    @NonNull
    /* renamed from: b */
    public static Drawable m20975b(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, AppCompatResources.m42475c(context, C3162R.C3165drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.m42475c(context, C3162R.C3165drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* renamed from: d */
    public static int m20971d(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_content_padding);
        int i = Month.m20959a().f22748d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C3162R.dimen.mtrl_calendar_day_width) * i) + ((i - 1) * resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_month_horizontal_padding));
    }

    /* renamed from: g */
    public static boolean m20965g(@NonNull Context context) {
        return m20979a(context, 16843277);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public final void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        if (bundle == null) {
            bundle = m38714j();
        }
        this.f22737ya = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f22738za = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f22723Ba = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f22725Da = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f22726Ea = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f22728Ga = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: e */
    public final void mo14763e(@NonNull Bundle bundle) {
        super.mo14763e(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f22737ya);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f22738za);
        CalendarConstraints.Builder builder = new CalendarConstraints.Builder(this.f22723Ba);
        if (this.f22724Ca.m21007Ma() != null) {
            builder.m21039a(this.f22724Ca.m21007Ma().f22750f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", builder.m21040a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f22725Da);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f22726Ea);
    }

    /* renamed from: f */
    public final void m20967f(Context context) {
        this.f22730Ia.setTag(f22721ta);
        this.f22730Ia.setImageDrawable(m20975b(context));
        this.f22730Ia.setChecked(this.f22728Ga != 0);
        ViewCompat.m39642a(this.f22730Ia, (AccessibilityDelegateCompat) null);
        m20976a(this.f22730Ia);
        this.f22730Ia.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MaterialDatePicker.this.f22732Ka.setEnabled(MaterialDatePicker.this.f22738za.mo20910f());
                MaterialDatePicker.this.f22730Ia.toggle();
                MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
                materialDatePicker.m20976a(materialDatePicker.f22730Ia);
                MaterialDatePicker.this.m20981Qa();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: a */
    public final View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f22727Fa ? C3162R.C3168layout.mtrl_picker_fullscreen : C3162R.C3168layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f22727Fa) {
            inflate.findViewById(C3162R.C3166id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m20971d(context), -2));
        } else {
            View findViewById = inflate.findViewById(C3162R.C3166id.mtrl_calendar_main_pane);
            View findViewById2 = inflate.findViewById(C3162R.C3166id.mtrl_calendar_frame);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(m20971d(context), -1));
            findViewById2.setMinimumHeight(m20973c(m38810Ea()));
        }
        this.f22729Ha = (TextView) inflate.findViewById(C3162R.C3166id.mtrl_picker_header_selection_text);
        ViewCompat.m39604g(this.f22729Ha, 1);
        this.f22730Ia = (CheckableImageButton) inflate.findViewById(C3162R.C3166id.mtrl_picker_header_toggle);
        TextView textView = (TextView) inflate.findViewById(C3162R.C3166id.mtrl_picker_title_text);
        CharSequence charSequence = this.f22726Ea;
        if (charSequence != null) {
            textView.setText(charSequence);
        } else {
            textView.setText(this.f22725Da);
        }
        m20967f(context);
        this.f22732Ka = (Button) inflate.findViewById(C3162R.C3166id.confirm_button);
        if (this.f22738za.mo20910f()) {
            this.f22732Ka.setEnabled(true);
        } else {
            this.f22732Ka.setEnabled(false);
        }
        this.f22732Ka.setTag(f22719ra);
        this.f22732Ka.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialDatePicker.this.f22733ua.iterator();
                while (it.hasNext()) {
                    ((MaterialPickerOnPositiveButtonClickListener) it.next()).m20961a(MaterialDatePicker.this.m20982Pa());
                }
                MaterialDatePicker.this.m38834Ia();
            }
        });
        Button button = (Button) inflate.findViewById(C3162R.C3166id.cancel_button);
        button.setTag(f22720sa);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialDatePicker.this.f22734va.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                MaterialDatePicker.this.m38834Ia();
            }
        });
        return inflate;
    }

    /* renamed from: c */
    public static int m20973c(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C3162R.dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C3162R.dimen.mtrl_calendar_days_of_week_height);
        return dimensionPixelSize + dimensionPixelSize2 + (MonthAdapter.f22752a * resources.getDimensionPixelSize(C3162R.dimen.mtrl_calendar_day_height)) + ((MonthAdapter.f22752a - 1) * resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(C3162R.dimen.mtrl_calendar_bottom_padding);
    }

    /* renamed from: e */
    public final int m20969e(Context context) {
        int i = this.f22737ya;
        return i != 0 ? i : this.f22738za.mo20917a(context);
    }

    /* renamed from: a */
    public final void m20976a(@NonNull CheckableImageButton checkableImageButton) {
        String str;
        if (this.f22730Ia.isChecked()) {
            str = checkableImageButton.getContext().getString(C3162R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            str = checkableImageButton.getContext().getString(C3162R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f22730Ia.setContentDescription(str);
    }

    /* renamed from: a */
    public static boolean m20979a(@NonNull Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.m20260a(context, C3162R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }
}
