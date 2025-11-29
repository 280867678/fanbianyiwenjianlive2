package p067e.p248k.p249a;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.FragmentActivity;
import com.gyf.immersionbar.RequestManagerFragment;
import com.gyf.immersionbar.SupportRequestManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* renamed from: e.k.a.p */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: b */
    public String f17135b;

    /* renamed from: c */
    public Handler f17136c;

    /* renamed from: d */
    public final Map<FragmentManager, RequestManagerFragment> f17137d;

    /* renamed from: e */
    public final Map<android.support.p001v4.app.FragmentManager, SupportRequestManagerFragment> f17138e;

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: e.k.a.p$b */
    /* loaded from: classes.dex */
    public static class C4705b {

        /* renamed from: a */
        public static final RequestManagerRetriever f17139a = new RequestManagerRetriever();
    }

    /* renamed from: a */
    public static RequestManagerRetriever m5006a() {
        return C4705b.f17139a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f17137d.remove((FragmentManager) message.obj);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f17138e.remove((android.support.p001v4.app.FragmentManager) message.obj);
            return true;
        }
    }

    public RequestManagerRetriever() {
        this.f17135b = ImmersionBar.class.getName();
        this.f17137d = new HashMap();
        this.f17138e = new HashMap();
        this.f17136c = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public ImmersionBar m5005a(Activity activity) {
        m5000a(activity, "activity is null");
        String str = this.f17135b + System.identityHashCode(activity);
        if (activity instanceof FragmentActivity) {
            return m5002a(((FragmentActivity) activity).getSupportFragmentManager(), str).m18793a(activity);
        }
        return m5004a(activity.getFragmentManager(), str).m18794a(activity);
    }

    /* renamed from: a */
    public final RequestManagerFragment m5004a(FragmentManager fragmentManager, String str) {
        return m5003a(fragmentManager, str, false);
    }

    /* renamed from: a */
    public final RequestManagerFragment m5003a(FragmentManager fragmentManager, String str, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (requestManagerFragment == null && (requestManagerFragment = this.f17137d.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            requestManagerFragment = new RequestManagerFragment();
            this.f17137d.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, str).commitAllowingStateLoss();
            this.f17136c.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (!z) {
            return requestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(requestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    /* renamed from: a */
    public final SupportRequestManagerFragment m5002a(android.support.p001v4.app.FragmentManager fragmentManager, String str) {
        return m5001a(fragmentManager, str, false);
    }

    /* renamed from: a */
    public final SupportRequestManagerFragment m5001a(android.support.p001v4.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f17138e.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f17138e.put(fragmentManager, supportRequestManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment, str).commitAllowingStateLoss();
            this.f17136c.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (!z) {
            return supportRequestManagerFragment;
        }
        fragmentManager.beginTransaction().remove(supportRequestManagerFragment).commitAllowingStateLoss();
        return null;
    }

    /* renamed from: a */
    public static <T> void m5000a(@Nullable T t, @NonNull String str) {
        if (t == null) {
            throw new NullPointerException(str);
        }
    }
}
