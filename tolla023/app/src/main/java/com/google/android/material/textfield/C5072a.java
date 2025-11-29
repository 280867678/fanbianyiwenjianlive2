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
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.a */
/* loaded from: classes.dex */
public class C5072a extends AbstractC5098e {

    /* renamed from: d */
    private final TextWatcher f19597d = new C5073a();

    /* renamed from: e */
    private final View.OnFocusChangeListener f19598e = new View$OnFocusChangeListenerC5074b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC5068f f19599f = new C5075c();

    /* renamed from: g */
    private final TextInputLayout.AbstractC5069g f19600g = new C5076d();

    /* renamed from: h */
    private AnimatorSet f19601h;

    /* renamed from: i */
    private ValueAnimator f19602i;

    /* renamed from: com.google.android.material.textfield.a$a */
    /* loaded from: classes.dex */
    class C5073a implements TextWatcher {
        C5073a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (C5072a.this.f19646a.getSuffixText() != null) {
                return;
            }
            C5072a.this.m9644i(C5072a.m9641l(editable));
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
    class View$OnFocusChangeListenerC5074b implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC5074b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            C5072a c5072a = C5072a.this;
            if (!z3 || !z) {
                z2 = false;
            }
            c5072a.m9644i(z2);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$c */
    /* loaded from: classes.dex */
    class C5075c implements TextInputLayout.AbstractC5068f {
        C5075c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5068f
        /* renamed from: a */
        public void mo9550a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(editText.hasFocus() && C5072a.m9641l(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(C5072a.this.f19598e);
            editText.removeTextChangedListener(C5072a.this.f19597d);
            editText.addTextChangedListener(C5072a.this.f19597d);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$d */
    /* loaded from: classes.dex */
    class C5076d implements TextInputLayout.AbstractC5069g {

        /* renamed from: com.google.android.material.textfield.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC5077a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19607a;

            RunnableC5077a(EditText editText) {
                this.f19607a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19607a.removeTextChangedListener(C5072a.this.f19597d);
            }
        }

        C5076d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5069g
        /* renamed from: a */
        public void mo9549a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 2) {
                return;
            }
            editText.post(new RunnableC5077a(editText));
            if (editText.getOnFocusChangeListener() != C5072a.this.f19598e) {
                return;
            }
            editText.setOnFocusChangeListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$e */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5078e implements View.OnClickListener {
        View$OnClickListenerC5078e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = C5072a.this.f19646a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            C5072a.this.f19646a.m9724V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$f */
    /* loaded from: classes.dex */
    public class C5079f extends AnimatorListenerAdapter {
        C5079f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C5072a.this.f19646a.setEndIconVisible(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$g */
    /* loaded from: classes.dex */
    public class C5080g extends AnimatorListenerAdapter {
        C5080g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5072a.this.f19646a.setEndIconVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$h */
    /* loaded from: classes.dex */
    public class C5081h implements ValueAnimator.AnimatorUpdateListener {
        C5081h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5072a.this.f19648c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$i */
    /* loaded from: classes.dex */
    public class C5082i implements ValueAnimator.AnimatorUpdateListener {
        C5082i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C5072a.this.f19648c.setScaleX(floatValue);
            C5072a.this.f19648c.setScaleY(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5072a(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m9644i(boolean z) {
        boolean z2 = this.f19646a.m9735K() == z;
        if (z && !this.f19601h.isRunning()) {
            this.f19602i.cancel();
            this.f19601h.start();
            if (!z2) {
                return;
            }
            this.f19601h.end();
        } else if (z) {
        } else {
            this.f19601h.cancel();
            this.f19602i.start();
            if (!z2) {
                return;
            }
            this.f19602i.end();
        }
    }

    /* renamed from: j */
    private ValueAnimator m9643j(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2584a.f11758a);
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new C5081h());
        return ofFloat;
    }

    /* renamed from: k */
    private ValueAnimator m9642k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(C2584a.f11761d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new C5082i());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static boolean m9641l(Editable editable) {
        return editable.length() > 0;
    }

    /* renamed from: m */
    private void m9640m() {
        ValueAnimator m9642k = m9642k();
        ValueAnimator m9643j = m9643j(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f19601h = animatorSet;
        animatorSet.playTogether(m9642k, m9643j);
        this.f19601h.addListener(new C5079f());
        ValueAnimator m9643j2 = m9643j(1.0f, 0.0f);
        this.f19602i = m9643j2;
        m9643j2.addListener(new C5080g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: a */
    public void mo9555a() {
        this.f19646a.setEndIconDrawable(C0881a.m23785d(this.f19647b, C2576e.f11042g));
        TextInputLayout textInputLayout = this.f19646a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2581j.f11147e));
        this.f19646a.setEndIconOnClickListener(new View$OnClickListenerC5078e());
        this.f19646a.m9711e(this.f19599f);
        this.f19646a.m9709f(this.f19600g);
        m9640m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: c */
    public void mo9598c(boolean z) {
        if (this.f19646a.getSuffixText() == null) {
            return;
        }
        m9644i(z);
    }
}
