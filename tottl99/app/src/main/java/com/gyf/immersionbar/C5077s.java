package com.gyf.immersionbar;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.s */
/* loaded from: classes.dex */
public class C5077s implements Handler.Callback {

    /* renamed from: a */
    private String f19764a;

    /* renamed from: b */
    private Handler f19765b;

    /* renamed from: c */
    private final Map<FragmentManager, FragmentC5076r> f19766c;

    /* renamed from: d */
    private final Map<AbstractC0546j, SupportRequestManagerFragment> f19767d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.s$b */
    /* loaded from: classes.dex */
    public static class C5079b {

        /* renamed from: a */
        private static final C5077s f19768a = new C5077s();
    }

    private C5077s() {
        this.f19764a = C5062h.class.getName();
        this.f19766c = new HashMap();
        this.f19767d = new HashMap();
        this.f19765b = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    private static <T> void m22764a(T t, String str) {
        Objects.requireNonNull(t, str);
    }

    /* renamed from: d */
    private FragmentC5076r m22765d(FragmentManager fragmentManager, String str) {
        return m22766e(fragmentManager, str, false);
    }

    /* renamed from: e */
    private FragmentC5076r m22766e(FragmentManager fragmentManager, String str, boolean z) {
        FragmentC5076r fragmentC5076r = (FragmentC5076r) fragmentManager.findFragmentByTag(str);
        if (fragmentC5076r == null && (fragmentC5076r = this.f19766c.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            fragmentC5076r = new FragmentC5076r();
            this.f19766c.put(fragmentManager, fragmentC5076r);
            fragmentManager.beginTransaction().add(fragmentC5076r, str).commitAllowingStateLoss();
            this.f19765b.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (z) {
            fragmentManager.beginTransaction().remove(fragmentC5076r).commitAllowingStateLoss();
            return null;
        }
        return fragmentC5076r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C5077s m22767f() {
        return C5079b.f19768a;
    }

    /* renamed from: g */
    private SupportRequestManagerFragment m22768g(AbstractC0546j abstractC0546j, String str) {
        return m22769h(abstractC0546j, str, false);
    }

    /* renamed from: h */
    private SupportRequestManagerFragment m22769h(AbstractC0546j abstractC0546j, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0546j.mo3345Y(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f19767d.get(abstractC0546j)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f19767d.put(abstractC0546j, supportRequestManagerFragment);
            abstractC0546j.mo3359i().mo3472e(supportRequestManagerFragment, str).mo3234i();
            this.f19765b.obtainMessage(2, abstractC0546j).sendToTarget();
        }
        if (z) {
            abstractC0546j.mo3359i().mo3240p(supportRequestManagerFragment).mo3234i();
            return null;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: b */
    public C5062h mo18481b(Activity activity) {
        m22764a(activity, "activity is null");
        String str = this.f19764a + System.identityHashCode(activity);
        return activity instanceof FragmentActivity ? m22768g(((FragmentActivity) activity).mo3155c0(), str).mo18400I(activity) : m22765d(activity.getFragmentManager(), str).mo18476a(activity);
    }

    /* renamed from: c */
    public C5062h mo18482c(Fragment fragment, boolean z) {
        StringBuilder sb;
        m22764a(fragment, "fragment is null");
        m22764a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            m22764a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.f19764a;
        if (z) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(fragment.getClass().getName());
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(System.identityHashCode(fragment));
        }
        return m22768g(fragment.getChildFragmentManager(), sb.toString()).mo18400I(fragment);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        int i = message.what;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f19766c;
        } else if (i != 2) {
            return false;
        } else {
            obj = (AbstractC0546j) message.obj;
            map = this.f19767d;
        }
        map.remove(obj);
        return true;
    }
}
