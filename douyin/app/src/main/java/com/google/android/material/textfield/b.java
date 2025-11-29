package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.legacy.widget.Space;
import com.google.android.material.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IndicatorViewController.java */
/* loaded from: classes.dex */
public final class b {
    private static final int A = 2;
    private static final int t = 217;
    private static final int u = 167;
    static final int v = 0;
    static final int w = 1;
    static final int x = 2;
    private static final int y = 0;
    private static final int z = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Context f6966a;

    /* renamed from: b  reason: collision with root package name */
    private final TextInputLayout f6967b;

    /* renamed from: c  reason: collision with root package name */
    private LinearLayout f6968c;

    /* renamed from: d  reason: collision with root package name */
    private int f6969d;
    private FrameLayout e;
    private int f;
    @Nullable
    private Animator g;
    private final float h;
    private int i;
    private int j;
    private CharSequence k;
    private boolean l;
    private TextView m;
    private int n;
    private CharSequence o;
    private boolean p;
    private TextView q;
    private int r;
    private Typeface s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndicatorViewController.java */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ int o0;
        final /* synthetic */ TextView p0;
        final /* synthetic */ int q0;
        final /* synthetic */ TextView r0;

        a(int i, TextView textView, int i2, TextView textView2) {
            this.o0 = i;
            this.p0 = textView;
            this.q0 = i2;
            this.r0 = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.i = this.o0;
            b.this.g = null;
            TextView textView = this.p0;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.q0 == 1 && b.this.m != null) {
                    b.this.m.setText((CharSequence) null);
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.r0;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public b(TextInputLayout textInputLayout) {
        this.f6966a = textInputLayout.getContext();
        this.f6967b = textInputLayout;
        this.h = this.f6966a.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    @Nullable
    private TextView d(int i) {
        if (i == 1) {
            return this.m;
        }
        if (i != 2) {
            return null;
        }
        return this.q;
    }

    private boolean e(int i) {
        return i == 1 && this.m != null && !TextUtils.isEmpty(this.k);
    }

    private boolean f(int i) {
        return i == 2 && this.q != null && !TextUtils.isEmpty(this.o);
    }

    private boolean q() {
        return (this.f6968c == null || this.f6967b.getEditText() == null) ? false : true;
    }

    boolean a(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(CharSequence charSequence) {
        b();
        this.o = charSequence;
        this.q.setText(charSequence);
        if (this.i != 2) {
            this.j = 2;
        }
        a(this.i, this.j, a(this.q, charSequence));
    }

    boolean c() {
        return e(this.i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public ColorStateList g() {
        TextView textView = this.m;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence h() {
        return this.o;
    }

    @Nullable
    ColorStateList i() {
        TextView textView = this.q;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    public int j() {
        TextView textView = this.q;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        return f(this.i);
    }

    boolean l() {
        return f(this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        this.k = null;
        b();
        if (this.i == 1) {
            if (!this.p || TextUtils.isEmpty(this.o)) {
                this.j = 0;
            } else {
                this.j = 2;
            }
        }
        a(this.i, this.j, a(this.m, (CharSequence) null));
    }

    void n() {
        b();
        if (this.i == 2) {
            this.j = 0;
        }
        a(this.i, this.j, a(this.q, (CharSequence) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(@StyleRes int i) {
        this.r = i;
        TextView textView = this.q;
        if (textView != null) {
            TextViewCompat.e(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return e(this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence e() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    public int f() {
        TextView textView = this.m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(CharSequence charSequence) {
        b();
        this.k = charSequence;
        this.m.setText(charSequence);
        if (this.i != 1) {
            this.j = 1;
        }
        a(this.i, this.j, a(this.m, charSequence));
    }

    void b() {
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f6968c != null) {
            if (!a(i) || (frameLayout = this.e) == null) {
                this.f6968c.removeView(textView);
            } else {
                this.f--;
                a(frameLayout, this.f);
                this.e.removeView(textView);
            }
            this.f6969d--;
            a(this.f6968c, this.f6969d);
        }
    }

    private boolean a(TextView textView, @Nullable CharSequence charSequence) {
        return ViewCompat.q0(this.f6967b) && this.f6967b.isEnabled() && (this.j != this.i || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    private void a(int i, int i2, boolean z2) {
        if (z2) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.g = animatorSet;
            ArrayList arrayList = new ArrayList();
            a(arrayList, this.p, this.q, 2, i, i2);
            a(arrayList, this.l, this.m, 1, i, i2);
            com.google.android.material.a.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i2, d(i), i, d(i2)));
            animatorSet.start();
        } else {
            a(i, i2);
        }
        this.f6967b.k();
        this.f6967b.b(z2);
        this.f6967b.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z2) {
        if (this.p != z2) {
            b();
            if (z2) {
                this.q = new AppCompatTextView(this.f6966a);
                this.q.setId(R.id.textinput_helper_text);
                Typeface typeface = this.s;
                if (typeface != null) {
                    this.q.setTypeface(typeface);
                }
                this.q.setVisibility(4);
                ViewCompat.k((View) this.q, 1);
                c(this.r);
                a(this.q, 1);
            } else {
                n();
                b(this.q, 1);
                this.q = null;
                this.f6967b.k();
                this.f6967b.l();
            }
            this.p = z2;
        }
    }

    private void a(int i, int i2) {
        TextView d2;
        TextView d3;
        if (i != i2) {
            if (!(i2 == 0 || (d3 = d(i2)) == null)) {
                d3.setVisibility(0);
                d3.setAlpha(1.0f);
            }
            if (!(i == 0 || (d2 = d(i)) == null)) {
                d2.setVisibility(4);
                if (i == 1) {
                    d2.setText((CharSequence) null);
                }
            }
            this.i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@StyleRes int i) {
        this.n = i;
        TextView textView = this.m;
        if (textView != null) {
            this.f6967b.a(textView, i);
        }
    }

    private void a(List<Animator> list, boolean z2, TextView textView, int i, int i2, int i3) {
        if (textView != null && z2) {
            if (i == i3 || i == i2) {
                list.add(a(textView, i3 == i));
                if (i3 == i) {
                    list.add(a(textView));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@Nullable ColorStateList colorStateList) {
        TextView textView = this.q;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private ObjectAnimator a(TextView textView, boolean z2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z2 ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(com.google.android.material.a.a.f6756a);
        return ofFloat;
    }

    private ObjectAnimator a(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.h, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(com.google.android.material.a.a.f6759d);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (q()) {
            ViewCompat.b(this.f6968c, ViewCompat.J(this.f6967b.getEditText()), 0, ViewCompat.I(this.f6967b.getEditText()), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(TextView textView, int i) {
        if (this.f6968c == null && this.e == null) {
            this.f6968c = new LinearLayout(this.f6966a);
            this.f6968c.setOrientation(0);
            this.f6967b.addView(this.f6968c, -1, -2);
            this.e = new FrameLayout(this.f6966a);
            this.f6968c.addView(this.e, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f6968c.addView(new Space(this.f6966a), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f6967b.getEditText() != null) {
                a();
            }
        }
        if (a(i)) {
            this.e.setVisibility(0);
            this.e.addView(textView);
            this.f++;
        } else {
            this.f6968c.addView(textView, i);
        }
        this.f6968c.setVisibility(0);
        this.f6969d++;
    }

    private void a(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z2) {
        if (this.l != z2) {
            b();
            if (z2) {
                this.m = new AppCompatTextView(this.f6966a);
                this.m.setId(R.id.textinput_error);
                Typeface typeface = this.s;
                if (typeface != null) {
                    this.m.setTypeface(typeface);
                }
                b(this.n);
                this.m.setVisibility(4);
                ViewCompat.k((View) this.m, 1);
                a(this.m, 0);
            } else {
                m();
                b(this.m, 0);
                this.m = null;
                this.f6967b.k();
                this.f6967b.l();
            }
            this.l = z2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Typeface typeface) {
        if (typeface != this.s) {
            this.s = typeface;
            a(this.m, typeface);
            a(this.q, typeface);
        }
    }

    private void a(@Nullable TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable ColorStateList colorStateList) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
