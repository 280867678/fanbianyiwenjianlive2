package b.b.a.a.b0;

import a.h.j.m;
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
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2006a;

    /* renamed from: b  reason: collision with root package name */
    public final TextInputLayout f2007b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f2008c;

    /* renamed from: d  reason: collision with root package name */
    public int f2009d;

    /* renamed from: e  reason: collision with root package name */
    public FrameLayout f2010e;

    /* renamed from: f  reason: collision with root package name */
    public int f2011f;

    /* renamed from: g  reason: collision with root package name */
    public Animator f2012g;
    public final float h;
    public int i;
    public int j;
    public CharSequence k;
    public boolean l;
    public TextView m;
    public CharSequence n;
    public int o;
    public ColorStateList p;
    public CharSequence q;
    public boolean r;
    public TextView s;
    public int t;
    public ColorStateList u;
    public Typeface v;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f2013a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TextView f2014b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2015c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ TextView f2016d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.f2013a = i;
            this.f2014b = textView;
            this.f2015c = i2;
            this.f2016d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            n nVar = n.this;
            nVar.i = this.f2013a;
            nVar.f2012g = null;
            TextView textView2 = this.f2014b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f2015c == 1 && (textView = n.this.m) != null) {
                    textView.setText((CharSequence) null);
                }
            }
            TextView textView3 = this.f2016d;
            if (textView3 != null) {
                textView3.setTranslationY(0.0f);
                this.f2016d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f2016d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public n(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f2006a = context;
        this.f2007b = textInputLayout;
        this.h = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public void a(TextView textView, int i) {
        if (this.f2008c == null && this.f2010e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f2006a);
            this.f2008c = linearLayout;
            linearLayout.setOrientation(0);
            this.f2007b.addView(this.f2008c, -1, -2);
            this.f2010e = new FrameLayout(this.f2006a);
            this.f2008c.addView(this.f2010e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f2007b.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.f2010e.setVisibility(0);
            this.f2010e.addView(textView);
            this.f2011f++;
        } else {
            this.f2008c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f2008c.setVisibility(0);
        this.f2009d++;
    }

    public void b() {
        if ((this.f2008c == null || this.f2007b.getEditText() == null) ? false : true) {
            LinearLayout linearLayout = this.f2008c;
            EditText editText = this.f2007b.getEditText();
            WeakHashMap<View, String> weakHashMap = m.f910a;
            linearLayout.setPaddingRelative(editText.getPaddingStart(), 0, this.f2007b.getEditText().getPaddingEnd(), 0);
        }
    }

    public void c() {
        Animator animator = this.f2012g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, i3 == i ? 1.0f : 0.0f);
                ofFloat.setDuration(167L);
                ofFloat.setInterpolator(b.b.a.a.c.a.f2029a);
                list.add(ofFloat);
                if (i3 == i) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.h, 0.0f);
                    ofFloat2.setDuration(217L);
                    ofFloat2.setInterpolator(b.b.a.a.c.a.f2032d);
                    list.add(ofFloat2);
                }
            }
        }
    }

    public boolean e() {
        return this.j == 1 && this.m != null && !TextUtils.isEmpty(this.k);
    }

    public final TextView f(int i) {
        if (i == 1) {
            return this.m;
        }
        if (i != 2) {
            return null;
        }
        return this.s;
    }

    public int g() {
        TextView textView = this.m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public void h() {
        this.k = null;
        c();
        if (this.i == 1) {
            this.j = (!this.r || TextUtils.isEmpty(this.q)) ? 0 : 2;
        }
        k(this.i, this.j, j(this.m, null));
    }

    public void i(TextView textView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f2008c;
        if (linearLayout != null) {
            if (!(i == 0 || i == 1) || (frameLayout = this.f2010e) == null) {
                linearLayout.removeView(textView);
            } else {
                int i2 = this.f2011f - 1;
                this.f2011f = i2;
                if (i2 == 0) {
                    frameLayout.setVisibility(8);
                }
                this.f2010e.removeView(textView);
            }
            int i3 = this.f2009d - 1;
            this.f2009d = i3;
            LinearLayout linearLayout2 = this.f2008c;
            if (i3 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public final boolean j(TextView textView, CharSequence charSequence) {
        return m.m(this.f2007b) && this.f2007b.isEnabled() && (this.j != this.i || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    public final void k(int i, int i2, boolean z) {
        TextView f2;
        TextView f3;
        if (i != i2) {
            if (z) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f2012g = animatorSet;
                ArrayList arrayList = new ArrayList();
                d(arrayList, this.r, this.s, 2, i, i2);
                d(arrayList, this.l, this.m, 1, i, i2);
                b.b.a.a.a.J(animatorSet, arrayList);
                animatorSet.addListener(new a(i2, f(i), i, f(i2)));
                animatorSet.start();
            } else if (i != i2) {
                if (!(i2 == 0 || (f3 = f(i2)) == null)) {
                    f3.setVisibility(0);
                    f3.setAlpha(1.0f);
                }
                if (!(i == 0 || (f2 = f(i)) == null)) {
                    f2.setVisibility(4);
                    if (i == 1) {
                        f2.setText((CharSequence) null);
                    }
                }
                this.i = i2;
            }
            this.f2007b.v();
            this.f2007b.y(z, false);
            this.f2007b.F();
        }
    }
}
