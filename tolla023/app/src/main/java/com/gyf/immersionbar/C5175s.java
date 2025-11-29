package com.gyf.immersionbar;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.s */
/* loaded from: classes.dex */
public class C5175s implements Handler.Callback {

    /* renamed from: a */
    private String f19950a;

    /* renamed from: b */
    private Handler f19951b;

    /* renamed from: c */
    private final Map<FragmentManager, FragmentC5174r> f19952c;

    /* renamed from: d */
    private final Map<AbstractC0557j, SupportRequestManagerFragment> f19953d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.s$b */
    /* loaded from: classes.dex */
    public static class C5177b {

        /* renamed from: a */
        private static final C5175s f19954a = new C5175s();
    }

    private C5175s() {
        this.f19950a = C5160h.class.getName();
        this.f19952c = new HashMap();
        this.f19953d = new HashMap();
        this.f19951b = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    private static <T> void m9252a(T t, String str) {
        Objects.requireNonNull(t, str);
    }

    /* renamed from: d */
    private FragmentC5174r m9249d(FragmentManager fragmentManager, String str) {
        return m9248e(fragmentManager, str, false);
    }

    /* renamed from: e */
    private FragmentC5174r m9248e(FragmentManager fragmentManager, String str, boolean z) {
        FragmentC5174r fragmentC5174r = (FragmentC5174r) fragmentManager.findFragmentByTag(str);
        if (fragmentC5174r == null && (fragmentC5174r = this.f19952c.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            fragmentC5174r = new FragmentC5174r();
            this.f19952c.put(fragmentManager, fragmentC5174r);
            fragmentManager.beginTransaction().add(fragmentC5174r, str).commitAllowingStateLoss();
            this.f19951b.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (z) {
            fragmentManager.beginTransaction().remove(fragmentC5174r).commitAllowingStateLoss();
            return null;
        }
        return fragmentC5174r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C5175s m9247f() {
        return C5177b.f19954a;
    }

    /* renamed from: g */
    private SupportRequestManagerFragment m9246g(AbstractC0557j abstractC0557j, String str) {
        return m9245h(abstractC0557j, str, false);
    }

    /* renamed from: h */
    private SupportRequestManagerFragment m9245h(AbstractC0557j abstractC0557j, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0557j.m25221Y(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f19953d.get(abstractC0557j)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f19953d.put(abstractC0557j, supportRequestManagerFragment);
            abstractC0557j.m25198i().m25096e(supportRequestManagerFragment, str).mo25092i();
            this.f19951b.obtainMessage(2, abstractC0557j).sendToTarget();
        }
        if (z) {
            abstractC0557j.m25198i().mo25085p(supportRequestManagerFragment).mo25092i();
            return null;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: b */
    public C5160h m9251b(Activity activity) {
        m9252a(activity, "activity is null");
        String str = this.f19950a + System.identityHashCode(activity);
        return activity instanceof FragmentActivity ? m9246g(((FragmentActivity) activity).m25370m0(), str).m9393L(activity) : m9249d(activity.getFragmentManager(), str).m9253a(activity);
    }

    /* renamed from: c */
    public C5160h m9250c(Fragment fragment, boolean z) {
        StringBuilder sb;
        m9252a(fragment, "fragment is null");
        m9252a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            m9252a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.f19950a;
        if (z) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(fragment.getClass().getName());
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(System.identityHashCode(fragment));
        }
        return m9246g(fragment.getChildFragmentManager(), sb.toString()).m9393L(fragment);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        int i = message.what;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f19952c;
        } else if (i != 2) {
            return false;
        } else {
            obj = (AbstractC0557j) message.obj;
            map = this.f19953d;
        }
        map.remove(obj);
        return true;
    }
}
