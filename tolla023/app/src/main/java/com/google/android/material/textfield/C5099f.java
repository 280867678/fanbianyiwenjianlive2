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
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p170m.C2585b;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes.dex */
public final class C5099f {

    /* renamed from: a */
    private final Context f19649a;

    /* renamed from: b */
    private final TextInputLayout f19650b;

    /* renamed from: c */
    private LinearLayout f19651c;

    /* renamed from: d */
    private int f19652d;

    /* renamed from: e */
    private FrameLayout f19653e;

    /* renamed from: f */
    private Animator f19654f;

    /* renamed from: g */
    private final float f19655g;

    /* renamed from: h */
    private int f19656h;

    /* renamed from: i */
    private int f19657i;

    /* renamed from: j */
    private CharSequence f19658j;

    /* renamed from: k */
    private boolean f19659k;

    /* renamed from: l */
    private TextView f19660l;

    /* renamed from: m */
    private CharSequence f19661m;

    /* renamed from: n */
    private int f19662n;

    /* renamed from: o */
    private ColorStateList f19663o;

    /* renamed from: p */
    private CharSequence f19664p;

    /* renamed from: q */
    private boolean f19665q;

    /* renamed from: r */
    private TextView f19666r;

    /* renamed from: s */
    private int f19667s;

    /* renamed from: t */
    private ColorStateList f19668t;

    /* renamed from: u */
    private Typeface f19669u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.f$a */
    /* loaded from: classes.dex */
    public class C5100a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19670a;

        /* renamed from: b */
        final /* synthetic */ TextView f19671b;

        /* renamed from: c */
        final /* synthetic */ int f19672c;

        /* renamed from: d */
        final /* synthetic */ TextView f19673d;

        C5100a(int i, TextView textView, int i2, TextView textView2) {
            this.f19670a = i;
            this.f19671b = textView;
            this.f19672c = i2;
            this.f19673d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5099f.this.f19656h = this.f19670a;
            C5099f.this.f19654f = null;
            TextView textView = this.f19671b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f19672c == 1 && C5099f.this.f19660l != null) {
                    C5099f.this.f19660l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f19673d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f19673d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f19673d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public C5099f(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f19649a = context;
        this.f19650b = textInputLayout;
        this.f19655g = context.getResources().getDimensionPixelSize(C2575d.f11027s);
    }

    /* renamed from: A */
    private void m9596A(int i, int i2) {
        TextView m9570l;
        TextView m9570l2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (m9570l2 = m9570l(i2)) != null) {
            m9570l2.setVisibility(0);
            m9570l2.setAlpha(1.0f);
        }
        if (i != 0 && (m9570l = m9570l(i)) != null) {
            m9570l.setVisibility(4);
            if (i == 1) {
                m9570l.setText((CharSequence) null);
            }
        }
        this.f19656h = i2;
    }

    /* renamed from: I */
    private void m9588I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: K */
    private void m9586K(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: L */
    private boolean m9585L(TextView textView, CharSequence charSequence) {
        return C1158w.m22610S(this.f19650b) && this.f19650b.isEnabled() && (this.f19657i != this.f19656h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: O */
    private void m9582O(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f19654f = animatorSet;
            ArrayList arrayList = new ArrayList();
            m9574h(arrayList, this.f19665q, this.f19666r, 2, i, i2);
            m9574h(arrayList, this.f19659k, this.f19660l, 1, i, i2);
            C2585b.m17775a(animatorSet, arrayList);
            animatorSet.addListener(new C5100a(i2, m9570l(i), i, m9570l(i2)));
            animatorSet.start();
        } else {
            m9596A(i, i2);
        }
        this.f19650b.m9680r0();
        this.f19650b.m9662u0(z);
        this.f19650b.m9741E0();
    }

    /* renamed from: f */
    private boolean m9576f() {
        return (this.f19651c == null || this.f19650b.getEditText() == null) ? false : true;
    }

    /* renamed from: h */
    private void m9574h(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i != i3 && i != i2) {
            return;
        }
        list.add(m9573i(textView, i3 == i));
        if (i3 != i) {
            return;
        }
        list.add(m9572j(textView));
    }

    /* renamed from: i */
    private ObjectAnimator m9573i(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(C2584a.f11758a);
        return ofFloat;
    }

    /* renamed from: j */
    private ObjectAnimator m9572j(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f19655g, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(C2584a.f11761d);
        return ofFloat;
    }

    /* renamed from: l */
    private TextView m9570l(int i) {
        if (i != 1) {
            if (i == 2) {
                return this.f19666r;
            }
            return null;
        }
        return this.f19660l;
    }

    /* renamed from: s */
    private int m9563s(boolean z, int i, int i2) {
        return z ? this.f19649a.getResources().getDimensionPixelSize(i) : i2;
    }

    /* renamed from: v */
    private boolean m9560v(int i) {
        return i == 1 && this.f19660l != null && !TextUtils.isEmpty(this.f19658j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void m9595B(CharSequence charSequence) {
        this.f19661m = charSequence;
        TextView textView = this.f19660l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void m9594C(boolean z) {
        if (this.f19659k == z) {
            return;
        }
        m9575g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19649a);
            this.f19660l = appCompatTextView;
            appCompatTextView.setId(C2577f.f11075c0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19660l.setTextAlignment(5);
            }
            Typeface typeface = this.f19669u;
            if (typeface != null) {
                this.f19660l.setTypeface(typeface);
            }
            m9593D(this.f19662n);
            m9592E(this.f19663o);
            m9595B(this.f19661m);
            this.f19660l.setVisibility(4);
            C1158w.m22570p0(this.f19660l, 1);
            m9578d(this.f19660l, 0);
        } else {
            m9562t();
            m9556z(this.f19660l, 0);
            this.f19660l = null;
            this.f19650b.m9680r0();
            this.f19650b.m9741E0();
        }
        this.f19659k = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void m9593D(int i) {
        this.f19662n = i;
        TextView textView = this.f19660l;
        if (textView != null) {
            this.f19650b.m9710e0(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public void m9592E(ColorStateList colorStateList) {
        this.f19663o = colorStateList;
        TextView textView = this.f19660l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public void m9591F(int i) {
        this.f19667s = i;
        TextView textView = this.f19666r;
        if (textView != null) {
            C0507i.m25457q(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public void m9590G(boolean z) {
        if (this.f19665q == z) {
            return;
        }
        m9575g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f19649a);
            this.f19666r = appCompatTextView;
            appCompatTextView.setId(C2577f.f11077d0);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f19666r.setTextAlignment(5);
            }
            Typeface typeface = this.f19669u;
            if (typeface != null) {
                this.f19666r.setTypeface(typeface);
            }
            this.f19666r.setVisibility(4);
            C1158w.m22570p0(this.f19666r, 1);
            m9591F(this.f19667s);
            m9589H(this.f19668t);
            m9578d(this.f19666r, 1);
        } else {
            m9561u();
            m9556z(this.f19666r, 1);
            this.f19666r = null;
            this.f19650b.m9680r0();
            this.f19650b.m9741E0();
        }
        this.f19665q = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void m9589H(ColorStateList colorStateList) {
        this.f19668t = colorStateList;
        TextView textView = this.f19666r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public void m9587J(Typeface typeface) {
        if (typeface != this.f19669u) {
            this.f19669u = typeface;
            m9588I(this.f19660l, typeface);
            m9588I(this.f19666r, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public void m9584M(CharSequence charSequence) {
        m9575g();
        this.f19658j = charSequence;
        this.f19660l.setText(charSequence);
        int i = this.f19656h;
        if (i != 1) {
            this.f19657i = 1;
        }
        m9582O(i, this.f19657i, m9585L(this.f19660l, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: N */
    public void m9583N(CharSequence charSequence) {
        m9575g();
        this.f19664p = charSequence;
        this.f19666r.setText(charSequence);
        int i = this.f19656h;
        if (i != 2) {
            this.f19657i = 2;
        }
        m9582O(i, this.f19657i, m9585L(this.f19666r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m9578d(TextView textView, int i) {
        if (this.f19651c == null && this.f19653e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f19649a);
            this.f19651c = linearLayout;
            linearLayout.setOrientation(0);
            this.f19650b.addView(this.f19651c, -1, -2);
            this.f19653e = new FrameLayout(this.f19649a);
            this.f19651c.addView(this.f19653e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f19650b.getEditText() != null) {
                m9577e();
            }
        }
        if (m9559w(i)) {
            this.f19653e.setVisibility(0);
            this.f19653e.addView(textView);
        } else {
            this.f19651c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f19651c.setVisibility(0);
        this.f19652d++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m9577e() {
        if (m9576f()) {
            EditText editText = this.f19650b.getEditText();
            boolean m17647g = C2611c.m17647g(this.f19649a);
            LinearLayout linearLayout = this.f19651c;
            int i = C2575d.f10968D;
            C1158w.m22641C0(linearLayout, m9563s(m17647g, i, C1158w.m22634G(editText)), m9563s(m17647g, C2575d.f10969E, this.f19649a.getResources().getDimensionPixelSize(C2575d.f10967C)), m9563s(m17647g, i, C1158w.m22636F(editText)), 0);
        }
    }

    /* renamed from: g */
    void m9575g() {
        Animator animator = this.f19654f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m9571k() {
        return m9560v(this.f19657i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public CharSequence m9569m() {
        return this.f19661m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public CharSequence m9568n() {
        return this.f19658j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m9567o() {
        TextView textView = this.f19660l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public ColorStateList m9566p() {
        TextView textView = this.f19660l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public CharSequence m9565q() {
        return this.f19664p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public int m9564r() {
        TextView textView = this.f19666r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m9562t() {
        this.f19658j = null;
        m9575g();
        if (this.f19656h == 1) {
            this.f19657i = (!this.f19665q || TextUtils.isEmpty(this.f19664p)) ? 0 : 2;
        }
        m9582O(this.f19656h, this.f19657i, m9585L(this.f19660l, null));
    }

    /* renamed from: u */
    void m9561u() {
        m9575g();
        int i = this.f19656h;
        if (i == 2) {
            this.f19657i = 0;
        }
        m9582O(i, this.f19657i, m9585L(this.f19666r, null));
    }

    /* renamed from: w */
    boolean m9559w(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public boolean m9558x() {
        return this.f19659k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public boolean m9557y() {
        return this.f19665q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void m9556z(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f19651c == null) {
            return;
        }
        if (!m9559w(i) || (frameLayout = this.f19653e) == null) {
            this.f19651c.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f19652d - 1;
        this.f19652d = i2;
        m9586K(this.f19651c, i2);
    }
}
