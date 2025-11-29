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
import com.google.android.material.C4209R;
import com.google.android.material.p222a.AnimatorSetCompat;
import com.google.android.material.p222a.C4213a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.b */
/* loaded from: classes2.dex */
public final class IndicatorViewController {

    /* renamed from: a */
    static final int f24797a = 0;

    /* renamed from: b */
    static final int f24798b = 1;

    /* renamed from: c */
    static final int f24799c = 2;

    /* renamed from: d */
    private static final int f24800d = 217;

    /* renamed from: e */
    private static final int f24801e = 167;

    /* renamed from: f */
    private static final int f24802f = 0;

    /* renamed from: g */
    private static final int f24803g = 1;

    /* renamed from: h */
    private static final int f24804h = 2;

    /* renamed from: A */
    private Typeface f24805A;

    /* renamed from: i */
    private final Context f24806i;

    /* renamed from: j */
    private final TextInputLayout f24807j;

    /* renamed from: k */
    private LinearLayout f24808k;

    /* renamed from: l */
    private int f24809l;

    /* renamed from: m */
    private FrameLayout f24810m;

    /* renamed from: n */
    private int f24811n;
    @Nullable

    /* renamed from: o */
    private Animator f24812o;

    /* renamed from: p */
    private final float f24813p;

    /* renamed from: q */
    private int f24814q;

    /* renamed from: r */
    private int f24815r;

    /* renamed from: s */
    private CharSequence f24816s;

    /* renamed from: t */
    private boolean f24817t;

    /* renamed from: u */
    private TextView f24818u;

    /* renamed from: v */
    private int f24819v;

    /* renamed from: w */
    private CharSequence f24820w;

    /* renamed from: x */
    private boolean f24821x;

    /* renamed from: y */
    private TextView f24822y;

    /* renamed from: z */
    private int f24823z;

    /* renamed from: a */
    boolean m16964a(int i) {
        return i == 0 || i == 1;
    }

    public IndicatorViewController(TextInputLayout textInputLayout) {
        this.f24806i = textInputLayout.getContext();
        this.f24807j = textInputLayout;
        this.f24813p = this.f24806i.getResources().getDimensionPixelSize(C4209R.dimen.design_textinput_caption_translate_y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16950a(CharSequence charSequence) {
        m16941c();
        this.f24820w = charSequence;
        this.f24822y.setText(charSequence);
        if (this.f24814q != 2) {
            this.f24815r = 2;
        }
        m16962a(this.f24814q, this.f24815r, m16955a(this.f24822y, charSequence));
    }

    /* renamed from: a */
    void m16965a() {
        m16941c();
        if (this.f24814q == 2) {
            this.f24815r = 0;
        }
        m16962a(this.f24814q, this.f24815r, m16955a(this.f24822y, (CharSequence) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16943b(CharSequence charSequence) {
        m16941c();
        this.f24816s = charSequence;
        this.f24818u.setText(charSequence);
        if (this.f24814q != 1) {
            this.f24815r = 1;
        }
        m16962a(this.f24814q, this.f24815r, m16955a(this.f24818u, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16947b() {
        this.f24816s = null;
        m16941c();
        if (this.f24814q == 1) {
            if (!this.f24821x || TextUtils.isEmpty(this.f24820w)) {
                this.f24815r = 0;
            } else {
                this.f24815r = 2;
            }
        }
        m16962a(this.f24814q, this.f24815r, m16955a(this.f24818u, (CharSequence) null));
    }

    /* renamed from: a */
    private boolean m16955a(TextView textView, @Nullable CharSequence charSequence) {
        return ViewCompat.m39035ag(this.f24807j) && this.f24807j.isEnabled() && (this.f24815r != this.f24814q || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: a */
    private void m16962a(final int i, final int i2, boolean z) {
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f24812o = animatorSet;
            ArrayList arrayList = new ArrayList();
            m16949a(arrayList, this.f24821x, this.f24822y, 2, i, i2);
            m16949a(arrayList, this.f24817t, this.f24818u, 1, i, i2);
            AnimatorSetCompat.m18108a(animatorSet, arrayList);
            final TextView d = m16938d(i);
            final TextView d2 = m16938d(i2);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.b.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    IndicatorViewController.this.f24814q = i2;
                    IndicatorViewController.this.f24812o = null;
                    TextView textView = d;
                    if (textView != null) {
                        textView.setVisibility(4);
                        if (i == 1 && IndicatorViewController.this.f24818u != null) {
                            IndicatorViewController.this.f24818u.setText((CharSequence) null);
                        }
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    TextView textView = d2;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                }
            });
            animatorSet.start();
        } else {
            m16963a(i, i2);
        }
        this.f24807j.m16998f();
        this.f24807j.m17007a(z);
        this.f24807j.m16994j();
    }

    /* renamed from: a */
    private void m16963a(int i, int i2) {
        TextView d;
        TextView d2;
        if (i != i2) {
            if (!(i2 == 0 || (d2 = m16938d(i2)) == null)) {
                d2.setVisibility(0);
                d2.setAlpha(1.0f);
            }
            if (!(i == 0 || (d = m16938d(i)) == null)) {
                d.setVisibility(4);
                if (i == 1) {
                    d.setText((CharSequence) null);
                }
            }
            this.f24814q = i2;
        }
    }

    /* renamed from: a */
    private void m16949a(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                list.add(m16954a(textView, i3 == i));
                if (i3 == i) {
                    list.add(m16958a(textView));
                }
            }
        }
    }

    /* renamed from: a */
    private ObjectAnimator m16954a(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(C4213a.f23703a);
        return ofFloat;
    }

    /* renamed from: a */
    private ObjectAnimator m16958a(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f24813p, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(C4213a.f23706d);
        return ofFloat;
    }

    /* renamed from: c */
    void m16941c() {
        Animator animator = this.f24812o;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Nullable
    /* renamed from: d */
    private TextView m16938d(int i) {
        switch (i) {
            case 1:
                return this.f24818u;
            case 2:
                return this.f24822y;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m16939d() {
        if (m16923q()) {
            ViewCompat.m39010b(this.f24808k, ViewCompat.m38941w(this.f24807j.getEditText()), 0, ViewCompat.m38940x(this.f24807j.getEditText()), 0);
        }
    }

    /* renamed from: q */
    private boolean m16923q() {
        return (this.f24808k == null || this.f24807j.getEditText() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16957a(TextView textView, int i) {
        if (this.f24808k == null && this.f24810m == null) {
            this.f24808k = new LinearLayout(this.f24806i);
            this.f24808k.setOrientation(0);
            this.f24807j.addView(this.f24808k, -1, -2);
            this.f24810m = new FrameLayout(this.f24806i);
            this.f24808k.addView(this.f24810m, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f24808k.addView(new Space(this.f24806i), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f24807j.getEditText() != null) {
                m16939d();
            }
        }
        if (m16964a(i)) {
            this.f24810m.setVisibility(0);
            this.f24810m.addView(textView);
            this.f24811n++;
        } else {
            this.f24808k.addView(textView, i);
        }
        this.f24808k.setVisibility(0);
        this.f24809l++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16944b(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f24808k != null) {
            if (!m16964a(i) || (frameLayout = this.f24810m) == null) {
                this.f24808k.removeView(textView);
            } else {
                this.f24811n--;
                m16959a(frameLayout, this.f24811n);
                this.f24810m.removeView(textView);
            }
            this.f24809l--;
            m16959a(this.f24808k, this.f24809l);
        }
    }

    /* renamed from: a */
    private void m16959a(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16948a(boolean z) {
        if (this.f24817t != z) {
            m16941c();
            if (z) {
                this.f24818u = new AppCompatTextView(this.f24806i);
                this.f24818u.setId(C4209R.C4211id.textinput_error);
                Typeface typeface = this.f24805A;
                if (typeface != null) {
                    this.f24818u.setTypeface(typeface);
                }
                m16946b(this.f24819v);
                this.f24818u.setVisibility(4);
                ViewCompat.m38969j((View) this.f24818u, 1);
                m16957a(this.f24818u, 0);
            } else {
                m16947b();
                m16944b(this.f24818u, 0);
                this.f24818u = null;
                this.f24807j.m16998f();
                this.f24807j.m16994j();
            }
            this.f24817t = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m16937e() {
        return this.f24817t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m16935f() {
        return this.f24821x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16942b(boolean z) {
        if (this.f24821x != z) {
            m16941c();
            if (z) {
                this.f24822y = new AppCompatTextView(this.f24806i);
                this.f24822y.setId(C4209R.C4211id.textinput_helper_text);
                Typeface typeface = this.f24805A;
                if (typeface != null) {
                    this.f24822y.setTypeface(typeface);
                }
                this.f24822y.setVisibility(4);
                ViewCompat.m38969j((View) this.f24822y, 1);
                m16940c(this.f24823z);
                m16957a(this.f24822y, 1);
            } else {
                m16965a();
                m16944b(this.f24822y, 1);
                this.f24822y = null;
                this.f24807j.m16998f();
                this.f24807j.m16994j();
            }
            this.f24821x = z;
        }
    }

    /* renamed from: g */
    boolean m16933g() {
        return m16936e(this.f24814q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m16932h() {
        return m16936e(this.f24815r);
    }

    /* renamed from: e */
    private boolean m16936e(int i) {
        return i == 1 && this.f24818u != null && !TextUtils.isEmpty(this.f24816s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m16931i() {
        return m16934f(this.f24814q);
    }

    /* renamed from: j */
    boolean m16930j() {
        return m16934f(this.f24815r);
    }

    /* renamed from: f */
    private boolean m16934f(int i) {
        return i == 2 && this.f24822y != null && !TextUtils.isEmpty(this.f24820w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public CharSequence m16929k() {
        return this.f24816s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public CharSequence m16928l() {
        return this.f24820w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16960a(Typeface typeface) {
        if (typeface != this.f24805A) {
            this.f24805A = typeface;
            m16956a(this.f24818u, typeface);
            m16956a(this.f24822y, typeface);
        }
    }

    /* renamed from: a */
    private void m16956a(@Nullable TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: m */
    public int m16927m() {
        TextView textView = this.f24818u;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: n */
    public ColorStateList m16926n() {
        TextView textView = this.f24818u;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16961a(@Nullable ColorStateList colorStateList) {
        TextView textView = this.f24818u;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16946b(@StyleRes int i) {
        this.f24819v = i;
        TextView textView = this.f24818u;
        if (textView != null) {
            this.f24807j.m17009a(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: o */
    public int m16925o() {
        TextView textView = this.f24822y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    /* renamed from: p */
    ColorStateList m16924p() {
        TextView textView = this.f24822y;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16945b(@Nullable ColorStateList colorStateList) {
        TextView textView = this.f24822y;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m16940c(@StyleRes int i) {
        this.f24823z = i;
        TextView textView = this.f24822y;
        if (textView != null) {
            TextViewCompat.m38265a(textView, i);
        }
    }
}
