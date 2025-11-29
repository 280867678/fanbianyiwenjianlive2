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
public class C5102s implements Handler.Callback {

    /* renamed from: a */
    private String f19777a;

    /* renamed from: b */
    private Handler f19778b;

    /* renamed from: c */
    private final Map<FragmentManager, FragmentC5101r> f19779c;

    /* renamed from: d */
    private final Map<AbstractC0557j, SupportRequestManagerFragment> f19780d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.s$b */
    /* loaded from: classes.dex */
    public static class C5104b {

        /* renamed from: a */
        private static final C5102s f19781a = new C5102s();
    }

    private C5102s() {
        this.f19777a = C5087h.class.getName();
        this.f19779c = new HashMap();
        this.f19780d = new HashMap();
        this.f19778b = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    private static <T> void m8342a(T t, String str) {
        Objects.requireNonNull(t, str);
    }

    /* renamed from: d */
    private FragmentC5101r m8339d(FragmentManager fragmentManager, String str) {
        return m8338e(fragmentManager, str, false);
    }

    /* renamed from: e */
    private FragmentC5101r m8338e(FragmentManager fragmentManager, String str, boolean z) {
        FragmentC5101r fragmentC5101r = (FragmentC5101r) fragmentManager.findFragmentByTag(str);
        if (fragmentC5101r == null && (fragmentC5101r = this.f19779c.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            fragmentC5101r = new FragmentC5101r();
            this.f19779c.put(fragmentManager, fragmentC5101r);
            fragmentManager.beginTransaction().add(fragmentC5101r, str).commitAllowingStateLoss();
            this.f19778b.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (z) {
            fragmentManager.beginTransaction().remove(fragmentC5101r).commitAllowingStateLoss();
            return null;
        }
        return fragmentC5101r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C5102s m8337f() {
        return C5104b.f19781a;
    }

    /* renamed from: g */
    private SupportRequestManagerFragment m8336g(AbstractC0557j abstractC0557j, String str) {
        return m8335h(abstractC0557j, str, false);
    }

    /* renamed from: h */
    private SupportRequestManagerFragment m8335h(AbstractC0557j abstractC0557j, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0557j.m24186Y(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f19780d.get(abstractC0557j)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f19780d.put(abstractC0557j, supportRequestManagerFragment);
            abstractC0557j.m24163i().m24061e(supportRequestManagerFragment, str).mo24057i();
            this.f19778b.obtainMessage(2, abstractC0557j).sendToTarget();
        }
        if (z) {
            abstractC0557j.m24163i().mo24050p(supportRequestManagerFragment).mo24057i();
            return null;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: b */
    public C5087h m8341b(Activity activity) {
        m8342a(activity, "activity is null");
        String str = this.f19777a + System.identityHashCode(activity);
        return activity instanceof FragmentActivity ? m8336g(((FragmentActivity) activity).m24335c0(), str).m8483I(activity) : m8339d(activity.getFragmentManager(), str).m8343a(activity);
    }

    /* renamed from: c */
    public C5087h m8340c(Fragment fragment, boolean z) {
        StringBuilder sb;
        m8342a(fragment, "fragment is null");
        m8342a(fragment.getActivity(), "fragment.getActivity() is null");
        if (fragment instanceof DialogFragment) {
            m8342a(((DialogFragment) fragment).getDialog(), "fragment.getDialog() is null");
        }
        String str = this.f19777a;
        if (z) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(fragment.getClass().getName());
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(System.identityHashCode(fragment));
        }
        return m8336g(fragment.getChildFragmentManager(), sb.toString()).m8483I(fragment);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        int i = message.what;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f19779c;
        } else if (i != 2) {
            return false;
        } else {
            obj = (AbstractC0557j) message.obj;
            map = this.f19780d;
        }
        map.remove(obj);
        return true;
    }
}
