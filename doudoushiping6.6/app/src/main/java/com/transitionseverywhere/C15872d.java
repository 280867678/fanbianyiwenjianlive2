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
import com.transitionseverywhere.utils.C15914i;
import com.transitionseverywhere.utils.C15916k;
import java.util.Map;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.d */
/* loaded from: classes5.dex */
public class C15872d extends Transition {

    /* renamed from: M */
    private static final String f49339M = "Crossfade";

    /* renamed from: N */
    private static final String f49340N = "android:crossfade:bitmap";

    /* renamed from: O */
    private static final String f49341O = "android:crossfade:drawable";

    /* renamed from: P */
    private static final String f49342P = "android:crossfade:bounds";

    /* renamed from: Q */
    private static C15914i f49343Q = null;

    /* renamed from: a */
    public static final int f49344a = 0;

    /* renamed from: b */
    public static final int f49345b = 1;

    /* renamed from: c */
    public static final int f49346c = 2;

    /* renamed from: d */
    public static final int f49347d = 0;

    /* renamed from: e */
    public static final int f49348e = 1;

    /* renamed from: R */
    private int f49349R = 1;

    /* renamed from: S */
    private int f49350S = 1;

    /* renamed from: a */
    public C15872d m24987a(int i) {
        if (i >= 0 && i <= 2) {
            this.f49349R = i;
        }
        return this;
    }

    /* renamed from: b */
    public int m24985b() {
        return this.f49349R;
    }

    /* renamed from: b */
    public C15872d m24984b(int i) {
        if (i >= 0 && i <= 1) {
            this.f49350S = i;
        }
        return this;
    }

    /* renamed from: c */
    public int m24983c() {
        return this.f49350S;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        ObjectAnimator objectAnimator = null;
        if (!(nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14)) {
            if (f49343Q == null) {
                f49343Q = new C15914i();
            }
            boolean z = this.f49349R != 1;
            final View view = nVar2.f49397a;
            Map<String, Object> map = nVar.f49398b;
            Map<String, Object> map2 = nVar2.f49398b;
            Rect rect = (Rect) map.get(f49342P);
            Rect rect2 = (Rect) map2.get(f49342P);
            Bitmap bitmap = (Bitmap) map.get(f49340N);
            Bitmap bitmap2 = (Bitmap) map2.get(f49340N);
            final BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(f49341O);
            final BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get(f49341O);
            if (!(bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2))) {
                C15916k.m24834a(z, view, this.f49349R, bitmapDrawable, bitmapDrawable2);
                ObjectAnimator ofInt = this.f49349R == 2 ? ObjectAnimator.ofInt(bitmapDrawable, "alpha", 255, 0, 0) : ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.transitionseverywhere.d.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        view.invalidate(bitmapDrawable.getBounds());
                    }
                });
                int i = this.f49349R;
                if (i == 2) {
                    objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 0.0f, 1.0f);
                } else if (i == 0) {
                    objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f);
                }
                ObjectAnimator objectAnimator2 = objectAnimator;
                final boolean z2 = z;
                ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.d.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C15916k.m24831b(z2, view, C15872d.this.f49349R, bitmapDrawable, bitmapDrawable2);
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ofInt);
                if (objectAnimator2 != null) {
                    animatorSet.playTogether(objectAnimator2);
                }
                if (this.f49350S == 1 && !rect.equals(rect2)) {
                    animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable, "bounds", f49343Q, rect, rect2));
                    if (this.f49350S == 1) {
                        animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable2, "bounds", f49343Q, rect, rect2));
                    }
                }
                return animatorSet;
            }
        }
        return null;
    }

    /* renamed from: d */
    private void m24982d(C15891n nVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            View view = nVar.f49397a;
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            if (this.f49349R != 1) {
                rect.offset(view.getLeft(), view.getTop());
            }
            nVar.f49398b.put(f49342P, rect);
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            if (view instanceof TextureView) {
                createBitmap = ((TextureView) view).getBitmap();
            } else {
                view.draw(new Canvas(createBitmap));
            }
            nVar.f49398b.put(f49340N, createBitmap);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
            bitmapDrawable.setBounds(rect);
            nVar.f49398b.put(f49341O, bitmapDrawable);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m24982d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m24982d(nVar);
    }
}
