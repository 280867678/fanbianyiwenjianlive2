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
import com.google.android.material.internal.C4955m;
import com.google.android.material.timepicker.TimePickerView;
import java.lang.reflect.Field;
import java.util.Locale;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.h */
/* loaded from: classes.dex */
public class C5137h implements TimePickerView.AbstractC5127g, AbstractC5135f {

    /* renamed from: a */
    private final LinearLayout f19784a;

    /* renamed from: b */
    private final C5132d f19785b;

    /* renamed from: c */
    private final TextWatcher f19786c = new C5138a();

    /* renamed from: d */
    private final TextWatcher f19787d = new C5139b();

    /* renamed from: e */
    private final ChipTextInputComboView f19788e;

    /* renamed from: f */
    private final ChipTextInputComboView f19789f;

    /* renamed from: g */
    private final View$OnKeyListenerC5136g f19790g;

    /* renamed from: h */
    private final EditText f19791h;

    /* renamed from: i */
    private final EditText f19792i;

    /* renamed from: j */
    private MaterialButtonToggleGroup f19793j;

    /* renamed from: com.google.android.material.timepicker.h$a */
    /* loaded from: classes.dex */
    class C5138a extends C4955m {
        C5138a() {
        }

        @Override // com.google.android.material.internal.C4955m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5137h.this.f19785b.m9461I(0);
                    return;
                }
                C5137h.this.f19785b.m9461I(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$b */
    /* loaded from: classes.dex */
    class C5139b extends C4955m {
        C5139b() {
        }

        @Override // com.google.android.material.internal.C4955m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C5137h.this.f19785b.m9462H(0);
                    return;
                }
                C5137h.this.f19785b.m9462H(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: com.google.android.material.timepicker.h$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5140c implements View.OnClickListener {
        View$OnClickListenerC5140c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5137h.this.mo9437e(((Integer) view.getTag(C2577f.f11066W)).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.h$d */
    /* loaded from: classes.dex */
    public class C5141d implements MaterialButtonToggleGroup.AbstractC4805e {
        C5141d() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4805e
        /* renamed from: a */
        public void mo9429a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            C5137h.this.f19785b.m9460J(i == C2577f.f11094p ? 1 : 0);
        }
    }

    public C5137h(LinearLayout linearLayout, C5132d c5132d) {
        this.f19784a = linearLayout;
        this.f19785b = c5132d;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(C2577f.f11099u);
        this.f19788e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(C2577f.f11096r);
        this.f19789f = chipTextInputComboView2;
        int i = C2577f.f11098t;
        ((TextView) chipTextInputComboView.findViewById(i)).setText(resources.getString(C2581j.f11159q));
        ((TextView) chipTextInputComboView2.findViewById(i)).setText(resources.getString(C2581j.f11158p));
        int i2 = C2577f.f11066W;
        chipTextInputComboView.setTag(i2, 12);
        chipTextInputComboView2.setTag(i2, 10);
        if (c5132d.f19767c == 0) {
            m9431k();
        }
        View$OnClickListenerC5140c view$OnClickListenerC5140c = new View$OnClickListenerC5140c();
        chipTextInputComboView2.setOnClickListener(view$OnClickListenerC5140c);
        chipTextInputComboView.setOnClickListener(view$OnClickListenerC5140c);
        chipTextInputComboView2.m9533c(c5132d.m9465E());
        chipTextInputComboView.m9533c(c5132d.m9464F());
        EditText editText = chipTextInputComboView2.m9531e().getEditText();
        this.f19791h = editText;
        EditText editText2 = chipTextInputComboView.m9531e().getEditText();
        this.f19792i = editText2;
        if (Build.VERSION.SDK_INT < 21) {
            int m17682d = C2601a.m17682d(linearLayout, C2573b.f10939q);
            m9433i(editText, m17682d);
            m9433i(editText2, m17682d);
        }
        this.f19790g = new View$OnKeyListenerC5136g(chipTextInputComboView2, chipTextInputComboView, c5132d);
        chipTextInputComboView2.m9530f(new C5128a(linearLayout.getContext(), C2581j.f11151i));
        chipTextInputComboView.m9530f(new C5128a(linearLayout.getContext(), C2581j.f11153k));
        m9436f();
    }

    /* renamed from: c */
    private void m9439c() {
        this.f19791h.addTextChangedListener(this.f19787d);
        this.f19792i.addTextChangedListener(this.f19786c);
    }

    /* renamed from: g */
    private void m9435g() {
        this.f19791h.removeTextChangedListener(this.f19787d);
        this.f19792i.removeTextChangedListener(this.f19786c);
    }

    /* renamed from: i */
    private static void m9433i(EditText editText, int i) {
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
            Drawable m23785d = C0881a.m23785d(context, i2);
            m23785d.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{m23785d, m23785d});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    private void m9432j(C5132d c5132d) {
        m9435g();
        Locale locale = this.f19784a.getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(c5132d.f19769e));
        String format2 = String.format(locale, "%02d", Integer.valueOf(c5132d.m9466D()));
        this.f19788e.m9529g(format);
        this.f19789f.m9529g(format2);
        m9439c();
        m9430l();
    }

    /* renamed from: k */
    private void m9431k() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f19784a.findViewById(C2577f.f11095q);
        this.f19793j = materialButtonToggleGroup;
        materialButtonToggleGroup.m11068g(new C5141d());
        this.f19793j.setVisibility(0);
        m9430l();
    }

    /* renamed from: l */
    private void m9430l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f19793j;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.m11065j(this.f19785b.f19771g == 0 ? C2577f.f11093o : C2577f.f11094p);
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    /* renamed from: b */
    public void mo9440b() {
        m9432j(this.f19785b);
    }

    /* renamed from: d */
    public void m9438d() {
        this.f19788e.setChecked(false);
        this.f19789f.setChecked(false);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5127g
    /* renamed from: e */
    public void mo9437e(int i) {
        this.f19785b.f19770f = i;
        boolean z = true;
        this.f19788e.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19789f;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        m9430l();
    }

    /* renamed from: f */
    public void m9436f() {
        m9439c();
        m9432j(this.f19785b);
        this.f19790g.m9445a();
    }

    /* renamed from: h */
    public void m9434h() {
        boolean z = true;
        this.f19788e.setChecked(this.f19785b.f19770f == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19789f;
        if (this.f19785b.f19770f != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    public void hide() {
        InputMethodManager inputMethodManager;
        View focusedChild = this.f19784a.getFocusedChild();
        if (focusedChild != null && (inputMethodManager = (InputMethodManager) C0464b.m25677g(this.f19784a.getContext(), InputMethodManager.class)) != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        this.f19784a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.AbstractC5135f
    public void show() {
        this.f19784a.setVisibility(0);
    }
}
