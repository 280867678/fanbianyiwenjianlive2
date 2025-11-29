package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.transitionseverywhere.utils.d;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Recolor extends Transition {
    private static final String k1 = "android:recolor:background";
    private static final String l1 = "android:recolor:textColor";
    public static final Property<TextView, Integer> m1;
    public static final Property<ColorDrawable, Integer> n1;

    /* loaded from: classes2.dex */
    static class a extends d<TextView> {
        a() {
        }

        public void a(TextView textView, int i) {
            textView.setTextColor(i);
        }

        /* renamed from: a */
        public Integer get(TextView textView) {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    static class b extends d<ColorDrawable> {
        b() {
        }

        public void a(ColorDrawable colorDrawable, int i) {
            colorDrawable.setColor(i);
        }

        /* renamed from: a */
        public Integer get(ColorDrawable colorDrawable) {
            return Integer.valueOf(colorDrawable.getColor());
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            m1 = new a().a();
            n1 = new b().a();
            return;
        }
        m1 = null;
        n1 = null;
    }

    public Recolor() {
    }

    private void d(n nVar) {
        nVar.f9680b.put(k1, nVar.f9679a.getBackground());
        View view = nVar.f9679a;
        if (view instanceof TextView) {
            nVar.f9680b.put(l1, Integer.valueOf(((TextView) view).getCurrentTextColor()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    public Recolor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // com.transitionseverywhere.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator a(android.view.ViewGroup r10, com.transitionseverywhere.n r11, com.transitionseverywhere.n r12) {
        /*
            r9 = this;
            r10 = 0
            if (r11 == 0) goto L_0x0096
            if (r12 != 0) goto L_0x0007
            goto L_0x0096
        L_0x0007:
            android.view.View r0 = r12.f9679a
            java.util.Map<java.lang.String, java.lang.Object> r1 = r11.f9680b
            java.lang.String r2 = "android:recolor:background"
            java.lang.Object r1 = r1.get(r2)
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            java.util.Map<java.lang.String, java.lang.Object> r3 = r12.f9680b
            java.lang.Object r2 = r3.get(r2)
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            boolean r3 = r1 instanceof android.graphics.drawable.ColorDrawable
            r4 = 1
            r5 = 0
            r6 = 2
            if (r3 == 0) goto L_0x0058
            boolean r3 = r2 instanceof android.graphics.drawable.ColorDrawable
            if (r3 == 0) goto L_0x0058
            android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1
            android.graphics.drawable.ColorDrawable r2 = (android.graphics.drawable.ColorDrawable) r2
            int r3 = r1.getColor()
            int r7 = r2.getColor()
            if (r3 == r7) goto L_0x0058
            int r3 = r2.getColor()
            int r7 = r1.getColor()
            r2.setColor(r7)
            android.util.Property<android.graphics.drawable.ColorDrawable, java.lang.Integer> r7 = com.transitionseverywhere.Recolor.n1
            int[] r8 = new int[r6]
            int r1 = r1.getColor()
            r8[r5] = r1
            r8[r4] = r3
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofInt(r2, r7, r8)
            android.animation.ArgbEvaluator r2 = new android.animation.ArgbEvaluator
            r2.<init>()
            r1.setEvaluator(r2)
            goto L_0x0059
        L_0x0058:
            r1 = r10
        L_0x0059:
            boolean r2 = r0 instanceof android.widget.TextView
            if (r2 == 0) goto L_0x0092
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.f9680b
            java.lang.String r2 = "android:recolor:textColor"
            java.lang.Object r11 = r11.get(r2)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            java.util.Map<java.lang.String, java.lang.Object> r12 = r12.f9680b
            java.lang.Object r12 = r12.get(r2)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            if (r11 == r12) goto L_0x0092
            r0.setTextColor(r12)
            android.util.Property<android.widget.TextView, java.lang.Integer> r10 = com.transitionseverywhere.Recolor.m1
            int[] r2 = new int[r6]
            r2[r5] = r11
            r2[r4] = r12
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofInt(r0, r10, r2)
            android.animation.ArgbEvaluator r11 = new android.animation.ArgbEvaluator
            r11.<init>()
            r10.setEvaluator(r11)
        L_0x0092:
            android.animation.Animator r10 = com.transitionseverywhere.m.a(r1, r10)
        L_0x0096:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Recolor.a(android.view.ViewGroup, com.transitionseverywhere.n, com.transitionseverywhere.n):android.animation.Animator");
    }
}
