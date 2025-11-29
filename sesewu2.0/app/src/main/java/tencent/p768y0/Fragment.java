package tencent.p768y0;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.MutableLiveData;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p084c1.LoaderManager;
import tencent.p084c1.LoaderManagerImpl;
import tencent.p179f0.ContextCompat;
import tencent.p304j1.SavedStateRegistry;
import tencent.p304j1.SavedStateRegistryController;
import tencent.p304j1.SavedStateRegistryOwner;
import tencent.p583s1.outline;

/* renamed from: tencent.y0.m */
/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner {

    /* renamed from: d0 */
    public static final Object f25988d0 = new Object();

    /* renamed from: A */
    public boolean f25989A;

    /* renamed from: B */
    public boolean f25990B;

    /* renamed from: D */
    public boolean f25992D;

    /* renamed from: O */
    public ViewGroup f25993O;

    /* renamed from: P */
    public View f25994P;

    /* renamed from: Q */
    public boolean f25995Q;

    /* renamed from: S */
    public C6893b f25997S;

    /* renamed from: T */
    public boolean f25998T;

    /* renamed from: U */
    public float f25999U;

    /* renamed from: V */
    public LayoutInflater f26000V;

    /* renamed from: W */
    public boolean f26001W;

    /* renamed from: Z */
    public FragmentViewLifecycleOwner f26004Z;

    /* renamed from: b */
    public Bundle f26007b;

    /* renamed from: c */
    public SparseArray<Parcelable> f26009c;

    /* renamed from: d */
    public Bundle f26011d;

    /* renamed from: f */
    public Bundle f26013f;

    /* renamed from: g */
    public Fragment f26014g;

    /* renamed from: i */
    public int f26016i;

    /* renamed from: k */
    public boolean f26018k;

    /* renamed from: l */
    public boolean f26019l;

    /* renamed from: m */
    public boolean f26020m;

    /* renamed from: n */
    public boolean f26021n;

    /* renamed from: o */
    public boolean f26022o;

    /* renamed from: p */
    public boolean f26023p;

    /* renamed from: q */
    public int f26024q;

    /* renamed from: r */
    public FragmentManager f26025r;

    /* renamed from: s */
    public FragmentHostCallback<?> f26026s;

    /* renamed from: u */
    public Fragment f26028u;

    /* renamed from: v */
    public int f26029v;

    /* renamed from: w */
    public int f26030w;

    /* renamed from: x */
    public String f26031x;

    /* renamed from: y */
    public boolean f26032y;

    /* renamed from: z */
    public boolean f26033z;

    /* renamed from: a */
    public int f26005a = -1;

    /* renamed from: e */
    public String f26012e = UUID.randomUUID().toString();

    /* renamed from: h */
    public String f26015h = null;

    /* renamed from: j */
    public Boolean f26017j = null;

    /* renamed from: t */
    public FragmentManager f26027t = new FragmentManagerImpl();

    /* renamed from: C */
    public boolean f25991C = true;

    /* renamed from: R */
    public boolean f25996R = true;

    /* renamed from: X */
    public Lifecycle.EnumC0984b f26002X = Lifecycle.EnumC0984b.RESUMED;

    /* renamed from: a0 */
    public MutableLiveData<LifecycleOwner> f26006a0 = new MutableLiveData<>();

    /* renamed from: c0 */
    public final ArrayList<AbstractC6895d> f26010c0 = new ArrayList<>();

    /* renamed from: Y */
    public LifecycleRegistry f26003Y = new LifecycleRegistry(this);

    /* renamed from: b0 */
    public SavedStateRegistryController f26008b0 = new SavedStateRegistryController(this);

    /* compiled from: Fragment.java */
    /* renamed from: tencent.y0.m$a */
    /* loaded from: classes.dex */
    public class C6892a extends FragmentContainer {
        public C6892a() {
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: b */
        public View mo843b(int i) {
            View view = Fragment.this.f25994P;
            if (view != null) {
                return view.findViewById(i);
            }
            StringBuilder T = outline.m3646T("Fragment ");
            T.append(Fragment.this);
            T.append(" does not have a view");
            throw new IllegalStateException(T.toString());
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: c */
        public boolean mo842c() {
            return Fragment.this.f25994P != null;
        }
    }

    /* compiled from: Fragment.java */
    /* renamed from: tencent.y0.m$b */
    /* loaded from: classes.dex */
    public static class C6893b {

        /* renamed from: a */
        public View f26034a;

        /* renamed from: b */
        public Animator f26035b;

        /* renamed from: c */
        public boolean f26036c;

        /* renamed from: d */
        public int f26037d;

        /* renamed from: e */
        public int f26038e;

        /* renamed from: f */
        public int f26039f;

        /* renamed from: g */
        public int f26040g;

        /* renamed from: h */
        public int f26041h;

        /* renamed from: i */
        public ArrayList<String> f26042i;

        /* renamed from: j */
        public ArrayList<String> f26043j;

        /* renamed from: k */
        public Object f26044k;

        /* renamed from: l */
        public Object f26045l;

        /* renamed from: m */
        public Object f26046m;

        /* renamed from: n */
        public float f26047n = 1.0f;

        /* renamed from: o */
        public View f26048o = null;

        /* renamed from: p */
        public AbstractC6896e f26049p;

        /* renamed from: q */
        public boolean f26050q;

        public C6893b() {
            Object obj = Fragment.f25988d0;
            this.f26044k = obj;
            this.f26045l = obj;
            this.f26046m = obj;
        }
    }

    /* compiled from: Fragment.java */
    /* renamed from: tencent.y0.m$c */
    /* loaded from: classes.dex */
    public static class C6894c extends RuntimeException {
        public C6894c(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* compiled from: Fragment.java */
    /* renamed from: tencent.y0.m$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC6895d {
        /* renamed from: a */
        public abstract void m895a();
    }

    /* compiled from: Fragment.java */
    /* renamed from: tencent.y0.m$e */
    /* loaded from: classes.dex */
    public interface AbstractC6896e {
    }

    public Fragment() {
        new AtomicInteger();
    }

    /* renamed from: A */
    public final FragmentManager m970A() {
        if (this.f26026s != null) {
            return this.f26027t;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " has not been attached yet."));
    }

    /* renamed from: A0 */
    public void mo969A0(Bundle bundle) {
    }

    /* renamed from: B */
    public Context m968B() {
        FragmentHostCallback<?> yVar = this.f26026s;
        if (yVar == null) {
            return null;
        }
        return yVar.f26165b;
    }

    /* renamed from: B0 */
    public void mo967B0() {
        this.f25992D = true;
    }

    /* renamed from: C */
    public int m966C() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return 0;
        }
        return bVar.f26037d;
    }

    /* renamed from: C0 */
    public void mo965C0() {
        this.f25992D = true;
    }

    /* renamed from: D */
    public Object m964D() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
    }

    /* renamed from: E */
    public void m963E() {
        C6893b bVar = this.f25997S;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
        }
    }

    /* renamed from: E0 */
    public void mo962E0(Bundle bundle) {
        this.f25992D = true;
    }

    /* renamed from: F */
    public int m961F() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return 0;
        }
        return bVar.f26038e;
    }

    /* renamed from: F0 */
    public void mo960F0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f26027t.m1069W();
        boolean z = true;
        this.f26023p = true;
        this.f26004Z = new FragmentViewLifecycleOwner(this, mo837s());
        View j0 = mo490j0(layoutInflater, viewGroup, bundle);
        this.f25994P = j0;
        if (j0 != null) {
            this.f26004Z.m840b();
            this.f25994P.setTag(R.id.view_tree_lifecycle_owner, this.f26004Z);
            this.f25994P.setTag(R.id.view_tree_view_model_store_owner, this.f26004Z);
            this.f25994P.setTag(R.id.view_tree_saved_state_registry_owner, this.f26004Z);
            this.f26006a0.mo9555g(this.f26004Z);
            return;
        }
        if (this.f26004Z.f26134b == null) {
            z = false;
        }
        if (!z) {
            this.f26004Z = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    /* renamed from: G */
    public Object m959G() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    /* renamed from: G0 */
    public void m958G0() {
        this.f26027t.m1031w(1);
        if (this.f25994P != null) {
            FragmentViewLifecycleOwner v0Var = this.f26004Z;
            v0Var.m840b();
            if (v0Var.f26134b.f5703b.compareTo(Lifecycle.EnumC0984b.CREATED) >= 0) {
                this.f26004Z.m841a(Lifecycle.EnumC0983a.ON_DESTROY);
            }
        }
        this.f26005a = 1;
        this.f25992D = false;
        mo39l0();
        if (this.f25992D) {
            LoaderManagerImpl.C1223b bVar = ((LoaderManagerImpl) LoaderManager.m9560b(this)).f6412b;
            int g = bVar.f6414b.m3219g();
            for (int i = 0; i < g; i++) {
                Objects.requireNonNull(bVar.f6414b.m3218h(i));
            }
            this.f26023p = false;
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", this, " did not call through to super.onDestroyView()"));
    }

    /* renamed from: H */
    public void m957H() {
        C6893b bVar = this.f25997S;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
        }
    }

    /* renamed from: H0 */
    public LayoutInflater m956H0(Bundle bundle) {
        LayoutInflater n0 = mo911n0(bundle);
        this.f26000V = n0;
        return n0;
    }

    /* renamed from: I */
    public final LayoutInflater m955I() {
        LayoutInflater layoutInflater = this.f26000V;
        return layoutInflater == null ? m956H0(null) : layoutInflater;
    }

    /* renamed from: I0 */
    public void m954I0() {
        onLowMemory();
        this.f26027t.m1038p();
    }

    @Deprecated
    /* renamed from: J */
    public LayoutInflater m953J() {
        FragmentHostCallback<?> yVar = this.f26026s;
        if (yVar != null) {
            LayoutInflater j = yVar.mo812j();
            j.setFactory2(this.f26027t.f25847f);
            return j;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    /* renamed from: J0 */
    public boolean m952J0(Menu menu) {
        boolean z = false;
        if (this.f26032y) {
            return false;
        }
        if (this.f25990B && this.f25991C) {
            z = true;
            m901w0();
        }
        return z | this.f26027t.m1032v(menu);
    }

    /* renamed from: K */
    public final int m951K() {
        Lifecycle.EnumC0984b bVar = this.f26002X;
        if (bVar == Lifecycle.EnumC0984b.INITIALIZED || this.f26028u == null) {
            return bVar.ordinal();
        }
        return Math.min(bVar.ordinal(), this.f26028u.m951K());
    }

    /* renamed from: K0 */
    public final ActivityC6903p m950K0() {
        ActivityC6903p y = m898y();
        if (y != null) {
            return y;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " not attached to an activity."));
    }

    /* renamed from: L */
    public final FragmentManager m949L() {
        FragmentManager b0Var = this.f26025r;
        if (b0Var != null) {
            return b0Var;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " not associated with a fragment manager."));
    }

    /* renamed from: L0 */
    public final Bundle m948L0() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " does not have any arguments."));
    }

    /* renamed from: M */
    public boolean m947M() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return false;
        }
        return bVar.f26036c;
    }

    /* renamed from: M0 */
    public final Context m946M0() {
        Context B = m968B();
        if (B != null) {
            return B;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " not attached to a context."));
    }

    /* renamed from: N */
    public int m945N() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return 0;
        }
        return bVar.f26039f;
    }

    /* renamed from: N0 */
    public final View m944N0() {
        View view = this.f25994P;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    /* renamed from: O */
    public int m943O() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return 0;
        }
        return bVar.f26040g;
    }

    /* renamed from: O0 */
    public void m942O0(View view) {
        m900x().f26034a = view;
    }

    /* renamed from: P */
    public Object m941P() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.f26045l;
        if (obj != f25988d0) {
            return obj;
        }
        m959G();
        return null;
    }

    /* renamed from: P0 */
    public void m940P0(int i, int i2, int i3, int i4) {
        if (this.f25997S != null || i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
            m900x().f26037d = i;
            m900x().f26038e = i2;
            m900x().f26039f = i3;
            m900x().f26040g = i4;
        }
    }

    /* renamed from: Q */
    public final Resources m939Q() {
        return m946M0().getResources();
    }

    /* renamed from: Q0 */
    public void m938Q0(Animator animator) {
        m900x().f26035b = animator;
    }

    /* renamed from: R */
    public Object m937R() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.f26044k;
        if (obj != f25988d0) {
            return obj;
        }
        m964D();
        return null;
    }

    /* renamed from: R0 */
    public void m936R0(Bundle bundle) {
        FragmentManager b0Var = this.f26025r;
        if (b0Var != null) {
            if (b0Var == null ? false : b0Var.m1072T()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f26013f = bundle;
    }

    /* renamed from: S */
    public Object m935S() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    /* renamed from: S0 */
    public void m934S0(View view) {
        m900x().f26048o = null;
    }

    /* renamed from: T */
    public Object m933T() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.f26046m;
        if (obj != f25988d0) {
            return obj;
        }
        m935S();
        return null;
    }

    /* renamed from: T0 */
    public void m932T0(boolean z) {
        m900x().f26050q = z;
    }

    /* renamed from: U */
    public final String m931U(int i) {
        return m939Q().getString(i);
    }

    /* renamed from: U0 */
    public void m930U0(AbstractC6896e eVar) {
        m900x();
        AbstractC6896e eVar2 = this.f25997S.f26049p;
        if (eVar != eVar2) {
            if (eVar != null && eVar2 != null) {
                throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
            } else if (eVar != null) {
                ((FragmentManager.C6867o) eVar).f25875c++;
            }
        }
    }

    /* renamed from: V */
    public final boolean m929V() {
        return this.f26026s != null && this.f26018k;
    }

    /* renamed from: V0 */
    public void m928V0(boolean z) {
        if (this.f25997S != null) {
            m900x().f26036c = z;
        }
    }

    /* renamed from: W */
    public final boolean m927W() {
        return this.f26024q > 0;
    }

    /* renamed from: W0 */
    public void m926W0(@SuppressLint({"UnknownNullness"}) Intent intent) {
        FragmentHostCallback<?> yVar = this.f26026s;
        if (yVar != null) {
            Context context = yVar.f26165b;
            Object obj = ContextCompat.f8603a;
            context.startActivity(intent, null);
            return;
        }
        throw new IllegalStateException(outline.m3663C("Fragment ", this, " not attached to Activity"));
    }

    /* renamed from: X */
    public boolean m925X() {
        if (this.f25997S == null) {
        }
        return false;
    }

    /* renamed from: X0 */
    public void m924X0() {
        if (this.f25997S != null) {
            Objects.requireNonNull(m900x());
        }
    }

    /* renamed from: Y */
    public final boolean m923Y() {
        Fragment mVar = this.f26028u;
        return mVar != null && (mVar.f26019l || mVar.m923Y());
    }

    @Deprecated
    /* renamed from: Z */
    public void m922Z() {
        this.f25992D = true;
    }

    @Deprecated
    /* renamed from: a0 */
    public void mo921a0(int i, int i2, Intent intent) {
        if (FragmentManager.m1076P(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    @Deprecated
    /* renamed from: b0 */
    public void m920b0() {
        this.f25992D = true;
    }

    /* renamed from: c0 */
    public void mo919c0(Context context) {
        this.f25992D = true;
        FragmentHostCallback<?> yVar = this.f26026s;
        if ((yVar == null ? null : yVar.f26164a) != null) {
            this.f25992D = false;
            m920b0();
        }
    }

    @Deprecated
    /* renamed from: d0 */
    public void m918d0() {
    }

    @Override // tencent.p052b1.LifecycleOwner
    /* renamed from: e */
    public Lifecycle mo839e() {
        return this.f26003Y;
    }

    /* renamed from: e0 */
    public boolean m917e0() {
        return false;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        Parcelable parcelable;
        boolean z = true;
        this.f25992D = true;
        if (!(bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null)) {
            this.f26027t.m1062b0(parcelable);
            this.f26027t.m1041m();
        }
        FragmentManager b0Var = this.f26027t;
        if (b0Var.f25857p < 1) {
            z = false;
        }
        if (!z) {
            b0Var.m1041m();
        }
    }

    /* renamed from: g0 */
    public Animation m916g0() {
        return null;
    }

    @Override // tencent.p304j1.SavedStateRegistryOwner
    /* renamed from: h */
    public final SavedStateRegistry mo838h() {
        return this.f26008b0.f11151b;
    }

    /* renamed from: h0 */
    public Animator m915h0() {
        return null;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i0 */
    public void m914i0() {
    }

    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    /* renamed from: k0 */
    public void mo913k0() {
        this.f25992D = true;
    }

    /* renamed from: l0 */
    public void mo39l0() {
        this.f25992D = true;
    }

    /* renamed from: m0 */
    public void mo912m0() {
        this.f25992D = true;
    }

    /* renamed from: n0 */
    public LayoutInflater mo911n0(Bundle bundle) {
        return m953J();
    }

    /* renamed from: o0 */
    public void m910o0() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f25992D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m950K0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f25992D = true;
    }

    @Deprecated
    /* renamed from: p0 */
    public void m909p0() {
        this.f25992D = true;
    }

    /* renamed from: q0 */
    public void m908q0(AttributeSet attributeSet, Bundle bundle) {
        this.f25992D = true;
        FragmentHostCallback<?> yVar = this.f26026s;
        if ((yVar == null ? null : yVar.f26164a) != null) {
            this.f25992D = false;
            m909p0();
        }
    }

    /* renamed from: r0 */
    public void m907r0() {
    }

    @Override // tencent.p052b1.ViewModelStoreOwner
    /* renamed from: s */
    public ViewModelStore mo837s() {
        if (this.f26025r == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (m951K() != 1) {
            FragmentManagerViewModel e0Var = this.f26025r.f25840J;
            ViewModelStore tVar = e0Var.f25903d.get(this.f26012e);
            if (tVar != null) {
                return tVar;
            }
            ViewModelStore tVar2 = new ViewModelStore();
            e0Var.f25903d.put(this.f26012e, tVar2);
            return tVar2;
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    /* renamed from: s0 */
    public boolean m906s0() {
        return false;
    }

    /* renamed from: t0 */
    public void m905t0() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f26012e);
        if (this.f26029v != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f26029v));
        }
        if (this.f26031x != null) {
            sb.append(" tag=");
            sb.append(this.f26031x);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
    }

    /* renamed from: v */
    public FragmentContainer mo904v() {
        return new C6892a();
    }

    /* renamed from: v0 */
    public void m903v0() {
    }

    /* renamed from: w */
    public void m902w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f26029v));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f26030w));
        printWriter.print(" mTag=");
        printWriter.println(this.f26031x);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f26005a);
        printWriter.print(" mWho=");
        printWriter.print(this.f26012e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f26024q);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f26018k);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f26019l);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f26020m);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f26021n);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f26032y);
        printWriter.print(" mDetached=");
        printWriter.print(this.f26033z);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f25991C);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f25990B);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f25989A);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f25996R);
        if (this.f26025r != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f26025r);
        }
        if (this.f26026s != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f26026s);
        }
        if (this.f26028u != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f26028u);
        }
        if (this.f26013f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f26013f);
        }
        if (this.f26007b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f26007b);
        }
        if (this.f26009c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f26009c);
        }
        if (this.f26011d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f26011d);
        }
        Fragment mVar = this.f26014g;
        if (mVar == null) {
            FragmentManager b0Var = this.f26025r;
            mVar = (b0Var == null || (str2 = this.f26015h) == null) ? null : b0Var.f25844c.m987d(str2);
        }
        if (mVar != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(mVar);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f26016i);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m947M());
        if (m966C() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m966C());
        }
        if (m961F() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m961F());
        }
        if (m945N() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m945N());
        }
        if (m943O() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m943O());
        }
        if (this.f25993O != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f25993O);
        }
        if (this.f25994P != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f25994P);
        }
        if (m896z() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m896z());
        }
        if (m968B() != null) {
            LoaderManager.m9560b(this).mo9559a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f26027t + ":");
        this.f26027t.m1029y(outline.m3662D(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* renamed from: w0 */
    public void m901w0() {
    }

    /* renamed from: x */
    public final C6893b m900x() {
        if (this.f25997S == null) {
            this.f25997S = new C6893b();
        }
        return this.f25997S;
    }

    /* renamed from: x0 */
    public void m899x0() {
    }

    /* renamed from: y */
    public final ActivityC6903p m898y() {
        FragmentHostCallback<?> yVar = this.f26026s;
        if (yVar == null) {
            return null;
        }
        return (ActivityC6903p) yVar.f26164a;
    }

    @Deprecated
    /* renamed from: y0 */
    public void m897y0() {
    }

    /* renamed from: z */
    public View m896z() {
        C6893b bVar = this.f25997S;
        if (bVar == null) {
            return null;
        }
        return bVar.f26034a;
    }

    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
    }

    /* compiled from: Fragment.java */
    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    /* renamed from: tencent.y0.m$f */
    /* loaded from: classes.dex */
    public static class C6897f implements Parcelable {
        public static final Parcelable.Creator<C6897f> CREATOR = new C6898a();

        /* renamed from: a */
        public final Bundle f26051a;

        /* compiled from: Fragment.java */
        /* renamed from: tencent.y0.m$f$a */
        /* loaded from: classes.dex */
        public class C6898a implements Parcelable.ClassLoaderCreator<C6897f> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C6897f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C6897f[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public C6897f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C6897f(parcel, classLoader);
            }
        }

        public C6897f(Bundle bundle) {
            this.f26051a = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f26051a);
        }

        public C6897f(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f26051a = readBundle;
            if (classLoader != null && readBundle != null) {
                readBundle.setClassLoader(classLoader);
            }
        }
    }
}
