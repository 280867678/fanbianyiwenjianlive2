package tencent.p714w8;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.qq.ssw6.R;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.TextWatcherAdapter;

/* renamed from: tencent.w8.p */
/* loaded from: classes.dex */
public class PasswordToggleEndIconDelegate extends EndIconDelegate {

    /* renamed from: d */
    public final TextWatcher f23659d = new C6179a();

    /* renamed from: e */
    public final TextInputLayout.AbstractC0440f f23660e = new C6180b();

    /* renamed from: f */
    public final TextInputLayout.AbstractC0441g f23661f = new C6181c();

    /* compiled from: PasswordToggleEndIconDelegate.java */
    /* renamed from: tencent.w8.p$a */
    /* loaded from: classes.dex */
    public class C6179a extends TextWatcherAdapter {
        public C6179a() {
        }

        @Override // tencent.p342k8.TextWatcherAdapter, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            PasswordToggleEndIconDelegate pVar = PasswordToggleEndIconDelegate.this;
            pVar.f23633c.setChecked(!PasswordToggleEndIconDelegate.m1803e(pVar));
        }
    }

    /* compiled from: PasswordToggleEndIconDelegate.java */
    /* renamed from: tencent.w8.p$b */
    /* loaded from: classes.dex */
    public class C6180b implements TextInputLayout.AbstractC0440f {
        public C6180b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0440f
        /* renamed from: a */
        public void mo1802a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            PasswordToggleEndIconDelegate pVar = PasswordToggleEndIconDelegate.this;
            pVar.f23633c.setChecked(!PasswordToggleEndIconDelegate.m1803e(pVar));
            editText.removeTextChangedListener(PasswordToggleEndIconDelegate.this.f23659d);
            editText.addTextChangedListener(PasswordToggleEndIconDelegate.this.f23659d);
        }
    }

    /* compiled from: PasswordToggleEndIconDelegate.java */
    /* renamed from: tencent.w8.p$c */
    /* loaded from: classes.dex */
    public class C6181c implements TextInputLayout.AbstractC0441g {

        /* compiled from: PasswordToggleEndIconDelegate.java */
        /* renamed from: tencent.w8.p$c$a */
        /* loaded from: classes.dex */
        public class RunnableC6182a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ EditText f23662a;

            public RunnableC6182a(EditText editText) {
                this.f23662a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f23662a.removeTextChangedListener(PasswordToggleEndIconDelegate.this.f23659d);
            }
        }

        public C6181c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0441g
        /* renamed from: a */
        public void mo1801a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i == 1) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editText.post(new RunnableC6182a(editText));
            }
        }
    }

    /* compiled from: PasswordToggleEndIconDelegate.java */
    /* renamed from: tencent.w8.p$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6183d implements View.OnClickListener {
        public View$OnClickListenerC6183d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = PasswordToggleEndIconDelegate.this.f23631a.getEditText();
            if (editText != null) {
                int selectionEnd = editText.getSelectionEnd();
                if (PasswordToggleEndIconDelegate.m1803e(PasswordToggleEndIconDelegate.this)) {
                    editText.setTransformationMethod(null);
                } else {
                    editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    editText.setSelection(selectionEnd);
                }
                PasswordToggleEndIconDelegate.this.f23631a.m11674o();
            }
        }
    }

    public PasswordToggleEndIconDelegate(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: e */
    public static boolean m1803e(PasswordToggleEndIconDelegate pVar) {
        EditText editText = pVar.f23631a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: a */
    public void mo1804a() {
        this.f23631a.setEndIconDrawable(AppCompatResources.m7561a(this.f23632b, R.drawable.design_password_eye));
        TextInputLayout textInputLayout = this.f23631a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        this.f23631a.setEndIconOnClickListener(new View$OnClickListenerC6183d());
        this.f23631a.m11688a(this.f23660e);
        this.f23631a.f2537s0.add(this.f23661f);
        EditText editText = this.f23631a.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
