package me.listenzz.navigation;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;

public abstract class AwesomeActivity extends AppCompatActivity implements PresentableActivity {
    private static final String SAVED_STATE_STATUS_BAR_TRANSLUCENT = "saved_state_status_bar_translucent";
    public static final String TAG = "Navigation";
    private boolean hasFormerRoot;
    private LifecycleDelegate lifecycleDelegate = new LifecycleDelegate(this);
    private boolean statusBarTranslucent;
    private Style style;

    /* access modifiers changed from: protected */
    public boolean handleBackPressed() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onCustomStyle(@NonNull Style style2) {
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.style = new Style(this);
        onCustomStyle(this.style);
        if (bundle != null) {
            this.statusBarTranslucent = bundle.getBoolean(SAVED_STATE_STATUS_BAR_TRANSLUCENT);
            AppUtils.setStatusBarTranslucent(getWindow(), this.statusBarTranslucent);
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(SAVED_STATE_STATUS_BAR_TRANSLUCENT, this.statusBarTranslucent);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            AwesomeFragment awesomeFragment = (AwesomeFragment) supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
            if (awesomeFragment != null && awesomeFragment.isAdded() && !awesomeFragment.dispatchBackPressed()) {
                if (backStackEntryCount != 1) {
                    dismissFragment(awesomeFragment);
                } else if (!handleBackPressed()) {
                    ActivityCompat.finishAfterTransition(this);
                }
            }
        } else {
            super.onBackPressed();
        }
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public void presentFragment(@NonNull final AwesomeFragment awesomeFragment) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeActivity.AnonymousClass1 */

            public void run() {
                AwesomeActivity.this.presentFragmentInternal(awesomeFragment);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void presentFragmentInternal(AwesomeFragment awesomeFragment) {
        FragmentHelper.addFragmentToBackStack(getSupportFragmentManager(), 16908290, awesomeFragment, PresentAnimation.Modal);
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public void dismissFragment(@NonNull final AwesomeFragment awesomeFragment) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeActivity.AnonymousClass2 */

            public void run() {
                AwesomeActivity.this.dismissFragmentInternal(awesomeFragment);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dismissFragmentInternal(AwesomeFragment awesomeFragment) {
        if (awesomeFragment.isAdded()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            FragmentHelper.executePendingTransactionsSafe(supportFragmentManager);
            AwesomeFragment awesomeFragment2 = (AwesomeFragment) supportFragmentManager.findFragmentById(16908290);
            if (awesomeFragment2 != null) {
                awesomeFragment2.setAnimation(PresentAnimation.Modal);
                AwesomeFragment presentedFragment = getPresentedFragment(awesomeFragment);
                if (presentedFragment != null) {
                    awesomeFragment.setAnimation(PresentAnimation.Modal);
                    awesomeFragment2.setUserVisibleHint(false);
                    getSupportFragmentManager().popBackStack(presentedFragment.getSceneId(), 1);
                    FragmentHelper.executePendingTransactionsSafe(getSupportFragmentManager());
                    awesomeFragment.onFragmentResult(awesomeFragment2.getRequestCode(), awesomeFragment2.getResultCode(), awesomeFragment2.getResultData());
                    return;
                }
                AwesomeFragment presentingFragment = getPresentingFragment(awesomeFragment);
                if (presentingFragment != null) {
                    presentingFragment.setAnimation(PresentAnimation.Modal);
                }
                awesomeFragment.setUserVisibleHint(false);
                if (presentingFragment == null) {
                    ActivityCompat.finishAfterTransition(this);
                    return;
                }
                supportFragmentManager.popBackStack(awesomeFragment.getSceneId(), 1);
                FragmentHelper.executePendingTransactionsSafe(supportFragmentManager);
                presentingFragment.onFragmentResult(awesomeFragment.getRequestCode(), awesomeFragment.getResultCode(), awesomeFragment.getResultData());
            }
        }
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public AwesomeFragment getPresentedFragment(@NonNull AwesomeFragment awesomeFragment) {
        return FragmentHelper.getLatterFragment(getSupportFragmentManager(), awesomeFragment);
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public AwesomeFragment getPresentingFragment(@NonNull AwesomeFragment awesomeFragment) {
        return FragmentHelper.getAheadFragment(getSupportFragmentManager(), awesomeFragment);
    }

    public void showDialog(@NonNull final AwesomeFragment awesomeFragment, final int i) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeActivity.AnonymousClass3 */

            public void run() {
                AwesomeActivity.this.showDialogInternal(awesomeFragment, i);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showDialogInternal(AwesomeFragment awesomeFragment, int i) {
        Fragment findFragmentById;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0 && (findFragmentById = supportFragmentManager.findFragmentById(16908290)) != null && findFragmentById.isAdded()) {
            awesomeFragment.setTargetFragment(findFragmentById, i);
        }
        awesomeFragment.show(supportFragmentManager, awesomeFragment.getSceneId());
    }

    @Override // me.listenzz.navigation.PresentableActivity
    @NonNull
    public Style getStyle() {
        return this.style;
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public void setActivityRootFragment(@NonNull final AwesomeFragment awesomeFragment) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeActivity.AnonymousClass4 */

            public void run() {
                AwesomeActivity.this.setRootFragmentInternal(awesomeFragment);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setRootFragmentInternal(AwesomeFragment awesomeFragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            String name = supportFragmentManager.getBackStackEntryAt(0).getName();
            AwesomeFragment awesomeFragment2 = (AwesomeFragment) supportFragmentManager.findFragmentByTag(name);
            if (awesomeFragment2 != null && awesomeFragment2.isAdded()) {
                awesomeFragment2.setAnimation(PresentAnimation.Fade);
                supportFragmentManager.popBackStack(name, 1);
                this.hasFormerRoot = true;
            }
        }
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        beginTransaction.setReorderingAllowed(true);
        beginTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        awesomeFragment.setAnimation(PresentAnimation.None);
        beginTransaction.add(16908290, awesomeFragment, awesomeFragment.getSceneId());
        beginTransaction.addToBackStack(awesomeFragment.getSceneId());
        beginTransaction.commit();
    }

    public void clearFragments() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            getWindow().setBackgroundDrawable(new ColorDrawable(this.style.getScreenBackgroundColor()));
            String name = supportFragmentManager.getBackStackEntryAt(0).getName();
            AwesomeFragment awesomeFragment = (AwesomeFragment) supportFragmentManager.findFragmentByTag(name);
            if (awesomeFragment != null && awesomeFragment.isAdded()) {
                awesomeFragment.setAnimation(PresentAnimation.Fade);
                supportFragmentManager.popBackStack(name, 1);
            }
        }
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public boolean activityHasFormerRoot() {
        return this.hasFormerRoot;
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public void setStatusBarTranslucent(boolean z) {
        if (this.statusBarTranslucent != z) {
            this.statusBarTranslucent = z;
            AppUtils.setStatusBarTranslucent(getWindow(), z);
            onStatusBarTranslucentChanged(z);
        }
    }

    @Override // me.listenzz.navigation.PresentableActivity
    public boolean isStatusBarTranslucent() {
        return this.statusBarTranslucent;
    }

    /* access modifiers changed from: protected */
    public void onStatusBarTranslucentChanged(boolean z) {
        List<AwesomeFragment> fragmentsAtAddedList = getFragmentsAtAddedList();
        int size = fragmentsAtAddedList.size();
        for (int i = 0; i < size; i++) {
            fragmentsAtAddedList.get(i).onStatusBarTranslucentChanged(z);
        }
    }

    public List<AwesomeFragment> getFragmentsAtAddedList() {
        ArrayList arrayList = new ArrayList();
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        int size = fragments.size();
        for (int i = 0; i < size; i++) {
            Fragment fragment = fragments.get(i);
            if (fragment instanceof AwesomeFragment) {
                arrayList.add((AwesomeFragment) fragment);
            }
        }
        return arrayList;
    }

    @Nullable
    public DialogFragment getDialogFragment() {
        return FragmentHelper.getDialogFragment(getSupportFragmentManager());
    }

    public Window getCurrentWindow() {
        DialogFragment dialogFragment = getDialogFragment();
        if (dialogFragment == null || !dialogFragment.isAdded()) {
            return getWindow();
        }
        return dialogFragment.getDialog().getWindow();
    }

    /* access modifiers changed from: protected */
    public void scheduleTaskAtStarted(Runnable runnable) {
        scheduleTaskAtStarted(runnable, false);
    }

    /* access modifiers changed from: protected */
    public void scheduleTaskAtStarted(Runnable runnable, boolean z) {
        this.lifecycleDelegate.scheduleTaskAtStarted(runnable, z);
    }
}
