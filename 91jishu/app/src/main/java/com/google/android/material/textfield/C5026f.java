package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.C0507i;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p168m.C2561b;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes.dex */
public final class C5026f {

    /* renamed from: a */
    private final Context f19476a;

    /* renamed from: b */
    private final TextInputLayout f19477b;

    /* renamed from: c */
    private LinearLayout f19478c;

    /* renamed from: d */
    private int f19479d;

    /* renamed from: e */
    private FrameLayout f19480e;

    /* renamed from: f */
    private Animator f19481f;

    /* renamed from: g */
    private final float f19482g;

    /* renamed from: h */
    private int f19483h;

    /* renamed from: i */
    private int f19484i;

    /* renamed from: j */
    private CharSequence f19485j;

    /* renamed from: k */
    private boolean f19486k;

    /* renamed from: l */
    private TextView f19487l;

    /* renamed from: m */
    private CharSequence f19488m;

    /* renamed from: n */
    private int f19489n;

    /* renamed from: o */
    private ColorStateList f19490o;

    /* renamed from: p */
    private CharSequence f19491p;

    /* renamed from: q */
    private boolean f19492q;

    /* renamed from: r */
    private TextView f19493r;

    /* renamed from: s */
    private int f19494s;

    /* renamed from: t */
    private ColorStateList f19495t;

    /* renamed from: u */
    private Typeface f19496u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.f$a */
    /* loaded from: classes.dex */
    public class C5027a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19497a;

        /* renamed from: b */
        final /* synthetic */ TextView f19498b;

        /* renamed from: c */
        final /* synthetic */ int f19499c;

        /* renamed from: d */
        final /* synthetic */ TextView f19500d;

        C5027a(int i, TextView textView, int i2, TextView textView2) {
            this.f19497a = i;
            this.f19498b = textView;
            this.f19499c = i2;
            this.f19500d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5026f.this.f19483h = this.f19497a;
            C5026f.this.f19481f = null;
            TextView textView = this.f19498b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f19499c == 1 && C5026f.this.f19487l != null) {
                    C5026f.this.f19487l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f19500d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f19500d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f19500d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public C5026f(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f19476a = context;
        this.f19477b = textInputLayout;
        this.f19482g = context.getResources().getDimensionPixelSize(C2551d.f10999s);
    }

    /* renamed from: A */
    private void m8686A(int i, int i2) {
        TextView m8660l;
        TextView m8660l2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (m8660l2 = m8660l(i2)) != null) {
            m8660l2.setVisibility(0);
            m8660l2.setAlpha(1.0f);
        }
        if (i != 0 && (m8660l = m8660l(i)) != null) {
            m8660l.setVisibility(4);
            if (i == 1) {
                m8660l.setText((CharSequence) null);
            }
        }
        this.f19483h = i2;
    }

    /* renamed from: I */
    private void m8678I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: K */
    private void m8676K(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: L */
    private boolean m8675L(TextView textView, CharSequence charSequence) {
        return C1150w.m21565S(this.f19477b) && this.f19477b.isEnabled() && (this.f19484i != this.f19483h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: O */
    private void m8672O(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f19481f = animatorSet;
            ArrayList arrayList = new ArrayList();
            m8664h(arrayList, this.f19492q, this.f19493r, 2, i, i2);
            m8664h(arrayList, this.f19486k, this.f19487l, 1, i, i2);
            C2561b.m16768a(animatorSet, arrayList);
            animatorSet.addListener(new C5027a(i2, m8660l(i), i, m8660l(i2)));
            animatorSet.start();
        } else {
            m8686A(i, i2);
        }
        this.f19477b.m8770r0();
        this.f19477b.m8752u0(z);
        this.f19477b.m8831E0();
    }

    /* renamed from: f */
    private boolean m8666f() {
        return (this.f19478c == null || this.f19477b.getEditText() == null) ? false : true;
    }

    /* renamed from: h */
    private void m8664h(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i != i3 && i != i2) {
            return;
        }
        list.add(m8663i(textView, i3 == i));
        if (i3 != i) {
            return;
        }
        list.add(m8662j(textView));
    }

    /* renamed from: i */
    private ObjectAnimator m8663i(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(C2560a.f11730a);
        return ofFloat;
    }

    /* renamed from: j */
    private ObjectAnimator m8662j(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f19482g, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(C2560a.f11733d);
        return ofFloat;
    }

    /* renamed from: l */
    private TextView m8660l(int i) {
        if (i != 1) {
            if (i == 2) {
                return this.f19493r;
            }
            return null;
        }
        return this.f19487l;
    }

    /* renamed from: s */
    private int m8653s(boolean z, int i, int i2) {
        return z ? this.f19476a.getResources().getDimensionPixelSize(i) : i2;
    }

    /* renamed from: v */
    private boolean m8650v(int i) {
        return i == 1 && this.f19487l != null && !TextUtils.isEmpty(this.f19485j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void m8685B(CharSequence charSequence) {
        this.f19488m = charSequence;
        TextView textView = this.f19487l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void m8684C(boolean z) {
        if (this.f19486k == z) {
            return;
        }
        m8665g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19476a);
            this.f19487l = appCompatTextView;
            appCompatTextView.setId(C2553f.f11047c0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19487l.setTextAlignment(5);
            }
            Typeface typeface = this.f19496u;
            if (typeface != null) {
                this.f19487l.setTypeface(typeface);
            }
            m8683D(this.f19489n);
            m8682E(this.f19490o);
            m8685B(this.f19488m);
            this.f19487l.setVisibility(4);
            C1150w.m21525p0(this.f19487l, 1);
            m8668d(this.f19487l, 0);
        } else {
            m8652t();
            m8646z(this.f19487l, 0);
            this.f19487l = null;
            this.f19477b.m8770r0();
            this.f19477b.m8831E0();
        }
        this.f19486k = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void m8683D(int i) {
        this.f19489n = i;
        TextView textView = this.f19487l;
        if (textView != null) {
            this.f19477b.m8800e0(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public void m8682E(ColorStateList colorStateList) {
        this.f19490o = colorStateList;
        TextView textView = this.f19487l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public void m8681F(int i) {
        this.f19494s = i;
        TextView textView = this.f19493r;
        if (textView != null) {
            C0507i.m24422q(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public void m8680G(boolean z) {
        if (this.f19492q == z) {
            return;
        }
        m8665g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19476a);
            this.f19493r = appCompatTextView;
            appCompatTextView.setId(C2553f.f11049d0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19493r.setTextAlignment(5);
            }
            Typeface typeface = this.f19496u;
            if (typeface != null) {
                this.f19493r.setTypeface(typeface);
            }
            this.f19493r.setVisibility(4);
            C1150w.m21525p0(this.f19493r, 1);
            m8681F(this.f19494s);
            m8679H(this.f19495t);
            m8668d(this.f19493r, 1);
        } else {
            m8651u();
            m8646z(this.f19493r, 1);
            this.f19493r = null;
            this.f19477b.m8770r0();
            this.f19477b.m8831E0();
        }
        this.f19492q = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void m8679H(ColorStateList colorStateList) {
        this.f19495t = colorStateList;
        TextView textView = this.f19493r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public void m8677J(Typeface typeface) {
        if (typeface != this.f19496u) {
            this.f19496u = typeface;
            m8678I(this.f19487l, typeface);
            m8678I(this.f19493r, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public void m8674M(CharSequence charSequence) {
        m8665g();
        this.f19485j = charSequence;
        this.f19487l.setText(charSequence);
        int i = this.f19483h;
        if (i != 1) {
            this.f19484i = 1;
        }
        m8672O(i, this.f19484i, m8675L(this.f19487l, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: N */
    public void m8673N(CharSequence charSequence) {
        m8665g();
        this.f19491p = charSequence;
        this.f19493r.setText(charSequence);
        int i = this.f19483h;
        if (i != 2) {
            this.f19484i = 2;
        }
        m8672O(i, this.f19484i, m8675L(this.f19493r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m8668d(TextView textView, int i) {
        if (this.f19478c == null && this.f19480e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f19476a);
            this.f19478c = linearLayout;
            linearLayout.setOrientation(0);
            this.f19477b.addView(this.f19478c, -1, -2);
            this.f19480e = new FrameLayout(this.f19476a);
            this.f19478c.addView(this.f19480e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f19477b.getEditText() != null) {
                m8667e();
            }
        }
        if (m8649w(i)) {
            this.f19480e.setVisibility(0);
            this.f19480e.addView(textView);
        } else {
            this.f19478c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f19478c.setVisibility(0);
        this.f19479d++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m8667e() {
        if (m8666f()) {
            EditText editText = this.f19477b.getEditText();
            boolean m16640g = C2587c.m16640g(this.f19476a);
            LinearLayout linearLayout = this.f19478c;
            int i = C2551d.f10940D;
            C1150w.m21596C0(linearLayout, m8653s(m16640g, i, C1150w.m21589G(editText)), m8653s(m16640g, C2551d.f10941E, this.f19476a.getResources().getDimensionPixelSize(C2551d.f10939C)), m8653s(m16640g, i, C1150w.m21591F(editText)), 0);
        }
    }

    /* renamed from: g */
    void m8665g() {
        Animator animator = this.f19481f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m8661k() {
        return m8650v(this.f19484i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public CharSequence m8659m() {
        return this.f19488m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public CharSequence m8658n() {
        return this.f19485j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m8657o() {
        TextView textView = this.f19487l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public ColorStateList m8656p() {
        TextView textView = this.f19487l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public CharSequence m8655q() {
        return this.f19491p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public int m8654r() {
        TextView textView = this.f19493r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m8652t() {
        this.f19485j = null;
        m8665g();
        if (this.f19483h == 1) {
            this.f19484i = (!this.f19492q || TextUtils.isEmpty(this.f19491p)) ? 0 : 2;
        }
        m8672O(this.f19483h, this.f19484i, m8675L(this.f19487l, null));
    }

    /* renamed from: u */
    void m8651u() {
        m8665g();
        int i = this.f19483h;
        if (i == 2) {
            this.f19484i = 0;
        }
        m8672O(i, this.f19484i, m8675L(this.f19493r, null));
    }

    /* renamed from: w */
    boolean m8649w(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public boolean m8648x() {
        return this.f19486k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public boolean m8647y() {
        return this.f19492q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void m8646z(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f19478c == null) {
            return;
        }
        if (!m8649w(i) || (frameLayout = this.f19480e) == null) {
            this.f19478c.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f19479d - 1;
        this.f19479d = i2;
        m8676K(this.f19478c, i2);
    }
}
