package p067e.slzhibo.library.ui.view.widget.pop.p427c;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import java.util.Iterator;
import p067e.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;

/* renamed from: e.t.a.h.f.k.y.c.c */
/* loaded from: classes2.dex */
public class PopupUtils {
    /* renamed from: a */
    public static boolean m1673a(Drawable drawable) {
        return drawable == null || ((drawable instanceof ColorDrawable) && ((ColorDrawable) drawable).getColor() == 0);
    }

    /* renamed from: a */
    public static View m1672a(View view) {
        if (view == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        return view;
    }

    /* renamed from: a */
    public static Activity m1675a(Context context) {
        return m1674a(context, true);
    }

    /* renamed from: a */
    public static Activity m1674a(Context context, boolean z) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i > 20) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            i++;
        }
        if (z) {
            return BasePopupSDK.m1815d().m1821a();
        }
        return null;
    }

    /* renamed from: a */
    public static long m1671a(Animation animation, long j) {
        if (animation == null) {
            return j;
        }
        long duration = animation.getDuration();
        return duration < 0 ? j : duration;
    }

    /* renamed from: a */
    public static long m1677a(Animator animator, long j) {
        long j2;
        if (animator == null) {
            return j;
        }
        if (animator instanceof AnimatorSet) {
            AnimatorSet animatorSet = (AnimatorSet) animator;
            j2 = animatorSet.getDuration();
            if (j2 < 0) {
                Iterator<Animator> it = animatorSet.getChildAnimations().iterator();
                while (it.hasNext()) {
                    j2 = Math.max(j2, it.next().getDuration());
                }
            }
        } else {
            j2 = animator.getDuration();
        }
        return j2 < 0 ? j : j2;
    }

    /* renamed from: a */
    public static boolean m1676a(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            return !activity.isFinishing() && !activity.isDestroyed();
        }
        return !activity.isFinishing();
    }
}
