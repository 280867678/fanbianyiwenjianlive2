package tencent.p768y0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p334k0.CancellationSignal;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;

/* renamed from: tencent.y0.x0 */
/* loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* renamed from: a */
    public final ViewGroup f26140a;

    /* renamed from: b */
    public final ArrayList<C6925d> f26141b = new ArrayList<>();

    /* renamed from: c */
    public final ArrayList<C6925d> f26142c = new ArrayList<>();

    /* renamed from: d */
    public boolean f26143d = false;

    /* renamed from: e */
    public boolean f26144e = false;

    /* compiled from: SpecialEffectsController.java */
    /* renamed from: tencent.y0.x0$a */
    /* loaded from: classes.dex */
    public class RunnableC6922a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C6924c f26145a;

        public RunnableC6922a(C6924c cVar) {
            this.f26145a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SpecialEffectsController.this.f26141b.contains(this.f26145a)) {
                C6924c cVar = this.f26145a;
                cVar.f26148a.m817a(cVar.f26150c.f25994P);
            }
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* renamed from: tencent.y0.x0$b */
    /* loaded from: classes.dex */
    public class RunnableC6923b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C6924c f26146a;

        public RunnableC6923b(C6924c cVar) {
            this.f26146a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpecialEffectsController.this.f26141b.remove(this.f26146a);
            SpecialEffectsController.this.f26142c.remove(this.f26146a);
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* renamed from: tencent.y0.x0$c */
    /* loaded from: classes.dex */
    public static class C6924c extends C6925d {

        /* renamed from: h */
        public final FragmentStateManager f26147h;

        public C6924c(C6925d.EnumC6928c cVar, C6925d.EnumC6927b bVar, FragmentStateManager h0Var, CancellationSignal aVar) {
            super(cVar, bVar, h0Var.f25932c, aVar);
            this.f26147h = h0Var;
        }

        @Override // tencent.p768y0.SpecialEffectsController.C6925d
        /* renamed from: b */
        public void mo821b() {
            super.mo821b();
            this.f26147h.m998k();
        }

        @Override // tencent.p768y0.SpecialEffectsController.C6925d
        /* renamed from: d */
        public void mo819d() {
            if (this.f26149b == C6925d.EnumC6927b.ADDING) {
                Fragment mVar = this.f26147h.f25932c;
                View findFocus = mVar.f25994P.findFocus();
                if (findFocus != null) {
                    mVar.m900x().f26048o = findFocus;
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + mVar);
                    }
                }
                View N0 = this.f26150c.m944N0();
                if (N0.getParent() == null) {
                    this.f26147h.m1007b();
                    N0.setAlpha(0.0f);
                }
                if (N0.getAlpha() == 0.0f && N0.getVisibility() == 0) {
                    N0.setVisibility(4);
                }
                Fragment.C6893b bVar = mVar.f25997S;
                N0.setAlpha(bVar == null ? 1.0f : bVar.f26047n);
            }
        }
    }

    /* compiled from: SpecialEffectsController.java */
    /* renamed from: tencent.y0.x0$d */
    /* loaded from: classes.dex */
    public static class C6925d {

        /* renamed from: a */
        public EnumC6928c f26148a;

        /* renamed from: b */
        public EnumC6927b f26149b;

        /* renamed from: c */
        public final Fragment f26150c;

        /* renamed from: d */
        public final List<Runnable> f26151d = new ArrayList();

        /* renamed from: e */
        public final HashSet<CancellationSignal> f26152e = new HashSet<>();

        /* renamed from: f */
        public boolean f26153f = false;

        /* renamed from: g */
        public boolean f26154g = false;

        /* compiled from: SpecialEffectsController.java */
        /* renamed from: tencent.y0.x0$d$a */
        /* loaded from: classes.dex */
        public class C6926a implements CancellationSignal.AbstractC2811a {
            public C6926a() {
            }

            @Override // tencent.p334k0.CancellationSignal.AbstractC2811a
            /* renamed from: a */
            public void mo818a() {
                C6925d.this.m822a();
            }
        }

        /* compiled from: SpecialEffectsController.java */
        /* renamed from: tencent.y0.x0$d$b */
        /* loaded from: classes.dex */
        public enum EnumC6927b {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: SpecialEffectsController.java */
        /* renamed from: tencent.y0.x0$d$c */
        /* loaded from: classes.dex */
        public enum EnumC6928c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* renamed from: b */
            public static EnumC6928c m816b(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException(outline.m3595w("Unknown visibility ", i));
            }

            /* renamed from: f */
            public static EnumC6928c m815f(View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return m816b(view.getVisibility());
            }

            /* renamed from: a */
            public void m817a(View view) {
                int ordinal = ordinal();
                if (ordinal == 0) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.m1076P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                    }
                } else if (ordinal == 1) {
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                } else if (ordinal == 2) {
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                } else if (ordinal == 3) {
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                    }
                    view.setVisibility(4);
                }
            }
        }

        public C6925d(EnumC6928c cVar, EnumC6927b bVar, Fragment mVar, CancellationSignal aVar) {
            this.f26148a = cVar;
            this.f26149b = bVar;
            this.f26150c = mVar;
            aVar.m7559b(new C6926a());
        }

        /* renamed from: a */
        public final void m822a() {
            if (!this.f26153f) {
                this.f26153f = true;
                if (this.f26152e.isEmpty()) {
                    mo821b();
                    return;
                }
                Iterator it = new ArrayList(this.f26152e).iterator();
                while (it.hasNext()) {
                    ((CancellationSignal) it.next()).m7560a();
                }
            }
        }

        /* renamed from: b */
        public void mo821b() {
            if (!this.f26154g) {
                if (FragmentManager.m1076P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
                }
                this.f26154g = true;
                for (Runnable runnable : this.f26151d) {
                    runnable.run();
                }
            }
        }

        /* renamed from: c */
        public final void m820c(EnumC6928c cVar, EnumC6927b bVar) {
            EnumC6928c cVar2 = EnumC6928c.REMOVED;
            int ordinal = bVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        if (FragmentManager.m1076P(2)) {
                            StringBuilder T = outline.m3646T("SpecialEffectsController: For fragment ");
                            T.append(this.f26150c);
                            T.append(" mFinalState = ");
                            T.append(this.f26148a);
                            T.append(" -> REMOVED. mLifecycleImpact  = ");
                            T.append(this.f26149b);
                            T.append(" to REMOVING.");
                            Log.v("FragmentManager", T.toString());
                        }
                        this.f26148a = cVar2;
                        this.f26149b = EnumC6927b.REMOVING;
                    }
                } else if (this.f26148a == cVar2) {
                    if (FragmentManager.m1076P(2)) {
                        StringBuilder T2 = outline.m3646T("SpecialEffectsController: For fragment ");
                        T2.append(this.f26150c);
                        T2.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
                        T2.append(this.f26149b);
                        T2.append(" to ADDING.");
                        Log.v("FragmentManager", T2.toString());
                    }
                    this.f26148a = EnumC6928c.VISIBLE;
                    this.f26149b = EnumC6927b.ADDING;
                }
            } else if (this.f26148a != cVar2) {
                if (FragmentManager.m1076P(2)) {
                    StringBuilder T3 = outline.m3646T("SpecialEffectsController: For fragment ");
                    T3.append(this.f26150c);
                    T3.append(" mFinalState = ");
                    T3.append(this.f26148a);
                    T3.append(" -> ");
                    T3.append(cVar);
                    T3.append(". ");
                    Log.v("FragmentManager", T3.toString());
                }
                this.f26148a = cVar;
            }
        }

        /* renamed from: d */
        public void mo819d() {
        }

        public String toString() {
            StringBuilder V = outline.m3644V("Operation ", "{");
            V.append(Integer.toHexString(System.identityHashCode(this)));
            V.append("} ");
            V.append("{");
            V.append("mFinalState = ");
            V.append(this.f26148a);
            V.append("} ");
            V.append("{");
            V.append("mLifecycleImpact = ");
            V.append(this.f26149b);
            V.append("} ");
            V.append("{");
            V.append("mFragment = ");
            V.append(this.f26150c);
            V.append("}");
            return V.toString();
        }
    }

    public SpecialEffectsController(ViewGroup viewGroup) {
        this.f26140a = viewGroup;
    }

    /* renamed from: f */
    public static SpecialEffectsController m826f(ViewGroup viewGroup, FragmentManager b0Var) {
        return m825g(viewGroup, b0Var.m1078N());
    }

    /* renamed from: g */
    public static SpecialEffectsController m825g(ViewGroup viewGroup, SpecialEffectsControllerFactory y0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        Objects.requireNonNull((FragmentManager.C6857f) y0Var);
        DefaultSpecialEffectsController cVar = new DefaultSpecialEffectsController(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, cVar);
        return cVar;
    }

    /* renamed from: a */
    public final void m831a(C6925d.EnumC6928c cVar, C6925d.EnumC6927b bVar, FragmentStateManager h0Var) {
        synchronized (this.f26141b) {
            CancellationSignal aVar = new CancellationSignal();
            C6925d d = m828d(h0Var.f25932c);
            if (d != null) {
                d.m820c(cVar, bVar);
                return;
            }
            C6924c cVar2 = new C6924c(cVar, bVar, h0Var, aVar);
            this.f26141b.add(cVar2);
            cVar2.f26151d.add(new RunnableC6922a(cVar2));
            cVar2.f26151d.add(new RunnableC6923b(cVar2));
        }
    }

    /* renamed from: b */
    public abstract void mo830b(List<C6925d> list, boolean z);

    /* renamed from: c */
    public void m829c() {
        if (!this.f26144e) {
            ViewGroup viewGroup = this.f26140a;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (!viewGroup.isAttachedToWindow()) {
                m827e();
                this.f26143d = false;
                return;
            }
            synchronized (this.f26141b) {
                if (!this.f26141b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f26142c);
                    this.f26142c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C6925d dVar = (C6925d) it.next();
                        if (FragmentManager.m1076P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar);
                        }
                        dVar.m822a();
                        if (!dVar.f26154g) {
                            this.f26142c.add(dVar);
                        }
                    }
                    m823i();
                    ArrayList arrayList2 = new ArrayList(this.f26141b);
                    this.f26141b.clear();
                    this.f26142c.addAll(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((C6925d) it2.next()).mo819d();
                    }
                    mo830b(arrayList2, this.f26143d);
                    this.f26143d = false;
                }
            }
        }
    }

    /* renamed from: d */
    public final C6925d m828d(Fragment mVar) {
        Iterator<C6925d> it = this.f26141b.iterator();
        while (it.hasNext()) {
            C6925d next = it.next();
            if (next.f26150c.equals(mVar) && !next.f26153f) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: e */
    public void m827e() {
        String str;
        String str2;
        ViewGroup viewGroup = this.f26140a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f26141b) {
            m823i();
            Iterator<C6925d> it = this.f26141b.iterator();
            while (it.hasNext()) {
                it.next().mo819d();
            }
            Iterator it2 = new ArrayList(this.f26142c).iterator();
            while (it2.hasNext()) {
                C6925d dVar = (C6925d) it2.next();
                if (FragmentManager.m1076P(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f26140a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(dVar);
                    Log.v("FragmentManager", sb.toString());
                }
                dVar.m822a();
            }
            Iterator it3 = new ArrayList(this.f26141b).iterator();
            while (it3.hasNext()) {
                C6925d dVar2 = (C6925d) it3.next();
                if (FragmentManager.m1076P(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.f26140a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(dVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                dVar2.m822a();
            }
        }
    }

    /* renamed from: h */
    public void m824h() {
        synchronized (this.f26141b) {
            m823i();
            this.f26144e = false;
            int size = this.f26141b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                C6925d dVar = this.f26141b.get(size);
                C6925d.EnumC6928c f = C6925d.EnumC6928c.m815f(dVar.f26150c.f25994P);
                C6925d.EnumC6928c cVar = dVar.f26148a;
                C6925d.EnumC6928c cVar2 = C6925d.EnumC6928c.VISIBLE;
                if (cVar == cVar2 && f != cVar2) {
                    this.f26144e = dVar.f26150c.m925X();
                    break;
                }
                size--;
            }
        }
    }

    /* renamed from: i */
    public final void m823i() {
        Iterator<C6925d> it = this.f26141b.iterator();
        while (it.hasNext()) {
            C6925d next = it.next();
            if (next.f26149b == C6925d.EnumC6927b.ADDING) {
                next.m820c(C6925d.EnumC6928c.m816b(next.f26150c.m944N0().getVisibility()), C6925d.EnumC6927b.NONE);
            }
        }
    }
}
