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
import androidx.core.widget.C0496i;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p168m.C2543b;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes.dex */
public final class C5002f {

    /* renamed from: a */
    private final Context f19463a;

    /* renamed from: b */
    private final TextInputLayout f19464b;

    /* renamed from: c */
    private LinearLayout f19465c;

    /* renamed from: d */
    private int f19466d;

    /* renamed from: e */
    private FrameLayout f19467e;

    /* renamed from: f */
    private Animator f19468f;

    /* renamed from: g */
    private final float f19469g;

    /* renamed from: h */
    private int f19470h;

    /* renamed from: i */
    private int f19471i;

    /* renamed from: j */
    private CharSequence f19472j;

    /* renamed from: k */
    private boolean f19473k;

    /* renamed from: l */
    private TextView f19474l;

    /* renamed from: m */
    private CharSequence f19475m;

    /* renamed from: n */
    private int f19476n;

    /* renamed from: o */
    private ColorStateList f19477o;

    /* renamed from: p */
    private CharSequence f19478p;

    /* renamed from: q */
    private boolean f19479q;

    /* renamed from: r */
    private TextView f19480r;

    /* renamed from: s */
    private int f19481s;

    /* renamed from: t */
    private ColorStateList f19482t;

    /* renamed from: u */
    private Typeface f19483u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.f$a */
    /* loaded from: classes.dex */
    public class C5003a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19484a;

        /* renamed from: b */
        final /* synthetic */ TextView f19485b;

        /* renamed from: c */
        final /* synthetic */ int f19486c;

        /* renamed from: d */
        final /* synthetic */ TextView f19487d;

        C5003a(int i, TextView textView, int i2, TextView textView2) {
            this.f19484a = i;
            this.f19485b = textView;
            this.f19486c = i2;
            this.f19487d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5002f.this.f19470h = this.f19484a;
            C5002f.this.f19468f = null;
            TextView textView = this.f19485b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f19486c == 1 && C5002f.this.f19474l != null) {
                    C5002f.this.f19474l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f19487d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f19487d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f19487d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public C5002f(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f19463a = context;
        this.f19464b = textInputLayout;
        this.f19469g = context.getResources().getDimensionPixelSize(C2533d.f10993s);
    }

    /* renamed from: A */
    private void m22399A(int i, int i2) {
        TextView m22411l;
        TextView m22411l2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (m22411l2 = m22411l(i2)) != null) {
            m22411l2.setVisibility(0);
            m22411l2.setAlpha(1.0f);
        }
        if (i != 0 && (m22411l = m22411l(i)) != null) {
            m22411l.setVisibility(4);
            if (i == 1) {
                m22411l.setText((CharSequence) null);
            }
        }
        this.f19470h = i2;
    }

    /* renamed from: I */
    private void m22400I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: K */
    private void m22401K(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: L */
    private boolean m22402L(TextView textView, CharSequence charSequence) {
        return C1132w.m6283S(this.f19464b) && this.f19464b.isEnabled() && (this.f19471i != this.f19470h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: O */
    private void m22403O(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f19468f = animatorSet;
            ArrayList arrayList = new ArrayList();
            m22408h(arrayList, this.f19479q, this.f19480r, 2, i, i2);
            m22408h(arrayList, this.f19473k, this.f19474l, 1, i, i2);
            C2543b.m12644a(animatorSet, arrayList);
            animatorSet.addListener(new C5003a(i2, m22411l(i), i, m22411l(i2)));
            animatorSet.start();
        } else {
            m22399A(i, i2);
        }
        this.f19464b.mo18146r0();
        this.f19464b.mo18228u0(z);
        this.f19464b.mo18076E0();
    }

    /* renamed from: f */
    private boolean m22407f() {
        return (this.f19465c == null || this.f19464b.getEditText() == null) ? false : true;
    }

    /* renamed from: h */
    private void m22408h(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i != i3 && i != i2) {
            return;
        }
        list.add(m22409i(textView, i3 == i));
        if (i3 != i) {
            return;
        }
        list.add(m22410j(textView));
    }

    /* renamed from: i */
    private ObjectAnimator m22409i(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(C2542a.f11724a);
        return ofFloat;
    }

    /* renamed from: j */
    private ObjectAnimator m22410j(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f19469g, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(C2542a.f11727d);
        return ofFloat;
    }

    /* renamed from: l */
    private TextView m22411l(int i) {
        if (i != 1) {
            if (i == 2) {
                return this.f19480r;
            }
            return null;
        }
        return this.f19474l;
    }

    /* renamed from: s */
    private int m22412s(boolean z, int i, int i2) {
        return z ? this.f19463a.getResources().getDimensionPixelSize(i) : i2;
    }

    /* renamed from: v */
    private boolean m22413v(int i) {
        return i == 1 && this.f19474l != null && !TextUtils.isEmpty(this.f19472j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void mo18270B(CharSequence charSequence) {
        this.f19475m = charSequence;
        TextView textView = this.f19474l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void mo18271C(boolean z) {
        if (this.f19473k == z) {
            return;
        }
        mo18282g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19463a);
            this.f19474l = appCompatTextView;
            appCompatTextView.setId(C2535f.f11041c0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19474l.setTextAlignment(5);
            }
            Typeface typeface = this.f19483u;
            if (typeface != null) {
                this.f19474l.setTypeface(typeface);
            }
            mo18272D(this.f19476n);
            mo18273E(this.f19477o);
            mo18270B(this.f19475m);
            this.f19474l.setVisibility(4);
            C1132w.m6323p0(this.f19474l, 1);
            mo18280d(this.f19474l, 0);
        } else {
            mo18290t();
            mo18295z(this.f19474l, 0);
            this.f19474l = null;
            this.f19464b.mo18146r0();
            this.f19464b.mo18076E0();
        }
        this.f19473k = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void mo18272D(int i) {
        this.f19476n = i;
        TextView textView = this.f19474l;
        if (textView != null) {
            this.f19464b.mo18091e0(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public void mo18273E(ColorStateList colorStateList) {
        this.f19477o = colorStateList;
        TextView textView = this.f19474l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public void mo18274F(int i) {
        this.f19481s = i;
        TextView textView = this.f19480r;
        if (textView != null) {
            C0496i.m2708q(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public void mo18275G(boolean z) {
        if (this.f19479q == z) {
            return;
        }
        mo18282g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19463a);
            this.f19480r = appCompatTextView;
            appCompatTextView.setId(C2535f.f11043d0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19480r.setTextAlignment(5);
            }
            Typeface typeface = this.f19483u;
            if (typeface != null) {
                this.f19480r.setTypeface(typeface);
            }
            this.f19480r.setVisibility(4);
            C1132w.m6323p0(this.f19480r, 1);
            mo18274F(this.f19481s);
            mo18276H(this.f19482t);
            mo18280d(this.f19480r, 1);
        } else {
            mo18291u();
            mo18295z(this.f19480r, 1);
            this.f19480r = null;
            this.f19464b.mo18146r0();
            this.f19464b.mo18076E0();
        }
        this.f19479q = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void mo18276H(ColorStateList colorStateList) {
        this.f19482t = colorStateList;
        TextView textView = this.f19480r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public void mo18277J(Typeface typeface) {
        if (typeface != this.f19483u) {
            this.f19483u = typeface;
            m22400I(this.f19474l, typeface);
            m22400I(this.f19480r, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public void mo18278M(CharSequence charSequence) {
        mo18282g();
        this.f19472j = charSequence;
        this.f19474l.setText(charSequence);
        int i = this.f19470h;
        if (i != 1) {
            this.f19471i = 1;
        }
        m22403O(i, this.f19471i, m22402L(this.f19474l, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: N */
    public void mo18279N(CharSequence charSequence) {
        mo18282g();
        this.f19478p = charSequence;
        this.f19480r.setText(charSequence);
        int i = this.f19470h;
        if (i != 2) {
            this.f19471i = 2;
        }
        m22403O(i, this.f19471i, m22402L(this.f19480r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo18280d(TextView textView, int i) {
        if (this.f19465c == null && this.f19467e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f19463a);
            this.f19465c = linearLayout;
            linearLayout.setOrientation(0);
            this.f19464b.addView(this.f19465c, -1, -2);
            this.f19467e = new FrameLayout(this.f19463a);
            this.f19465c.addView(this.f19467e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f19464b.getEditText() != null) {
                mo18281e();
            }
        }
        if (mo18292w(i)) {
            this.f19467e.setVisibility(0);
            this.f19467e.addView(textView);
        } else {
            this.f19465c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f19465c.setVisibility(0);
        this.f19466d++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo18281e() {
        if (m22407f()) {
            EditText editText = this.f19464b.getEditText();
            boolean m12779g = C2569c.m12779g(this.f19463a);
            LinearLayout linearLayout = this.f19465c;
            int i = C2533d.f10934D;
            C1132w.m6252C0(linearLayout, m22412s(m12779g, i, C1132w.m6259G(editText)), m22412s(m12779g, C2533d.f10935E, this.f19463a.getResources().getDimensionPixelSize(C2533d.f10933C)), m22412s(m12779g, i, C1132w.m6257F(editText)), 0);
        }
    }

    /* renamed from: g */
    void mo18282g() {
        Animator animator = this.f19468f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean mo18283k() {
        return m22413v(this.f19471i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public CharSequence mo18284m() {
        return this.f19475m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public CharSequence mo18285n() {
        return this.f19472j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int mo18286o() {
        TextView textView = this.f19474l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public ColorStateList mo18287p() {
        TextView textView = this.f19474l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public CharSequence mo18288q() {
        return this.f19478p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public int mo18289r() {
        TextView textView = this.f19480r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void mo18290t() {
        this.f19472j = null;
        mo18282g();
        if (this.f19470h == 1) {
            this.f19471i = (!this.f19479q || TextUtils.isEmpty(this.f19478p)) ? 0 : 2;
        }
        m22403O(this.f19470h, this.f19471i, m22402L(this.f19474l, null));
    }

    /* renamed from: u */
    void mo18291u() {
        mo18282g();
        int i = this.f19470h;
        if (i == 2) {
            this.f19471i = 0;
        }
        m22403O(i, this.f19471i, m22402L(this.f19480r, null));
    }

    /* renamed from: w */
    boolean mo18292w(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public boolean mo18293x() {
        return this.f19473k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public boolean mo18294y() {
        return this.f19479q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void mo18295z(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f19465c == null) {
            return;
        }
        if (!mo18292w(i) || (frameLayout = this.f19467e) == null) {
            this.f19465c.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f19466d - 1;
        this.f19466d = i2;
        m22401K(this.f19465c, i2);
    }
}
