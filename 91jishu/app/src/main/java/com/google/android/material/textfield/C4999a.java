package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.p168m.C2560a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.a */
/* loaded from: classes.dex */
public class C4999a extends AbstractC5025e {

    /* renamed from: d */
    private final TextWatcher f19424d = new C5000a();

    /* renamed from: e */
    private final View.OnFocusChangeListener f19425e = new View$OnFocusChangeListenerC5001b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC4995f f19426f = new C5002c();

    /* renamed from: g */
    private final TextInputLayout.AbstractC4996g f19427g = new C5003d();

    /* renamed from: h */
    private AnimatorSet f19428h;

    /* renamed from: i */
    private ValueAnimator f19429i;

    /* renamed from: com.google.android.material.textfield.a$a */
    /* loaded from: classes.dex */
    class C5000a implements TextWatcher {
        C5000a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (C4999a.this.f19473a.getSuffixText() != null) {
                return;
            }
            C4999a.this.m8734i(C4999a.m8731l(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: com.google.android.material.textfield.a$b */
    /* loaded from: classes.dex */
    class View$OnFocusChangeListenerC5001b implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC5001b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            C4999a c4999a = C4999a.this;
            if (!z3 || !z) {
                z2 = false;
            }
            c4999a.m8734i(z2);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$c */
    /* loaded from: classes.dex */
    class C5002c implements TextInputLayout.AbstractC4995f {
        C5002c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4995f
        /* renamed from: a */
        public void mo8640a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(editText.hasFocus() && C4999a.m8731l(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(C4999a.this.f19425e);
            editText.removeTextChangedListener(C4999a.this.f19424d);
            editText.addTextChangedListener(C4999a.this.f19424d);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$d */
    /* loaded from: classes.dex */
    class C5003d implements TextInputLayout.AbstractC4996g {

        /* renamed from: com.google.android.material.textfield.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC5004a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19434a;

            RunnableC5004a(EditText editText) {
                this.f19434a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19434a.removeTextChangedListener(C4999a.this.f19424d);
            }
        }

        C5003d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4996g
        /* renamed from: a */
        public void mo8639a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 2) {
                return;
            }
            editText.post(new RunnableC5004a(editText));
            if (editText.getOnFocusChangeListener() != C4999a.this.f19425e) {
                return;
            }
            editText.setOnFocusChangeListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$e */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5005e implements View.OnClickListener {
        View$OnClickListenerC5005e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = C4999a.this.f19473a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            C4999a.this.f19473a.m8814V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$f */
    /* loaded from: classes.dex */
    public class C5006f extends AnimatorListenerAdapter {
        C5006f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4999a.this.f19473a.setEndIconVisible(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$g */
    /* loaded from: classes.dex */
    public class C5007g extends AnimatorListenerAdapter {
        C5007g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4999a.this.f19473a.setEndIconVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$h */
    /* loaded from: classes.dex */
    public class C5008h implements ValueAnimator.AnimatorUpdateListener {
        C5008h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C4999a.this.f19475c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$i */
    /* loaded from: classes.dex */
    public class C5009i implements ValueAnimator.AnimatorUpdateListener {
        C5009i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C4999a.this.f19475c.setScaleX(floatValue);
            C4999a.this.f19475c.setScaleY(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4999a(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m8734i(boolean z) {
        boolean z2 = this.f19473a.m8825K() == z;
        if (z && !this.f19428h.isRunning()) {
            this.f19429i.cancel();
            this.f19428h.start();
            if (!z2) {
                return;
            }
            this.f19428h.end();
        } else if (z) {
        } else {
            this.f19428h.cancel();
            this.f19429i.start();
            if (!z2) {
                return;
            }
            this.f19429i.end();
        }
    }

    /* renamed from: j */
    private ValueAnimator m8733j(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2560a.f11730a);
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new C5008h());
        return ofFloat;
    }

    /* renamed from: k */
    private ValueAnimator m8732k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(C2560a.f11733d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new C5009i());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static boolean m8731l(Editable editable) {
        return editable.length() > 0;
    }

    /* renamed from: m */
    private void m8730m() {
        ValueAnimator m8732k = m8732k();
        ValueAnimator m8733j = m8733j(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f19428h = animatorSet;
        animatorSet.playTogether(m8732k, m8733j);
        this.f19428h.addListener(new C5006f());
        ValueAnimator m8733j2 = m8733j(1.0f, 0.0f);
        this.f19429i = m8733j2;
        m8733j2.addListener(new C5007g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: a */
    public void mo8645a() {
        this.f19473a.setEndIconDrawable(C0873a.m22740d(this.f19474b, C2552e.f11014g));
        TextInputLayout textInputLayout = this.f19473a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2557j.f11119e));
        this.f19473a.setEndIconOnClickListener(new View$OnClickListenerC5005e());
        this.f19473a.m8801e(this.f19426f);
        this.f19473a.m8799f(this.f19427g);
        m8730m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: c */
    public void mo8688c(boolean z) {
        if (this.f19473a.getSuffixText() == null) {
            return;
        }
        m8734i(z);
    }
}
