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
import androidx.fragment.app.g;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.bumptech.glide.util.l;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes.dex */
public class k implements Handler.Callback {
    private static final String A0 = "key";
    private static final b B0 = new a();
    @VisibleForTesting
    static final String w0 = "com.bumptech.glide.manager";
    private static final String x0 = "RMRetriever";
    private static final int y0 = 1;
    private static final int z0 = 2;
    private volatile i o0;
    private final Handler r0;
    private final b s0;
    @VisibleForTesting
    final Map<FragmentManager, RequestManagerFragment> p0 = new HashMap();
    @VisibleForTesting
    final Map<g, n> q0 = new HashMap();
    private final b.b.a<View, Fragment> t0 = new b.b.a<>();
    private final b.b.a<View, android.app.Fragment> u0 = new b.b.a<>();
    private final Bundle v0 = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.k.b
        @NonNull
        public i a(@NonNull c cVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context) {
            return new i(cVar, hVar, lVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        i a(@NonNull c cVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context);
    }

    public k(@Nullable b bVar) {
        this.s0 = bVar == null ? B0 : bVar;
        this.r0 = new Handler(Looper.getMainLooper(), this);
    }

    @Deprecated
    private void b(@NonNull FragmentManager fragmentManager, @NonNull b.b.a<View, android.app.Fragment> aVar) {
        int i = 0;
        while (true) {
            i++;
            this.v0.putInt("key", i);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.v0, "key");
            } catch (Exception unused) {
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    if (Build.VERSION.SDK_INT >= 17) {
                        a(fragment.getChildFragmentManager(), aVar);
                    }
                }
            } else {
                return;
            }
        }
    }

    @NonNull
    private i c(@NonNull Context context) {
        if (this.o0 == null) {
            synchronized (this) {
                if (this.o0 == null) {
                    this.o0 = this.s0.a(c.a(context.getApplicationContext()), new com.bumptech.glide.manager.b(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.o0;
    }

    private static boolean d(Context context) {
        Activity b2 = b(context);
        return b2 == null || !b2.isFinishing();
    }

    @NonNull
    public i a(@NonNull Context context) {
        if (context != null) {
            if (l.d() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return a((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return a(contextWrapper.getBaseContext());
                    }
                }
            }
            return c(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        int i = message.what;
        Object obj2 = null;
        boolean z = true;
        if (i == 1) {
            obj2 = (FragmentManager) message.obj;
            obj = this.p0.remove(obj2);
        } else if (i != 2) {
            z = false;
            obj = null;
        } else {
            obj2 = (g) message.obj;
            obj = this.q0.remove(obj2);
        }
        if (z && obj == null && Log.isLoggable(x0, 5)) {
            Log.w(x0, "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }

    @Nullable
    private static Activity b(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    private static void c(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @NonNull
    public i a(@NonNull FragmentActivity fragmentActivity) {
        if (l.c()) {
            return a(fragmentActivity.getApplicationContext());
        }
        c((Activity) fragmentActivity);
        return a(fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, d(fragmentActivity));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @Deprecated
    public RequestManagerFragment b(Activity activity) {
        return a(activity.getFragmentManager(), (android.app.Fragment) null, d(activity));
    }

    @NonNull
    public i a(@NonNull Fragment fragment) {
        com.bumptech.glide.util.k.a(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (l.c()) {
            return a(fragment.getContext().getApplicationContext());
        }
        return a(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    public i a(@NonNull Activity activity) {
        if (l.c()) {
            return a(activity.getApplicationContext());
        }
        c(activity);
        return a(activity, activity.getFragmentManager(), (android.app.Fragment) null, d(activity));
    }

    @NonNull
    public i a(@NonNull View view) {
        if (l.c()) {
            return a(view.getContext().getApplicationContext());
        }
        com.bumptech.glide.util.k.a(view);
        com.bumptech.glide.util.k.a(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity b2 = b(view.getContext());
        if (b2 == null) {
            return a(view.getContext().getApplicationContext());
        }
        if (b2 instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) b2;
            Fragment a2 = a(view, fragmentActivity);
            return a2 != null ? a(a2) : a(fragmentActivity);
        }
        android.app.Fragment a3 = a(view, b2);
        if (a3 == null) {
            return a(b2);
        }
        return a(a3);
    }

    private static void a(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment fragment : collection) {
                if (!(fragment == null || fragment.getView() == null)) {
                    map.put(fragment.getView(), fragment);
                    a(fragment.getChildFragmentManager().e(), map);
                }
            }
        }
    }

    @Nullable
    private Fragment a(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.t0.clear();
        a(fragmentActivity.getSupportFragmentManager().e(), this.t0);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.t0.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.t0.clear();
        return fragment;
    }

    @Nullable
    @Deprecated
    private android.app.Fragment a(@NonNull View view, @NonNull Activity activity) {
        this.u0.clear();
        a(activity.getFragmentManager(), this.u0);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.u0.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.u0.clear();
        return fragment;
    }

    @TargetApi(26)
    @Deprecated
    private void a(@NonNull FragmentManager fragmentManager, @NonNull b.b.a<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    a(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        b(fragmentManager, aVar);
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    public i a(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (l.c() || Build.VERSION.SDK_INT < 17) {
            return a(fragment.getActivity().getApplicationContext());
        } else {
            return a(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    @NonNull
    private RequestManagerFragment a(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(w0);
        if (requestManagerFragment == null && (requestManagerFragment = this.p0.get(fragmentManager)) == null) {
            requestManagerFragment = new RequestManagerFragment();
            requestManagerFragment.a(fragment);
            if (z) {
                requestManagerFragment.b().b();
            }
            this.p0.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, w0).commitAllowingStateLoss();
            this.r0.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return requestManagerFragment;
    }

    @NonNull
    @Deprecated
    private i a(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment a2 = a(fragmentManager, fragment, z);
        i c2 = a2.c();
        if (c2 != null) {
            return c2;
        }
        i a3 = this.s0.a(c.a(context), a2.b(), a2.d(), context);
        a2.a(a3);
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public n a(Context context, g gVar) {
        return a(gVar, (Fragment) null, d(context));
    }

    @NonNull
    private n a(@NonNull g gVar, @Nullable Fragment fragment, boolean z) {
        n nVar = (n) gVar.a(w0);
        if (nVar == null && (nVar = this.q0.get(gVar)) == null) {
            nVar = new n();
            nVar.a(fragment);
            if (z) {
                nVar.i().b();
            }
            this.q0.put(gVar, nVar);
            gVar.a().a(nVar, w0).g();
            this.r0.obtainMessage(2, gVar).sendToTarget();
        }
        return nVar;
    }

    @NonNull
    private i a(@NonNull Context context, @NonNull g gVar, @Nullable Fragment fragment, boolean z) {
        n a2 = a(gVar, fragment, z);
        i j = a2.j();
        if (j != null) {
            return j;
        }
        i a3 = this.s0.a(c.a(context), a2.i(), a2.k(), context);
        a2.a(a3);
        return a3;
    }
}
