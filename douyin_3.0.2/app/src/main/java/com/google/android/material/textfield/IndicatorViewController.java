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
import com.google.android.material.C3846R;
import com.google.android.material.p202a.AnimatorSetCompat;
import com.google.android.material.p202a.C3850a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.b */
/* loaded from: classes.dex */
public final class IndicatorViewController {

    /* renamed from: a */
    static final int f22771a = 0;

    /* renamed from: b */
    static final int f22772b = 1;

    /* renamed from: c */
    static final int f22773c = 2;

    /* renamed from: d */
    private static final int f22774d = 217;

    /* renamed from: e */
    private static final int f22775e = 167;

    /* renamed from: f */
    private static final int f22776f = 0;

    /* renamed from: g */
    private static final int f22777g = 1;

    /* renamed from: h */
    private static final int f22778h = 2;

    /* renamed from: A */
    private Typeface f22779A;

    /* renamed from: i */
    private final Context f22780i;

    /* renamed from: j */
    private final TextInputLayout f22781j;

    /* renamed from: k */
    private LinearLayout f22782k;

    /* renamed from: l */
    private int f22783l;

    /* renamed from: m */
    private FrameLayout f22784m;

    /* renamed from: n */
    private int f22785n;
    @Nullable

    /* renamed from: o */
    private Animator f22786o;

    /* renamed from: p */
    private final float f22787p;

    /* renamed from: q */
    private int f22788q;

    /* renamed from: r */
    private int f22789r;

    /* renamed from: s */
    private CharSequence f22790s;

    /* renamed from: t */
    private boolean f22791t;

    /* renamed from: u */
    private TextView f22792u;

    /* renamed from: v */
    private int f22793v;

    /* renamed from: w */
    private CharSequence f22794w;

    /* renamed from: x */
    private boolean f22795x;

    /* renamed from: y */
    private TextView f22796y;

    /* renamed from: z */
    private int f22797z;

    /* renamed from: a */
    boolean m14379a(int i) {
        return i == 0 || i == 1;
    }

    public IndicatorViewController(TextInputLayout textInputLayout) {
        this.f22780i = textInputLayout.getContext();
        this.f22781j = textInputLayout;
        this.f22787p = this.f22780i.getResources().getDimensionPixelSize(C3846R.dimen.design_textinput_caption_translate_y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14365a(CharSequence charSequence) {
        m14356c();
        this.f22794w = charSequence;
        this.f22796y.setText(charSequence);
        if (this.f22788q != 2) {
            this.f22789r = 2;
        }
        m14377a(this.f22788q, this.f22789r, m14370a(this.f22796y, charSequence));
    }

    /* renamed from: a */
    void m14380a() {
        m14356c();
        if (this.f22788q == 2) {
            this.f22789r = 0;
        }
        m14377a(this.f22788q, this.f22789r, m14370a(this.f22796y, (CharSequence) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14358b(CharSequence charSequence) {
        m14356c();
        this.f22790s = charSequence;
        this.f22792u.setText(charSequence);
        if (this.f22788q != 1) {
            this.f22789r = 1;
        }
        m14377a(this.f22788q, this.f22789r, m14370a(this.f22792u, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14362b() {
        this.f22790s = null;
        m14356c();
        if (this.f22788q == 1) {
            if (!this.f22795x || TextUtils.isEmpty(this.f22794w)) {
                this.f22789r = 0;
            } else {
                this.f22789r = 2;
            }
        }
        m14377a(this.f22788q, this.f22789r, m14370a(this.f22792u, (CharSequence) null));
    }

    /* renamed from: a */
    private boolean m14370a(TextView textView, @Nullable CharSequence charSequence) {
        return ViewCompat.m35274ae(this.f22781j) && this.f22781j.isEnabled() && (this.f22789r != this.f22788q || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: a */
    private void m14377a(final int i, final int i2, boolean z) {
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f22786o = animatorSet;
            ArrayList arrayList = new ArrayList();
            m14364a(arrayList, this.f22795x, this.f22796y, 2, i, i2);
            m14364a(arrayList, this.f22791t, this.f22792u, 1, i, i2);
            AnimatorSetCompat.m15523a(animatorSet, arrayList);
            final TextView d = m14353d(i);
            final TextView d2 = m14353d(i2);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.b.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    IndicatorViewController.this.f22788q = i2;
                    IndicatorViewController.this.f22786o = null;
                    TextView textView = d;
                    if (textView != null) {
                        textView.setVisibility(4);
                        if (i == 1 && IndicatorViewController.this.f22792u != null) {
                            IndicatorViewController.this.f22792u.setText((CharSequence) null);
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
            m14378a(i, i2);
        }
        this.f22781j.m14413f();
        this.f22781j.m14422a(z);
        this.f22781j.m14409j();
    }

    /* renamed from: a */
    private void m14378a(int i, int i2) {
        TextView d;
        TextView d2;
        if (i != i2) {
            if (!(i2 == 0 || (d2 = m14353d(i2)) == null)) {
                d2.setVisibility(0);
                d2.setAlpha(1.0f);
            }
            if (!(i == 0 || (d = m14353d(i)) == null)) {
                d.setVisibility(4);
                if (i == 1) {
                    d.setText((CharSequence) null);
                }
            }
            this.f22788q = i2;
        }
    }

    /* renamed from: a */
    private void m14364a(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                list.add(m14369a(textView, i3 == i));
                if (i3 == i) {
                    list.add(m14373a(textView));
                }
            }
        }
    }

    /* renamed from: a */
    private ObjectAnimator m14369a(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(C3850a.f21677a);
        return ofFloat;
    }

    /* renamed from: a */
    private ObjectAnimator m14373a(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f22787p, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(C3850a.f21680d);
        return ofFloat;
    }

    /* renamed from: c */
    void m14356c() {
        Animator animator = this.f22786o;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Nullable
    /* renamed from: d */
    private TextView m14353d(int i) {
        switch (i) {
            case 1:
                return this.f22792u;
            case 2:
                return this.f22796y;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14354d() {
        if (m14338q()) {
            ViewCompat.m35248b(this.f22782k, ViewCompat.m35179w(this.f22781j.getEditText()), 0, ViewCompat.m35178x(this.f22781j.getEditText()), 0);
        }
    }

    /* renamed from: q */
    private boolean m14338q() {
        return (this.f22782k == null || this.f22781j.getEditText() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14372a(TextView textView, int i) {
        if (this.f22782k == null && this.f22784m == null) {
            this.f22782k = new LinearLayout(this.f22780i);
            this.f22782k.setOrientation(0);
            this.f22781j.addView(this.f22782k, -1, -2);
            this.f22784m = new FrameLayout(this.f22780i);
            this.f22782k.addView(this.f22784m, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f22782k.addView(new Space(this.f22780i), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f22781j.getEditText() != null) {
                m14354d();
            }
        }
        if (m14379a(i)) {
            this.f22784m.setVisibility(0);
            this.f22784m.addView(textView);
            this.f22785n++;
        } else {
            this.f22782k.addView(textView, i);
        }
        this.f22782k.setVisibility(0);
        this.f22783l++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14359b(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f22782k != null) {
            if (!m14379a(i) || (frameLayout = this.f22784m) == null) {
                this.f22782k.removeView(textView);
            } else {
                this.f22785n--;
                m14374a(frameLayout, this.f22785n);
                this.f22784m.removeView(textView);
            }
            this.f22783l--;
            m14374a(this.f22782k, this.f22783l);
        }
    }

    /* renamed from: a */
    private void m14374a(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14363a(boolean z) {
        if (this.f22791t != z) {
            m14356c();
            if (z) {
                this.f22792u = new AppCompatTextView(this.f22780i);
                this.f22792u.setId(C3846R.C3848id.textinput_error);
                Typeface typeface = this.f22779A;
                if (typeface != null) {
                    this.f22792u.setTypeface(typeface);
                }
                m14361b(this.f22793v);
                this.f22792u.setVisibility(4);
                ViewCompat.m35207j((View) this.f22792u, 1);
                m14372a(this.f22792u, 0);
            } else {
                m14362b();
                m14359b(this.f22792u, 0);
                this.f22792u = null;
                this.f22781j.m14413f();
                this.f22781j.m14409j();
            }
            this.f22791t = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m14352e() {
        return this.f22791t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m14350f() {
        return this.f22795x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14357b(boolean z) {
        if (this.f22795x != z) {
            m14356c();
            if (z) {
                this.f22796y = new AppCompatTextView(this.f22780i);
                this.f22796y.setId(C3846R.C3848id.textinput_helper_text);
                Typeface typeface = this.f22779A;
                if (typeface != null) {
                    this.f22796y.setTypeface(typeface);
                }
                this.f22796y.setVisibility(4);
                ViewCompat.m35207j((View) this.f22796y, 1);
                m14355c(this.f22797z);
                m14372a(this.f22796y, 1);
            } else {
                m14380a();
                m14359b(this.f22796y, 1);
                this.f22796y = null;
                this.f22781j.m14413f();
                this.f22781j.m14409j();
            }
            this.f22795x = z;
        }
    }

    /* renamed from: g */
    boolean m14348g() {
        return m14351e(this.f22788q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m14347h() {
        return m14351e(this.f22789r);
    }

    /* renamed from: e */
    private boolean m14351e(int i) {
        return i == 1 && this.f22792u != null && !TextUtils.isEmpty(this.f22790s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m14346i() {
        return m14349f(this.f22788q);
    }

    /* renamed from: j */
    boolean m14345j() {
        return m14349f(this.f22789r);
    }

    /* renamed from: f */
    private boolean m14349f(int i) {
        return i == 2 && this.f22796y != null && !TextUtils.isEmpty(this.f22794w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public CharSequence m14344k() {
        return this.f22790s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public CharSequence m14343l() {
        return this.f22794w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14375a(Typeface typeface) {
        if (typeface != this.f22779A) {
            this.f22779A = typeface;
            m14371a(this.f22792u, typeface);
            m14371a(this.f22796y, typeface);
        }
    }

    /* renamed from: a */
    private void m14371a(@Nullable TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: m */
    public int m14342m() {
        TextView textView = this.f22792u;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: n */
    public ColorStateList m14341n() {
        TextView textView = this.f22792u;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14376a(@Nullable ColorStateList colorStateList) {
        TextView textView = this.f22792u;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14361b(@StyleRes int i) {
        this.f22793v = i;
        TextView textView = this.f22792u;
        if (textView != null) {
            this.f22781j.m14424a(textView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: o */
    public int m14340o() {
        TextView textView = this.f22796y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    /* renamed from: p */
    ColorStateList m14339p() {
        TextView textView = this.f22796y;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14360b(@Nullable ColorStateList colorStateList) {
        TextView textView = this.f22796y;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m14355c(@StyleRes int i) {
        this.f22797z = i;
        TextView textView = this.f22796y;
        if (textView != null) {
            TextViewCompat.m34561a(textView, i);
        }
    }
}
