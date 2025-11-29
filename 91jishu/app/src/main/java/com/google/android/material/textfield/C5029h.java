package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.C4882m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2557j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.h */
/* loaded from: classes.dex */
public class C5029h extends AbstractC5025e {

    /* renamed from: d */
    private final TextWatcher f19502d = new C5030a();

    /* renamed from: e */
    private final TextInputLayout.AbstractC4995f f19503e = new C5031b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC4996g f19504f = new C5032c();

    /* renamed from: com.google.android.material.textfield.h$a */
    /* loaded from: classes.dex */
    class C5030a extends C4882m {
        C5030a() {
        }

        @Override // com.google.android.material.internal.C4882m, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C5029h c5029h = C5029h.this;
            c5029h.f19475c.setChecked(!c5029h.m8642g());
        }
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    /* loaded from: classes.dex */
    class C5031b implements TextInputLayout.AbstractC4995f {
        C5031b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4995f
        /* renamed from: a */
        public void mo8640a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            C5029h c5029h = C5029h.this;
            c5029h.f19475c.setChecked(!c5029h.m8642g());
            editText.removeTextChangedListener(C5029h.this.f19502d);
            editText.addTextChangedListener(C5029h.this.f19502d);
        }
    }

    /* renamed from: com.google.android.material.textfield.h$c */
    /* loaded from: classes.dex */
    class C5032c implements TextInputLayout.AbstractC4996g {

        /* renamed from: com.google.android.material.textfield.h$c$a */
        /* loaded from: classes.dex */
        class RunnableC5033a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19508a;

            RunnableC5033a(EditText editText) {
                this.f19508a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19508a.removeTextChangedListener(C5029h.this.f19502d);
            }
        }

        C5032c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4996g
        /* renamed from: a */
        public void mo8639a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new RunnableC5033a(editText));
        }
    }

    /* renamed from: com.google.android.material.textfield.h$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5034d implements View.OnClickListener {
        View$OnClickListenerC5034d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = C5029h.this.f19473a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(C5029h.this.m8642g() ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            C5029h.this.f19473a.m8814V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5029h(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m8642g() {
        EditText editText = this.f19473a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: h */
    private static boolean m8641h(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: a */
    public void mo8645a() {
        this.f19473a.setEndIconDrawable(C0873a.m22740d(this.f19474b, C2552e.f11009b));
        TextInputLayout textInputLayout = this.f19473a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2557j.f11114D));
        this.f19473a.setEndIconOnClickListener(new View$OnClickListenerC5034d());
        this.f19473a.m8801e(this.f19503e);
        this.f19473a.m8799f(this.f19504f);
        EditText editText = this.f19473a.getEditText();
        if (m8641h(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
