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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.manager.k */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {
    @VisibleForTesting

    /* renamed from: a */
    static final String f14094a = "com.bumptech.glide.manager";

    /* renamed from: d */
    private static final String f14095d = "RMRetriever";

    /* renamed from: e */
    private static final int f14096e = 1;

    /* renamed from: f */
    private static final int f14097f = 2;

    /* renamed from: g */
    private static final String f14098g = "key";

    /* renamed from: n */
    private static final AbstractC2245a f14099n = new AbstractC2245a() { // from class: com.bumptech.glide.manager.k.1
        @Override // com.bumptech.glide.manager.RequestManagerRetriever.AbstractC2245a
        @NonNull
        /* renamed from: a */
        public RequestManager mo27614a(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
            return new RequestManager(cVar, hVar, lVar, context);
        }
    };

    /* renamed from: h */
    private volatile RequestManager f14102h;

    /* renamed from: i */
    private final Handler f14103i;

    /* renamed from: j */
    private final AbstractC2245a f14104j;
    @VisibleForTesting

    /* renamed from: b */
    final Map<FragmentManager, RequestManagerFragment> f14100b = new HashMap();
    @VisibleForTesting

    /* renamed from: c */
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f14101c = new HashMap();

    /* renamed from: k */
    private final ArrayMap<View, Fragment> f14105k = new ArrayMap<>();

    /* renamed from: l */
    private final ArrayMap<View, android.app.Fragment> f14106l = new ArrayMap<>();

    /* renamed from: m */
    private final Bundle f14107m = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2245a {
        @NonNull
        /* renamed from: a */
        RequestManager mo27614a(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context);
    }

    public RequestManagerRetriever(@Nullable AbstractC2245a aVar) {
        this.f14104j = aVar == null ? f14099n : aVar;
        this.f14103i = new Handler(Looper.getMainLooper(), this);
    }

    @NonNull
    /* renamed from: b */
    private RequestManager m27618b(@NonNull Context context) {
        if (this.f14102h == null) {
            synchronized (this) {
                if (this.f14102h == null) {
                    this.f14102h = this.f14104j.mo27614a(Glide.m28640b(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                }
            }
        }
        return this.f14102h;
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m27631a(@NonNull Context context) {
        if (context != null) {
            if (C2281l.m27297c() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m27623a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m27635a((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m27631a(contextWrapper.getBaseContext());
                    }
                }
            }
            return m27618b(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m27623a(@NonNull FragmentActivity fragmentActivity) {
        if (C2281l.m27295d()) {
            return m27631a(fragmentActivity.getApplicationContext());
        }
        m27617c((Activity) fragmentActivity);
        return m27628a(fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, m27615d(fragmentActivity));
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m27624a(@NonNull Fragment fragment) {
        C2280k.m27321a(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C2281l.m27295d()) {
            return m27631a(fragment.getContext().getApplicationContext());
        }
        return m27628a(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m27635a(@NonNull Activity activity) {
        if (C2281l.m27295d()) {
            return m27631a(activity.getApplicationContext());
        }
        m27617c(activity);
        return m27630a(activity, activity.getFragmentManager(), (android.app.Fragment) null, m27615d(activity));
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m27627a(@NonNull View view) {
        if (C2281l.m27295d()) {
            return m27631a(view.getContext().getApplicationContext());
        }
        C2280k.m27322a(view);
        C2280k.m27321a(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity c = m27616c(view.getContext());
        if (c == null) {
            return m27631a(view.getContext().getApplicationContext());
        }
        if (c instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) c;
            Fragment a = m27625a(view, fragmentActivity);
            return a != null ? m27624a(a) : m27623a(fragmentActivity);
        }
        android.app.Fragment a2 = m27626a(view, c);
        if (a2 == null) {
            return m27635a(c);
        }
        return m27634a(a2);
    }

    /* renamed from: a */
    private static void m27621a(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment fragment : collection) {
                if (!(fragment == null || fragment.getView() == null)) {
                    map.put(fragment.getView(), fragment);
                    m27621a(fragment.getChildFragmentManager().mo37597g(), map);
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    private Fragment m27625a(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f14105k.clear();
        m27621a(fragmentActivity.getSupportFragmentManager().mo37597g(), this.f14105k);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14105k.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14105k.clear();
        return fragment;
    }

    @Nullable
    @Deprecated
    /* renamed from: a */
    private android.app.Fragment m27626a(@NonNull View view, @NonNull Activity activity) {
        this.f14106l.clear();
        m27632a(activity.getFragmentManager(), this.f14106l);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f14106l.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14106l.clear();
        return fragment;
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: a */
    private void m27632a(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    m27632a(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        m27619b(fragmentManager, aVar);
    }

    @Deprecated
    /* renamed from: b */
    private void m27619b(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> aVar) {
        int i = 0;
        while (true) {
            i++;
            this.f14107m.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f14107m, "key");
            } catch (Exception unused) {
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    if (Build.VERSION.SDK_INT >= 17) {
                        m27632a(fragment.getChildFragmentManager(), aVar);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Nullable
    /* renamed from: c */
    private static Activity m27616c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m27616c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    /* renamed from: c */
    private static void m27617c(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    /* renamed from: a */
    public RequestManager m27634a(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (C2281l.m27295d() || Build.VERSION.SDK_INT < 17) {
            return m27631a(fragment.getActivity().getApplicationContext());
        } else {
            return m27630a(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @Deprecated
    /* renamed from: b */
    public RequestManagerFragment m27620b(Activity activity) {
        return m27633a(activity.getFragmentManager(), (android.app.Fragment) null, m27615d(activity));
    }

    @NonNull
    /* renamed from: a */
    private RequestManagerFragment m27633a(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(f14094a);
        if (requestManagerFragment == null && (requestManagerFragment = this.f14100b.get(fragmentManager)) == null) {
            requestManagerFragment = new RequestManagerFragment();
            requestManagerFragment.m27655a(fragment);
            if (z) {
                requestManagerFragment.m27657a().m27645a();
            }
            this.f14100b.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, f14094a).commitAllowingStateLoss();
            this.f14103i.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return requestManagerFragment;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    private RequestManager m27630a(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment a = m27633a(fragmentManager, fragment, z);
        RequestManager b = a.m27652b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f14104j.mo27614a(Glide.m28640b(context), a.m27657a(), a.m27649c(), context);
        a.m27654a(a2);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public SupportRequestManagerFragment m27629a(Context context, androidx.fragment.app.FragmentManager gVar) {
        return m27622a(gVar, (Fragment) null, m27615d(context));
    }

    /* renamed from: d */
    private static boolean m27615d(Context context) {
        Activity c = m27616c(context);
        return c == null || !c.isFinishing();
    }

    @NonNull
    /* renamed from: a */
    private SupportRequestManagerFragment m27622a(@NonNull androidx.fragment.app.FragmentManager gVar, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment nVar = (SupportRequestManagerFragment) gVar.mo37644a(f14094a);
        if (nVar == null && (nVar = this.f14101c.get(gVar)) == null) {
            nVar = new SupportRequestManagerFragment();
            nVar.m27602a(fragment);
            if (z) {
                nVar.m27604a().m27645a();
            }
            this.f14101c.put(gVar, nVar);
            gVar.mo37677a().m37523a(nVar, f14094a).mo37503h();
            this.f14103i.obtainMessage(2, gVar).sendToTarget();
        }
        return nVar;
    }

    @NonNull
    /* renamed from: a */
    private RequestManager m27628a(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager gVar, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment a = m27622a(gVar, fragment, z);
        RequestManager b = a.m27599b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f14104j.mo27614a(Glide.m28640b(context), a.m27604a(), a.m27596c(), context);
        a.m27601a(a2);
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
                obj = this.f14100b.remove(obj2);
                break;
            case 2:
                obj2 = (androidx.fragment.app.FragmentManager) message.obj;
                obj = this.f14101c.remove(obj2);
                break;
            default:
                z = false;
                obj = null;
                break;
        }
        if (z && obj == null && Log.isLoggable(f14095d, 5)) {
            Log.w(f14095d, "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
