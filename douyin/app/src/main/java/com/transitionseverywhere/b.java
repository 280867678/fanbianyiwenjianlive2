package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.transitionseverywhere.Transition;
import java.util.Map;

/* compiled from: ChangeText.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class b extends Transition {
    private static final String l1 = "TextChange";
    private static final String p1 = "android:textchange:textColor";
    public static final int q1 = 0;
    public static final int r1 = 1;
    public static final int s1 = 2;
    public static final int t1 = 3;
    private int k1 = 0;
    private static final String m1 = "android:textchange:text";
    private static final String n1 = "android:textchange:textSelectionStart";
    private static final String o1 = "android:textchange:textSelectionEnd";
    private static final String[] u1 = {m1, n1, o1};

    /* compiled from: ChangeText.java */
    /* loaded from: classes2.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ CharSequence o0;
        final /* synthetic */ TextView p0;
        final /* synthetic */ CharSequence q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;

        a(CharSequence charSequence, TextView textView, CharSequence charSequence2, int i, int i2) {
            this.o0 = charSequence;
            this.p0 = textView;
            this.q0 = charSequence2;
            this.r0 = i;
            this.s0 = i2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.o0.equals(this.p0.getText())) {
                this.p0.setText(this.q0);
                TextView textView = this.p0;
                if (textView instanceof EditText) {
                    b.this.a((EditText) textView, this.r0, this.s0);
                }
            }
        }
    }

    /* compiled from: ChangeText.java */
    /* renamed from: com.transitionseverywhere.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0361b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ TextView o0;
        final /* synthetic */ int p0;

        C0361b(TextView textView, int i) {
            this.o0 = textView;
            this.p0 = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            TextView textView = this.o0;
            int i = this.p0;
            textView.setTextColor((intValue << 24) | (16711680 & i) | (65280 & i) | (i & 255));
        }
    }

    /* compiled from: ChangeText.java */
    /* loaded from: classes2.dex */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ CharSequence o0;
        final /* synthetic */ TextView p0;
        final /* synthetic */ CharSequence q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;
        final /* synthetic */ int t0;

        c(CharSequence charSequence, TextView textView, CharSequence charSequence2, int i, int i2, int i3) {
            this.o0 = charSequence;
            this.p0 = textView;
            this.q0 = charSequence2;
            this.r0 = i;
            this.s0 = i2;
            this.t0 = i3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.o0.equals(this.p0.getText())) {
                this.p0.setText(this.q0);
                TextView textView = this.p0;
                if (textView instanceof EditText) {
                    b.this.a((EditText) textView, this.r0, this.s0);
                }
            }
            this.p0.setTextColor(this.t0);
        }
    }

    /* compiled from: ChangeText.java */
    /* loaded from: classes2.dex */
    class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ TextView o0;
        final /* synthetic */ int p0;

        d(TextView textView, int i) {
            this.o0 = textView;
            this.p0 = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.o0.setTextColor((((Integer) valueAnimator.getAnimatedValue()).intValue() << 24) | (Color.red(this.p0) << 16) | (Color.green(this.p0) << 8) | Color.red(this.p0));
        }
    }

    /* compiled from: ChangeText.java */
    /* loaded from: classes2.dex */
    class e extends AnimatorListenerAdapter {
        final /* synthetic */ TextView o0;
        final /* synthetic */ int p0;

        e(TextView textView, int i) {
            this.o0 = textView;
            this.p0 = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0.setTextColor(this.p0);
        }
    }

    /* compiled from: ChangeText.java */
    /* loaded from: classes2.dex */
    class f extends Transition.g {
        int o0 = 0;
        final /* synthetic */ TextView p0;
        final /* synthetic */ CharSequence q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;
        final /* synthetic */ int t0;
        final /* synthetic */ CharSequence u0;
        final /* synthetic */ int v0;
        final /* synthetic */ int w0;

        f(TextView textView, CharSequence charSequence, int i, int i2, int i3, CharSequence charSequence2, int i4, int i5) {
            this.p0 = textView;
            this.q0 = charSequence;
            this.r0 = i;
            this.s0 = i2;
            this.t0 = i3;
            this.u0 = charSequence2;
            this.v0 = i4;
            this.w0 = i5;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
            if (b.this.k1 != 2) {
                this.p0.setText(this.q0);
                TextView textView = this.p0;
                if (textView instanceof EditText) {
                    b.this.a((EditText) textView, this.r0, this.s0);
                }
            }
            if (b.this.k1 > 0) {
                this.o0 = this.p0.getCurrentTextColor();
                this.p0.setTextColor(this.t0);
            }
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
            if (b.this.k1 != 2) {
                this.p0.setText(this.u0);
                TextView textView = this.p0;
                if (textView instanceof EditText) {
                    b.this.a((EditText) textView, this.v0, this.w0);
                }
            }
            if (b.this.k1 > 0) {
                this.p0.setTextColor(this.o0);
            }
        }
    }

    private void d(n nVar) {
        View view = nVar.f9679a;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            nVar.f9680b.put(m1, textView.getText());
            if (textView instanceof EditText) {
                nVar.f9680b.put(n1, Integer.valueOf(textView.getSelectionStart()));
                nVar.f9680b.put(o1, Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.k1 > 0) {
                nVar.f9680b.put(p1, Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    public int A() {
        return this.k1;
    }

    public b c(int i) {
        if (i >= 0 && i <= 3) {
            this.k1 = i;
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return u1;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Animator animator;
        int i7;
        int i8;
        char c2;
        int i9;
        ValueAnimator valueAnimator;
        int i10;
        if (nVar == null || nVar2 == null || !(nVar.f9679a instanceof TextView)) {
            return null;
        }
        View view = nVar2.f9679a;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = nVar.f9680b;
        Map<String, Object> map2 = nVar2.f9680b;
        String str = map.get(m1) != null ? (CharSequence) map.get(m1) : "";
        String str2 = map2.get(m1) != null ? (CharSequence) map2.get(m1) : "";
        boolean z = textView instanceof EditText;
        int i11 = -1;
        if (z) {
            int intValue = map.get(n1) != null ? ((Integer) map.get(n1)).intValue() : -1;
            i3 = map.get(o1) != null ? ((Integer) map.get(o1)).intValue() : intValue;
            if (map2.get(n1) != null) {
                i11 = ((Integer) map2.get(n1)).intValue();
            }
            i = map2.get(o1) != null ? ((Integer) map2.get(o1)).intValue() : i11;
            i2 = i11;
            i4 = intValue;
        } else {
            i4 = -1;
            i3 = -1;
            i2 = -1;
            i = -1;
        }
        if (str.equals(str2)) {
            return null;
        }
        if (this.k1 != 2) {
            textView.setText(str);
            if (z) {
                a((EditText) textView, i4, i3);
            }
        }
        if (this.k1 == 0) {
            animator = ValueAnimator.ofFloat(0.0f, 1.0f);
            animator.addListener(new a(str, textView, str2, i2, i));
            i5 = i4;
            i6 = i3;
            i7 = 0;
        } else {
            int intValue2 = ((Integer) map.get(p1)).intValue();
            int intValue3 = ((Integer) map2.get(p1)).intValue();
            int i12 = this.k1;
            if (i12 == 3 || i12 == 1) {
                ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
                ofInt.addUpdateListener(new C0361b(textView, intValue2));
                i6 = i3;
                i5 = i4;
                i9 = 3;
                c2 = 1;
                i8 = intValue3;
                ofInt.addListener(new c(str, textView, str2, i2, i, i8));
                animator = ofInt;
            } else {
                i8 = intValue3;
                i5 = i4;
                i6 = i3;
                animator = null;
                i9 = 3;
                c2 = 1;
            }
            int i13 = this.k1;
            if (i13 == i9 || i13 == 2) {
                valueAnimator = ValueAnimator.ofInt(0, 255);
                i10 = i8;
                valueAnimator.addUpdateListener(new d(textView, i10));
                valueAnimator.addListener(new e(textView, i10));
            } else {
                i10 = i8;
                valueAnimator = null;
            }
            if (animator != null && valueAnimator != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = animator;
                animatorArr[c2] = valueAnimator;
                animatorSet.playSequentially(animatorArr);
                animator = animatorSet;
                i7 = i10;
            } else if (animator != null) {
                i7 = i10;
            } else {
                i7 = i10;
                animator = valueAnimator;
            }
            a(new f(textView, str2, i2, i, i7, str, i5, i6));
            return animator;
        }
        a(new f(textView, str2, i2, i, i7, str, i5, i6));
        return animator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
