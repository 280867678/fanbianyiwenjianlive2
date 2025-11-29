package cn.jpush.android.p159s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import cn.jpush.android.helper.Logger;

/* renamed from: cn.jpush.android.s.d */
/* loaded from: classes.dex */
public class C1428d {

    /* renamed from: cn.jpush.android.s.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC1431a {
        /* renamed from: a */
        void mo17844a();
    }

    /* renamed from: a */
    private static Point m18063a(Context context, int i, View view) {
        if (view != null) {
            view.measure(-2, -2);
            Logger.m18398d("InAppAnimator", "animation getPoint, viewWidth: 290, viewHeight: 420, startPos: " + i);
            switch (i) {
                case 0:
                    return new Point(0, 420);
                case 1:
                    return new Point(-290, 0);
                case 2:
                    return new Point(290, 0);
                case 3:
                    return new Point(0, -420);
            }
        }
        return new Point(0, -420);
    }

    /* renamed from: a */
    public static void m18062a(Context context, final View view, int i, final long j, final AbstractC1431a aVar) {
        if (context != null && view != null) {
            try {
                view.setAlpha(0.0f);
                Point a = m18063a(context, i, view);
                Logger.m18392i("InAppAnimator", "[slideIntoView] start position, point: " + a.toString() + ", showElapseTime: " + j);
                view.animate().translationX((float) a.x).translationY((float) a.y).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.d.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        view.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(j).setListener(null);
                        AbstractC1431a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo17844a();
                        }
                    }
                });
            } catch (Throwable th) {
                Logger.m18388w("InAppAnimator", "in-app message slideIntoView error. " + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static void m18061b(Context context, View view, int i, long j, final AbstractC1431a aVar) {
        if (context != null && view != null) {
            try {
                Point a = m18063a(context, i, view);
                view.animate().translationX(a.x).translationY(a.y).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.d.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        AbstractC1431a aVar2 = AbstractC1431a.this;
                        if (aVar2 != null) {
                            aVar2.mo17844a();
                        }
                    }
                });
            } catch (Throwable th) {
                Logger.m18388w("InAppAnimator", "in-app message slideOutOfView error. " + th.getMessage());
            }
        }
    }
}
