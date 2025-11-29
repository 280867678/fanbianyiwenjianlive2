package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.C4858m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2539j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.h */
/* loaded from: classes.dex */
public class C5005h extends AbstractC5001e {

    /* renamed from: d */
    private final TextWatcher f19489d = new C5006a();

    /* renamed from: e */
    private final TextInputLayout.AbstractC4971f f19490e = new C5007b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC4972g f19491f = new C5008c();

    /* renamed from: com.google.android.material.textfield.h$a */
    /* loaded from: classes.dex */
    class C5006a extends C4858m {
        C5006a() {
        }

        @Override // com.google.android.material.internal.C4858m, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C5005h c5005h = C5005h.this;
            c5005h.f19462c.setChecked(!c5005h.m22443g());
        }
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    /* loaded from: classes.dex */
    class C5007b implements TextInputLayout.AbstractC4971f {
        C5007b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4971f
        /* renamed from: a */
        public void mo18235a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            C5005h c5005h = C5005h.this;
            c5005h.f19462c.setChecked(!c5005h.m22443g());
            editText.removeTextChangedListener(C5005h.this.f19489d);
            editText.addTextChangedListener(C5005h.this.f19489d);
        }
    }

    /* renamed from: com.google.android.material.textfield.h$c */
    /* loaded from: classes.dex */
    class C5008c implements TextInputLayout.AbstractC4972g {

        /* renamed from: com.google.android.material.textfield.h$c$a */
        /* loaded from: classes.dex */
        class RunnableC5009a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19495a;

            RunnableC5009a(EditText editText) {
                this.f19495a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19495a.removeTextChangedListener(C5005h.this.f19489d);
            }
        }

        C5008c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4972g
        /* renamed from: a */
        public void mo18236a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new RunnableC5009a(editText));
        }
    }

    /* renamed from: com.google.android.material.textfield.h$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5010d implements View.OnClickListener {
        View$OnClickListenerC5010d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = C5005h.this.f19460a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(C5005h.this.m22443g() ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            C5005h.this.f19460a.mo18082V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5005h(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m22443g() {
        EditText editText = this.f19460a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: h */
    private static boolean m22444h(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: a */
    public void mo18244a() {
        this.f19460a.setEndIconDrawable(C0855a.m4860d(this.f19461b, C2534e.f11003b));
        TextInputLayout textInputLayout = this.f19460a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2539j.f11108D));
        this.f19460a.setEndIconOnClickListener(new View$OnClickListenerC5010d());
        this.f19460a.mo18090e(this.f19490e);
        this.f19460a.mo18092f(this.f19491f);
        EditText editText = this.f19460a.getEditText();
        if (m22444h(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
