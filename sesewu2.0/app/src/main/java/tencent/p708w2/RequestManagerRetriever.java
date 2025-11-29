package tencent.p708w2;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import tencent.p085c2.Glide;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.GlideExperiments;
import tencent.p085c2.RequestManager;
import tencent.p118d3.C1479j;
import tencent.p522q2.HardwareConfigState;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.BackStackRecord;

/* renamed from: tencent.w2.p */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: g */
    public static final AbstractC6044b f23221g = new C6043a();

    /* renamed from: a */
    public volatile RequestManager f23222a;

    /* renamed from: b */
    public final Map<FragmentManager, RequestManagerFragment> f23223b = new HashMap();

    /* renamed from: c */
    public final Map<tencent.p768y0.FragmentManager, SupportRequestManagerFragment> f23224c = new HashMap();

    /* renamed from: d */
    public final Handler f23225d;

    /* renamed from: e */
    public final AbstractC6044b f23226e;

    /* renamed from: f */
    public final FrameWaiter f23227f;

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: tencent.w2.p$a */
    /* loaded from: classes.dex */
    public class C6043a implements AbstractC6044b {
        @Override // tencent.p708w2.RequestManagerRetriever.AbstractC6044b
        /* renamed from: a */
        public RequestManager mo1910a(Glide cVar, AbstractC6041l lVar, RequestManagerTreeNode qVar, Context context) {
            return new RequestManager(cVar, lVar, qVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: tencent.w2.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC6044b {
        /* renamed from: a */
        RequestManager mo1910a(Glide cVar, AbstractC6041l lVar, RequestManagerTreeNode qVar, Context context);
    }

    public RequestManagerRetriever(AbstractC6044b bVar, GlideExperiments fVar) {
        FrameWaiter kVar;
        new Bundle();
        this.f23226e = bVar == null ? f23221g : bVar;
        this.f23225d = new Handler(Looper.getMainLooper(), this);
        if (!HardwareConfigState.f17621h || !HardwareConfigState.f17620g) {
            kVar = new DoNothingFirstFrameWaiter();
        } else if (fVar.f6452a.containsKey(GlideBuilder.C1229d.class)) {
            kVar = new FirstFrameAndAfterTrimMemoryWaiter();
        } else {
            kVar = new FirstFrameWaiter();
        }
        this.f23227f = kVar;
    }

    /* renamed from: a */
    public static Activity m1918a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m1918a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m1912g(Context context) {
        Activity a = m1918a(context);
        return a == null || !a.isFinishing();
    }

    /* renamed from: b */
    public RequestManager m1917b(Activity activity) {
        if (C1479j.m9249h()) {
            return m1916c(activity.getApplicationContext());
        }
        if (activity instanceof ActivityC6903p) {
            return m1915d((ActivityC6903p) activity);
        }
        if (!activity.isDestroyed()) {
            this.f23227f.mo1923a(activity);
            FragmentManager fragmentManager = activity.getFragmentManager();
            boolean g = m1912g(activity);
            RequestManagerFragment e = m1914e(fragmentManager, null);
            RequestManager jVar = e.f23218d;
            if (jVar == null) {
                jVar = this.f23226e.mo1910a(Glide.m9552b(activity), e.f23215a, e.f23216b, activity);
                if (g) {
                    jVar.mo1904i();
                }
                e.f23218d = jVar;
            }
            return jVar;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: c */
    public RequestManager m1916c(Context context) {
        if (context != null) {
            if (C1479j.m9248i() && !(context instanceof Application)) {
                if (context instanceof ActivityC6903p) {
                    return m1915d((ActivityC6903p) context);
                }
                if (context instanceof Activity) {
                    return m1917b((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m1916c(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f23222a == null) {
                synchronized (this) {
                    if (this.f23222a == null) {
                        this.f23222a = this.f23226e.mo1910a(Glide.m9552b(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                    }
                }
            }
            return this.f23222a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: d */
    public RequestManager m1915d(ActivityC6903p pVar) {
        if (C1479j.m9249h()) {
            return m1916c(pVar.getApplicationContext());
        }
        if (!pVar.isDestroyed()) {
            this.f23227f.mo1923a(pVar);
            return m1911h(pVar, pVar.m892p(), null, m1912g(pVar));
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: e */
    public final RequestManagerFragment m1914e(FragmentManager fragmentManager, Fragment fragment) {
        RequestManagerFragment oVar = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f23223b.get(fragmentManager)) == null) {
            oVar = new RequestManagerFragment();
            oVar.f23220f = fragment;
            if (!(fragment == null || fragment.getActivity() == null)) {
                oVar.m1920a(fragment.getActivity());
            }
            this.f23223b.put(fragmentManager, oVar);
            fragmentManager.beginTransaction().add(oVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f23225d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return oVar;
    }

    /* renamed from: f */
    public final SupportRequestManagerFragment m1913f(tencent.p768y0.FragmentManager b0Var, tencent.p768y0.Fragment mVar) {
        SupportRequestManagerFragment sVar = (SupportRequestManagerFragment) b0Var.m1083I("com.bumptech.glide.manager");
        if (sVar == null && (sVar = this.f23224c.get(b0Var)) == null) {
            sVar = new SupportRequestManagerFragment();
            sVar.f23236j0 = mVar;
            if (!(mVar == null || mVar.m968B() == null)) {
                tencent.p768y0.Fragment mVar2 = mVar;
                while (true) {
                    tencent.p768y0.Fragment mVar3 = mVar2.f26028u;
                    if (mVar3 == null) {
                        break;
                    }
                    mVar2 = mVar3;
                }
                tencent.p768y0.FragmentManager b0Var2 = mVar2.f26025r;
                if (b0Var2 != null) {
                    sVar.m1907Z0(mVar.m968B(), b0Var2);
                }
            }
            this.f23224c.put(b0Var, sVar);
            BackStackRecord aVar = new BackStackRecord(b0Var);
            aVar.m1113g(0, sVar, "com.bumptech.glide.manager", 1);
            aVar.m1114f(true);
            this.f23225d.obtainMessage(2, b0Var).sendToTarget();
        }
        return sVar;
    }

    /* renamed from: h */
    public final RequestManager m1911h(Context context, tencent.p768y0.FragmentManager b0Var, tencent.p768y0.Fragment mVar, boolean z) {
        SupportRequestManagerFragment f = m1913f(b0Var, mVar);
        RequestManager jVar = f.f23235i0;
        if (jVar == null) {
            jVar = this.f23226e.mo1910a(Glide.m9552b(context), f.f23231e0, f.f23232f0, context);
            if (z) {
                jVar.mo1904i();
            }
            f.f23235i0 = jVar;
        }
        return jVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        Object obj3;
        int i = message.what;
        Object obj4 = null;
        boolean z = true;
        if (i == 1) {
            obj3 = (FragmentManager) message.obj;
            obj2 = this.f23223b.remove(obj3);
        } else if (i != 2) {
            z = false;
            obj = null;
            if (z && obj4 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
            }
            return z;
        } else {
            obj3 = (tencent.p768y0.FragmentManager) message.obj;
            obj2 = this.f23224c.remove(obj3);
        }
        obj = obj3;
        obj4 = obj2;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
        }
        return z;
    }
}
