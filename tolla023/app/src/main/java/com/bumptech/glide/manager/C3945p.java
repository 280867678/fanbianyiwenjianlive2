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
import com.bumptech.glide.C3511d;
import com.bumptech.glide.C3518f;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import com.bumptech.glide.load.p285q.p286d.C3877s;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p006b.p020d.C0934a;

/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: classes.dex */
public class C3945p implements Handler.Callback {

    /* renamed from: a */
    private static final AbstractC3947b f14900a = new C3946a();

    /* renamed from: b */
    private volatile ComponentCallbacks2C3565l f14901b;

    /* renamed from: e */
    private final Handler f14904e;

    /* renamed from: f */
    private final AbstractC3947b f14905f;

    /* renamed from: j */
    private final AbstractC3939k f14909j;

    /* renamed from: c */
    final Map<FragmentManager, FragmentC3943o> f14902c = new HashMap();

    /* renamed from: d */
    final Map<AbstractC0557j, SupportRequestManagerFragment> f14903d = new HashMap();

    /* renamed from: g */
    private final C0934a<View, Fragment> f14906g = new C0934a<>();

    /* renamed from: h */
    private final C0934a<View, android.app.Fragment> f14907h = new C0934a<>();

    /* renamed from: i */
    private final Bundle f14908i = new Bundle();

    /* renamed from: com.bumptech.glide.manager.p$a */
    /* loaded from: classes.dex */
    class C3946a implements AbstractC3947b {
        C3946a() {
        }

        @Override // com.bumptech.glide.manager.C3945p.AbstractC3947b
        /* renamed from: a */
        public ComponentCallbacks2C3565l mo14180a(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, Context context) {
            return new ComponentCallbacks2C3565l(componentCallbacks2C3509c, abstractC3940l, abstractC3948q, context);
        }
    }

    /* renamed from: com.bumptech.glide.manager.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3947b {
        /* renamed from: a */
        ComponentCallbacks2C3565l mo14180a(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, Context context);
    }

    public C3945p(AbstractC3947b abstractC3947b, C3518f c3518f) {
        this.f14905f = abstractC3947b == null ? f14900a : abstractC3947b;
        this.f14904e = new Handler(Looper.getMainLooper(), this);
        this.f14909j = m14201b(c3518f);
    }

    @TargetApi(17)
    /* renamed from: a */
    private static void m14202a(Activity activity) {
        if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
            return;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: b */
    private static AbstractC3939k m14201b(C3518f c3518f) {
        return (!C3877s.f14775b || !C3877s.f14774a) ? new C3935g() : c3518f.m15063a(C3511d.C3516e.class) ? new ComponentCallbacks2C3937i() : new C3938j();
    }

    /* renamed from: c */
    private static Activity m14200c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return m14200c(((ContextWrapper) context).getBaseContext());
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: d */
    private void m14199d(FragmentManager fragmentManager, C0934a<View, android.app.Fragment> c0934a) {
        if (Build.VERSION.SDK_INT < 26) {
            m14198e(fragmentManager, c0934a);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                c0934a.put(fragment.getView(), fragment);
                m14199d(fragment.getChildFragmentManager(), c0934a);
            }
        }
    }

    @Deprecated
    /* renamed from: e */
    private void m14198e(FragmentManager fragmentManager, C0934a<View, android.app.Fragment> c0934a) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            this.f14908i.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f14908i, "key");
            } catch (Exception unused) {
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                c0934a.put(fragment.getView(), fragment);
                if (Build.VERSION.SDK_INT >= 17) {
                    m14199d(fragment.getChildFragmentManager(), c0934a);
                }
            }
            i = i2;
        }
    }

    /* renamed from: f */
    private static void m14197f(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m14197f(fragment.getChildFragmentManager().m25199h0(), map);
            }
        }
    }

    @Deprecated
    /* renamed from: g */
    private android.app.Fragment m14196g(View view, Activity activity) {
        this.f14907h.clear();
        m14199d(activity.getFragmentManager(), this.f14907h);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14907h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14907h.clear();
        return fragment;
    }

    /* renamed from: h */
    private Fragment m14195h(View view, FragmentActivity fragmentActivity) {
        this.f14906g.clear();
        m14197f(fragmentActivity.m25370m0().m25199h0(), this.f14906g);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14906g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14906g.clear();
        return fragment;
    }

    @Deprecated
    /* renamed from: i */
    private ComponentCallbacks2C3565l m14194i(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        FragmentC3943o m14185r = m14185r(fragmentManager, fragment);
        ComponentCallbacks2C3565l m14210e = m14185r.m14210e();
        if (m14210e == null) {
            m14210e = this.f14905f.mo14180a(ComponentCallbacks2C3509c.m15100d(context), m14185r.m14212c(), m14185r.m14209f(), context);
            if (z) {
                m14210e.mo13952b();
            }
            m14185r.m14204k(m14210e);
        }
        return m14210e;
    }

    /* renamed from: p */
    private ComponentCallbacks2C3565l m14187p(Context context) {
        if (this.f14901b == null) {
            synchronized (this) {
                if (this.f14901b == null) {
                    this.f14901b = this.f14905f.mo14180a(ComponentCallbacks2C3509c.m15100d(context.getApplicationContext()), new C3928b(), new C3936h(), context.getApplicationContext());
                }
            }
        }
        return this.f14901b;
    }

    /* renamed from: r */
    private FragmentC3943o m14185r(FragmentManager fragmentManager, android.app.Fragment fragment) {
        FragmentC3943o fragmentC3943o = (FragmentC3943o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (fragmentC3943o == null) {
            FragmentC3943o fragmentC3943o2 = this.f14902c.get(fragmentManager);
            if (fragmentC3943o2 != null) {
                return fragmentC3943o2;
            }
            FragmentC3943o fragmentC3943o3 = new FragmentC3943o();
            fragmentC3943o3.m14205j(fragment);
            this.f14902c.put(fragmentManager, fragmentC3943o3);
            fragmentManager.beginTransaction().add(fragmentC3943o3, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f14904e.obtainMessage(1, fragmentManager).sendToTarget();
            return fragmentC3943o3;
        }
        return fragmentC3943o;
    }

    /* renamed from: t */
    private SupportRequestManagerFragment m14183t(AbstractC0557j abstractC0557j, Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) abstractC0557j.m25221Y("com.bumptech.glide.manager");
        if (supportRequestManagerFragment == null) {
            SupportRequestManagerFragment supportRequestManagerFragment2 = this.f14903d.get(abstractC0557j);
            if (supportRequestManagerFragment2 != null) {
                return supportRequestManagerFragment2;
            }
            SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
            supportRequestManagerFragment3.m14228X(fragment);
            this.f14903d.put(abstractC0557j, supportRequestManagerFragment3);
            abstractC0557j.m25198i().m25096e(supportRequestManagerFragment3, "com.bumptech.glide.manager").mo25092i();
            this.f14904e.obtainMessage(2, abstractC0557j).sendToTarget();
            return supportRequestManagerFragment3;
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: u */
    private static boolean m14182u(Context context) {
        Activity m14200c = m14200c(context);
        return m14200c == null || !m14200c.isFinishing();
    }

    /* renamed from: v */
    private ComponentCallbacks2C3565l m14181v(Context context, AbstractC0557j abstractC0557j, Fragment fragment, boolean z) {
        SupportRequestManagerFragment m14183t = m14183t(abstractC0557j, fragment);
        ComponentCallbacks2C3565l m14234Q = m14183t.m14234Q();
        if (m14234Q == null) {
            m14234Q = this.f14905f.mo14180a(ComponentCallbacks2C3509c.m15100d(context), m14183t.m14236O(), m14183t.m14233S(), context);
            if (z) {
                m14234Q.mo13952b();
            }
            m14183t.m14227Y(m14234Q);
        }
        return m14234Q;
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
            map = this.f14902c;
        } else if (i != 2) {
            z = false;
            obj2 = null;
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        } else {
            obj = (AbstractC0557j) message.obj;
            map = this.f14903d;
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
    public ComponentCallbacks2C3565l m14193j(Activity activity) {
        if (C4030k.m13854q()) {
            return m14191l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m14188o((FragmentActivity) activity);
        }
        m14202a(activity);
        this.f14909j.mo14217a(activity);
        return m14194i(activity, activity.getFragmentManager(), null, m14182u(activity));
    }

    @TargetApi(17)
    @Deprecated
    /* renamed from: k */
    public ComponentCallbacks2C3565l m14192k(android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (C4030k.m13854q() || Build.VERSION.SDK_INT < 17) {
                return m14191l(fragment.getActivity().getApplicationContext());
            }
            if (fragment.getActivity() != null) {
                this.f14909j.mo14217a(fragment.getActivity());
            }
            return m14194i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    /* renamed from: l */
    public ComponentCallbacks2C3565l m14191l(Context context) {
        if (context != null) {
            if (C4030k.m13853r() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m14188o((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m14193j((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m14191l(contextWrapper.getBaseContext());
                    }
                }
            }
            return m14187p(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: m */
    public ComponentCallbacks2C3565l m14190m(View view) {
        if (!C4030k.m13854q()) {
            C4029j.m13872d(view);
            C4029j.m13871e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity m14200c = m14200c(view.getContext());
            if (m14200c != null) {
                if (!(m14200c instanceof FragmentActivity)) {
                    android.app.Fragment m14196g = m14196g(view, m14200c);
                    return m14196g == null ? m14193j(m14200c) : m14192k(m14196g);
                }
                FragmentActivity fragmentActivity = (FragmentActivity) m14200c;
                Fragment m14195h = m14195h(view, fragmentActivity);
                return m14195h != null ? m14189n(m14195h) : m14188o(fragmentActivity);
            }
        }
        return m14191l(view.getContext().getApplicationContext());
    }

    /* renamed from: n */
    public ComponentCallbacks2C3565l m14189n(Fragment fragment) {
        C4029j.m13871e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C4030k.m13854q()) {
            return m14191l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f14909j.mo14217a(fragment.getActivity());
        }
        return m14181v(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    /* renamed from: o */
    public ComponentCallbacks2C3565l m14188o(FragmentActivity fragmentActivity) {
        if (C4030k.m13854q()) {
            return m14191l(fragmentActivity.getApplicationContext());
        }
        m14202a(fragmentActivity);
        this.f14909j.mo14217a(fragmentActivity);
        return m14181v(fragmentActivity, fragmentActivity.m25370m0(), null, m14182u(fragmentActivity));
    }

    @Deprecated
    /* renamed from: q */
    public FragmentC3943o m14186q(Activity activity) {
        return m14185r(activity.getFragmentManager(), null);
    }

    /* renamed from: s */
    public SupportRequestManagerFragment m14184s(AbstractC0557j abstractC0557j) {
        return m14183t(abstractC0557j, null);
    }
}
