package tencent.p768y0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p768y0.FragmentManager;

/* renamed from: tencent.y0.a0 */
/* loaded from: classes.dex */
public class FragmentLifecycleCallbacksDispatcher {

    /* renamed from: a */
    public final CopyOnWriteArrayList<C6850a> f25813a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public final FragmentManager f25814b;

    /* compiled from: FragmentLifecycleCallbacksDispatcher.java */
    /* renamed from: tencent.y0.a0$a */
    /* loaded from: classes.dex */
    public static final class C6850a {

        /* renamed from: a */
        public final FragmentManager.AbstractC6862k f25815a;

        /* renamed from: b */
        public final boolean f25816b;

        public C6850a(FragmentManager.AbstractC6862k kVar, boolean z) {
            this.f25815a = kVar;
            this.f25816b = z;
        }
    }

    public FragmentLifecycleCallbacksDispatcher(FragmentManager b0Var) {
        this.f25814b = b0Var;
    }

    /* renamed from: a */
    public void m1105a(Fragment mVar, Bundle bundle, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1105a(mVar, bundle, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentActivityCreated(this.f25814b, mVar, bundle);
            }
        }
    }

    /* renamed from: b */
    public void m1104b(Fragment mVar, boolean z) {
        FragmentManager b0Var = this.f25814b;
        Context context = b0Var.f25858q.f26165b;
        Fragment mVar2 = b0Var.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1104b(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentAttached(this.f25814b, mVar, context);
            }
        }
    }

    /* renamed from: c */
    public void m1103c(Fragment mVar, Bundle bundle, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1103c(mVar, bundle, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentCreated(this.f25814b, mVar, bundle);
            }
        }
    }

    /* renamed from: d */
    public void m1102d(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1102d(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentDestroyed(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: e */
    public void m1101e(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1101e(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentDetached(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: f */
    public void m1100f(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1100f(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentPaused(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: g */
    public void m1099g(Fragment mVar, boolean z) {
        FragmentManager b0Var = this.f25814b;
        Context context = b0Var.f25858q.f26165b;
        Fragment mVar2 = b0Var.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1099g(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentPreAttached(this.f25814b, mVar, context);
            }
        }
    }

    /* renamed from: h */
    public void m1098h(Fragment mVar, Bundle bundle, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1098h(mVar, bundle, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentPreCreated(this.f25814b, mVar, bundle);
            }
        }
    }

    /* renamed from: i */
    public void m1097i(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1097i(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentResumed(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: j */
    public void m1096j(Fragment mVar, Bundle bundle, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1096j(mVar, bundle, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentSaveInstanceState(this.f25814b, mVar, bundle);
            }
        }
    }

    /* renamed from: k */
    public void m1095k(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1095k(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentStarted(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: l */
    public void m1094l(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1094l(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentStopped(this.f25814b, mVar);
            }
        }
    }

    /* renamed from: m */
    public void m1093m(Fragment mVar, View view, Bundle bundle, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1093m(mVar, view, bundle, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentViewCreated(this.f25814b, mVar, view, bundle);
            }
        }
    }

    /* renamed from: n */
    public void m1092n(Fragment mVar, boolean z) {
        Fragment mVar2 = this.f25814b.f25860s;
        if (mVar2 != null) {
            mVar2.m949L().f25855n.m1092n(mVar, true);
        }
        Iterator<C6850a> it = this.f25813a.iterator();
        while (it.hasNext()) {
            C6850a next = it.next();
            if (!z || next.f25816b) {
                next.f25815a.onFragmentViewDestroyed(this.f25814b, mVar);
            }
        }
    }
}
