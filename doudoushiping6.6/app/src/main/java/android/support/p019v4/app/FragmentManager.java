package android.support.p019v4.app;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.RestrictTo;
import android.support.p019v4.app.Fragment;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

/* renamed from: android.support.v4.app.FragmentManager */
/* loaded from: classes3.dex */
public abstract class FragmentManager {
    public static final int POP_BACK_STACK_INCLUSIVE = 1;

    /* renamed from: android.support.v4.app.FragmentManager$BackStackEntry */
    /* loaded from: classes3.dex */
    public interface BackStackEntry {
        @AbstractC0209ag
        CharSequence getBreadCrumbShortTitle();

        @AbstractC0220ap
        int getBreadCrumbShortTitleRes();

        @AbstractC0209ag
        CharSequence getBreadCrumbTitle();

        @AbstractC0220ap
        int getBreadCrumbTitleRes();

        int getId();

        @AbstractC0209ag
        String getName();
    }

    /* renamed from: android.support.v4.app.FragmentManager$FragmentLifecycleCallbacks */
    /* loaded from: classes3.dex */
    public static abstract class FragmentLifecycleCallbacks {
        public void onFragmentActivityCreated(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0209ag Bundle bundle) {
        }

        public void onFragmentAttached(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0208af Context context) {
        }

        public void onFragmentCreated(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0209ag Bundle bundle) {
        }

        public void onFragmentDestroyed(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentDetached(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentPaused(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentPreAttached(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0208af Context context) {
        }

        public void onFragmentPreCreated(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0209ag Bundle bundle) {
        }

        public void onFragmentResumed(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0208af Bundle bundle) {
        }

        public void onFragmentStarted(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentStopped(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }

        public void onFragmentViewCreated(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0208af View view, @AbstractC0209ag Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment) {
        }
    }

    /* renamed from: android.support.v4.app.FragmentManager$OnBackStackChangedListener */
    /* loaded from: classes3.dex */
    public interface OnBackStackChangedListener {
        void onBackStackChanged();
    }

    public abstract void addOnBackStackChangedListener(@AbstractC0208af OnBackStackChangedListener onBackStackChangedListener);

    @AbstractC0208af
    public abstract FragmentTransaction beginTransaction();

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract boolean executePendingTransactions();

    @AbstractC0209ag
    public abstract Fragment findFragmentById(@AbstractC0248v int i);

    @AbstractC0209ag
    public abstract Fragment findFragmentByTag(@AbstractC0209ag String str);

    @AbstractC0208af
    public abstract BackStackEntry getBackStackEntryAt(int i);

    public abstract int getBackStackEntryCount();

    @AbstractC0209ag
    public abstract Fragment getFragment(@AbstractC0208af Bundle bundle, @AbstractC0208af String str);

    @AbstractC0208af
    public abstract List<Fragment> getFragments();

    @AbstractC0209ag
    public abstract Fragment getPrimaryNavigationFragment();

    public abstract boolean isDestroyed();

    public abstract boolean isStateSaved();

    public abstract void popBackStack();

    public abstract void popBackStack(int i, int i2);

    public abstract void popBackStack(@AbstractC0209ag String str, int i);

    public abstract boolean popBackStackImmediate();

    public abstract boolean popBackStackImmediate(int i, int i2);

    public abstract boolean popBackStackImmediate(@AbstractC0209ag String str, int i);

    public abstract void putFragment(@AbstractC0208af Bundle bundle, @AbstractC0208af String str, @AbstractC0208af Fragment fragment);

    public abstract void registerFragmentLifecycleCallbacks(@AbstractC0208af FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z);

    public abstract void removeOnBackStackChangedListener(@AbstractC0208af OnBackStackChangedListener onBackStackChangedListener);

    @AbstractC0209ag
    public abstract Fragment.SavedState saveFragmentInstanceState(Fragment fragment);

    public abstract void unregisterFragmentLifecycleCallbacks(@AbstractC0208af FragmentLifecycleCallbacks fragmentLifecycleCallbacks);

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated
    public FragmentTransaction openTransaction() {
        return beginTransaction();
    }

    public static void enableDebugLogging(boolean z) {
        FragmentManagerImpl.DEBUG = z;
    }
}
