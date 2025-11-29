package tencent.p713w7;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.view.View;
import com.qq.ssw6.R;

/* renamed from: tencent.w7.j */
/* loaded from: classes.dex */
public class ViewUtilsLollipop {

    /* renamed from: a */
    public static final int[] f23604a = {16843848};

    /* renamed from: a */
    public static void m1829a(View view, float f) {
        int integer = view.getResources().getInteger(R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{16842766, R.attr.state_liftable, -2130969612}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j));
        stateListAnimator.addState(new int[]{16842766}, ObjectAnimator.ofFloat(view, "elevation", f).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }
}
