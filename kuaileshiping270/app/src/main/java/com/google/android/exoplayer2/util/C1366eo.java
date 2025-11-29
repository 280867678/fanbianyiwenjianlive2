package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.SupportRequestBarManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.eo */
/* loaded from: classes6.dex */
public class C1366eo implements Handler.Callback {
    public final Map<String, SupportRequestBarManagerFragment> OooO;
    public final String OooO0Oo;
    public final Map<FragmentManager, FragmentC1329do> OooO0o;
    public final Handler OooO0o0;
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestBarManagerFragment> OooO0oO;
    public final Map<String, FragmentC1329do> OooO0oo;

    /* renamed from: com.google.android.exoplayer2.util.eo$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 {
        public static final C1366eo OooO00o = new C1366eo();
    }

    public static <T> void OooO00o(@Nullable T t, @NonNull String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }

    public static C1366eo OooO0o() {
        return OooO0O0.OooO00o;
    }

    public C1934un OooO0O0(Activity activity, boolean z) {
        OooO00o(activity, "activity is null");
        String str = this.OooO0Oo + activity.getClass().getName();
        if (!z) {
            str = str + System.identityHashCode(activity) + ".tag.notOnly.";
        }
        if (activity instanceof FragmentActivity) {
            return OooO0oO(((FragmentActivity) activity).getSupportFragmentManager(), str).OooO0Oo(activity);
        }
        return OooO0Oo(activity.getFragmentManager(), str).OooO00o(activity);
    }

    public C1934un OooO0OO(Fragment fragment, boolean z) {
        OooO00o(fragment, "fragment is null");
        OooO00o(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            OooO00o(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.OooO0Oo + fragment.getClass().getName();
        if (!z) {
            str = str + System.identityHashCode(fragment) + ".tag.notOnly.";
        }
        return OooO0oO(fragment.getChildFragmentManager(), str).OooO0Oo(fragment);
    }

    public final FragmentC1329do OooO0Oo(FragmentManager fragmentManager, String str) {
        return OooO0o0(fragmentManager, str, false);
    }

    public final FragmentC1329do OooO0o0(FragmentManager fragmentManager, String str, boolean z) {
        FragmentC1329do doVar = (FragmentC1329do) fragmentManager.findFragmentByTag(str);
        if (doVar == null && (doVar = this.OooO0o.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                    if (fragment instanceof FragmentC1329do) {
                        String tag = fragment.getTag();
                        if (tag == null) {
                            fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                        } else if (tag.contains(".tag.notOnly.")) {
                            fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                        }
                    }
                }
            }
            doVar = new FragmentC1329do();
            this.OooO0o.put(fragmentManager, doVar);
            fragmentManager.beginTransaction().add(doVar, str).commitAllowingStateLoss();
            this.OooO0o0.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (!z) {
            return doVar;
        }
        if (this.OooO0oo.get(str) == null) {
            this.OooO0oo.put(str, doVar);
            fragmentManager.beginTransaction().remove(doVar).commitAllowingStateLoss();
            this.OooO0o0.obtainMessage(3, str).sendToTarget();
        }
        return null;
    }

    public final SupportRequestBarManagerFragment OooO0oO(androidx.fragment.app.FragmentManager fragmentManager, String str) {
        return OooO0oo(fragmentManager, str, false);
    }

    public final SupportRequestBarManagerFragment OooO0oo(androidx.fragment.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestBarManagerFragment supportRequestBarManagerFragment = (SupportRequestBarManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestBarManagerFragment == null && (supportRequestBarManagerFragment = this.OooO0oO.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            for (Fragment fragment : fragmentManager.getFragments()) {
                if (fragment instanceof SupportRequestBarManagerFragment) {
                    String tag = fragment.getTag();
                    if (tag == null) {
                        fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                    } else if (tag.contains(".tag.notOnly.")) {
                        fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                    }
                }
            }
            supportRequestBarManagerFragment = new SupportRequestBarManagerFragment();
            this.OooO0oO.put(fragmentManager, supportRequestBarManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestBarManagerFragment, str).commitAllowingStateLoss();
            this.OooO0o0.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (!z) {
            return supportRequestBarManagerFragment;
        }
        if (this.OooO.get(str) == null) {
            this.OooO.put(str, supportRequestBarManagerFragment);
            fragmentManager.beginTransaction().remove(supportRequestBarManagerFragment).commitAllowingStateLoss();
            this.OooO0o0.obtainMessage(4, str).sendToTarget();
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.OooO0o.remove((FragmentManager) message.obj);
            return true;
        } else if (i == 2) {
            this.OooO0oO.remove((androidx.fragment.app.FragmentManager) message.obj);
            return true;
        } else if (i == 3) {
            this.OooO0oo.remove((String) message.obj);
            return true;
        } else if (i != 4) {
            return false;
        } else {
            this.OooO.remove((String) message.obj);
            return true;
        }
    }

    public C1366eo() {
        this.OooO0Oo = C1934un.class.getName() + ".";
        this.OooO0o = new HashMap();
        this.OooO0oO = new HashMap();
        this.OooO0oo = new HashMap();
        this.OooO = new HashMap();
        this.OooO0o0 = new Handler(Looper.getMainLooper(), this);
    }
}
