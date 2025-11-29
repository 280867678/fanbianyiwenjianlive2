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
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.a */
/* loaded from: classes.dex */
public class C4975a extends AbstractC5001e {

    /* renamed from: d */
    private final TextWatcher f19411d = new C4976a();

    /* renamed from: e */
    private final View.OnFocusChangeListener f19412e = new View$OnFocusChangeListenerC4977b();

    /* renamed from: f */
    private final TextInputLayout.AbstractC4971f f19413f = new C4978c();

    /* renamed from: g */
    private final TextInputLayout.AbstractC4972g f19414g = new C4979d();

    /* renamed from: h */
    private AnimatorSet f19415h;

    /* renamed from: i */
    private ValueAnimator f19416i;

    /* renamed from: com.google.android.material.textfield.a$a */
    /* loaded from: classes.dex */
    class C4976a implements TextWatcher {
        C4976a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (C4975a.this.f19460a.getSuffixText() != null) {
                return;
            }
            C4975a.this.m22339i(C4975a.m22342l(editable));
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
    class View$OnFocusChangeListenerC4977b implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC4977b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            C4975a c4975a = C4975a.this;
            if (!z3 || !z) {
                z2 = false;
            }
            c4975a.m22339i(z2);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$c */
    /* loaded from: classes.dex */
    class C4978c implements TextInputLayout.AbstractC4971f {
        C4978c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4971f
        /* renamed from: a */
        public void mo18235a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(editText.hasFocus() && C4975a.m22342l(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(C4975a.this.f19412e);
            editText.removeTextChangedListener(C4975a.this.f19411d);
            editText.addTextChangedListener(C4975a.this.f19411d);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$d */
    /* loaded from: classes.dex */
    class C4979d implements TextInputLayout.AbstractC4972g {

        /* renamed from: com.google.android.material.textfield.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC4980a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ EditText f19421a;

            RunnableC4980a(EditText editText) {
                this.f19421a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19421a.removeTextChangedListener(C4975a.this.f19411d);
            }
        }

        C4979d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4972g
        /* renamed from: a */
        public void mo18236a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 2) {
                return;
            }
            editText.post(new RunnableC4980a(editText));
            if (editText.getOnFocusChangeListener() != C4975a.this.f19412e) {
                return;
            }
            editText.setOnFocusChangeListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.a$e */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4981e implements View.OnClickListener {
        View$OnClickListenerC4981e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = C4975a.this.f19460a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            C4975a.this.f19460a.mo18082V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$f */
    /* loaded from: classes.dex */
    public class C4982f extends AnimatorListenerAdapter {
        C4982f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4975a.this.f19460a.setEndIconVisible(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$g */
    /* loaded from: classes.dex */
    public class C4983g extends AnimatorListenerAdapter {
        C4983g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4975a.this.f19460a.setEndIconVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$h */
    /* loaded from: classes.dex */
    public class C4984h implements ValueAnimator.AnimatorUpdateListener {
        C4984h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C4975a.this.f19462c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.a$i */
    /* loaded from: classes.dex */
    public class C4985i implements ValueAnimator.AnimatorUpdateListener {
        C4985i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C4975a.this.f19462c.setScaleX(floatValue);
            C4975a.this.f19462c.setScaleY(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4975a(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m22339i(boolean z) {
        boolean z2 = this.f19460a.mo18077K() == z;
        if (z && !this.f19415h.isRunning()) {
            this.f19416i.cancel();
            this.f19415h.start();
            if (!z2) {
                return;
            }
            this.f19415h.end();
        } else if (z) {
        } else {
            this.f19415h.cancel();
            this.f19416i.start();
            if (!z2) {
                return;
            }
            this.f19416i.end();
        }
    }

    /* renamed from: j */
    private ValueAnimator m22340j(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2542a.f11724a);
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new C4984h());
        return ofFloat;
    }

    /* renamed from: k */
    private ValueAnimator m22341k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(C2542a.f11727d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new C4985i());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static boolean m22342l(Editable editable) {
        return editable.length() > 0;
    }

    /* renamed from: m */
    private void m22343m() {
        ValueAnimator m22341k = m22341k();
        ValueAnimator m22340j = m22340j(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f19415h = animatorSet;
        animatorSet.playTogether(m22341k, m22340j);
        this.f19415h.addListener(new C4982f());
        ValueAnimator m22340j2 = m22340j(1.0f, 0.0f);
        this.f19416i = m22340j2;
        m22340j2.addListener(new C4983g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: a */
    public void mo18244a() {
        this.f19460a.setEndIconDrawable(C0855a.m4860d(this.f19461b, C2534e.f11008g));
        TextInputLayout textInputLayout = this.f19460a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2539j.f11113e));
        this.f19460a.setEndIconOnClickListener(new View$OnClickListenerC4981e());
        this.f19460a.mo18090e(this.f19413f);
        this.f19460a.mo18092f(this.f19414g);
        m22343m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: c */
    public void mo18245c(boolean z) {
        if (this.f19460a.getSuffixText() == null) {
            return;
        }
        m22339i(z);
    }
}
