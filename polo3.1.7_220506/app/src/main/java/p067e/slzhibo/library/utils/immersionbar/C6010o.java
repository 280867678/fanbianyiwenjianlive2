package p067e.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.p001v4.app.DialogFragment;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentActivity;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.immersionbar.RequestManagerFragment;
import com.slzhibo.library.utils.immersionbar.SupportRequestManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RequestManagerRetriever.java */
/* renamed from: e.t.a.i.j0.o */
/* loaded from: classes2.dex */
public class C6010o implements Handler.Callback {

    /* renamed from: b */
    public String f20172b;

    /* renamed from: c */
    public Handler f20173c;

    /* renamed from: d */
    public final Map<FragmentManager, RequestManagerFragment> f20174d;

    /* renamed from: e */
    public final Map<android.support.p001v4.app.FragmentManager, SupportRequestManagerFragment> f20175e;

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: e.t.a.i.j0.o$b */
    /* loaded from: classes2.dex */
    public static class C6012b {

        /* renamed from: a */
        public static final C6010o f20176a = new C6010o();
    }

    /* renamed from: a */
    public static C6010o m1400a() {
        return C6012b.f20176a;
    }

    /* renamed from: b */
    public ImmersionBar m1389b(Fragment fragment, boolean z) {
        String str;
        m1391a(fragment, "fragment is null");
        m1391a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            m1391a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str2 = this.f20172b;
        if (z) {
            str = str2 + fragment.getClass().getName();
        } else {
            str = str2 + System.identityHashCode(fragment);
        }
        return m1393a(fragment.getChildFragmentManager(), str).m13131a(fragment);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f20174d.remove((FragmentManager) message.obj);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f20175e.remove((android.support.p001v4.app.FragmentManager) message.obj);
            return true;
        }
    }

    public C6010o() {
        this.f20172b = ImmersionBar.class.getName();
        this.f20174d = new HashMap();
        this.f20175e = new HashMap();
        this.f20173c = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public ImmersionBar m1399a(Activity activity) {
        m1391a(activity, "activity is null");
        String str = this.f20172b + System.identityHashCode(activity);
        if (activity instanceof FragmentActivity) {
            return m1393a(((FragmentActivity) activity).getSupportFragmentManager(), str).m13131a(activity);
        }
        return m1396a(activity.getFragmentManager(), str).m13133a(activity);
    }

    @RequiresApi(api = 17)
    /* renamed from: a */
    public ImmersionBar m1397a(android.app.Fragment fragment, boolean z) {
        String str;
        m1391a(fragment, "fragment is null");
        m1391a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof android.app.DialogFragment) {
            m1391a(((android.app.DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str2 = this.f20172b;
        if (z) {
            str = str2 + fragment.getClass().getName();
        } else {
            str = str2 + System.identityHashCode(fragment);
        }
        return m1396a(fragment.getChildFragmentManager(), str).m13133a(fragment);
    }

    /* renamed from: b */
    public ImmersionBar m1390b(Activity activity, Dialog dialog) {
        m1391a(activity, "activity is null");
        m1391a(dialog, "dialog is null");
        String str = this.f20172b + System.identityHashCode(dialog);
        if (activity instanceof FragmentActivity) {
            return m1393a(((FragmentActivity) activity).getSupportFragmentManager(), str).m13132a(activity, dialog);
        }
        return m1396a(activity.getFragmentManager(), str).m13134a(activity, dialog);
    }

    /* renamed from: a */
    public void m1394a(Fragment fragment, boolean z) {
        String str;
        if (fragment != null) {
            String str2 = this.f20172b;
            if (z) {
                str = str2 + fragment.getClass().getName();
            } else {
                str = str2 + System.identityHashCode(fragment);
            }
            m1392a(fragment.getChildFragmentManager(), str, true);
        }
    }

    /* renamed from: a */
    public void m1398a(Activity activity, Dialog dialog) {
        if (activity != null && dialog != null) {
            String str = this.f20172b + System.identityHashCode(dialog);
            if (activity instanceof FragmentActivity) {
                SupportRequestManagerFragment a = m1392a(((FragmentActivity) activity).getSupportFragmentManager(), str, true);
                if (a != null) {
                    a.m13132a(activity, dialog).onDestroy();
                    return;
                }
                return;
            }
            RequestManagerFragment a2 = m1395a(activity.getFragmentManager(), str, true);
            if (a2 != null) {
                a2.m13134a(activity, dialog).onDestroy();
            }
        }
    }

    /* renamed from: a */
    public final RequestManagerFragment m1396a(FragmentManager fragmentManager, String str) {
        return m1395a(fragmentManager, str, false);
    }

    /* renamed from: a */
    public final RequestManagerFragment m1395a(FragmentManager fragmentManager, String str, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (requestManagerFragment == null && (requestManagerFragment = this.f20174d.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            requestManagerFragment = new RequestManagerFragment();
            this.f20174d.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, str).commitAllowingStateLoss();
            this.f20173c.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (!z) {
            return requestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(requestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    /* renamed from: a */
    public final SupportRequestManagerFragment m1393a(android.support.p001v4.app.FragmentManager fragmentManager, String str) {
        return m1392a(fragmentManager, str, false);
    }

    /* renamed from: a */
    public final SupportRequestManagerFragment m1392a(android.support.p001v4.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f20175e.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f20175e.put(fragmentManager, supportRequestManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment, str).commitAllowingStateLoss();
            this.f20173c.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (!z) {
            return supportRequestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(supportRequestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    /* renamed from: a */
    public static <T> void m1391a(@Nullable T t, @NonNull String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }
}
