package tencent.p714w8;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.qq.ssw6.R;
import tencent.p333k.AppCompatResources;
import tencent.p682v7.AnimationUtils;

/* renamed from: tencent.w8.a */
/* loaded from: classes.dex */
public class ClearTextEndIconDelegate extends EndIconDelegate {

    /* renamed from: d */
    public final TextWatcher f23605d = new C6156a();

    /* renamed from: e */
    public final View.OnFocusChangeListener f23606e = new View$OnFocusChangeListenerC6157b();

    /* renamed from: f */
    public final TextInputLayout.AbstractC0440f f23607f = new C6158c();

    /* renamed from: g */
    public final TextInputLayout.AbstractC0441g f23608g = new C6159d();

    /* renamed from: h */
    public AnimatorSet f23609h;

    /* renamed from: i */
    public ValueAnimator f23610i;

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: tencent.w8.a$a */
    /* loaded from: classes.dex */
    public class C6156a implements TextWatcher {
        public C6156a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
            if ((r5.length() > 0) != false) goto L13;
         */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void afterTextChanged(android.text.Editable r5) {
            /*
                r4 = this;
                tencent.w8.a r0 = tencent.p714w8.ClearTextEndIconDelegate.this
                com.google.android.material.textfield.TextInputLayout r0 = r0.f23631a
                java.lang.CharSequence r0 = r0.getSuffixText()
                if (r0 == 0) goto Lb
                return
            Lb:
                tencent.w8.a r0 = tencent.p714w8.ClearTextEndIconDelegate.this
                com.google.android.material.textfield.TextInputLayout r1 = r0.f23631a
                boolean r1 = r1.hasFocus()
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L23
                int r5 = r5.length()
                if (r5 <= 0) goto L1f
                r5 = r2
                goto L20
            L1f:
                r5 = r3
            L20:
                if (r5 == 0) goto L23
                goto L24
            L23:
                r2 = r3
            L24:
                r0.m1828e(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p714w8.ClearTextEndIconDelegate.C6156a.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: tencent.w8.a$b */
    /* loaded from: classes.dex */
    public class View$OnFocusChangeListenerC6157b implements View.OnFocusChangeListener {
        public View$OnFocusChangeListenerC6157b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            ClearTextEndIconDelegate aVar = ClearTextEndIconDelegate.this;
            if (!z3 || !z) {
                z2 = false;
            }
            aVar.m1828e(z2);
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: tencent.w8.a$c */
    /* loaded from: classes.dex */
    public class C6158c implements TextInputLayout.AbstractC0440f {
        public C6158c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            if ((r0.getText().length() > 0) != false) goto L10;
         */
        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0440f
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo1802a(com.google.android.material.textfield.TextInputLayout r5) {
            /*
                r4 = this;
                android.widget.EditText r0 = r5.getEditText()
                boolean r1 = r0.hasFocus()
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1c
                android.text.Editable r1 = r0.getText()
                int r1 = r1.length()
                if (r1 <= 0) goto L18
                r1 = r2
                goto L19
            L18:
                r1 = r3
            L19:
                if (r1 == 0) goto L1c
                goto L1d
            L1c:
                r2 = r3
            L1d:
                r5.setEndIconVisible(r2)
                r5.setEndIconCheckable(r3)
                tencent.w8.a r5 = tencent.p714w8.ClearTextEndIconDelegate.this
                android.view.View$OnFocusChangeListener r5 = r5.f23606e
                r0.setOnFocusChangeListener(r5)
                tencent.w8.a r5 = tencent.p714w8.ClearTextEndIconDelegate.this
                android.text.TextWatcher r5 = r5.f23605d
                r0.removeTextChangedListener(r5)
                tencent.w8.a r5 = tencent.p714w8.ClearTextEndIconDelegate.this
                android.text.TextWatcher r5 = r5.f23605d
                r0.addTextChangedListener(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p714w8.ClearTextEndIconDelegate.C6158c.mo1802a(com.google.android.material.textfield.TextInputLayout):void");
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: tencent.w8.a$d */
    /* loaded from: classes.dex */
    public class C6159d implements TextInputLayout.AbstractC0441g {

        /* compiled from: ClearTextEndIconDelegate.java */
        /* renamed from: tencent.w8.a$d$a */
        /* loaded from: classes.dex */
        public class RunnableC6160a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ EditText f23611a;

            public RunnableC6160a(EditText editText) {
                this.f23611a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f23611a.removeTextChangedListener(ClearTextEndIconDelegate.this.f23605d);
            }
        }

        public C6159d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0441g
        /* renamed from: a */
        public void mo1801a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i == 2) {
                editText.post(new RunnableC6160a(editText));
                if (editText.getOnFocusChangeListener() == ClearTextEndIconDelegate.this.f23606e) {
                    editText.setOnFocusChangeListener(null);
                }
            }
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: tencent.w8.a$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6161e implements View.OnClickListener {
        public View$OnClickListenerC6161e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = ClearTextEndIconDelegate.this.f23631a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            ClearTextEndIconDelegate.this.f23631a.m11674o();
        }
    }

    public ClearTextEndIconDelegate(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: a */
    public void mo1804a() {
        this.f23631a.setEndIconDrawable(AppCompatResources.m7561a(this.f23632b, R.drawable.mtrl_ic_cancel));
        TextInputLayout textInputLayout = this.f23631a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        this.f23631a.setEndIconOnClickListener(new View$OnClickListenerC6161e());
        this.f23631a.m11688a(this.f23607f);
        this.f23631a.f2537s0.add(this.f23608g);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(AnimationUtils.f22478d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new C6165e(this));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = AnimationUtils.f22475a;
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(100L);
        ofFloat2.addUpdateListener(new C6164d(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f23609h = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f23609h.addListener(new C6162b(this));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(100L);
        ofFloat3.addUpdateListener(new C6164d(this));
        this.f23610i = ofFloat3;
        ofFloat3.addListener(new C6163c(this));
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: c */
    public void mo1818c(boolean z) {
        if (this.f23631a.getSuffixText() != null) {
            m1828e(z);
        }
    }

    /* renamed from: e */
    public final void m1828e(boolean z) {
        boolean z2 = this.f23631a.m11678k() == z;
        if (z && !this.f23609h.isRunning()) {
            this.f23610i.cancel();
            this.f23609h.start();
            if (z2) {
                this.f23609h.end();
            }
        } else if (!z) {
            this.f23609h.cancel();
            this.f23610i.start();
            if (z2) {
                this.f23610i.end();
            }
        }
    }
}
