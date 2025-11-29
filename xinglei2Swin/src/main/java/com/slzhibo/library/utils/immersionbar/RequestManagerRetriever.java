package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Handler.Callback;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;

class RequestManagerRetriever implements Callback {
    private static final int ID_REMOVE_FRAGMENT_MANAGER = 1;
    private static final int ID_REMOVE_SUPPORT_FRAGMENT_MANAGER = 2;
    private Handler mHandler;
    private final Map<FragmentManager, RequestManagerFragment> mPendingFragments;
    private final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> mPendingSupportFragments;
    private String mTag;

    private static class Holder {
        private static final RequestManagerRetriever INSTANCE = new RequestManagerRetriever();

        private Holder() {
        }
    }

    static RequestManagerRetriever getInstance() {
        return Holder.INSTANCE;
    }

    private RequestManagerRetriever() {
        this.mTag = ImmersionBar.class.getName();
        this.mPendingFragments = new HashMap();
        this.mPendingSupportFragments = new HashMap();
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    public ImmersionBar get(Activity activity) {
        checkNotNull(activity, "activity is null");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mTag);
        stringBuilder.append(System.identityHashCode(activity));
        String stringBuilder2 = stringBuilder.toString();
        if (activity instanceof FragmentActivity) {
            return getSupportFragment(((FragmentActivity) activity).getSupportFragmentManager(), stringBuilder2).get(activity);
        }
        return getFragment(activity.getFragmentManager(), stringBuilder2).get(activity);
    }

    public ImmersionBar get(Fragment fragment, boolean z) {
        checkNotNull(fragment, "fragment is null");
        checkNotNull(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            checkNotNull(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.mTag;
        if (z) {
            z = new StringBuilder();
            z.append(str);
            z.append(fragment.getClass().getName());
            z = z.toString();
        } else {
            z = new StringBuilder();
            z.append(str);
            z.append(System.identityHashCode(fragment));
            z = z.toString();
        }
        return getSupportFragment(fragment.getChildFragmentManager(), z).get(fragment);
    }

    @RequiresApi(api = 17)
    public ImmersionBar get(android.app.Fragment fragment, boolean z) {
        checkNotNull(fragment, "fragment is null");
        checkNotNull(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof android.app.DialogFragment) {
            checkNotNull(((android.app.DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.mTag;
        if (z) {
            z = new StringBuilder();
            z.append(str);
            z.append(fragment.getClass().getName());
            z = z.toString();
        } else {
            z = new StringBuilder();
            z.append(str);
            z.append(System.identityHashCode(fragment));
            z = z.toString();
        }
        return getFragment(fragment.getChildFragmentManager(), z).get(fragment);
    }

    public ImmersionBar get(Activity activity, Dialog dialog) {
        checkNotNull(activity, "activity is null");
        checkNotNull(dialog, "dialog is null");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mTag);
        stringBuilder.append(System.identityHashCode(dialog));
        String stringBuilder2 = stringBuilder.toString();
        if (activity instanceof FragmentActivity) {
            return getSupportFragment(((FragmentActivity) activity).getSupportFragmentManager(), stringBuilder2).get(activity, dialog);
        }
        return getFragment(activity.getFragmentManager(), stringBuilder2).get(activity, dialog);
    }

    public void destroy(Fragment fragment, boolean z) {
        if (fragment != null) {
            String str = this.mTag;
            if (z) {
                z = new StringBuilder();
                z.append(str);
                z.append(fragment.getClass().getName());
                z = z.toString();
            } else {
                z = new StringBuilder();
                z.append(str);
                z.append(System.identityHashCode(fragment));
                z = z.toString();
            }
            getSupportFragment(fragment.getChildFragmentManager(), z, true);
        }
    }

    public void destroy(Activity activity, Dialog dialog) {
        if (activity == null) {
            return;
        }
        if (dialog != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mTag);
            stringBuilder.append(System.identityHashCode(dialog));
            String stringBuilder2 = stringBuilder.toString();
            if (activity instanceof FragmentActivity) {
                SupportRequestManagerFragment supportFragment = getSupportFragment(((FragmentActivity) activity).getSupportFragmentManager(), stringBuilder2, true);
                if (supportFragment != null) {
                    supportFragment.get(activity, dialog).onDestroy();
                    return;
                }
                return;
            }
            RequestManagerFragment fragment = getFragment(activity.getFragmentManager(), stringBuilder2, true);
            if (fragment != null) {
                fragment.get(activity, dialog).onDestroy();
            }
        }
    }

    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.mPendingFragments.remove((FragmentManager) message.obj);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.mPendingSupportFragments.remove((androidx.fragment.app.FragmentManager) message.obj);
            return true;
        }
    }

    private RequestManagerFragment getFragment(FragmentManager fragmentManager, String str) {
        return getFragment(fragmentManager, str, false);
    }

    private RequestManagerFragment getFragment(FragmentManager fragmentManager, String str, boolean z) {
        android.app.Fragment fragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (fragment == null) {
            fragment = (RequestManagerFragment) this.mPendingFragments.get(fragmentManager);
            if (fragment == null) {
                if (z) {
                    return null;
                }
                fragment = new RequestManagerFragment();
                this.mPendingFragments.put(fragmentManager, fragment);
                fragmentManager.beginTransaction().add(fragment, str).commitAllowingStateLoss();
                this.mHandler.obtainMessage(1, fragmentManager).sendToTarget();
            }
        }
        if (!z) {
            return fragment;
        }
        fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
        return null;
    }

    private SupportRequestManagerFragment getSupportFragment(androidx.fragment.app.FragmentManager fragmentManager, String str) {
        return getSupportFragment(fragmentManager, str, false);
    }

    private SupportRequestManagerFragment getSupportFragment(androidx.fragment.app.FragmentManager fragmentManager, String str, boolean z) {
        Fragment fragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (fragment == null) {
            fragment = (SupportRequestManagerFragment) this.mPendingSupportFragments.get(fragmentManager);
            if (fragment == null) {
                if (z) {
                    return null;
                }
                fragment = new SupportRequestManagerFragment();
                this.mPendingSupportFragments.put(fragmentManager, fragment);
                fragmentManager.beginTransaction().add(fragment, str).commitAllowingStateLoss();
                this.mHandler.obtainMessage(2, fragmentManager).sendToTarget();
            }
        }
        if (!z) {
            return fragment;
        }
        fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
        return null;
    }

    private static <T> void checkNotNull(@Nullable T t, @NonNull String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }
}
