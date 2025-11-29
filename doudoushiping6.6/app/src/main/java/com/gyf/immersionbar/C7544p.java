package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.p */
/* loaded from: classes4.dex */
public class C7544p implements Handler.Callback {

    /* renamed from: c */
    private static final int f25247c = 1;

    /* renamed from: d */
    private static final int f25248d = 2;

    /* renamed from: a */
    private String f25249a;

    /* renamed from: b */
    private Handler f25250b;

    /* renamed from: e */
    private final Map<FragmentManager, RequestManagerFragment> f25251e;

    /* renamed from: f */
    private final Map<android.support.p019v4.app.FragmentManager, SupportRequestManagerFragment> f25252f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.p$a */
    /* loaded from: classes4.dex */
    public static class C7546a {

        /* renamed from: a */
        private static final C7544p f25253a = new C7544p();

        private C7546a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7544p m44617a() {
        return C7546a.f25253a;
    }

    private C7544p() {
        this.f25249a = C7532h.class.getName();
        this.f25251e = new HashMap();
        this.f25252f = new HashMap();
        this.f25250b = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public C7532h m44616a(Activity activity) {
        m44608a(activity, "activity is null");
        if (activity instanceof FragmentActivity) {
            android.support.p019v4.app.FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            return m44610a(supportFragmentManager, this.f25249a + activity.toString()).m44866a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        return m44613a(fragmentManager, this.f25249a + activity.toString()).m44868a(activity);
    }

    /* renamed from: a */
    public C7532h m44611a(Fragment fragment) {
        m44608a(fragment, "fragment is null");
        m44608a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            m44608a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        android.support.p019v4.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        return m44610a(childFragmentManager, this.f25249a + fragment.toString()).m44866a(fragment);
    }

    @AbstractC0213ak(m72228b = 17)
    /* renamed from: a */
    public C7532h m44614a(android.app.Fragment fragment) {
        m44608a(fragment, "fragment is null");
        m44608a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof android.app.DialogFragment) {
            m44608a(((android.app.DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        return m44613a(childFragmentManager, this.f25249a + fragment.toString()).m44868a(fragment);
    }

    /* renamed from: a */
    public C7532h m44615a(Activity activity, Dialog dialog) {
        m44608a(activity, "activity is null");
        m44608a(dialog, "dialog is null");
        if (activity instanceof FragmentActivity) {
            android.support.p019v4.app.FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            return m44610a(supportFragmentManager, this.f25249a + dialog.toString()).m44867a(activity, dialog);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        return m44613a(fragmentManager, this.f25249a + dialog.toString()).m44869a(activity, dialog);
    }

    /* renamed from: b */
    public void m44607b(Activity activity, Dialog dialog) {
        if (activity != null && dialog != null) {
            if (activity instanceof FragmentActivity) {
                android.support.p019v4.app.FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                SupportRequestManagerFragment a = m44609a(supportFragmentManager, this.f25249a + dialog.toString(), true);
                if (a != null) {
                    a.m44867a(activity, dialog).m44701g();
                    return;
                }
                return;
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            RequestManagerFragment a2 = m44612a(fragmentManager, this.f25249a + dialog.toString(), true);
            if (a2 != null) {
                a2.m44869a(activity, dialog).m44701g();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f25251e.remove((FragmentManager) message.obj);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f25252f.remove((android.support.p019v4.app.FragmentManager) message.obj);
            return true;
        }
    }

    /* renamed from: a */
    private RequestManagerFragment m44613a(FragmentManager fragmentManager, String str) {
        return m44612a(fragmentManager, str, false);
    }

    /* renamed from: a */
    private RequestManagerFragment m44612a(FragmentManager fragmentManager, String str, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (requestManagerFragment == null && (requestManagerFragment = this.f25251e.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            requestManagerFragment = new RequestManagerFragment();
            this.f25251e.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, str).commitAllowingStateLoss();
            this.f25250b.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (!z) {
            return requestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(requestManagerFragment).commit();
        return null;
    }

    /* renamed from: a */
    private SupportRequestManagerFragment m44610a(android.support.p019v4.app.FragmentManager fragmentManager, String str) {
        return m44609a(fragmentManager, str, false);
    }

    /* renamed from: a */
    private SupportRequestManagerFragment m44609a(android.support.p019v4.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f25252f.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f25252f.put(fragmentManager, supportRequestManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment, str).commitAllowingStateLoss();
            this.f25250b.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (!z) {
            return supportRequestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(supportRequestManagerFragment).commit();
        return null;
    }

    /* renamed from: a */
    private static <T> void m44608a(@AbstractC0209ag T t, @AbstractC0208af String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }
}
