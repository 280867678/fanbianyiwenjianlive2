package e.t.a.h.f.k.y.c;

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

/* compiled from: PopupUtils.java */
/* loaded from: classes2.dex */
public class c {
    public static boolean a(Drawable drawable) {
        return drawable == null || ((drawable instanceof ColorDrawable) && ((ColorDrawable) drawable).getColor() == 0);
    }

    public static View a(View view) {
        if (view == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        return view;
    }

    public static Activity a(Context context) {
        return a(context, true);
    }

    public static Activity a(Context context, boolean z) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i2 = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i2 > 20) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            i2++;
        }
        if (z) {
            return e.t.a.h.f.k.y.a.c.d().a();
        }
        return null;
    }

    public static long a(Animation animation, long j) {
        if (animation == null) {
            return j;
        }
        long duration = animation.getDuration();
        return duration < 0 ? j : duration;
    }

    public static long a(Animator animator, long j) {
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

    public static boolean a(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            return !activity.isFinishing() && !activity.isDestroyed();
        }
        return !activity.isFinishing();
    }
}
