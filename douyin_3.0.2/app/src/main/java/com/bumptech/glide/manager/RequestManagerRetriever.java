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
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.manager.k */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {
    @VisibleForTesting

    /* renamed from: a */
    static final String f12350a = "com.bumptech.glide.manager";

    /* renamed from: d */
    private static final String f12351d = "RMRetriever";

    /* renamed from: e */
    private static final int f12352e = 1;

    /* renamed from: f */
    private static final int f12353f = 2;

    /* renamed from: g */
    private static final String f12354g = "key";

    /* renamed from: n */
    private static final AbstractC1960a f12355n = new AbstractC1960a() { // from class: com.bumptech.glide.manager.k.1
        @Override // com.bumptech.glide.manager.RequestManagerRetriever.AbstractC1960a
        @NonNull
        /* renamed from: a */
        public RequestManager mo24481a(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
            return new RequestManager(cVar, hVar, lVar, context);
        }
    };

    /* renamed from: h */
    private volatile RequestManager f12358h;

    /* renamed from: i */
    private final Handler f12359i;

    /* renamed from: j */
    private final AbstractC1960a f12360j;
    @VisibleForTesting

    /* renamed from: b */
    final Map<FragmentManager, RequestManagerFragment> f12356b = new HashMap();
    @VisibleForTesting

    /* renamed from: c */
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f12357c = new HashMap();

    /* renamed from: k */
    private final ArrayMap<View, Fragment> f12361k = new ArrayMap<>();

    /* renamed from: l */
    private final ArrayMap<View, android.app.Fragment> f12362l = new ArrayMap<>();

    /* renamed from: m */
    private final Bundle f12363m = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC1960a {
        @NonNull
        /* renamed from: a */
        RequestManager mo24481a(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context);
    }

    public RequestManagerRetriever(@Nullable AbstractC1960a aVar) {
        this.f12360j = aVar == null ? f12355n : aVar;
        this.f12359i = new Handler(Looper.getMainLooper(), this);
    }

    @NonNull
    /* renamed from: b */
    private RequestManager m24485b(@NonNull Context context) {
        if (this.f12358h == null) {
            synchronized (this) {
                if (this.f12358h == null) {
                    this.f12358h = this.f12360j.mo24481a(Glide.m25507b(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                }
            }
        }
        return this.f12358h;
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m24498a(@NonNull Context context) {
        if (context != null) {
            if (C1996l.m24164c() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m24490a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m24502a((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m24498a(contextWrapper.getBaseContext());
                    }
                }
            }
            return m24485b(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m24490a(@NonNull FragmentActivity fragmentActivity) {
        if (C1996l.m24162d()) {
            return m24498a(fragmentActivity.getApplicationContext());
        }
        m24484c((Activity) fragmentActivity);
        return m24495a(fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, m24482d(fragmentActivity));
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m24491a(@NonNull Fragment fragment) {
        C1995k.m24188a(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C1996l.m24162d()) {
            return m24498a(fragment.getContext().getApplicationContext());
        }
        return m24495a(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m24502a(@NonNull Activity activity) {
        if (C1996l.m24162d()) {
            return m24498a(activity.getApplicationContext());
        }
        m24484c(activity);
        return m24497a(activity, activity.getFragmentManager(), (android.app.Fragment) null, m24482d(activity));
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m24494a(@NonNull View view) {
        if (C1996l.m24162d()) {
            return m24498a(view.getContext().getApplicationContext());
        }
        C1995k.m24189a(view);
        C1995k.m24188a(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity c = m24483c(view.getContext());
        if (c == null) {
            return m24498a(view.getContext().getApplicationContext());
        }
        if (c instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) c;
            Fragment a = m24492a(view, fragmentActivity);
            return a != null ? m24491a(a) : m24490a(fragmentActivity);
        }
        android.app.Fragment a2 = m24493a(view, c);
        if (a2 == null) {
            return m24502a(c);
        }
        return m24501a(a2);
    }

    /* renamed from: a */
    private static void m24488a(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment fragment : collection) {
                if (!(fragment == null || fragment.getView() == null)) {
                    map.put(fragment.getView(), fragment);
                    m24488a(fragment.getChildFragmentManager().mo33919g(), map);
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    private Fragment m24492a(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f12361k.clear();
        m24488a(fragmentActivity.getSupportFragmentManager().mo33919g(), this.f12361k);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f12361k.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f12361k.clear();
        return fragment;
    }

    @Nullable
    @Deprecated
    /* renamed from: a */
    private android.app.Fragment m24493a(@NonNull View view, @NonNull Activity activity) {
        this.f12362l.clear();
        m24499a(activity.getFragmentManager(), this.f12362l);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f12362l.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f12362l.clear();
        return fragment;
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: a */
    private void m24499a(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    m24499a(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        m24486b(fragmentManager, aVar);
    }

    @Deprecated
    /* renamed from: b */
    private void m24486b(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> aVar) {
        int i = 0;
        while (true) {
            i++;
            this.f12363m.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f12363m, "key");
            } catch (Exception unused) {
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    if (Build.VERSION.SDK_INT >= 17) {
                        m24499a(fragment.getChildFragmentManager(), aVar);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Nullable
    /* renamed from: c */
    private static Activity m24483c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m24483c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    /* renamed from: c */
    private static void m24484c(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    /* renamed from: a */
    public RequestManager m24501a(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (C1996l.m24162d() || Build.VERSION.SDK_INT < 17) {
            return m24498a(fragment.getActivity().getApplicationContext());
        } else {
            return m24497a(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @Deprecated
    /* renamed from: b */
    public RequestManagerFragment m24487b(Activity activity) {
        return m24500a(activity.getFragmentManager(), (android.app.Fragment) null, m24482d(activity));
    }

    @NonNull
    /* renamed from: a */
    private RequestManagerFragment m24500a(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(f12350a);
        if (requestManagerFragment == null && (requestManagerFragment = this.f12356b.get(fragmentManager)) == null) {
            requestManagerFragment = new RequestManagerFragment();
            requestManagerFragment.m24522a(fragment);
            if (z) {
                requestManagerFragment.m24524a().m24512a();
            }
            this.f12356b.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, f12350a).commitAllowingStateLoss();
            this.f12359i.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return requestManagerFragment;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    private RequestManager m24497a(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment a = m24500a(fragmentManager, fragment, z);
        RequestManager b = a.m24519b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f12360j.mo24481a(Glide.m25507b(context), a.m24524a(), a.m24516c(), context);
        a.m24521a(a2);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public SupportRequestManagerFragment m24496a(Context context, androidx.fragment.app.FragmentManager gVar) {
        return m24489a(gVar, (Fragment) null, m24482d(context));
    }

    /* renamed from: d */
    private static boolean m24482d(Context context) {
        Activity c = m24483c(context);
        return c == null || !c.isFinishing();
    }

    @NonNull
    /* renamed from: a */
    private SupportRequestManagerFragment m24489a(@NonNull androidx.fragment.app.FragmentManager gVar, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment nVar = (SupportRequestManagerFragment) gVar.mo33966a(f12350a);
        if (nVar == null && (nVar = this.f12357c.get(gVar)) == null) {
            nVar = new SupportRequestManagerFragment();
            nVar.m24469a(fragment);
            if (z) {
                nVar.m24471a().m24512a();
            }
            this.f12357c.put(gVar, nVar);
            gVar.mo33999a().m33845a(nVar, f12350a).mo33825h();
            this.f12359i.obtainMessage(2, gVar).sendToTarget();
        }
        return nVar;
    }

    @NonNull
    /* renamed from: a */
    private RequestManager m24495a(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager gVar, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment a = m24489a(gVar, fragment, z);
        RequestManager b = a.m24466b();
        if (b != null) {
            return b;
        }
        RequestManager a2 = this.f12360j.mo24481a(Glide.m25507b(context), a.m24471a(), a.m24463c(), context);
        a.m24468a(a2);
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
                obj = this.f12356b.remove(obj2);
                break;
            case 2:
                obj2 = (androidx.fragment.app.FragmentManager) message.obj;
                obj = this.f12357c.remove(obj2);
                break;
            default:
                z = false;
                obj = null;
                break;
        }
        if (z && obj == null && Log.isLoggable(f12351d, 5)) {
            Log.w(f12351d, "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
