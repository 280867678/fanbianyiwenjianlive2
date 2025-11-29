package androidx.fragment.app;

import a.l.a.d0;
import a.l.a.e;
import a.l.a.i;
import a.l.a.j;
import a.l.a.k;
import a.l.a.p;
import a.n.d;
import a.n.g;
import a.n.h;
import a.n.l;
import a.n.s;
import a.n.t;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import java.util.UUID;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, g, t, a.s.c {
    public static final Object U = new Object();
    public boolean A;
    public boolean B;
    public boolean D;
    public ViewGroup E;
    public View F;
    public View G;
    public boolean H;
    public a J;
    public boolean K;
    public boolean L;
    public float M;
    public LayoutInflater N;
    public boolean O;
    public h Q;
    public d0 R;
    public a.s.b T;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f1754c;

    /* renamed from: d  reason: collision with root package name */
    public SparseArray<Parcelable> f1755d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f1756e;

    /* renamed from: g  reason: collision with root package name */
    public Bundle f1758g;
    public Fragment h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public k s;
    public i t;
    public Fragment v;
    public int w;
    public int x;
    public String y;
    public boolean z;

    /* renamed from: b  reason: collision with root package name */
    public int f1753b = 0;

    /* renamed from: f  reason: collision with root package name */
    public String f1757f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public k u = new k();
    public boolean C = true;
    public boolean I = true;
    public d.b P = d.b.RESUMED;
    public l<g> S = new l<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f1760a;

        /* renamed from: b  reason: collision with root package name */
        public Animator f1761b;

        /* renamed from: c  reason: collision with root package name */
        public int f1762c;

        /* renamed from: d  reason: collision with root package name */
        public int f1763d;

        /* renamed from: e  reason: collision with root package name */
        public int f1764e;

        /* renamed from: f  reason: collision with root package name */
        public int f1765f;

        /* renamed from: g  reason: collision with root package name */
        public Object f1766g;
        public Object h;
        public Object i;
        public c j;
        public boolean k;

        public a() {
            Object obj = Fragment.U;
            this.f1766g = obj;
            this.h = obj;
            this.i = obj;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RuntimeException {
        public b(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
    }

    public Fragment() {
        v();
    }

    public void A(Bundle bundle) {
        Parcelable parcelable;
        boolean z = true;
        this.D = true;
        if (!(bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null)) {
            this.u.k0(parcelable);
            this.u.p();
        }
        k kVar = this.u;
        if (kVar.p < 1) {
            z = false;
        }
        if (!z) {
            kVar.p();
        }
    }

    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void C() {
        this.D = true;
    }

    public void D() {
        this.D = true;
    }

    public LayoutInflater E(Bundle bundle) {
        i iVar = this.t;
        if (iVar != null) {
            LayoutInflater j = iVar.j();
            k kVar = this.u;
            kVar.getClass();
            a.h.b.g.O(j, kVar);
            return j;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void F(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.D = true;
        i iVar = this.t;
        if ((iVar == null ? null : iVar.f1015b) != null) {
            this.D = false;
            this.D = true;
        }
    }

    public void G(boolean z) {
    }

    public void H() {
        this.D = true;
    }

    public void I(Bundle bundle) {
    }

    public void J() {
        this.D = true;
    }

    public void K() {
        this.D = true;
    }

    public void L(View view, Bundle bundle) {
    }

    public void M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.f0();
        boolean z = true;
        this.q = true;
        this.R = new d0();
        View B = B(layoutInflater, viewGroup, bundle);
        this.F = B;
        if (B != null) {
            d0 d0Var = this.R;
            if (d0Var.f1010b == null) {
                d0Var.f1010b = new h(d0Var);
            }
            this.S.g(this.R);
            return;
        }
        if (this.R.f1010b == null) {
            z = false;
        }
        if (!z) {
            this.R = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    public void N() {
        this.D = true;
        this.u.s();
    }

    public boolean O(Menu menu) {
        if (!this.z) {
            return false | this.u.M(menu);
        }
        return false;
    }

    public final e P() {
        e e2 = e();
        if (e2 != null) {
            return e2;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " not attached to an activity."));
    }

    public final Context Q() {
        Context j = j();
        if (j != null) {
            return j;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " not attached to a context."));
    }

    public final j R() {
        k kVar = this.s;
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " not associated with a fragment manager."));
    }

    public final View S() {
        View view = this.F;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void T(View view) {
        b().f1760a = view;
    }

    public void U(Animator animator) {
        b().f1761b = animator;
    }

    public void V(Bundle bundle) {
        k kVar = this.s;
        if (kVar != null) {
            if (kVar == null ? false : kVar.c()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f1758g = bundle;
    }

    public void W(boolean z) {
        b().k = z;
    }

    public void X(boolean z) {
        if (this.C != z) {
            this.C = z;
        }
    }

    public void Y(int i) {
        if (this.J != null || i != 0) {
            b().f1763d = i;
        }
    }

    public void Z(c cVar) {
        b();
        c cVar2 = this.J.j;
        if (cVar != cVar2) {
            if (cVar != null && cVar2 != null) {
                throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
            } else if (cVar != null) {
                ((k.j) cVar).f1043c++;
            }
        }
    }

    @Override // a.n.g
    public d a() {
        return this.Q;
    }

    @Deprecated
    public void a0(boolean z) {
        k kVar;
        boolean z2 = false;
        if (!this.I && z && this.f1753b < 3 && (kVar = this.s) != null) {
            if ((this.t != null && this.l) && this.O) {
                kVar.g0(this);
            }
        }
        this.I = z;
        if (this.f1753b < 3 && !z) {
            z2 = true;
        }
        this.H = z2;
        if (this.f1754c != null) {
            this.f1756e = Boolean.valueOf(z);
        }
    }

    public final a b() {
        if (this.J == null) {
            this.J = new a();
        }
        return this.J;
    }

    public void b0(@SuppressLint({"UnknownNullness"}) Intent intent) {
        i iVar = this.t;
        if (iVar != null) {
            iVar.n(this, intent, -1, null);
            return;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " not attached to Activity"));
    }

    @Override // a.s.c
    public final a.s.a d() {
        return this.T.f1370b;
    }

    public final e e() {
        i iVar = this.t;
        if (iVar == null) {
            return null;
        }
        return (e) iVar.f1015b;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public View f() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        return aVar.f1760a;
    }

    public Animator g() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        return aVar.f1761b;
    }

    @Override // a.n.t
    public s h() {
        k kVar = this.s;
        if (kVar != null) {
            p pVar = kVar.F;
            s sVar = pVar.f1063d.get(this.f1757f);
            if (sVar != null) {
                return sVar;
            }
            s sVar2 = new s();
            pVar.f1063d.put(this.f1757f, sVar2);
            return sVar2;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final j i() {
        if (this.t != null) {
            return this.u;
        }
        throw new IllegalStateException(b.a.a.a.a.d("Fragment ", this, " has not been attached yet."));
    }

    public Context j() {
        i iVar = this.t;
        if (iVar == null) {
            return null;
        }
        return iVar.f1016c;
    }

    public Object k() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        aVar.getClass();
        return null;
    }

    public void l() {
        a aVar = this.J;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public Object m() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        aVar.getClass();
        return null;
    }

    public int n() {
        a aVar = this.J;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1763d;
    }

    public int o() {
        a aVar = this.J;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1764e;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        P().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.D = true;
    }

    public int p() {
        a aVar = this.J;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1765f;
    }

    public Object q() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.h;
        if (obj != U) {
            return obj;
        }
        m();
        return null;
    }

    public Object r() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.f1766g;
        if (obj != U) {
            return obj;
        }
        k();
        return null;
    }

    public Object s() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        aVar.getClass();
        return null;
    }

    public Object t() {
        a aVar = this.J;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.i;
        if (obj != U) {
            return obj;
        }
        s();
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        a.h.b.g.c(this, sb);
        sb.append(" (");
        sb.append(this.f1757f);
        sb.append(")");
        if (this.w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.w));
        }
        if (this.y != null) {
            sb.append(" ");
            sb.append(this.y);
        }
        sb.append('}');
        return sb.toString();
    }

    public int u() {
        a aVar = this.J;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1762c;
    }

    public final void v() {
        this.Q = new h(this);
        this.T = new a.s.b(this);
        if (Build.VERSION.SDK_INT >= 19) {
            this.Q.a(new a.n.e() { // from class: androidx.fragment.app.Fragment.2
                @Override // a.n.e
                public void d(g gVar, d.a aVar) {
                    View view;
                    if (aVar == d.a.ON_STOP && (view = Fragment.this.F) != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            });
        }
    }

    public boolean w() {
        a aVar = this.J;
        if (aVar == null) {
            return false;
        }
        return aVar.k;
    }

    public final boolean x() {
        return this.r > 0;
    }

    public void y(Bundle bundle) {
        this.D = true;
    }

    public void z(Context context) {
        this.D = true;
        i iVar = this.t;
        if ((iVar == null ? null : iVar.f1015b) != null) {
            this.D = false;
            this.D = true;
        }
    }
}
