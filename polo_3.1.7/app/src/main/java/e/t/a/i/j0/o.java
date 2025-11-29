package e.t.a.i.j0;

import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.immersionbar.RequestManagerFragment;
import com.slzhibo.library.utils.immersionbar.SupportRequestManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes2.dex */
public class o implements Handler.Callback {

    /* renamed from: b  reason: collision with root package name */
    public String f13935b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f13936c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<FragmentManager, RequestManagerFragment> f13937d;

    /* renamed from: e  reason: collision with root package name */
    public final Map<android.support.v4.app.FragmentManager, SupportRequestManagerFragment> f13938e;

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final o f13939a = new o();
    }

    public static o a() {
        return b.f13939a;
    }

    public ImmersionBar b(Fragment fragment, boolean z) {
        String str;
        a(fragment, "fragment is null");
        a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str2 = this.f13935b;
        if (z) {
            str = str2 + fragment.getClass().getName();
        } else {
            str = str2 + System.identityHashCode(fragment);
        }
        return a(fragment.getChildFragmentManager(), str).a(fragment);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            this.f13937d.remove((FragmentManager) message.obj);
            return true;
        } else if (i2 != 2) {
            return false;
        } else {
            this.f13938e.remove((android.support.v4.app.FragmentManager) message.obj);
            return true;
        }
    }

    public o() {
        this.f13935b = ImmersionBar.class.getName();
        this.f13937d = new HashMap();
        this.f13938e = new HashMap();
        this.f13936c = new Handler(Looper.getMainLooper(), this);
    }

    public ImmersionBar a(Activity activity) {
        a(activity, "activity is null");
        String str = this.f13935b + System.identityHashCode(activity);
        if (activity instanceof FragmentActivity) {
            return a(((FragmentActivity) activity).getSupportFragmentManager(), str).a(activity);
        }
        return a(activity.getFragmentManager(), str).a(activity);
    }

    @RequiresApi(api = 17)
    public ImmersionBar a(android.app.Fragment fragment, boolean z) {
        String str;
        a(fragment, "fragment is null");
        a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof android.app.DialogFragment) {
            a(((android.app.DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str2 = this.f13935b;
        if (z) {
            str = str2 + fragment.getClass().getName();
        } else {
            str = str2 + System.identityHashCode(fragment);
        }
        return a(fragment.getChildFragmentManager(), str).a(fragment);
    }

    public ImmersionBar b(Activity activity, Dialog dialog) {
        a(activity, "activity is null");
        a(dialog, "dialog is null");
        String str = this.f13935b + System.identityHashCode(dialog);
        if (activity instanceof FragmentActivity) {
            return a(((FragmentActivity) activity).getSupportFragmentManager(), str).a(activity, dialog);
        }
        return a(activity.getFragmentManager(), str).a(activity, dialog);
    }

    public void a(Fragment fragment, boolean z) {
        String str;
        if (fragment != null) {
            String str2 = this.f13935b;
            if (z) {
                str = str2 + fragment.getClass().getName();
            } else {
                str = str2 + System.identityHashCode(fragment);
            }
            a(fragment.getChildFragmentManager(), str, true);
        }
    }

    public void a(Activity activity, Dialog dialog) {
        if (activity != null && dialog != null) {
            String str = this.f13935b + System.identityHashCode(dialog);
            if (activity instanceof FragmentActivity) {
                SupportRequestManagerFragment a2 = a(((FragmentActivity) activity).getSupportFragmentManager(), str, true);
                if (a2 != null) {
                    a2.a(activity, dialog).onDestroy();
                    return;
                }
                return;
            }
            RequestManagerFragment a3 = a(activity.getFragmentManager(), str, true);
            if (a3 != null) {
                a3.a(activity, dialog).onDestroy();
            }
        }
    }

    public final RequestManagerFragment a(FragmentManager fragmentManager, String str) {
        return a(fragmentManager, str, false);
    }

    public final RequestManagerFragment a(FragmentManager fragmentManager, String str, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (requestManagerFragment == null && (requestManagerFragment = this.f13937d.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            requestManagerFragment = new RequestManagerFragment();
            this.f13937d.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, str).commitAllowingStateLoss();
            this.f13936c.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (!z) {
            return requestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(requestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    public final SupportRequestManagerFragment a(android.support.v4.app.FragmentManager fragmentManager, String str) {
        return a(fragmentManager, str, false);
    }

    public final SupportRequestManagerFragment a(android.support.v4.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f13938e.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f13938e.put(fragmentManager, supportRequestManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment, str).commitAllowingStateLoss();
            this.f13936c.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (!z) {
            return supportRequestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(supportRequestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    public static <T> void a(@Nullable T t, @NonNull String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }
}
