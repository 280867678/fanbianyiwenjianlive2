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
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.p033f.ArrayMap;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.manager.k */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: i */
    private static final AbstractC2908a f14372i = new AbstractC2908a() { // from class: com.bumptech.glide.manager.k.1
        @Override // com.bumptech.glide.manager.RequestManagerRetriever.AbstractC2908a
        /* renamed from: a */
        public RequestManager mo10421a(Glide cVar, AbstractC2906h hVar, RequestManagerTreeNode lVar, Context context) {
            return new RequestManager(cVar, hVar, lVar, context);
        }
    };

    /* renamed from: c */
    private volatile RequestManager f14375c;

    /* renamed from: d */
    private final Handler f14376d;

    /* renamed from: e */
    private final AbstractC2908a f14377e;

    /* renamed from: a */
    final Map<FragmentManager, RequestManagerFragment> f14373a = new HashMap();

    /* renamed from: b */
    final Map<android.support.p025v4.app.FragmentManager, SupportRequestManagerFragment> f14374b = new HashMap();

    /* renamed from: f */
    private final ArrayMap<View, Fragment> f14378f = new ArrayMap<>();

    /* renamed from: g */
    private final ArrayMap<View, android.app.Fragment> f14379g = new ArrayMap<>();

    /* renamed from: h */
    private final Bundle f14380h = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2908a {
        /* renamed from: a */
        RequestManager mo10421a(Glide cVar, AbstractC2906h hVar, RequestManagerTreeNode lVar, Context context);
    }

    public RequestManagerRetriever(AbstractC2908a aVar) {
        this.f14377e = aVar == null ? f14372i : aVar;
        this.f14376d = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: b */
    private RequestManager m10426b(Context context) {
        if (this.f14375c == null) {
            synchronized (this) {
                if (this.f14375c == null) {
                    this.f14375c = this.f14377e.mo10421a(Glide.m11479a(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                }
            }
        }
        return this.f14375c;
    }

    /* renamed from: a */
    public RequestManager m10438a(Context context) {
        if (context != null) {
            if (C2726k.m11191c() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m10435a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m10442a((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    return m10438a(((ContextWrapper) context).getBaseContext());
                }
            }
            return m10426b(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: a */
    public RequestManager m10435a(FragmentActivity fragmentActivity) {
        if (C2726k.m11189d()) {
            return m10438a(fragmentActivity.getApplicationContext());
        }
        m10424c((Activity) fragmentActivity);
        return m10436a(fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, m10422d(fragmentActivity));
    }

    /* renamed from: a */
    public RequestManager m10434a(Fragment fVar) {
        C2725j.m11213a(fVar.getActivity(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C2726k.m11189d()) {
            return m10438a(fVar.getActivity().getApplicationContext());
        }
        return m10436a(fVar.getActivity(), fVar.getChildFragmentManager(), fVar, fVar.isVisible());
    }

    /* renamed from: a */
    public RequestManager m10442a(Activity activity) {
        if (C2726k.m11189d()) {
            return m10438a(activity.getApplicationContext());
        }
        m10424c(activity);
        return m10437a(activity, activity.getFragmentManager(), (android.app.Fragment) null, m10422d(activity));
    }

    /* renamed from: a */
    public RequestManager m10432a(View view) {
        if (C2726k.m11189d()) {
            return m10438a(view.getContext().getApplicationContext());
        }
        C2725j.m11214a(view);
        C2725j.m11213a(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity c = m10423c(view.getContext());
        if (c == null) {
            return m10438a(view.getContext().getApplicationContext());
        }
        if (c instanceof FragmentActivity) {
            Fragment a = m10430a(view, (FragmentActivity) c);
            return a != null ? m10434a(a) : m10442a(c);
        }
        android.app.Fragment a2 = m10431a(view, c);
        if (a2 == null) {
            return m10442a(c);
        }
        return m10441a(a2);
    }

    /* renamed from: a */
    private static void m10429a(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment fVar : collection) {
                if (!(fVar == null || fVar.getView() == null)) {
                    map.put(fVar.getView(), fVar);
                    m10429a(fVar.getChildFragmentManager().mo24664d(), map);
                }
            }
        }
    }

    /* renamed from: a */
    private Fragment m10430a(View view, FragmentActivity fragmentActivity) {
        this.f14378f.clear();
        m10429a(fragmentActivity.getSupportFragmentManager().mo24664d(), this.f14378f);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fVar = null;
        while (!view.equals(findViewById) && (fVar = this.f14378f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14378f.clear();
        return fVar;
    }

    @Deprecated
    /* renamed from: a */
    private android.app.Fragment m10431a(View view, Activity activity) {
        this.f14379g.clear();
        m10439a(activity.getFragmentManager(), this.f14379g);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14379g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14379g.clear();
        return fragment;
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: a */
    private void m10439a(FragmentManager fragmentManager, ArrayMap<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    m10439a(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        m10427b(fragmentManager, aVar);
    }

    @Deprecated
    /* renamed from: b */
    private void m10427b(FragmentManager fragmentManager, ArrayMap<View, android.app.Fragment> aVar) {
        int i = 0;
        while (true) {
            i++;
            this.f14380h.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f14380h, "key");
            } catch (Exception unused) {
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    if (Build.VERSION.SDK_INT >= 17) {
                        m10439a(fragment.getChildFragmentManager(), aVar);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    private Activity m10423c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m10423c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    /* renamed from: c */
    private static void m10424c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @TargetApi(17)
    @Deprecated
    /* renamed from: a */
    public RequestManager m10441a(android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (C2726k.m11189d() || Build.VERSION.SDK_INT < 17) {
            return m10438a(fragment.getActivity().getApplicationContext());
        } else {
            return m10437a(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: b */
    public RequestManagerFragment m10428b(Activity activity) {
        return m10440a(activity.getFragmentManager(), (android.app.Fragment) null, m10422d(activity));
    }

    /* renamed from: a */
    private RequestManagerFragment m10440a(FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment == null && (requestManagerFragment = this.f14373a.get(fragmentManager)) == null) {
            requestManagerFragment = new RequestManagerFragment();
            requestManagerFragment.m10470a(fragment);
            if (z) {
                requestManagerFragment.m10472a().m10452a();
            }
            this.f14373a.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f14376d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return requestManagerFragment;
    }

    @Deprecated
    /* renamed from: a */
    private RequestManager m10437a(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        RequestManagerFragment a = m10440a(fragmentManager, fragment, z);
        RequestManager b = a.m10467b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f14377e.mo10421a(Glide.m11479a(context), a.m10472a(), a.m10465c(), context);
        a.m10469a(a2);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public SupportRequestManagerFragment m10425b(FragmentActivity fragmentActivity) {
        return m10433a(fragmentActivity.getSupportFragmentManager(), (Fragment) null, m10422d(fragmentActivity));
    }

    /* renamed from: d */
    private static boolean m10422d(Activity activity) {
        return !activity.isFinishing();
    }

    /* renamed from: a */
    private SupportRequestManagerFragment m10433a(android.support.p025v4.app.FragmentManager jVar, Fragment fVar, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) jVar.mo24696a("com.bumptech.glide.manager");
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.f14374b.get(jVar)) == null) {
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            supportRequestManagerFragment.m10460a(fVar);
            if (z) {
                supportRequestManagerFragment.m10462a().m10452a();
            }
            this.f14374b.put(jVar, supportRequestManagerFragment);
            jVar.mo24729a().mo24602a(supportRequestManagerFragment, "com.bumptech.glide.manager").mo24596d();
            this.f14376d.obtainMessage(2, jVar).sendToTarget();
        }
        return supportRequestManagerFragment;
    }

    /* renamed from: a */
    private RequestManager m10436a(Context context, android.support.p025v4.app.FragmentManager jVar, Fragment fVar, boolean z) {
        SupportRequestManagerFragment a = m10433a(jVar, fVar, z);
        RequestManager b = a.m10457b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f14377e.mo10421a(Glide.m11479a(context), a.m10462a(), a.m10455c(), context);
        a.m10459a(a2);
        return a2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Object obj2 = null;
        boolean z = true;
        switch (message.what) {
            case 1:
                obj2 = (FragmentManager) message.obj;
                obj = this.f14373a.remove(obj2);
                break;
            case 2:
                obj2 = (android.support.p025v4.app.FragmentManager) message.obj;
                obj = this.f14374b.remove(obj2);
                break;
            default:
                z = false;
                obj = null;
                break;
        }
        if (z && obj == null && Log.isLoggable("RMRetriever", 5)) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
