package com;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import arm.e2;
import arm.i2;
import arm.l;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ۢۖۖۢۢۢۖۖۢۢۢۢۖۢۖۢۢۖۢۖۖۢۢۖۖۢۖۖۖۖ */
/* renamed from: com.fJ */
/* loaded from: classes6.dex */
public class ComponentCallbacksC4668fJ implements ComponentCallbacks, View.OnCreateContextMenuListener, AbstractC4529dj, AbstractC4667fI {

    /* renamed from: W */
    public static final l<String, Class<?>> f13569W = new C4568eV();

    /* renamed from: X */
    public static final Object f13570X = new Object();

    /* renamed from: A */
    public boolean f13571A;

    /* renamed from: B */
    public boolean f13572B;

    /* renamed from: C */
    public boolean f13573C;

    /* renamed from: D */
    public boolean f13574D;

    /* renamed from: E */
    public boolean f13575E;

    /* renamed from: G */
    public boolean f13577G;

    /* renamed from: H */
    public ViewGroup f13578H;

    /* renamed from: I */
    public View f13579I;

    /* renamed from: J */
    public View f13580J;

    /* renamed from: K */
    public boolean f13581K;

    /* renamed from: M */
    public C11232pc f13583M;

    /* renamed from: N */
    public boolean f13584N;

    /* renamed from: O */
    public boolean f13585O;

    /* renamed from: P */
    public float f13586P;

    /* renamed from: Q */
    public LayoutInflater f13587Q;

    /* renamed from: R */
    public boolean f13588R;

    /* renamed from: T */
    public C4587ee f13590T;

    /* renamed from: U */
    public AbstractC4529dj f13591U;

    /* renamed from: b */
    public Bundle f13594b;

    /* renamed from: c */
    public SparseArray<Parcelable> f13595c;

    /* renamed from: d */
    public Boolean f13596d;

    /* renamed from: f */
    public String f13598f;

    /* renamed from: g */
    public Bundle f13599g;

    /* renamed from: h */
    public ComponentCallbacksC4668fJ f13600h;

    /* renamed from: j */
    public int f13602j;

    /* renamed from: k */
    public boolean f13603k;

    /* renamed from: l */
    public boolean f13604l;

    /* renamed from: m */
    public boolean f13605m;

    /* renamed from: n */
    public boolean f13606n;

    /* renamed from: o */
    public boolean f13607o;

    /* renamed from: p */
    public boolean f13608p;

    /* renamed from: q */
    public int f13609q;

    /* renamed from: r */
    public LayoutInflater$Factory2C15815tp f13610r;

    /* renamed from: s */
    public AbstractC11472rz f13611s;

    /* renamed from: t */
    public LayoutInflater$Factory2C15815tp f13612t;

    /* renamed from: u */
    public C4313cs f13613u;

    /* renamed from: v */
    public C8005kb f13614v;

    /* renamed from: w */
    public ComponentCallbacksC4668fJ f13615w;

    /* renamed from: x */
    public int f13616x;

    /* renamed from: y */
    public int f13617y;

    /* renamed from: z */
    public String f13618z;

    /* renamed from: a */
    public int f13593a = 0;

    /* renamed from: e */
    public int f13597e = -1;

    /* renamed from: i */
    public int f13601i = -1;

    /* renamed from: F */
    public boolean f13576F = true;

    /* renamed from: L */
    public boolean f13582L = true;

    /* renamed from: S */
    public C4587ee f13589S = new C4587ee(this);

    /* renamed from: V */
    public i2<e2> f13592V = new C5837gh();

    /* renamed from: a */
    public static ComponentCallbacksC4668fJ m55163a(Context context, String str, Bundle bundle) {
        try {
            Class<?> cls = (Class) f13569W.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                f13569W.put(str, cls);
            }
            ComponentCallbacksC4668fJ fJVar = (ComponentCallbacksC4668fJ) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fJVar.getClass().getClassLoader());
                fJVar.m55151d(bundle);
            }
            return fJVar;
        } catch (ClassNotFoundException e) {
            throw new C11233pd("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e2) {
            throw new C11233pd("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new C11233pd("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new C11233pd("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new C11233pd("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    /* renamed from: a */
    public static boolean m55164a(Context context, String str) {
        try {
            Class<?> cls = (Class) f13569W.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                f13569W.put(str, cls);
            }
            return ComponentCallbacksC4668fJ.class.isAssignableFrom(cls);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.AbstractC4529dj
    /* renamed from: a */
    public AbstractC4316cv mo34203a() {
        return this.f13589S;
    }

    /* renamed from: a */
    public void m55167a(int i) {
        if (this.f13583M != null || i != 0) {
            m55152d().f38410d = i;
        }
    }

    /* renamed from: a */
    public final void m55166a(int i, ComponentCallbacksC4668fJ fJVar) {
        String str;
        this.f13597e = i;
        StringBuilder sb = new StringBuilder();
        if (fJVar != null) {
            sb.append(fJVar.f13598f);
            str = C16737c.f52579I;
        } else {
            str = "android:fragment:";
        }
        sb.append(str);
        sb.append(this.f13597e);
        this.f13598f = sb.toString();
    }

    /* renamed from: a */
    public void m55165a(Animator animator) {
        m55152d().f38408b = animator;
    }

    /* renamed from: a */
    public void mo55137a(Context context) {
        this.f13577G = true;
        AbstractC11472rz rzVar = this.f13611s;
        if ((rzVar == null ? null : rzVar.f39227a) != null) {
            this.f13577G = false;
            this.f13577G = true;
        }
    }

    /* renamed from: a */
    public void m55160a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutInflater$Factory2C15815tp tpVar = this.f13612t;
        if (tpVar != null) {
            tpVar.m25181o();
        }
        this.f13608p = true;
        C11231pb pbVar = new C11231pb(this);
        this.f13591U = pbVar;
        this.f13590T = null;
        this.f13579I = null;
        if (0 != 0) {
            pbVar.mo34203a();
            this.f13592V.m51434a(this.f13591U);
        } else if (0 == 0) {
            this.f13591U = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    /* renamed from: a */
    public void m55159a(View view) {
        m55152d().f38407a = view;
    }

    /* renamed from: a */
    public void m55157a(boolean z) {
        m55152d().f38425s = z;
    }

    @Override // com.AbstractC4667fI
    /* renamed from: b */
    public C8005kb mo55156b() {
        if (m55148g() != null) {
            if (this.f13614v == null) {
                this.f13614v = new C8005kb();
            }
            return this.f13614v;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    /* renamed from: b */
    public void m55155b(Bundle bundle) {
        Parcelable p;
        LayoutInflater$Factory2C15815tp tpVar = this.f13612t;
        if (tpVar != null && (p = tpVar.m25180p()) != null) {
            bundle.putParcelable("android:support:fragments", p);
        }
    }

    /* renamed from: c */
    public void m55154c() {
        C11232pc pcVar = this.f13583M;
        AbstractC11234pe peVar = null;
        if (pcVar != null) {
            pcVar.f38423q = false;
            peVar = pcVar.f38424r;
            pcVar.f38424r = null;
        }
        if (peVar != null) {
            C13454to toVar = (C13454to) peVar;
            int i = toVar.f47039c - 1;
            toVar.f47039c = i;
            if (i == 0) {
                toVar.f47038b.f26311a.m25178r();
            }
        }
    }

    /* renamed from: c */
    public void m55153c(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            if (this.f13612t == null) {
                m55140o();
            }
            this.f13612t.m25245a(parcelable, this.f13613u);
            this.f13613u = null;
            this.f13612t.m25189h();
        }
    }

    /* renamed from: d */
    public final C11232pc m55152d() {
        if (this.f13583M == null) {
            this.f13583M = new C11232pc();
        }
        return this.f13583M;
    }

    /* renamed from: d */
    public void m55151d(Bundle bundle) {
        if (this.f13597e >= 0) {
            LayoutInflater$Factory2C15815tp tpVar = this.f13610r;
            if (tpVar == null ? false : tpVar.mo25221b()) {
                throw new IllegalStateException("Fragment already active and state has been saved");
            }
        }
        this.f13599g = bundle;
    }

    /* renamed from: e */
    public View m55150e() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return null;
        }
        return pcVar.f38407a;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f */
    public Animator m55149f() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return null;
        }
        return pcVar.f38408b;
    }

    /* renamed from: g */
    public Context m55148g() {
        AbstractC11472rz rzVar = this.f13611s;
        if (rzVar == null) {
            return null;
        }
        return rzVar.f39228b;
    }

    /* renamed from: h */
    public Object m55147h() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return null;
        }
        return pcVar.f38413g;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i */
    public Object m55146i() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return null;
        }
        return pcVar.f38415i;
    }

    /* renamed from: j */
    public int m55145j() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return 0;
        }
        return pcVar.f38410d;
    }

    /* renamed from: k */
    public int m55144k() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return 0;
        }
        return pcVar.f38411e;
    }

    /* renamed from: l */
    public int m55143l() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return 0;
        }
        return pcVar.f38412f;
    }

    /* renamed from: m */
    public Object m55142m() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return null;
        }
        return pcVar.f38417k;
    }

    /* renamed from: n */
    public int m55141n() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return 0;
        }
        return pcVar.f38409c;
    }

    /* renamed from: o */
    public void m55140o() {
        if (this.f13611s != null) {
            LayoutInflater$Factory2C15815tp tpVar = new LayoutInflater$Factory2C15815tp();
            this.f13612t = tpVar;
            AbstractC11472rz rzVar = this.f13611s;
            C11230pa paVar = new C11230pa(this);
            if (tpVar.f49056l == null) {
                tpVar.f49056l = rzVar;
                tpVar.f49057m = paVar;
                tpVar.f49058n = this;
                return;
            }
            throw new IllegalStateException("Already attached");
        }
        throw new IllegalStateException("Fragment has not been attached yet.");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f13577G = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AbstractC11472rz rzVar = this.f13611s;
        (rzVar == null ? null : (FragmentActivity) rzVar.f39227a).onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f13577G = true;
    }

    /* renamed from: p */
    public boolean m55139p() {
        C11232pc pcVar = this.f13583M;
        if (pcVar == null) {
            return false;
        }
        return pcVar.f38425s;
    }

    /* renamed from: q */
    public final boolean m55138q() {
        return this.f13609q > 0;
    }

    /* renamed from: r */
    public void mo55135r() {
        boolean z = true;
        this.f13577G = true;
        AbstractC11472rz rzVar = this.f13611s;
        Activity activity = rzVar == null ? null : (FragmentActivity) rzVar.f39227a;
        if (activity == null || !activity.isChangingConfigurations()) {
            z = false;
        }
        C8005kb kbVar = this.f13614v;
        if (kbVar != null && !z) {
            kbVar.m43624a();
        }
    }

    /* renamed from: s */
    public void mo55134s() {
        this.f13577G = true;
    }

    /* renamed from: t */
    public void mo55133t() {
        this.f13577G = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        C11458rl.m33502a(this, sb);
        if (this.f13597e >= 0) {
            sb.append(" #");
            sb.append(this.f13597e);
        }
        if (this.f13616x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f13616x));
        }
        if (this.f13618z != null) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f13618z);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public void mo55132u() {
        this.f13577G = true;
    }

    /* renamed from: a */
    public void m55161a(AttributeSet attributeSet, Bundle bundle) {
        this.f13577G = true;
        AbstractC11472rz rzVar = this.f13611s;
        if ((rzVar == null ? null : rzVar.f39227a) != null) {
            this.f13577G = false;
            this.f13577G = true;
        }
    }

    /* renamed from: a */
    public LayoutInflater m55162a(Bundle bundle) {
        FragmentActivity.b bVar = this.f13611s;
        if (bVar != null) {
            FragmentActivity.b bVar2 = bVar;
            LayoutInflater cloneInContext = bVar2.e.getLayoutInflater().cloneInContext(bVar2.e);
            if (this.f13612t == null) {
                m55140o();
                int i = this.f13593a;
                if (i >= 4) {
                    this.f13612t.m25185k();
                } else if (i >= 3) {
                    this.f13612t.m25184l();
                } else if (i >= 2) {
                    this.f13612t.m25192g();
                } else if (i >= 1) {
                    this.f13612t.m25189h();
                }
            }
            LayoutInflater$Factory2C15815tp tpVar = this.f13612t;
            if (tpVar != null) {
                cloneInContext.setFactory2(tpVar);
                if (Build.VERSION.SDK_INT < 21) {
                    LayoutInflater.Factory factory = cloneInContext.getFactory();
                    if (factory instanceof LayoutInflater.Factory2) {
                        C11458rl.m33508a(cloneInContext, (LayoutInflater.Factory2) factory);
                    } else {
                        C11458rl.m33508a(cloneInContext, tpVar);
                    }
                }
                this.f13587Q = cloneInContext;
                return cloneInContext;
            }
            throw null;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    /* renamed from: a */
    public void m55158a(AbstractC11234pe peVar) {
        m55152d();
        AbstractC11234pe peVar2 = this.f13583M.f38424r;
        if (peVar != peVar2) {
            if (peVar == null || peVar2 == null) {
                C11232pc pcVar = this.f13583M;
                if (pcVar.f38423q) {
                    pcVar.f38424r = peVar;
                }
                if (peVar != null) {
                    ((C13454to) peVar).f47039c++;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
    }
}
