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
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C3438d;
import com.bumptech.glide.C3445f;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import com.bumptech.glide.load.p280q.p281d.C3804s;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p006b.p020d.C0926a;

/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: classes.dex */
public class C3872p implements Handler.Callback {

    /* renamed from: a */
    private static final AbstractC3874b f14727a = new C3873a();

    /* renamed from: b */
    private volatile ComponentCallbacks2C3492l f14728b;

    /* renamed from: e */
    private final Handler f14731e;

    /* renamed from: f */
    private final AbstractC3874b f14732f;

    /* renamed from: j */
    private final AbstractC3866k f14736j;

    /* renamed from: c */
    final Map<FragmentManager, FragmentC3870o> f14729c = new HashMap();

    /* renamed from: d */
    final Map<AbstractC0557j, SupportRequestManagerFragment> f14730d = new HashMap();

    /* renamed from: g */
    private final C0926a<View, Fragment> f14733g = new C0926a<>();

    /* renamed from: h */
    private final C0926a<View, android.app.Fragment> f14734h = new C0926a<>();

    /* renamed from: i */
    private final Bundle f14735i = new Bundle();

    /* renamed from: com.bumptech.glide.manager.p$a */
    /* loaded from: classes.dex */
    class C3873a implements AbstractC3874b {
        C3873a() {
        }

        @Override // com.bumptech.glide.manager.C3872p.AbstractC3874b
        /* renamed from: a */
        public ComponentCallbacks2C3492l mo13269a(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, Context context) {
            return new ComponentCallbacks2C3492l(componentCallbacks2C3436c, abstractC3867l, abstractC3875q, context);
        }
    }

    /* renamed from: com.bumptech.glide.manager.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3874b {
        /* renamed from: a */
        ComponentCallbacks2C3492l mo13269a(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, Context context);
    }

    public C3872p(AbstractC3874b abstractC3874b, C3445f c3445f) {
        this.f14732f = abstractC3874b == null ? f14727a : abstractC3874b;
        this.f14731e = new Handler(Looper.getMainLooper(), this);
        this.f14736j = m13290b(c3445f);
    }

    @TargetApi(17)
    /* renamed from: a */
    private static void m13291a(Activity activity) {
        if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
            return;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: b */
    private static AbstractC3866k m13290b(C3445f c3445f) {
        return (!C3804s.f14602b || !C3804s.f14601a) ? new C3862g() : c3445f.m14152a(C3438d.C3443e.class) ? new ComponentCallbacks2C3864i() : new C3865j();
    }

    /* renamed from: c */
    private static Activity m13289c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return m13289c(((ContextWrapper) context).getBaseContext());
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: d */
    private void m13288d(FragmentManager fragmentManager, C0926a<View, android.app.Fragment> c0926a) {
        if (Build.VERSION.SDK_INT < 26) {
            m13287e(fragmentManager, c0926a);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                c0926a.put(fragment.getView(), fragment);
                m13288d(fragment.getChildFragmentManager(), c0926a);
            }
        }
    }

    @Deprecated
    /* renamed from: e */
    private void m13287e(FragmentManager fragmentManager, C0926a<View, android.app.Fragment> c0926a) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            this.f14735i.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f14735i, "key");
            } catch (Exception unused) {
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                c0926a.put(fragment.getView(), fragment);
                if (Build.VERSION.SDK_INT >= 17) {
                    m13288d(fragment.getChildFragmentManager(), c0926a);
                }
            }
            i = i2;
        }
    }

    /* renamed from: f */
    private static void m13286f(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m13286f(fragment.getChildFragmentManager().m24164h0(), map);
            }
        }
    }

    @Deprecated
    /* renamed from: g */
    private android.app.Fragment m13285g(View view, Activity activity) {
        this.f14734h.clear();
        m13288d(activity.getFragmentManager(), this.f14734h);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14734h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14734h.clear();
        return fragment;
    }

    /* renamed from: h */
    private Fragment m13284h(View view, FragmentActivity fragmentActivity) {
        this.f14733g.clear();
        m13286f(fragmentActivity.m24335c0().m24164h0(), this.f14733g);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14733g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14733g.clear();
        return fragment;
    }

    @Deprecated
    /* renamed from: i */
    private ComponentCallbacks2C3492l m13283i(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        FragmentC3870o m13274r = m13274r(fragmentManager, fragment);
        ComponentCallbacks2C3492l m13299e = m13274r.m13299e();
        if (m13299e == null) {
            m13299e = this.f14732f.mo13269a(ComponentCallbacks2C3436c.m14189d(context), m13274r.m13301c(), m13274r.m13298f(), context);
            if (z) {
                m13299e.mo13042a();
            }
            m13274r.m13293k(m13299e);
        }
        return m13299e;
    }

    /* renamed from: p */
    private ComponentCallbacks2C3492l m13276p(Context context) {
        if (this.f14728b == null) {
            synchronized (this) {
                if (this.f14728b == null) {
                    this.f14728b = this.f14732f.mo13269a(ComponentCallbacks2C3436c.m14189d(context.getApplicationContext()), new C3855b(), new C3863h(), context.getApplicationContext());
                }
            }
        }
        return this.f14728b;
    }

    /* renamed from: r */
    private FragmentC3870o m13274r(FragmentManager fragmentManager, android.app.Fragment fragment) {
        FragmentC3870o fragmentC3870o = (FragmentC3870o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (fragmentC3870o == null) {
            FragmentC3870o fragmentC3870o2 = this.f14729c.get(fragmentManager);
            if (fragmentC3870o2 != null) {
                return fragmentC3870o2;
            }
            FragmentC3870o fragmentC3870o3 = new FragmentC3870o();
            fragmentC3870o3.m13294j(fragment);
            this.f14729c.put(fragmentManager, fragmentC3870o3);
            fragmentManager.beginTransaction().add(fragmentC3870o3, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f14731e.obtainMessage(1, fragmentManager).sendToTarget();
            return fragmentC3870o3;
        }
        return fragmentC3870o;
    }

    /* renamed from: t */
    private SupportRequestManagerFragment m13272t(AbstractC0557j abstractC0557j, Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0557j.m24186Y("com.bumptech.glide.manager");
        if (supportRequestManagerFragment == null) {
            SupportRequestManagerFragment supportRequestManagerFragment2 = this.f14730d.get(abstractC0557j);
            if (supportRequestManagerFragment2 != null) {
                return supportRequestManagerFragment2;
            }
            SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
            supportRequestManagerFragment3.m13317S(fragment);
            this.f14730d.put(abstractC0557j, supportRequestManagerFragment3);
            abstractC0557j.m24163i().m24061e(supportRequestManagerFragment3, "com.bumptech.glide.manager").mo24057i();
            this.f14731e.obtainMessage(2, abstractC0557j).sendToTarget();
            return supportRequestManagerFragment3;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: u */
    private static boolean m13271u(Context context) {
        Activity m13289c = m13289c(context);
        return m13289c == null || !m13289c.isFinishing();
    }

    /* renamed from: v */
    private ComponentCallbacks2C3492l m13270v(Context context, AbstractC0557j abstractC0557j, Fragment fragment, boolean z) {
        SupportRequestManagerFragment m13272t = m13272t(abstractC0557j, fragment);
        ComponentCallbacks2C3492l m13323M = m13272t.m13323M();
        if (m13323M == null) {
            m13323M = this.f14732f.mo13269a(ComponentCallbacks2C3436c.m14189d(context), m13272t.m13325K(), m13272t.m13322N(), context);
            if (z) {
                m13323M.mo13042a();
            }
            m13272t.m13316T(m13323M);
        }
        return m13323M;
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
            map = this.f14729c;
        } else if (i != 2) {
            z = false;
            obj2 = null;
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        } else {
            obj = (AbstractC0557j) message.obj;
            map = this.f14730d;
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
    public ComponentCallbacks2C3492l m13282j(Activity activity) {
        if (C3957k.m12943q()) {
            return m13280l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m13277o((FragmentActivity) activity);
        }
        m13291a(activity);
        this.f14736j.mo13306a(activity);
        return m13283i(activity, activity.getFragmentManager(), null, m13271u(activity));
    }

    @TargetApi(17)
    @Deprecated
    /* renamed from: k */
    public ComponentCallbacks2C3492l m13281k(android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (C3957k.m12943q() || Build.VERSION.SDK_INT < 17) {
                return m13280l(fragment.getActivity().getApplicationContext());
            }
            if (fragment.getActivity() != null) {
                this.f14736j.mo13306a(fragment.getActivity());
            }
            return m13283i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    /* renamed from: l */
    public ComponentCallbacks2C3492l m13280l(Context context) {
        if (context != null) {
            if (C3957k.m12942r() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m13277o((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m13282j((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m13280l(contextWrapper.getBaseContext());
                    }
                }
            }
            return m13276p(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: m */
    public ComponentCallbacks2C3492l m13279m(View view) {
        if (!C3957k.m12943q()) {
            C3956j.m12961d(view);
            C3956j.m12960e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity m13289c = m13289c(view.getContext());
            if (m13289c != null) {
                if (!(m13289c instanceof FragmentActivity)) {
                    android.app.Fragment m13285g = m13285g(view, m13289c);
                    return m13285g == null ? m13282j(m13289c) : m13281k(m13285g);
                }
                FragmentActivity fragmentActivity = (FragmentActivity) m13289c;
                Fragment m13284h = m13284h(view, fragmentActivity);
                return m13284h != null ? m13278n(m13284h) : m13277o(fragmentActivity);
            }
        }
        return m13280l(view.getContext().getApplicationContext());
    }

    /* renamed from: n */
    public ComponentCallbacks2C3492l m13278n(Fragment fragment) {
        C3956j.m12960e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C3957k.m12943q()) {
            return m13280l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f14736j.mo13306a(fragment.getActivity());
        }
        return m13270v(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    /* renamed from: o */
    public ComponentCallbacks2C3492l m13277o(FragmentActivity fragmentActivity) {
        if (C3957k.m12943q()) {
            return m13280l(fragmentActivity.getApplicationContext());
        }
        m13291a(fragmentActivity);
        this.f14736j.mo13306a(fragmentActivity);
        return m13270v(fragmentActivity, fragmentActivity.m24335c0(), null, m13271u(fragmentActivity));
    }

    @Deprecated
    /* renamed from: q */
    public FragmentC3870o m13275q(Activity activity) {
        return m13274r(activity.getFragmentManager(), null);
    }

    /* renamed from: s */
    public SupportRequestManagerFragment m13273s(AbstractC0557j abstractC0557j) {
        return m13272t(abstractC0557j, null);
    }
}
