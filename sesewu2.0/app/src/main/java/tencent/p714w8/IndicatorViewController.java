package tencent.p714w8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.w8.n */
/* loaded from: classes.dex */
public final class IndicatorViewController {

    /* renamed from: a */
    public final Context f23634a;

    /* renamed from: b */
    public final TextInputLayout f23635b;

    /* renamed from: c */
    public LinearLayout f23636c;

    /* renamed from: d */
    public int f23637d;

    /* renamed from: e */
    public FrameLayout f23638e;

    /* renamed from: f */
    public Animator f23639f;

    /* renamed from: g */
    public final float f23640g;

    /* renamed from: h */
    public int f23641h;

    /* renamed from: i */
    public int f23642i;

    /* renamed from: j */
    public CharSequence f23643j;

    /* renamed from: k */
    public boolean f23644k;

    /* renamed from: l */
    public TextView f23645l;

    /* renamed from: m */
    public CharSequence f23646m;

    /* renamed from: n */
    public int f23647n;

    /* renamed from: o */
    public ColorStateList f23648o;

    /* renamed from: p */
    public CharSequence f23649p;

    /* renamed from: q */
    public boolean f23650q;

    /* renamed from: r */
    public TextView f23651r;

    /* renamed from: s */
    public int f23652s;

    /* renamed from: t */
    public ColorStateList f23653t;

    /* renamed from: u */
    public Typeface f23654u;

    /* compiled from: IndicatorViewController.java */
    /* renamed from: tencent.w8.n$a */
    /* loaded from: classes.dex */
    public class C6178a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f23655a;

        /* renamed from: b */
        public final /* synthetic */ TextView f23656b;

        /* renamed from: c */
        public final /* synthetic */ int f23657c;

        /* renamed from: d */
        public final /* synthetic */ TextView f23658d;

        public C6178a(int i, TextView textView, int i2, TextView textView2) {
            this.f23655a = i;
            this.f23656b = textView;
            this.f23657c = i2;
            this.f23658d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            IndicatorViewController nVar = IndicatorViewController.this;
            nVar.f23641h = this.f23655a;
            nVar.f23639f = null;
            TextView textView2 = this.f23656b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f23657c == 1 && (textView = IndicatorViewController.this.f23645l) != null) {
                    textView.setText((CharSequence) null);
                }
            }
            TextView textView3 = this.f23658d;
            if (textView3 != null) {
                textView3.setTranslationY(0.0f);
                this.f23658d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f23658d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public IndicatorViewController(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f23634a = context;
        this.f23635b = textInputLayout;
        this.f23640g = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    /* renamed from: a */
    public void m1816a(TextView textView, int i) {
        if (this.f23636c == null && this.f23638e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f23634a);
            this.f23636c = linearLayout;
            linearLayout.setOrientation(0);
            this.f23635b.addView(this.f23636c, -1, -2);
            this.f23638e = new FrameLayout(this.f23634a);
            this.f23636c.addView(this.f23638e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f23635b.getEditText() != null) {
                m1815b();
            }
        }
        if (i == 0 || i == 1) {
            this.f23638e.setVisibility(0);
            this.f23638e.addView(textView);
        } else {
            this.f23636c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f23636c.setVisibility(0);
        this.f23637d++;
    }

    /* renamed from: b */
    public void m1815b() {
        if ((this.f23636c == null || this.f23635b.getEditText() == null) ? false : true) {
            EditText editText = this.f23635b.getEditText();
            boolean a0 = AnimatorSetCompat.m2353a0(this.f23634a);
            LinearLayout linearLayout = this.f23636c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            linearLayout.setPaddingRelative(m1809h(a0, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingStart()), m1809h(a0, R.dimen.material_helper_text_font_1_3_padding_top, this.f23634a.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top)), m1809h(a0, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingEnd()), 0);
        }
    }

    /* renamed from: c */
    public void m1814c() {
        Animator animator = this.f23639f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: d */
    public final void m1813d(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, i3 == i ? 1.0f : 0.0f);
                ofFloat.setDuration(167L);
                ofFloat.setInterpolator(AnimationUtils.f22475a);
                list.add(ofFloat);
                if (i3 == i) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f23640g, 0.0f);
                    ofFloat2.setDuration(217L);
                    ofFloat2.setInterpolator(AnimationUtils.f22478d);
                    list.add(ofFloat2);
                }
            }
        }
    }

    /* renamed from: e */
    public boolean m1812e() {
        return this.f23642i == 1 && this.f23645l != null && !TextUtils.isEmpty(this.f23643j);
    }

    /* renamed from: f */
    public final TextView m1811f(int i) {
        if (i == 1) {
            return this.f23645l;
        }
        if (i != 2) {
            return null;
        }
        return this.f23651r;
    }

    /* renamed from: g */
    public int m1810g() {
        TextView textView = this.f23645l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: h */
    public final int m1809h(boolean z, int i, int i2) {
        return z ? this.f23634a.getResources().getDimensionPixelSize(i) : i2;
    }

    /* renamed from: i */
    public void m1808i() {
        this.f23643j = null;
        m1814c();
        if (this.f23641h == 1) {
            if (!this.f23650q || TextUtils.isEmpty(this.f23649p)) {
                this.f23642i = 0;
            } else {
                this.f23642i = 2;
            }
        }
        m1805l(this.f23641h, this.f23642i, m1806k(this.f23645l, null));
    }

    /* renamed from: j */
    public void m1807j(TextView textView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f23636c;
        if (linearLayout != null) {
            if (!(i == 0 || i == 1) || (frameLayout = this.f23638e) == null) {
                linearLayout.removeView(textView);
            } else {
                frameLayout.removeView(textView);
            }
            int i2 = this.f23637d - 1;
            this.f23637d = i2;
            LinearLayout linearLayout2 = this.f23636c;
            if (i2 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    /* renamed from: k */
    public final boolean m1806k(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f23635b;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return textInputLayout.isLaidOut() && this.f23635b.isEnabled() && (this.f23642i != this.f23641h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: l */
    public final void m1805l(int i, int i2, boolean z) {
        TextView f;
        TextView f2;
        if (i != i2) {
            if (z) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f23639f = animatorSet;
                ArrayList arrayList = new ArrayList();
                m1813d(arrayList, this.f23650q, this.f23651r, 2, i, i2);
                m1813d(arrayList, this.f23644k, this.f23645l, 1, i, i2);
                AnimatorSetCompat.m2333k0(animatorSet, arrayList);
                animatorSet.addListener(new C6178a(i2, m1811f(i), i, m1811f(i2)));
                animatorSet.start();
            } else if (i != i2) {
                if (!(i2 == 0 || (f2 = m1811f(i2)) == null)) {
                    f2.setVisibility(0);
                    f2.setAlpha(1.0f);
                }
                if (!(i == 0 || (f = m1811f(i)) == null)) {
                    f.setVisibility(4);
                    if (i == 1) {
                        f.setText((CharSequence) null);
                    }
                }
                this.f23641h = i2;
            }
            this.f23635b.m11666w();
            this.f23635b.m11664y(z, false);
            this.f23635b.m11689F();
        }
    }
}
