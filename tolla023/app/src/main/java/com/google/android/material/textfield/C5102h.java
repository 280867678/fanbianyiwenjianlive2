package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.C4955m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2581j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.h */
/* loaded from: classes.dex */
public class C5102h extends AbstractC5098e {

    /* renamed from: d */
    private final TextWatcher f19675d = new C5103a();

    /* renamed from: e */
    private final TextInputLayout.AbstractC5068f f19676e = new C5104b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC5069g f19677f = new C5105c();

    /* renamed from: com.google.android.material.textfield.h$a */
    /* loaded from: classes.dex */
    class C5103a extends C4955m {
        C5103a() {
        }

        @Override // com.google.android.material.internal.C4955m, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C5102h c5102h = C5102h.this;
            c5102h.f19648c.setChecked(!c5102h.m9552g());
        }
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    /* loaded from: classes.dex */
    class C5104b implements TextInputLayout.AbstractC5068f {
        C5104b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5068f
        /* renamed from: a */
        public void mo9550a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            C5102h c5102h = C5102h.this;
            c5102h.f19648c.setChecked(!c5102h.m9552g());
            editText.removeTextChangedListener(C5102h.this.f19675d);
            editText.addTextChangedListener(C5102h.this.f19675d);
        }
    }

    /* renamed from: com.google.android.material.textfield.h$c */
    /* loaded from: classes.dex */
    class C5105c implements TextInputLayout.AbstractC5069g {

        /* renamed from: com.google.android.material.textfield.h$c$a */
        /* loaded from: classes.dex */
        class RunnableC5106a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19681a;

            RunnableC5106a(EditText editText) {
                this.f19681a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19681a.removeTextChangedListener(C5102h.this.f19675d);
            }
        }

        C5105c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5069g
        /* renamed from: a */
        public void mo9549a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new RunnableC5106a(editText));
        }
    }

    /* renamed from: com.google.android.material.textfield.h$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5107d implements View.OnClickListener {
        View$OnClickListenerC5107d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = C5102h.this.f19646a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(C5102h.this.m9552g() ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            C5102h.this.f19646a.m9724V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5102h(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m9552g() {
        EditText editText = this.f19646a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: h */
    private static boolean m9551h(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: a */
    public void mo9555a() {
        this.f19646a.setEndIconDrawable(C0881a.m23785d(this.f19647b, C2576e.f11037b));
        TextInputLayout textInputLayout = this.f19646a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2581j.f11142D));
        this.f19646a.setEndIconOnClickListener(new View$OnClickListenerC5107d());
        this.f19646a.m9711e(this.f19676e);
        this.f19646a.m9709f(this.f19677f);
        EditText editText = this.f19646a.getEditText();
        if (m9551h(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
