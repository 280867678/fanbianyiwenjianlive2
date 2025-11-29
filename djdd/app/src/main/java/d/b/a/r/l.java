package d.b.a.r;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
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
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.util.Log;
import android.view.View;
import com.stub.StubApp;
import d.b.a.c;
import d.b.a.w.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes.dex */
public class l implements Handler.Callback {
    @w0

    /* renamed from: i  reason: collision with root package name */
    static final String f7107i = "com.bumptech.glide.manager";

    /* renamed from: j  reason: collision with root package name */
    private static final String f7108j = "RMRetriever";

    /* renamed from: k  reason: collision with root package name */
    private static final int f7109k = 1;
    private static final int l = 2;
    private static final String m = "key";
    private static final b n = new a();

    /* renamed from: a  reason: collision with root package name */
    private volatile d.b.a.l f7110a;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f7113d;

    /* renamed from: e  reason: collision with root package name */
    private final b f7114e;
    @w0

    /* renamed from: b  reason: collision with root package name */
    final Map<FragmentManager, k> f7111b = new HashMap();
    @w0

    /* renamed from: c  reason: collision with root package name */
    final Map<o, o> f7112c = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private final a.b.v.l.a<View, Fragment> f7115f = new a.b.v.l.a<>();

    /* renamed from: g  reason: collision with root package name */
    private final a.b.v.l.a<View, android.app.Fragment> f7116g = new a.b.v.l.a<>();

    /* renamed from: h  reason: collision with root package name */
    private final Bundle f7117h = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // d.b.a.r.l.b
        @g0
        public d.b.a.l a(@g0 c cVar, @g0 h hVar, @g0 m mVar, @g0 Context context) {
            return new d.b.a.l(cVar, hVar, mVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    public interface b {
        @g0
        d.b.a.l a(@g0 c cVar, @g0 h hVar, @g0 m mVar, @g0 Context context);
    }

    public l(@h0 b bVar) {
        this.f7114e = bVar == null ? n : bVar;
        this.f7113d = new Handler(Looper.getMainLooper(), this);
    }

    @Deprecated
    private void b(@g0 FragmentManager fragmentManager, @g0 a.b.v.l.a<View, android.app.Fragment> aVar) {
        int i2 = 0;
        while (true) {
            i2++;
            this.f7117h.putInt(m, i2);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f7117h, m);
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

    @g0
    private d.b.a.l c(@g0 Context context) {
        if (this.f7110a == null) {
            synchronized (this) {
                if (this.f7110a == null) {
                    this.f7110a = this.f7114e.a(c.b(StubApp.getOrigApplicationContext(context.getApplicationContext())), new d.b.a.r.b(), new g(), StubApp.getOrigApplicationContext(context.getApplicationContext()));
                }
            }
        }
        return this.f7110a;
    }

    private static boolean d(Activity activity) {
        return !activity.isFinishing();
    }

    @g0
    public d.b.a.l a(@g0 Context context) {
        if (context != null) {
            if (d.b.a.w.l.d() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return a((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    return a(((ContextWrapper) context).getBaseContext());
                }
            }
            return c(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        int i2 = message.what;
        o oVar = null;
        boolean z = true;
        if (i2 == 1) {
            oVar = (FragmentManager) message.obj;
            obj = this.f7111b.remove(oVar);
        } else if (i2 != 2) {
            z = false;
            obj = null;
        } else {
            oVar = (o) message.obj;
            obj = this.f7112c.remove(oVar);
        }
        if (z && obj == null && Log.isLoggable(f7108j, 5)) {
            Log.w(f7108j, "Failed to remove expected request manager fragment, manager: " + oVar);
        }
        return z;
    }

    @h0
    private Activity b(@g0 Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    private static void c(@g0 Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @g0
    public d.b.a.l a(@g0 FragmentActivity fragmentActivity) {
        if (d.b.a.w.l.c()) {
            return a(StubApp.getOrigApplicationContext(fragmentActivity.getApplicationContext()));
        }
        c((Activity) fragmentActivity);
        return a((Context) fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, d(fragmentActivity));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    @Deprecated
    public k b(Activity activity) {
        return a(activity.getFragmentManager(), (android.app.Fragment) null, d(activity));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public o b(FragmentActivity fragmentActivity) {
        return a(fragmentActivity.getSupportFragmentManager(), (Fragment) null, d(fragmentActivity));
    }

    @g0
    public d.b.a.l a(@g0 Fragment fragment) {
        j.a(fragment.b(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (d.b.a.w.l.c()) {
            return a(StubApp.getOrigApplicationContext(fragment.b().getApplicationContext()));
        }
        return a((Context) fragment.b(), fragment.h(), fragment, fragment.Y());
    }

    @g0
    public d.b.a.l a(@g0 Activity activity) {
        if (d.b.a.w.l.c()) {
            return a(StubApp.getOrigApplicationContext(activity.getApplicationContext()));
        }
        c(activity);
        return a(activity, activity.getFragmentManager(), (android.app.Fragment) null, d(activity));
    }

    @g0
    public d.b.a.l a(@g0 View view) {
        if (d.b.a.w.l.c()) {
            return a(StubApp.getOrigApplicationContext(view.getContext().getApplicationContext()));
        }
        j.a(view);
        j.a(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity b2 = b(view.getContext());
        if (b2 == null) {
            return a(StubApp.getOrigApplicationContext(view.getContext().getApplicationContext()));
        }
        if (b2 instanceof FragmentActivity) {
            Fragment a2 = a(view, (FragmentActivity) b2);
            return a2 != null ? a(a2) : a(b2);
        }
        android.app.Fragment a3 = a(view, b2);
        if (a3 == null) {
            return a(b2);
        }
        return a(a3);
    }

    private static void a(@h0 Collection<Fragment> collection, @g0 Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment fragment : collection) {
                if (!(fragment == null || fragment.H() == null)) {
                    map.put(fragment.H(), fragment);
                    a(fragment.h().d(), map);
                }
            }
        }
    }

    @h0
    private Fragment a(@g0 View view, @g0 FragmentActivity fragmentActivity) {
        this.f7115f.clear();
        a(fragmentActivity.getSupportFragmentManager().d(), this.f7115f);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f7115f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f7115f.clear();
        return fragment;
    }

    @h0
    @Deprecated
    private android.app.Fragment a(@g0 View view, @g0 Activity activity) {
        this.f7116g.clear();
        a(activity.getFragmentManager(), this.f7116g);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f7116g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f7116g.clear();
        return fragment;
    }

    @TargetApi(26)
    @Deprecated
    private void a(@g0 FragmentManager fragmentManager, @g0 a.b.v.l.a<View, android.app.Fragment> aVar) {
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

    @g0
    @TargetApi(17)
    @Deprecated
    public d.b.a.l a(@g0 android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (d.b.a.w.l.c() || Build.VERSION.SDK_INT < 17) {
            return a(StubApp.getOrigApplicationContext(fragment.getActivity().getApplicationContext()));
        } else {
            return a(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    @g0
    private k a(@g0 FragmentManager fragmentManager, @h0 android.app.Fragment fragment, boolean z) {
        k kVar = (k) fragmentManager.findFragmentByTag(f7107i);
        if (kVar == null && (kVar = this.f7111b.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.a(fragment);
            if (z) {
                kVar.b().b();
            }
            this.f7111b.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, f7107i).commitAllowingStateLoss();
            this.f7113d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    @g0
    @Deprecated
    private d.b.a.l a(@g0 Context context, @g0 FragmentManager fragmentManager, @h0 android.app.Fragment fragment, boolean z) {
        k a2 = a(fragmentManager, fragment, z);
        d.b.a.l c2 = a2.c();
        if (c2 != null) {
            return c2;
        }
        d.b.a.l a3 = this.f7114e.a(c.b(context), a2.b(), a2.d(), context);
        a2.a(a3);
        return a3;
    }

    @g0
    private o a(@g0 o oVar, @h0 Fragment fragment, boolean z) {
        o a2 = oVar.a(f7107i);
        if (a2 == null && (a2 = this.f7112c.get(oVar)) == null) {
            a2 = new o();
            a2.b(fragment);
            if (z) {
                a2.y0().b();
            }
            this.f7112c.put(oVar, a2);
            oVar.a().a(a2, f7107i).f();
            this.f7113d.obtainMessage(2, oVar).sendToTarget();
        }
        return a2;
    }

    @g0
    private d.b.a.l a(@g0 Context context, @g0 o oVar, @h0 Fragment fragment, boolean z) {
        o a2 = a(oVar, fragment, z);
        d.b.a.l z0 = a2.z0();
        if (z0 != null) {
            return z0;
        }
        d.b.a.l a3 = this.f7114e.a(c.b(context), a2.y0(), a2.A0(), context);
        a2.a(a3);
        return a3;
    }
}
