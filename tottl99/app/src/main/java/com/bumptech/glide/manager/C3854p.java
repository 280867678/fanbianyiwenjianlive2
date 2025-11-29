package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C3420d;
import com.bumptech.glide.C3427f;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import com.bumptech.glide.load.p281q.p282d.C3786s;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p006b.p020d.C0908a;

/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: classes.dex */
public class C3854p implements Handler.Callback {

    /* renamed from: a */
    private static final AbstractC3856b f14721a = new C3855a();

    /* renamed from: b */
    private volatile ComponentCallbacks2C3474l f14722b;

    /* renamed from: e */
    private final Handler f14725e;

    /* renamed from: f */
    private final AbstractC3856b f14726f;

    /* renamed from: j */
    private final AbstractC3848k f14730j;

    /* renamed from: c */
    final Map<FragmentManager, FragmentC3852o> f14723c = new HashMap();

    /* renamed from: d */
    final Map<AbstractC0546j, SupportRequestManagerFragment> f14724d = new HashMap();

    /* renamed from: g */
    private final C0908a<View, Fragment> f14727g = new C0908a<>();

    /* renamed from: h */
    private final C0908a<View, android.app.Fragment> f14728h = new C0908a<>();

    /* renamed from: i */
    private final Bundle f14729i = new Bundle();

    /* renamed from: com.bumptech.glide.manager.p$a */
    /* loaded from: classes.dex */
    class C3855a implements AbstractC3856b {
        C3855a() {
        }

        @Override // com.bumptech.glide.manager.C3854p.AbstractC3856b
        /* renamed from: a */
        public ComponentCallbacks2C3474l mo12711a(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, Context context) {
            return new ComponentCallbacks2C3474l(componentCallbacks2C3418c, abstractC3849l, abstractC3857q, context);
        }
    }

    /* renamed from: com.bumptech.glide.manager.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3856b {
        /* renamed from: a */
        ComponentCallbacks2C3474l mo12711a(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, Context context);
    }

    public C3854p(AbstractC3856b abstractC3856b, C3427f c3427f) {
        this.f14726f = abstractC3856b == null ? f14721a : abstractC3856b;
        this.f14725e = new Handler(Looper.getMainLooper(), this);
        this.f14730j = m17010b(c3427f);
    }

    @TargetApi(17)
    /* renamed from: a */
    private static void m17009a(Activity activity) {
        if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
            return;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: b */
    private static AbstractC3848k m17010b(C3427f c3427f) {
        return (!C3786s.f14596b || !C3786s.f14595a) ? new C3844g() : c3427f.mo12745a(C3420d.C3425e.class) ? new ComponentCallbacks2C3846i() : new C3847j();
    }

    /* renamed from: c */
    private static Activity m17011c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return m17011c(((ContextWrapper) context).getBaseContext());
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: d */
    private void m17012d(FragmentManager fragmentManager, C0908a<View, android.app.Fragment> c0908a) {
        if (Build.VERSION.SDK_INT < 26) {
            m17013e(fragmentManager, c0908a);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                c0908a.put(fragment.getView(), fragment);
                m17012d(fragment.getChildFragmentManager(), c0908a);
            }
        }
    }

    @Deprecated
    /* renamed from: e */
    private void m17013e(FragmentManager fragmentManager, C0908a<View, android.app.Fragment> c0908a) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            this.f14729i.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f14729i, "key");
            } catch (Exception unused) {
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                c0908a.put(fragment.getView(), fragment);
                if (Build.VERSION.SDK_INT >= 17) {
                    m17012d(fragment.getChildFragmentManager(), c0908a);
                }
            }
            i = i2;
        }
    }

    /* renamed from: f */
    private static void m17014f(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m17014f(fragment.getChildFragmentManager().mo3358h0(), map);
            }
        }
    }

    @Deprecated
    /* renamed from: g */
    private android.app.Fragment m17015g(View view, Activity activity) {
        this.f14728h.clear();
        m17012d(activity.getFragmentManager(), this.f14728h);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14728h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14728h.clear();
        return fragment;
    }

    /* renamed from: h */
    private Fragment m17016h(View view, FragmentActivity fragmentActivity) {
        this.f14727g.clear();
        m17014f(fragmentActivity.mo3155c0().mo3358h0(), this.f14727g);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14727g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14727g.clear();
        return fragment;
    }

    @Deprecated
    /* renamed from: i */
    private ComponentCallbacks2C3474l m17017i(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        FragmentC3852o m17019r = m17019r(fragmentManager, fragment);
        ComponentCallbacks2C3474l mo13516e = m17019r.mo13516e();
        if (mo13516e == null) {
            mo13516e = this.f14726f.mo12711a(ComponentCallbacks2C3418c.m15641d(context), m17019r.mo13515c(), m17019r.mo13517f(), context);
            if (z) {
                mo13516e.mo12913a();
            }
            m17019r.mo13519k(mo13516e);
        }
        return mo13516e;
    }

    /* renamed from: p */
    private ComponentCallbacks2C3474l m17018p(Context context) {
        if (this.f14722b == null) {
            synchronized (this) {
                if (this.f14722b == null) {
                    this.f14722b = this.f14726f.mo12711a(ComponentCallbacks2C3418c.m15641d(context.getApplicationContext()), new C3837b(), new C3845h(), context.getApplicationContext());
                }
            }
        }
        return this.f14722b;
    }

    /* renamed from: r */
    private FragmentC3852o m17019r(FragmentManager fragmentManager, android.app.Fragment fragment) {
        FragmentC3852o fragmentC3852o = (FragmentC3852o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (fragmentC3852o == null) {
            FragmentC3852o fragmentC3852o2 = this.f14723c.get(fragmentManager);
            if (fragmentC3852o2 != null) {
                return fragmentC3852o2;
            }
            FragmentC3852o fragmentC3852o3 = new FragmentC3852o();
            fragmentC3852o3.mo13518j(fragment);
            this.f14723c.put(fragmentManager, fragmentC3852o3);
            fragmentManager.beginTransaction().add(fragmentC3852o3, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f14725e.obtainMessage(1, fragmentManager).sendToTarget();
            return fragmentC3852o3;
        }
        return fragmentC3852o;
    }

    /* renamed from: t */
    private SupportRequestManagerFragment m17020t(AbstractC0546j abstractC0546j, Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0546j.mo3345Y("com.bumptech.glide.manager");
        if (supportRequestManagerFragment == null) {
            SupportRequestManagerFragment supportRequestManagerFragment2 = this.f14724d.get(abstractC0546j);
            if (supportRequestManagerFragment2 != null) {
                return supportRequestManagerFragment2;
            }
            SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
            supportRequestManagerFragment3.mo13498S(fragment);
            this.f14724d.put(abstractC0546j, supportRequestManagerFragment3);
            abstractC0546j.mo3359i().mo3472e(supportRequestManagerFragment3, "com.bumptech.glide.manager").mo3234i();
            this.f14725e.obtainMessage(2, abstractC0546j).sendToTarget();
            return supportRequestManagerFragment3;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: u */
    private static boolean m17021u(Context context) {
        Activity m17011c = m17011c(context);
        return m17011c == null || !m17011c.isFinishing();
    }

    /* renamed from: v */
    private ComponentCallbacks2C3474l m17022v(Context context, AbstractC0546j abstractC0546j, Fragment fragment, boolean z) {
        SupportRequestManagerFragment m17020t = m17020t(abstractC0546j, fragment);
        ComponentCallbacks2C3474l mo13496M = m17020t.mo13496M();
        if (mo13496M == null) {
            mo13496M = this.f14726f.mo12711a(ComponentCallbacks2C3418c.m15641d(context), m17020t.mo13495K(), m17020t.mo13497N(), context);
            if (z) {
                mo13496M.mo12913a();
            }
            m17020t.mo13499T(mo13496M);
        }
        return mo13496M;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f14723c;
        } else if (i != 2) {
            z = false;
            obj2 = null;
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        } else {
            obj = (AbstractC0546j) message.obj;
            map = this.f14724d;
        }
        Object obj4 = obj;
        obj3 = map.remove(obj);
        obj2 = obj4;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }

    /* renamed from: j */
    public ComponentCallbacks2C3474l mo13528j(Activity activity) {
        if (C3939k.m17457q()) {
            return mo13530l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return mo13533o((FragmentActivity) activity);
        }
        m17009a(activity);
        this.f14730j.mo13510a(activity);
        return m17017i(activity, activity.getFragmentManager(), null, m17021u(activity));
    }

    @TargetApi(17)
    @Deprecated
    /* renamed from: k */
    public ComponentCallbacks2C3474l mo13529k(android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (C3939k.m17457q() || Build.VERSION.SDK_INT < 17) {
                return mo13530l(fragment.getActivity().getApplicationContext());
            }
            if (fragment.getActivity() != null) {
                this.f14730j.mo13510a(fragment.getActivity());
            }
            return m17017i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    /* renamed from: l */
    public ComponentCallbacks2C3474l mo13530l(Context context) {
        if (context != null) {
            if (C3939k.m17458r() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return mo13533o((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return mo13528j((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return mo13530l(contextWrapper.getBaseContext());
                    }
                }
            }
            return m17018p(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: m */
    public ComponentCallbacks2C3474l mo13531m(View view) {
        if (!C3939k.m17457q()) {
            C3938j.m17439d(view);
            C3938j.m17440e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity m17011c = m17011c(view.getContext());
            if (m17011c != null) {
                if (!(m17011c instanceof FragmentActivity)) {
                    android.app.Fragment m17015g = m17015g(view, m17011c);
                    return m17015g == null ? mo13528j(m17011c) : mo13529k(m17015g);
                }
                FragmentActivity fragmentActivity = (FragmentActivity) m17011c;
                Fragment m17016h = m17016h(view, fragmentActivity);
                return m17016h != null ? mo13532n(m17016h) : mo13533o(fragmentActivity);
            }
        }
        return mo13530l(view.getContext().getApplicationContext());
    }

    /* renamed from: n */
    public ComponentCallbacks2C3474l mo13532n(Fragment fragment) {
        C3938j.m17440e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C3939k.m17457q()) {
            return mo13530l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f14730j.mo13510a(fragment.getActivity());
        }
        return m17022v(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    /* renamed from: o */
    public ComponentCallbacks2C3474l mo13533o(FragmentActivity fragmentActivity) {
        if (C3939k.m17457q()) {
            return mo13530l(fragmentActivity.getApplicationContext());
        }
        m17009a(fragmentActivity);
        this.f14730j.mo13510a(fragmentActivity);
        return m17022v(fragmentActivity, fragmentActivity.mo3155c0(), null, m17021u(fragmentActivity));
    }

    @Deprecated
    /* renamed from: q */
    public FragmentC3852o mo13534q(Activity activity) {
        return m17019r(activity.getFragmentManager(), null);
    }

    /* renamed from: s */
    public SupportRequestManagerFragment mo13535s(AbstractC0546j abstractC0546j) {
        return m17020t(abstractC0546j, null);
    }
}
