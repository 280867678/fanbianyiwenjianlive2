package me.listenzz.navigation;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.util.Log;
import java.util.List;

public class FragmentHelper {
    private static final String TAG = "Navigation";

    @NonNull
    public static Bundle getArguments(@NonNull Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments;
        }
        Bundle bundle = new Bundle();
        fragment.setArguments(bundle);
        return bundle;
    }

    public static void executePendingTransactionsSafe(@NonNull FragmentManager fragmentManager) {
        try {
            fragmentManager.executePendingTransactions();
        } catch (IllegalStateException e) {
            Log.wtf("Navigation", e);
        }
    }

    public static void addFragmentToBackStack(@NonNull FragmentManager fragmentManager, int i, @NonNull AwesomeFragment awesomeFragment, @NonNull PresentAnimation presentAnimation) {
        if (!fragmentManager.isDestroyed()) {
            executePendingTransactionsSafe(fragmentManager);
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.setReorderingAllowed(true);
            beginTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            AwesomeFragment awesomeFragment2 = (AwesomeFragment) fragmentManager.findFragmentById(i);
            if (awesomeFragment2 != null && awesomeFragment2.isAdded()) {
                awesomeFragment2.setAnimation(presentAnimation);
                beginTransaction.hide(awesomeFragment2);
            }
            awesomeFragment.setAnimation(presentAnimation);
            beginTransaction.add(i, awesomeFragment, awesomeFragment.getSceneId());
            beginTransaction.addToBackStack(awesomeFragment.getSceneId());
            beginTransaction.commit();
        }
    }

    public static void addFragmentToAddedList(@NonNull FragmentManager fragmentManager, int i, @NonNull AwesomeFragment awesomeFragment) {
        addFragmentToAddedList(fragmentManager, i, awesomeFragment, true);
    }

    public static void addFragmentToAddedList(@NonNull FragmentManager fragmentManager, int i, @NonNull AwesomeFragment awesomeFragment, boolean z) {
        if (!fragmentManager.isDestroyed()) {
            executePendingTransactionsSafe(fragmentManager);
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.add(i, awesomeFragment, awesomeFragment.getSceneId());
            if (z) {
                beginTransaction.setPrimaryNavigationFragment(awesomeFragment);
            }
            beginTransaction.commit();
        }
    }

    @Nullable
    public static AwesomeFragment getLatterFragment(@NonNull FragmentManager fragmentManager, @NonNull AwesomeFragment awesomeFragment) {
        AwesomeFragment awesomeFragment2;
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        int findIndexAtBackStack = findIndexAtBackStack(fragmentManager, awesomeFragment);
        if (findIndexAtBackStack <= -1 || findIndexAtBackStack >= backStackEntryCount - 1 || (awesomeFragment2 = (AwesomeFragment) fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(findIndexAtBackStack + 1).getName())) == null || !awesomeFragment2.isAdded()) {
            return null;
        }
        return awesomeFragment2;
    }

    @Nullable
    public static AwesomeFragment getAheadFragment(@NonNull FragmentManager fragmentManager, @NonNull AwesomeFragment awesomeFragment) {
        AwesomeFragment awesomeFragment2;
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        int findIndexAtBackStack = findIndexAtBackStack(fragmentManager, awesomeFragment);
        if (findIndexAtBackStack <= 0 || findIndexAtBackStack >= backStackEntryCount || (awesomeFragment2 = (AwesomeFragment) fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(findIndexAtBackStack - 1).getName())) == null || !awesomeFragment2.isAdded()) {
            return null;
        }
        return awesomeFragment2;
    }

    public static int findIndexAtBackStack(@NonNull FragmentManager fragmentManager, @NonNull AwesomeFragment awesomeFragment) {
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        int i = -1;
        for (int i2 = 0; i2 < backStackEntryCount; i2++) {
            FragmentManager.BackStackEntry backStackEntryAt = fragmentManager.getBackStackEntryAt(i2);
            String tag = awesomeFragment.getTag();
            if (tag != null && tag.equals(backStackEntryAt.getName())) {
                i = i2;
            }
        }
        return i;
    }

    @Nullable
    public static Fragment findDescendantFragment(@NonNull FragmentManager fragmentManager, @NonNull String str) {
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(str);
        if (findFragmentByTag == null) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            while (true) {
                size--;
                if (size <= -1) {
                    break;
                }
                Fragment fragment = fragments.get(size);
                if (fragment.isAdded()) {
                    if (fragment instanceof AwesomeFragment) {
                        AwesomeFragment awesomeFragment = (AwesomeFragment) fragment;
                        if (awesomeFragment.getSceneId().equals(str)) {
                            findFragmentByTag = awesomeFragment;
                        }
                    }
                    if (findFragmentByTag == null) {
                        findFragmentByTag = findDescendantFragment(fragment.getChildFragmentManager(), str);
                    }
                    if (findFragmentByTag != null) {
                        break;
                    }
                }
            }
        }
        return findFragmentByTag;
    }

    @Nullable
    public static DialogFragment getDialogFragment(@NonNull FragmentManager fragmentManager) {
        Fragment primaryNavigationFragment = fragmentManager.getPrimaryNavigationFragment();
        if (primaryNavigationFragment == null || !primaryNavigationFragment.isAdded()) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            while (true) {
                size--;
                if (size <= -1) {
                    return null;
                }
                Fragment fragment = fragments.get(size);
                if (fragment.isAdded()) {
                    if (fragment instanceof DialogFragment) {
                        DialogFragment dialogFragment = (DialogFragment) fragment;
                        if (dialogFragment.getShowsDialog()) {
                            return dialogFragment;
                        }
                    }
                    return getDialogFragment(fragment.getChildFragmentManager());
                }
            }
        } else {
            if (primaryNavigationFragment instanceof DialogFragment) {
                DialogFragment dialogFragment2 = (DialogFragment) primaryNavigationFragment;
                if (dialogFragment2.getShowsDialog()) {
                    return dialogFragment2;
                }
            }
            return getDialogFragment(primaryNavigationFragment.getChildFragmentManager());
        }
    }
}
