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
import androidx.core.content.C0453b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.C4858m;
import com.google.android.material.timepicker.TimePickerView;
import java.lang.reflect.Field;
import java.util.Locale;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.h */
/* loaded from: classes.dex */
public class C5040h implements TimePickerView.AbstractC5030g, AbstractC5038f {

    /* renamed from: a */
    private final LinearLayout f19598a;

    /* renamed from: b */
    private final C5035d f19599b;

    /* renamed from: c */
    private final TextWatcher f19600c = new C5041a();

    /* renamed from: d */
    private final TextWatcher f19601d = new C5042b();

    /* renamed from: e */
    private final ChipTextInputComboView f19602e;

    /* renamed from: f */
    private final ChipTextInputComboView f19603f;

    /* renamed from: g */
    private final View$OnKeyListenerC5039g f19604g;

    /* renamed from: h */
    private final EditText f19605h;

    /* renamed from: i */
    private final EditText f19606i;

    /* renamed from: j */
    private MaterialButtonToggleGroup f19607j;

    /* renamed from: com.google.android.material.timepicker.h$a */
    /* loaded from: classes.dex */
    class C5041a extends C4858m {
        C5041a() {
        }

        @Override // com.google.android.material.internal.C4858m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5040h.this.f19599b.mo18364I(0);
                    return;
                }
                C5040h.this.f19599b.mo18364I(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$b */
    /* loaded from: classes.dex */
    class C5042b extends C4858m {
        C5042b() {
        }

        @Override // com.google.android.material.internal.C4858m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5040h.this.f19599b.mo18363H(0);
                    return;
                }
                C5040h.this.f19599b.mo18363H(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5043c implements View.OnClickListener {
        View$OnClickListenerC5043c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5040h.this.mo18353e(((Integer) view.getTag(C2535f.f11032W)).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.h$d */
    /* loaded from: classes.dex */
    public class C5044d implements MaterialButtonToggleGroup.AbstractC4710e {
        C5044d() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4710e
        /* renamed from: a */
        public void mo16580a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            C5040h.this.f19599b.mo18365J(i == C2535f.f11060p ? 1 : 0);
        }
    }

    public C5040h(LinearLayout linearLayout, C5035d c5035d) {
        this.f19598a = linearLayout;
        this.f19599b = c5035d;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(C2535f.f11065u);
        this.f19602e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(C2535f.f11062r);
        this.f19603f = chipTextInputComboView2;
        int i = C2535f.f11064t;
        ((TextView) chipTextInputComboView.findViewById(i)).setText(resources.getString(C2539j.f11125q));
        ((TextView) chipTextInputComboView2.findViewById(i)).setText(resources.getString(C2539j.f11124p));
        int i2 = C2535f.f11032W;
        chipTextInputComboView.setTag(i2, 12);
        chipTextInputComboView2.setTag(i2, 10);
        if (c5035d.f19581c == 0) {
            m22572k();
        }
        View$OnClickListenerC5043c view$OnClickListenerC5043c = new View$OnClickListenerC5043c();
        chipTextInputComboView2.setOnClickListener(view$OnClickListenerC5043c);
        chipTextInputComboView.setOnClickListener(view$OnClickListenerC5043c);
        chipTextInputComboView2.mo18300c(c5035d.mo18361E());
        chipTextInputComboView.mo18300c(c5035d.mo18362F());
        EditText editText = chipTextInputComboView2.mo18301e().getEditText();
        this.f19605h = editText;
        EditText editText2 = chipTextInputComboView.mo18301e().getEditText();
        this.f19606i = editText2;
        if (Build.VERSION.SDK_INT < 21) {
            int m12741d = C2559a.m12741d(linearLayout, C2531b.f10905q);
            m22570i(editText, m12741d);
            m22570i(editText2, m12741d);
        }
        this.f19604g = new View$OnKeyListenerC5039g(chipTextInputComboView2, chipTextInputComboView, c5035d);
        chipTextInputComboView2.mo18302f(new C5031a(linearLayout.getContext(), C2539j.f11117i));
        chipTextInputComboView.mo18302f(new C5031a(linearLayout.getContext(), C2539j.f11119k));
        mo18383f();
    }

    /* renamed from: c */
    private void m22568c() {
        this.f19605h.addTextChangedListener(this.f19601d);
        this.f19606i.addTextChangedListener(this.f19600c);
    }

    /* renamed from: g */
    private void m22569g() {
        this.f19605h.removeTextChangedListener(this.f19601d);
        this.f19606i.removeTextChangedListener(this.f19600c);
    }

    /* renamed from: i */
    private static void m22570i(EditText editText, int i) {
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
            Drawable m4860d = C0855a.m4860d(context, i2);
            m4860d.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{m4860d, m4860d});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    private void m22571j(C5035d c5035d) {
        m22569g();
        Locale locale = this.f19598a.getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(c5035d.f19583e));
        String format2 = String.format(locale, "%02d", Integer.valueOf(c5035d.mo18360D()));
        this.f19602e.mo18303g(format);
        this.f19603f.mo18303g(format2);
        m22568c();
        m22573l();
    }

    /* renamed from: k */
    private void m22572k() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f19598a.findViewById(C2535f.f11061q);
        this.f19607j = materialButtonToggleGroup;
        materialButtonToggleGroup.mo16562g(new C5044d());
        this.f19607j.setVisibility(0);
        m22573l();
    }

    /* renamed from: l */
    private void m22573l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f19607j;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.mo16567j(this.f19599b.f19585g == 0 ? C2535f.f11059o : C2535f.f11060p);
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    /* renamed from: b */
    public void mo18374b() {
        m22571j(this.f19599b);
    }

    /* renamed from: d */
    public void mo18382d() {
        this.f19602e.setChecked(false);
        this.f19603f.setChecked(false);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5030g
    /* renamed from: e */
    public void mo18353e(int i) {
        this.f19599b.f19584f = i;
        boolean z = true;
        this.f19602e.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19603f;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        m22573l();
    }

    /* renamed from: f */
    public void mo18383f() {
        m22568c();
        m22571j(this.f19599b);
        this.f19604g.mo18379a();
    }

    /* renamed from: h */
    public void mo18384h() {
        boolean z = true;
        this.f19602e.setChecked(this.f19599b.f19584f == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19603f;
        if (this.f19599b.f19584f != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    public void hide() {
        InputMethodManager inputMethodManager;
        View focusedChild = this.f19598a.getFocusedChild();
        if (focusedChild != null && (inputMethodManager = (InputMethodManager) C0453b.m2471g(this.f19598a.getContext(), InputMethodManager.class)) != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        this.f19598a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.AbstractC5038f
    public void show() {
        this.f19598a.setVisibility(0);
    }
}
