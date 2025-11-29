package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.C5830i;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import java.util.Map;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.d */
/* loaded from: classes2.dex */
public class Crossfade extends Transition {

    /* renamed from: M */
    private static final String f31035M = "Crossfade";

    /* renamed from: N */
    private static final String f31036N = "android:crossfade:bitmap";

    /* renamed from: O */
    private static final String f31037O = "android:crossfade:drawable";

    /* renamed from: P */
    private static final String f31038P = "android:crossfade:bounds";

    /* renamed from: Q */
    private static C5830i f31039Q = null;

    /* renamed from: a */
    public static final int f31040a = 0;

    /* renamed from: b */
    public static final int f31041b = 1;

    /* renamed from: c */
    public static final int f31042c = 2;

    /* renamed from: d */
    public static final int f31043d = 0;

    /* renamed from: e */
    public static final int f31044e = 1;

    /* renamed from: R */
    private int f31045R = 1;

    /* renamed from: S */
    private int f31046S = 1;

    /* renamed from: a */
    public Crossfade m4669a(int i) {
        if (i >= 0 && i <= 2) {
            this.f31045R = i;
        }
        return this;
    }

    /* renamed from: b */
    public int m4667b() {
        return this.f31045R;
    }

    /* renamed from: b */
    public Crossfade m4666b(int i) {
        if (i >= 0 && i <= 1) {
            this.f31046S = i;
        }
        return this;
    }

    /* renamed from: c */
    public int m4665c() {
        return this.f31046S;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        ObjectAnimator objectAnimator;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        if (f31039Q == null) {
            f31039Q = new C5830i();
        }
        final boolean z = this.f31045R != 1;
        final View view = nVar2.f31093a;
        Map<String, Object> map = nVar.f31094b;
        Map<String, Object> map2 = nVar2.f31094b;
        Rect rect = (Rect) map.get(f31038P);
        Rect rect2 = (Rect) map2.get(f31038P);
        Bitmap bitmap = (Bitmap) map.get(f31036N);
        Bitmap bitmap2 = (Bitmap) map2.get(f31036N);
        final BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(f31037O);
        final BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get(f31037O);
        if (bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2)) {
            return null;
        }
        ViewGroupOverlayUtils.m4516a(z, view, this.f31045R, bitmapDrawable, bitmapDrawable2);
        ObjectAnimator ofInt = this.f31045R == 2 ? ObjectAnimator.ofInt(bitmapDrawable, "alpha", 255, 0, 0) : ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.transitionseverywhere.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.invalidate(bitmapDrawable.getBounds());
            }
        });
        int i = this.f31045R;
        if (i == 2) {
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 0.0f, 1.0f);
        } else {
            objectAnimator = i == 0 ? ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f) : null;
        }
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroupOverlayUtils.m4513b(z, view, Crossfade.this.f31045R, bitmapDrawable, bitmapDrawable2);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofInt);
        if (objectAnimator != null) {
            animatorSet.playTogether(objectAnimator);
        }
        if (this.f31046S == 1 && !rect.equals(rect2)) {
            animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable, "bounds", f31039Q, rect, rect2));
            if (this.f31046S == 1) {
                animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable2, "bounds", f31039Q, rect, rect2));
            }
        }
        return animatorSet;
    }

    /* renamed from: d */
    private void m4664d(C5811n nVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            View view = nVar.f31093a;
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            if (this.f31045R != 1) {
                rect.offset(view.getLeft(), view.getTop());
            }
            nVar.f31094b.put(f31038P, rect);
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            if (view instanceof TextureView) {
                createBitmap = ((TextureView) view).getBitmap();
            } else {
                view.draw(new Canvas(createBitmap));
            }
            nVar.f31094b.put(f31036N, createBitmap);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
            bitmapDrawable.setBounds(rect);
            nVar.f31094b.put(f31037O, bitmapDrawable);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4664d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4664d(nVar);
    }
}
