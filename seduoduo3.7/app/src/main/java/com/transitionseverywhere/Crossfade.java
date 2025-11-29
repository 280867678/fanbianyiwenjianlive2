package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.RectEvaluator;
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
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import java.util.Map;

@TargetApi(18)
/* loaded from: classes2.dex */
public class Crossfade extends Transition {

    /* renamed from: K */
    public static RectEvaluator f33931K;

    /* renamed from: L */
    public int f33932L = 1;

    /* renamed from: M */
    public int f33933M = 1;

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m7462d(transitionValues);
    }

    /* renamed from: d */
    public final void m7462d(@NonNull TransitionValues transitionValues) {
        if (Build.VERSION.SDK_INT >= 18) {
            View view = transitionValues.f6136b;
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
                if (this.f33932L != 1) {
                    rect.offset(view.getLeft(), view.getTop());
                }
                transitionValues.f6135a.put("android:crossfade:bounds", rect);
                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                if (view instanceof TextureView) {
                    createBitmap = ((TextureView) view).getBitmap();
                } else {
                    view.draw(new Canvas(createBitmap));
                }
                transitionValues.f6135a.put("android:crossfade:bitmap", createBitmap);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
                bitmapDrawable.setBounds(rect);
                transitionValues.f6135a.put("android:crossfade:drawable", bitmapDrawable);
            }
        }
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        ObjectAnimator objectAnimator = null;
        if (!(transitionValues == null || transitionValues2 == null || Build.VERSION.SDK_INT < 18)) {
            if (f33931K == null) {
                f33931K = new RectEvaluator();
            }
            boolean z = this.f33932L != 1;
            final View view = transitionValues2.f6136b;
            Map<String, Object> map = transitionValues.f6135a;
            Map<String, Object> map2 = transitionValues2.f6135a;
            Rect rect = (Rect) map.get("android:crossfade:bounds");
            Rect rect2 = (Rect) map2.get("android:crossfade:bounds");
            if (!(rect == null || rect2 == null)) {
                Bitmap bitmap = (Bitmap) map.get("android:crossfade:bitmap");
                Bitmap bitmap2 = (Bitmap) map2.get("android:crossfade:bitmap");
                final BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get("android:crossfade:drawable");
                final BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get("android:crossfade:drawable");
                if (!(bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2))) {
                    ViewOverlay overlay = z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
                    if (this.f33932L == 1) {
                        overlay.add(bitmapDrawable2);
                    }
                    overlay.add(bitmapDrawable);
                    ObjectAnimator ofInt = this.f33932L == 2 ? ObjectAnimator.ofInt(bitmapDrawable, "alpha", 255, 0, 0) : ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0);
                    ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.transitionseverywhere.Crossfade.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            view.invalidate(bitmapDrawable.getBounds());
                        }
                    });
                    int i = this.f33932L;
                    if (i == 2) {
                        objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 0.0f, 1.0f);
                    } else if (i == 0) {
                        objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimator;
                    final boolean z2 = z;
                    ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Crossfade.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            ViewOverlay overlay2 = z2 ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
                            overlay2.remove(bitmapDrawable);
                            if (Crossfade.this.f33932L == 1) {
                                overlay2.remove(bitmapDrawable2);
                            }
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(ofInt);
                    if (objectAnimator2 != null) {
                        animatorSet.playTogether(objectAnimator2);
                    }
                    if (this.f33933M == 1 && !rect.equals(rect2)) {
                        animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable, "bounds", f33931K, rect, rect2));
                        if (this.f33933M == 1) {
                            animatorSet.playTogether(ObjectAnimator.ofObject(bitmapDrawable2, "bounds", f33931K, rect, rect2));
                        }
                    }
                    return animatorSet;
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m7462d(transitionValues);
    }
}
