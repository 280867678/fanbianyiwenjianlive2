package android.support.p019v4.app;

import android.support.annotation.AbstractC0202a;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0228b;
import android.support.annotation.AbstractC0248v;
import android.view.View;

/* renamed from: android.support.v4.app.FragmentTransaction */
/* loaded from: classes3.dex */
public abstract class FragmentTransaction {
    public static final int TRANSIT_ENTER_MASK = 4096;
    public static final int TRANSIT_EXIT_MASK = 8192;
    public static final int TRANSIT_FRAGMENT_CLOSE = 8194;
    public static final int TRANSIT_FRAGMENT_FADE = 4099;
    public static final int TRANSIT_FRAGMENT_OPEN = 4097;
    public static final int TRANSIT_NONE = 0;
    public static final int TRANSIT_UNSET = -1;

    @AbstractC0208af
    public abstract FragmentTransaction add(@AbstractC0248v int i, @AbstractC0208af Fragment fragment);

    @AbstractC0208af
    public abstract FragmentTransaction add(@AbstractC0248v int i, @AbstractC0208af Fragment fragment, @AbstractC0209ag String str);

    @AbstractC0208af
    public abstract FragmentTransaction add(@AbstractC0208af Fragment fragment, @AbstractC0209ag String str);

    @AbstractC0208af
    public abstract FragmentTransaction addSharedElement(@AbstractC0208af View view, @AbstractC0208af String str);

    @AbstractC0208af
    public abstract FragmentTransaction addToBackStack(@AbstractC0209ag String str);

    @AbstractC0208af
    public abstract FragmentTransaction attach(@AbstractC0208af Fragment fragment);

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    @AbstractC0208af
    public abstract FragmentTransaction detach(@AbstractC0208af Fragment fragment);

    @AbstractC0208af
    public abstract FragmentTransaction disallowAddToBackStack();

    @AbstractC0208af
    public abstract FragmentTransaction hide(@AbstractC0208af Fragment fragment);

    public abstract boolean isAddToBackStackAllowed();

    public abstract boolean isEmpty();

    @AbstractC0208af
    public abstract FragmentTransaction remove(@AbstractC0208af Fragment fragment);

    @AbstractC0208af
    public abstract FragmentTransaction replace(@AbstractC0248v int i, @AbstractC0208af Fragment fragment);

    @AbstractC0208af
    public abstract FragmentTransaction replace(@AbstractC0248v int i, @AbstractC0208af Fragment fragment, @AbstractC0209ag String str);

    @AbstractC0208af
    public abstract FragmentTransaction runOnCommit(@AbstractC0208af Runnable runnable);

    @Deprecated
    public abstract FragmentTransaction setAllowOptimization(boolean z);

    @AbstractC0208af
    public abstract FragmentTransaction setBreadCrumbShortTitle(@AbstractC0220ap int i);

    @AbstractC0208af
    public abstract FragmentTransaction setBreadCrumbShortTitle(@AbstractC0209ag CharSequence charSequence);

    @AbstractC0208af
    public abstract FragmentTransaction setBreadCrumbTitle(@AbstractC0220ap int i);

    @AbstractC0208af
    public abstract FragmentTransaction setBreadCrumbTitle(@AbstractC0209ag CharSequence charSequence);

    @AbstractC0208af
    public abstract FragmentTransaction setCustomAnimations(@AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2);

    @AbstractC0208af
    public abstract FragmentTransaction setCustomAnimations(@AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4);

    @AbstractC0208af
    public abstract FragmentTransaction setPrimaryNavigationFragment(@AbstractC0209ag Fragment fragment);

    @AbstractC0208af
    public abstract FragmentTransaction setReorderingAllowed(boolean z);

    @AbstractC0208af
    public abstract FragmentTransaction setTransition(int i);

    @AbstractC0208af
    public abstract FragmentTransaction setTransitionStyle(@AbstractC0221aq int i);

    @AbstractC0208af
    public abstract FragmentTransaction show(@AbstractC0208af Fragment fragment);
}
