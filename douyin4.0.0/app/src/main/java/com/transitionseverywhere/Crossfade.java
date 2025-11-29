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
import com.transitionseverywhere.utils.C6902i;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import java.util.Map;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.d */
/* loaded from: classes2.dex */
public class Crossfade extends Transition {

    /* renamed from: M */
    private static final String f34668M = "Crossfade";

    /* renamed from: N */
    private static final String f34669N = "android:crossfade:bitmap";

    /* renamed from: O */
    private static final String f34670O = "android:crossfade:drawable";

    /* renamed from: P */
    private static final String f34671P = "android:crossfade:bounds";

    /* renamed from: Q */
    private static C6902i f34672Q = null;

    /* renamed from: a */
    public static final int f34673a = 0;

    /* renamed from: b */
    public static final int f34674b = 1;

    /* renamed from: c */
    public static final int f34675c = 2;

    /* renamed from: d */
    public static final int f34676d = 0;

    /* renamed from: e */
    public static final int f34677e = 1;

    /* renamed from: R */
    private int f34678R = 1;

    /* renamed from: S */
    private int f34679S = 1;

    /* renamed from: a */
    public Crossfade m4585a(int i) {
        if (i >= 0 && i <= 2) {
            this.f34678R = i;
        }
        return this;
    }

    /* renamed from: b */
    public int m4583b() {
        return this.f34678R;
    }

    /* renamed from: b */
    public Crossfade m4582b(int i) {
        if (i >= 0 && i <= 1) {
            this.f34679S = i;
        }
        return this;
    }

    /* renamed from: c */
    public int m4581c() {
        return this.f34679S;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        ObjectAnimator objectAnimator;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        if (f34672Q == null) {
            f34672Q = new C6902i();
        }
        final boolean z = this.f34678R != 1;
        final View view = nVar2.f34726a;
        Map<String, Object> map = nVar.f34727b;
        Map<String, Object> map2 = nVar2.f34727b;
        Rect rect = (Rect) map.get(f34671P);
        Rect rect2 = (Rect) map2.get(f34671P);
        Bitmap bitmap = (Bitmap) map.get(f34669N);
        Bitmap bitmap2 = (Bitmap) map2.get(f34669N);
        final BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(f34670O);
        final BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get(f34670O);
        if (bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2)) {
            return null;
        }
        ViewGroupOverlayUtils.m4432a(z, view, this.f34678R, bitmapDrawable, bitmapDrawable2);
        ObjectAnimator ofInt = this.f34678R == 2 ? ObjectAnimator.ofInt(bitmapDrawable, "alpha", 255, 0, 0) : ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.transitionseverywhere.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.invalidate(bitmapDrawable.getBounds());
            }
        });
        int i = this.f34678R;
        if (i == 2) {
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 0.0f, 1.0f);
        } else {
            objectAnimator = i == 0 ? ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f) : null;
        }
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroupOverlayUtils.m4429b(z, view, Crossfade.this.f34678R, bitmapDrawable, bitmapDrawable2);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofInt);
        if (objectAnimator != null) {
            animatorSet.playTogether(objectAnimator);
        }
        if (this.f34679S == 1 && !rect.equals(rect2)) {
            animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable, "bounds", f34672Q, rect, rect2));
            if (this.f34679S == 1) {
                animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable2, "bounds", f34672Q, rect, rect2));
            }
        }
        return animatorSet;
    }

    /* renamed from: d */
    private void m4580d(C6883n nVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            View view = nVar.f34726a;
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            if (this.f34678R != 1) {
                rect.offset(view.getLeft(), view.getTop());
            }
            nVar.f34727b.put(f34671P, rect);
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            if (view instanceof TextureView) {
                createBitmap = ((TextureView) view).getBitmap();
            } else {
                view.draw(new Canvas(createBitmap));
            }
            nVar.f34727b.put(f34669N, createBitmap);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
            bitmapDrawable.setBounds(rect);
            nVar.f34727b.put(f34670O, bitmapDrawable);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4580d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4580d(nVar);
    }
}
