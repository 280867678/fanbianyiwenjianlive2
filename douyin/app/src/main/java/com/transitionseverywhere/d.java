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
import com.transitionseverywhere.utils.i;
import com.transitionseverywhere.utils.k;
import java.util.Map;

/* compiled from: Crossfade.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class d extends Transition {
    private static final String m1 = "Crossfade";
    private static final String n1 = "android:crossfade:bitmap";
    private static final String o1 = "android:crossfade:drawable";
    private static final String p1 = "android:crossfade:bounds";
    private static i q1 = null;
    public static final int r1 = 0;
    public static final int s1 = 1;
    public static final int t1 = 2;
    public static final int u1 = 0;
    public static final int v1 = 1;
    private int k1 = 1;
    private int l1 = 1;

    /* compiled from: Crossfade.java */
    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View o0;
        final /* synthetic */ BitmapDrawable p0;

        a(View view, BitmapDrawable bitmapDrawable) {
            this.o0 = view;
            this.p0 = bitmapDrawable;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.o0.invalidate(this.p0.getBounds());
        }
    }

    /* compiled from: Crossfade.java */
    /* loaded from: classes2.dex */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ boolean o0;
        final /* synthetic */ View p0;
        final /* synthetic */ BitmapDrawable q0;
        final /* synthetic */ BitmapDrawable r0;

        b(boolean z, View view, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            this.o0 = z;
            this.p0 = view;
            this.q0 = bitmapDrawable;
            this.r0 = bitmapDrawable2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k.b(this.o0, this.p0, d.this.k1, this.q0, this.r0);
        }
    }

    public int A() {
        return this.k1;
    }

    public int B() {
        return this.l1;
    }

    public d c(int i) {
        if (i >= 0 && i <= 2) {
            this.k1 = i;
        }
        return this;
    }

    public d d(int i) {
        if (i >= 0 && i <= 1) {
            this.l1 = i;
        }
        return this;
    }

    private void d(n nVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            View view = nVar.f9679a;
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            if (this.k1 != 1) {
                rect.offset(view.getLeft(), view.getTop());
            }
            nVar.f9680b.put(p1, rect);
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            if (view instanceof TextureView) {
                createBitmap = ((TextureView) view).getBitmap();
            } else {
                view.draw(new Canvas(createBitmap));
            }
            nVar.f9680b.put(n1, createBitmap);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
            bitmapDrawable.setBounds(rect);
            nVar.f9680b.put(o1, bitmapDrawable);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        ObjectAnimator objectAnimator = null;
        if (!(nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14)) {
            if (q1 == null) {
                q1 = new i();
            }
            boolean z = this.k1 != 1;
            View view = nVar2.f9679a;
            Map<String, Object> map = nVar.f9680b;
            Map<String, Object> map2 = nVar2.f9680b;
            Rect rect = (Rect) map.get(p1);
            Rect rect2 = (Rect) map2.get(p1);
            Bitmap bitmap = (Bitmap) map.get(n1);
            Bitmap bitmap2 = (Bitmap) map2.get(n1);
            BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(o1);
            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get(o1);
            if (!(bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2))) {
                k.a(z, view, this.k1, bitmapDrawable, bitmapDrawable2);
                ObjectAnimator ofInt = this.k1 == 2 ? ObjectAnimator.ofInt(bitmapDrawable, "alpha", 255, 0, 0) : ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0);
                ofInt.addUpdateListener(new a(view, bitmapDrawable));
                int i = this.k1;
                if (i == 2) {
                    objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 0.0f, 1.0f);
                } else if (i == 0) {
                    objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f);
                }
                ofInt.addListener(new b(z, view, bitmapDrawable, bitmapDrawable2));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ofInt);
                if (objectAnimator != null) {
                    animatorSet.playTogether(objectAnimator);
                }
                if (this.l1 == 1 && !rect.equals(rect2)) {
                    animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable, "bounds", q1, rect, rect2));
                    if (this.l1 == 1) {
                        animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable2, "bounds", q1, rect, rect2));
                    }
                }
                return animatorSet;
            }
        }
        return null;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }
}
