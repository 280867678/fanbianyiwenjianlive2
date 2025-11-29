package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.widget.TextView;
import com.transitionseverywhere.utils.AbstractC15905d;

@TargetApi(14)
/* loaded from: classes5.dex */
public class Recolor extends Transition {

    /* renamed from: a */
    public static final Property<TextView, Integer> f49183a;

    /* renamed from: b */
    public static final Property<ColorDrawable, Integer> f49184b;

    /* renamed from: c */
    private static final String f49185c = "android:recolor:background";

    /* renamed from: d */
    private static final String f49186d = "android:recolor:textColor";

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49183a = new AbstractC15905d<TextView>() { // from class: com.transitionseverywhere.Recolor.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo24863a(TextView textView, int i) {
                    textView.setTextColor(i);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Integer get(TextView textView) {
                    return 0;
                }
            }.m24865a();
            f49184b = new AbstractC15905d<ColorDrawable>() { // from class: com.transitionseverywhere.Recolor.2
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo24863a(ColorDrawable colorDrawable, int i) {
                    colorDrawable.setColor(i);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Integer get(ColorDrawable colorDrawable) {
                    return Integer.valueOf(colorDrawable.getColor());
                }
            }.m24865a();
            return;
        }
        f49183a = null;
        f49184b = null;
    }

    public Recolor() {
    }

    public Recolor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m25119d(C15891n nVar) {
        nVar.f49398b.put(f49185c, nVar.f49397a.getBackground());
        if (nVar.f49397a instanceof TextView) {
            nVar.f49398b.put(f49186d, Integer.valueOf(((TextView) nVar.f49397a).getCurrentTextColor()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25119d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25119d(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo24957a(android.view.ViewGroup r10, com.transitionseverywhere.C15891n r11, com.transitionseverywhere.C15891n r12) {
        /*
            r9 = this;
            r10 = 0
            if (r11 == 0) goto L96
            if (r12 != 0) goto L7
            goto L96
        L7:
            android.view.View r0 = r12.f49397a
            java.util.Map<java.lang.String, java.lang.Object> r1 = r11.f49398b
            java.lang.String r2 = "android:recolor:background"
            java.lang.Object r1 = r1.get(r2)
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            java.util.Map<java.lang.String, java.lang.Object> r3 = r12.f49398b
            java.lang.Object r2 = r3.get(r2)
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            boolean r3 = r1 instanceof android.graphics.drawable.ColorDrawable
            r4 = 1
            r5 = 0
            r6 = 2
            if (r3 == 0) goto L58
            boolean r3 = r2 instanceof android.graphics.drawable.ColorDrawable
            if (r3 == 0) goto L58
            android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1
            android.graphics.drawable.ColorDrawable r2 = (android.graphics.drawable.ColorDrawable) r2
            int r3 = r1.getColor()
            int r7 = r2.getColor()
            if (r3 == r7) goto L58
            int r3 = r2.getColor()
            int r7 = r1.getColor()
            r2.setColor(r7)
            android.util.Property<android.graphics.drawable.ColorDrawable, java.lang.Integer> r7 = com.transitionseverywhere.Recolor.f49184b
            int[] r8 = new int[r6]
            int r1 = r1.getColor()
            r8[r5] = r1
            r8[r4] = r3
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofInt(r2, r7, r8)
            android.animation.ArgbEvaluator r2 = new android.animation.ArgbEvaluator
            r2.<init>()
            r1.setEvaluator(r2)
            goto L59
        L58:
            r1 = r10
        L59:
            boolean r2 = r0 instanceof android.widget.TextView
            if (r2 == 0) goto L92
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.f49398b
            java.lang.String r2 = "android:recolor:textColor"
            java.lang.Object r11 = r11.get(r2)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            java.util.Map<java.lang.String, java.lang.Object> r12 = r12.f49398b
            java.lang.Object r12 = r12.get(r2)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            if (r11 == r12) goto L92
            r0.setTextColor(r12)
            android.util.Property<android.widget.TextView, java.lang.Integer> r10 = com.transitionseverywhere.Recolor.f49183a
            int[] r2 = new int[r6]
            r2[r5] = r11
            r2[r4] = r12
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofInt(r0, r10, r2)
            android.animation.ArgbEvaluator r11 = new android.animation.ArgbEvaluator
            r11.<init>()
            r10.setEvaluator(r11)
        L92:
            android.animation.Animator r10 = com.transitionseverywhere.C15890m.m24909a(r1, r10)
        L96:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Recolor.mo24957a(android.view.ViewGroup, com.transitionseverywhere.n, com.transitionseverywhere.n):android.animation.Animator");
    }
}
