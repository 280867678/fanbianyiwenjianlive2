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
import androidx.core.content.C0464b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.C4882m;
import com.google.android.material.timepicker.TimePickerView;
import java.lang.reflect.Field;
import java.util.Locale;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.h */
/* loaded from: classes.dex */
public class C5064h implements TimePickerView.AbstractC5054g, AbstractC5062f {

    /* renamed from: a */
    private final LinearLayout f19611a;

    /* renamed from: b */
    private final C5059d f19612b;

    /* renamed from: c */
    private final TextWatcher f19613c = new C5065a();

    /* renamed from: d */
    private final TextWatcher f19614d = new C5066b();

    /* renamed from: e */
    private final ChipTextInputComboView f19615e;

    /* renamed from: f */
    private final ChipTextInputComboView f19616f;

    /* renamed from: g */
    private final View$OnKeyListenerC5063g f19617g;

    /* renamed from: h */
    private final EditText f19618h;

    /* renamed from: i */
    private final EditText f19619i;

    /* renamed from: j */
    private MaterialButtonToggleGroup f19620j;

    /* renamed from: com.google.android.material.timepicker.h$a */
    /* loaded from: classes.dex */
    class C5065a extends C4882m {
        C5065a() {
        }

        @Override // com.google.android.material.internal.C4882m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5064h.this.f19612b.m8551I(0);
                    return;
                }
                C5064h.this.f19612b.m8551I(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$b */
    /* loaded from: classes.dex */
    class C5066b extends C4882m {
        C5066b() {
        }

        @Override // com.google.android.material.internal.C4882m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5064h.this.f19612b.m8552H(0);
                    return;
                }
                C5064h.this.f19612b.m8552H(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5067c implements View.OnClickListener {
        View$OnClickListenerC5067c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5064h.this.mo8527e(((Integer) view.getTag(C2553f.f11038W)).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.h$d */
    /* loaded from: classes.dex */
    public class C5068d implements MaterialButtonToggleGroup.AbstractC4732e {
        C5068d() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4732e
        /* renamed from: a */
        public void mo8519a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            C5064h.this.f19612b.m8550J(i == C2553f.f11066p ? 1 : 0);
        }
    }

    public C5064h(LinearLayout linearLayout, C5059d c5059d) {
        this.f19611a = linearLayout;
        this.f19612b = c5059d;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(C2553f.f11071u);
        this.f19615e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(C2553f.f11068r);
        this.f19616f = chipTextInputComboView2;
        int i = C2553f.f11070t;
        ((TextView) chipTextInputComboView.findViewById(i)).setText(resources.getString(C2557j.f11131q));
        ((TextView) chipTextInputComboView2.findViewById(i)).setText(resources.getString(C2557j.f11130p));
        int i2 = C2553f.f11038W;
        chipTextInputComboView.setTag(i2, 12);
        chipTextInputComboView2.setTag(i2, 10);
        if (c5059d.f19594c == 0) {
            m8521k();
        }
        View$OnClickListenerC5067c view$OnClickListenerC5067c = new View$OnClickListenerC5067c();
        chipTextInputComboView2.setOnClickListener(view$OnClickListenerC5067c);
        chipTextInputComboView.setOnClickListener(view$OnClickListenerC5067c);
        chipTextInputComboView2.m8623c(c5059d.m8555E());
        chipTextInputComboView.m8623c(c5059d.m8554F());
        EditText editText = chipTextInputComboView2.m8621e().getEditText();
        this.f19618h = editText;
        EditText editText2 = chipTextInputComboView.m8621e().getEditText();
        this.f19619i = editText2;
        if (Build.VERSION.SDK_INT < 21) {
            int m16675d = C2577a.m16675d(linearLayout, C2549b.f10911q);
            m8523i(editText, m16675d);
            m8523i(editText2, m16675d);
        }
        this.f19617g = new View$OnKeyListenerC5063g(chipTextInputComboView2, chipTextInputComboView, c5059d);
        chipTextInputComboView2.m8620f(new C5055a(linearLayout.getContext(), C2557j.f11123i));
        chipTextInputComboView.m8620f(new C5055a(linearLayout.getContext(), C2557j.f11125k));
        m8526f();
    }

    /* renamed from: c */
    private void m8529c() {
        this.f19618h.addTextChangedListener(this.f19614d);
        this.f19619i.addTextChangedListener(this.f19613c);
    }

    /* renamed from: g */
    private void m8525g() {
        this.f19618h.removeTextChangedListener(this.f19614d);
        this.f19619i.removeTextChangedListener(this.f19613c);
    }

    /* renamed from: i */
    private static void m8523i(EditText editText, int i) {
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
            Drawable m22740d = C0873a.m22740d(context, i2);
            m22740d.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{m22740d, m22740d});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    private void m8522j(C5059d c5059d) {
        m8525g();
        Locale locale = this.f19611a.getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(c5059d.f19596e));
        String format2 = String.format(locale, "%02d", Integer.valueOf(c5059d.m8556D()));
        this.f19615e.m8619g(format);
        this.f19616f.m8619g(format2);
        m8529c();
        m8520l();
    }

    /* renamed from: k */
    private void m8521k() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f19611a.findViewById(C2553f.f11067q);
        this.f19620j = materialButtonToggleGroup;
        materialButtonToggleGroup.m10158g(new C5068d());
        this.f19620j.setVisibility(0);
        m8520l();
    }

    /* renamed from: l */
    private void m8520l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f19620j;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.m10155j(this.f19612b.f19598g == 0 ? C2553f.f11065o : C2553f.f11066p);
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    /* renamed from: b */
    public void mo8530b() {
        m8522j(this.f19612b);
    }

    /* renamed from: d */
    public void m8528d() {
        this.f19615e.setChecked(false);
        this.f19616f.setChecked(false);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5054g
    /* renamed from: e */
    public void mo8527e(int i) {
        this.f19612b.f19597f = i;
        boolean z = true;
        this.f19615e.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19616f;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        m8520l();
    }

    /* renamed from: f */
    public void m8526f() {
        m8529c();
        m8522j(this.f19612b);
        this.f19617g.m8535a();
    }

    /* renamed from: h */
    public void m8524h() {
        boolean z = true;
        this.f19615e.setChecked(this.f19612b.f19597f == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19616f;
        if (this.f19612b.f19597f != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    public void hide() {
        InputMethodManager inputMethodManager;
        View focusedChild = this.f19611a.getFocusedChild();
        if (focusedChild != null && (inputMethodManager = (InputMethodManager) C0464b.m24642g(this.f19611a.getContext(), InputMethodManager.class)) != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        this.f19611a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.AbstractC5062f
    public void show() {
        this.f19611a.setVisibility(0);
    }
}
