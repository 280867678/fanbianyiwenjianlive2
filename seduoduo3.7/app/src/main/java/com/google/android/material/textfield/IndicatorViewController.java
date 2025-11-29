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
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.resources.MaterialResources;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class IndicatorViewController {

    /* renamed from: a */
    public final Context f23756a;
    @NonNull

    /* renamed from: b */
    public final TextInputLayout f23757b;

    /* renamed from: c */
    public LinearLayout f23758c;

    /* renamed from: d */
    public int f23759d;

    /* renamed from: e */
    public FrameLayout f23760e;
    @Nullable

    /* renamed from: f */
    public Animator f23761f;

    /* renamed from: g */
    public final float f23762g;

    /* renamed from: h */
    public int f23763h;

    /* renamed from: i */
    public int f23764i;
    @Nullable

    /* renamed from: j */
    public CharSequence f23765j;

    /* renamed from: k */
    public boolean f23766k;
    @Nullable

    /* renamed from: l */
    public TextView f23767l;
    @Nullable

    /* renamed from: m */
    public CharSequence f23768m;

    /* renamed from: n */
    public int f23769n;
    @Nullable

    /* renamed from: o */
    public ColorStateList f23770o;

    /* renamed from: p */
    public CharSequence f23771p;

    /* renamed from: q */
    public boolean f23772q;
    @Nullable

    /* renamed from: r */
    public TextView f23773r;

    /* renamed from: s */
    public int f23774s;
    @Nullable

    /* renamed from: t */
    public ColorStateList f23775t;

    /* renamed from: u */
    public Typeface f23776u;

    public IndicatorViewController(@NonNull TextInputLayout textInputLayout) {
        this.f23756a = textInputLayout.getContext();
        this.f23757b = textInputLayout;
        this.f23762g = this.f23756a.getResources().getDimensionPixelSize(C3162R.dimen.design_textinput_caption_translate_y);
    }

    /* renamed from: b */
    public void m19649b(CharSequence charSequence) {
        m19647c();
        this.f23765j = charSequence;
        this.f23767l.setText(charSequence);
        if (this.f23763h != 1) {
            this.f23764i = 1;
        }
        m19669a(this.f23763h, this.f23764i, m19662a(this.f23767l, charSequence));
    }

    /* renamed from: c */
    public void m19645c(CharSequence charSequence) {
        m19647c();
        this.f23771p = charSequence;
        this.f23773r.setText(charSequence);
        if (this.f23763h != 2) {
            this.f23764i = 2;
        }
        m19669a(this.f23763h, this.f23764i, m19662a(this.f23773r, charSequence));
    }

    /* renamed from: c */
    public boolean m19646c(int i) {
        return i == 0 || i == 1;
    }

    /* renamed from: d */
    public boolean m19644d() {
        return m19652b(this.f23764i);
    }

    @Nullable
    /* renamed from: e */
    public CharSequence m19642e() {
        return this.f23768m;
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m19640f() {
        return this.f23765j;
    }

    @ColorInt
    /* renamed from: g */
    public int m19639g() {
        TextView textView = this.f23767l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    /* renamed from: h */
    public ColorStateList m19638h() {
        TextView textView = this.f23767l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* renamed from: i */
    public CharSequence m19637i() {
        return this.f23771p;
    }

    @ColorInt
    /* renamed from: j */
    public int m19636j() {
        TextView textView = this.f23773r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: k */
    public void m19635k() {
        this.f23765j = null;
        m19647c();
        if (this.f23763h == 1) {
            if (!this.f23772q || TextUtils.isEmpty(this.f23771p)) {
                this.f23764i = 0;
            } else {
                this.f23764i = 2;
            }
        }
        m19669a(this.f23763h, this.f23764i, m19662a(this.f23767l, (CharSequence) null));
    }

    /* renamed from: l */
    public void m19634l() {
        m19647c();
        if (this.f23763h == 2) {
            this.f23764i = 0;
        }
        m19669a(this.f23763h, this.f23764i, m19662a(this.f23773r, (CharSequence) null));
    }

    /* renamed from: m */
    public boolean m19633m() {
        return this.f23766k;
    }

    /* renamed from: n */
    public boolean m19632n() {
        return this.f23772q;
    }

    /* renamed from: d */
    public void m19643d(@StyleRes int i) {
        this.f23769n = i;
        TextView textView = this.f23767l;
        if (textView != null) {
            this.f23757b.m19586a(textView, i);
        }
    }

    /* renamed from: e */
    public void m19641e(@StyleRes int i) {
        this.f23774s = i;
        TextView textView = this.f23773r;
        if (textView != null) {
            TextViewCompat.m39178d(textView, i);
        }
    }

    /* renamed from: a */
    public final boolean m19662a(@Nullable TextView textView, @Nullable CharSequence charSequence) {
        return ViewCompat.m39666K(this.f23757b) && this.f23757b.isEnabled() && (this.f23764i != this.f23763h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: a */
    public final void m19669a(final int i, final int i2, boolean z) {
        if (i != i2) {
            if (z) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f23761f = animatorSet;
                ArrayList arrayList = new ArrayList();
                m19656a(arrayList, this.f23772q, this.f23773r, 2, i, i2);
                m19656a(arrayList, this.f23766k, this.f23767l, 1, i, i2);
                AnimatorSetCompat.m21827a(animatorSet, arrayList);
                final TextView a = m19671a(i);
                final TextView a2 = m19671a(i2);
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.IndicatorViewController.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        IndicatorViewController.this.f23763h = i2;
                        IndicatorViewController.this.f23761f = null;
                        TextView textView = a;
                        if (textView != null) {
                            textView.setVisibility(4);
                            if (i == 1 && IndicatorViewController.this.f23767l != null) {
                                IndicatorViewController.this.f23767l.setText((CharSequence) null);
                            }
                        }
                        TextView textView2 = a2;
                        if (textView2 != null) {
                            textView2.setTranslationY(0.0f);
                            a2.setAlpha(1.0f);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        TextView textView = a2;
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    }
                });
                animatorSet.start();
            } else {
                m19670a(i, i2);
            }
            this.f23757b.m19607N();
            this.f23757b.m19559d(z);
            this.f23757b.m19598W();
        }
    }

    /* renamed from: b */
    public final boolean m19653b() {
        return (this.f23758c == null || this.f23757b.getEditText() == null) ? false : true;
    }

    /* renamed from: c */
    public void m19647c() {
        Animator animator = this.f23761f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void m19650b(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f23758c != null) {
            if (!m19646c(i) || (frameLayout = this.f23760e) == null) {
                this.f23758c.removeView(textView);
            } else {
                frameLayout.removeView(textView);
            }
            this.f23759d--;
            m19666a(this.f23758c, this.f23759d);
        }
    }

    /* renamed from: b */
    public void m19648b(boolean z) {
        if (this.f23772q != z) {
            m19647c();
            if (z) {
                this.f23773r = new AppCompatTextView(this.f23756a);
                this.f23773r.setId(C3162R.C3166id.textinput_helper_text);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f23773r.setTextAlignment(5);
                }
                Typeface typeface = this.f23776u;
                if (typeface != null) {
                    this.f23773r.setTypeface(typeface);
                }
                this.f23773r.setVisibility(4);
                ViewCompat.m39604g(this.f23773r, 1);
                m19641e(this.f23774s);
                m19651b(this.f23775t);
                m19664a(this.f23773r, 1);
            } else {
                m19634l();
                m19650b(this.f23773r, 1);
                this.f23773r = null;
                this.f23757b.m19607N();
                this.f23757b.m19598W();
            }
            this.f23772q = z;
        }
    }

    /* renamed from: a */
    public final void m19670a(int i, int i2) {
        TextView a;
        TextView a2;
        if (i != i2) {
            if (!(i2 == 0 || (a2 = m19671a(i2)) == null)) {
                a2.setVisibility(0);
                a2.setAlpha(1.0f);
            }
            if (!(i == 0 || (a = m19671a(i)) == null)) {
                a.setVisibility(4);
                if (i == 1) {
                    a.setText((CharSequence) null);
                }
            }
            this.f23763h = i2;
        }
    }

    /* renamed from: a */
    public final void m19656a(@NonNull List<Animator> list, boolean z, @Nullable TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                list.add(m19661a(textView, i3 == i));
                if (i3 == i) {
                    list.add(m19665a(textView));
                }
            }
        }
    }

    /* renamed from: a */
    public final ObjectAnimator m19661a(TextView textView, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(AnimationUtils.f22132a);
        return ofFloat;
    }

    /* renamed from: a */
    public final ObjectAnimator m19665a(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f23762g, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(AnimationUtils.f22135d);
        return ofFloat;
    }

    /* renamed from: b */
    public final boolean m19652b(int i) {
        return i == 1 && this.f23767l != null && !TextUtils.isEmpty(this.f23765j);
    }

    /* renamed from: b */
    public void m19651b(@Nullable ColorStateList colorStateList) {
        this.f23775t = colorStateList;
        TextView textView = this.f23773r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Nullable
    /* renamed from: a */
    public final TextView m19671a(int i) {
        if (i == 1) {
            return this.f23767l;
        }
        if (i != 2) {
            return null;
        }
        return this.f23773r;
    }

    /* renamed from: a */
    public void m19672a() {
        if (m19653b()) {
            EditText editText = this.f23757b.getEditText();
            boolean a = MaterialResources.m20257a(this.f23756a);
            ViewCompat.m39623b(this.f23758c, m19654a(a, C3162R.dimen.material_helper_text_font_1_3_padding_horizontal, ViewCompat.m39585x(editText)), m19654a(a, C3162R.dimen.material_helper_text_font_1_3_padding_top, this.f23756a.getResources().getDimensionPixelSize(C3162R.dimen.material_helper_text_default_padding_top)), m19654a(a, C3162R.dimen.material_helper_text_font_1_3_padding_horizontal, ViewCompat.m39586w(editText)), 0);
        }
    }

    /* renamed from: a */
    public final int m19654a(boolean z, @DimenRes int i, int i2) {
        return z ? this.f23756a.getResources().getDimensionPixelSize(i) : i2;
    }

    /* renamed from: a */
    public void m19664a(TextView textView, int i) {
        if (this.f23758c == null && this.f23760e == null) {
            this.f23758c = new LinearLayout(this.f23756a);
            this.f23758c.setOrientation(0);
            this.f23757b.addView(this.f23758c, -1, -2);
            this.f23760e = new FrameLayout(this.f23756a);
            this.f23758c.addView(this.f23760e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f23757b.getEditText() != null) {
                m19672a();
            }
        }
        if (m19646c(i)) {
            this.f23760e.setVisibility(0);
            this.f23760e.addView(textView);
        } else {
            this.f23758c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f23758c.setVisibility(0);
        this.f23759d++;
    }

    /* renamed from: a */
    public final void m19666a(@NonNull ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m19655a(boolean z) {
        if (this.f23766k != z) {
            m19647c();
            if (z) {
                this.f23767l = new AppCompatTextView(this.f23756a);
                this.f23767l.setId(C3162R.C3166id.textinput_error);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f23767l.setTextAlignment(5);
                }
                Typeface typeface = this.f23776u;
                if (typeface != null) {
                    this.f23767l.setTypeface(typeface);
                }
                m19643d(this.f23769n);
                m19668a(this.f23770o);
                m19657a(this.f23768m);
                this.f23767l.setVisibility(4);
                ViewCompat.m39604g(this.f23767l, 1);
                m19664a(this.f23767l, 0);
            } else {
                m19635k();
                m19650b(this.f23767l, 0);
                this.f23767l = null;
                this.f23757b.m19607N();
                this.f23757b.m19598W();
            }
            this.f23766k = z;
        }
    }

    /* renamed from: a */
    public void m19667a(Typeface typeface) {
        if (typeface != this.f23776u) {
            this.f23776u = typeface;
            m19663a(this.f23767l, typeface);
            m19663a(this.f23773r, typeface);
        }
    }

    /* renamed from: a */
    public final void m19663a(@Nullable TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: a */
    public void m19668a(@Nullable ColorStateList colorStateList) {
        this.f23770o = colorStateList;
        TextView textView = this.f23767l;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    public void m19657a(@Nullable CharSequence charSequence) {
        this.f23768m = charSequence;
        TextView textView = this.f23767l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }
}
