package tencent.p459o1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;
import tencent.p643u.ArrayMap;
import tencent.p643u.ContainerHelpers;
import tencent.p643u.LongSparseArray;

/* compiled from: Transition.java */
/* renamed from: tencent.o1.h */
/* loaded from: classes.dex */
public abstract class AbstractC3628h implements Cloneable {

    /* renamed from: u */
    public static final int[] f15352u = {2, 1, 3, 4};

    /* renamed from: v */
    public static final PathMotion f15353v = new C3629a();

    /* renamed from: w */
    public static ThreadLocal<ArrayMap<Animator, C3630b>> f15354w = new ThreadLocal<>();

    /* renamed from: k */
    public ArrayList<TransitionValues> f15365k;

    /* renamed from: l */
    public ArrayList<TransitionValues> f15366l;

    /* renamed from: s */
    public AbstractC3631c f15373s;

    /* renamed from: a */
    public String f15355a = getClass().getName();

    /* renamed from: b */
    public long f15356b = -1;

    /* renamed from: c */
    public long f15357c = -1;

    /* renamed from: d */
    public TimeInterpolator f15358d = null;

    /* renamed from: e */
    public ArrayList<Integer> f15359e = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<View> f15360f = new ArrayList<>();

    /* renamed from: g */
    public TransitionValuesMaps f15361g = new TransitionValuesMaps();

    /* renamed from: h */
    public TransitionValuesMaps f15362h = new TransitionValuesMaps();

    /* renamed from: i */
    public TransitionSet f15363i = null;

    /* renamed from: j */
    public int[] f15364j = f15352u;

    /* renamed from: m */
    public ArrayList<Animator> f15367m = new ArrayList<>();

    /* renamed from: n */
    public int f15368n = 0;

    /* renamed from: o */
    public boolean f15369o = false;

    /* renamed from: p */
    public boolean f15370p = false;

    /* renamed from: q */
    public ArrayList<AbstractC3632d> f15371q = null;

    /* renamed from: r */
    public ArrayList<Animator> f15372r = new ArrayList<>();

    /* renamed from: t */
    public PathMotion f15374t = f15353v;

    /* compiled from: Transition.java */
    /* renamed from: tencent.o1.h$a */
    /* loaded from: classes.dex */
    public static class C3629a extends PathMotion {
        @Override // tencent.p459o1.PathMotion
        /* renamed from: a */
        public Path mo6477a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: tencent.o1.h$b */
    /* loaded from: classes.dex */
    public static class C3630b {

        /* renamed from: a */
        public View f15375a;

        /* renamed from: b */
        public String f15376b;

        /* renamed from: c */
        public TransitionValues f15377c;

        /* renamed from: d */
        public WindowIdImpl f15378d;

        /* renamed from: e */
        public AbstractC3628h f15379e;

        public C3630b(View view, String str, AbstractC3628h hVar, WindowIdImpl c0Var, TransitionValues pVar) {
            this.f15375a = view;
            this.f15376b = str;
            this.f15377c = pVar;
            this.f15378d = c0Var;
            this.f15379e = hVar;
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: tencent.o1.h$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3631c {
    }

    /* compiled from: Transition.java */
    /* renamed from: tencent.o1.h$d */
    /* loaded from: classes.dex */
    public interface AbstractC3632d {
        /* renamed from: a */
        void mo6449a(AbstractC3628h hVar);

        /* renamed from: b */
        void mo6476b(AbstractC3628h hVar);

        /* renamed from: c */
        void mo6437c(AbstractC3628h hVar);

        /* renamed from: d */
        void mo6436d(AbstractC3628h hVar);

        /* renamed from: e */
        void mo6435e(AbstractC3628h hVar);
    }

    /* renamed from: c */
    public static void m6490c(TransitionValuesMaps qVar, View view, TransitionValues pVar) {
        qVar.f15400a.put(view, pVar);
        int id = view.getId();
        if (id >= 0) {
            if (qVar.f15401b.indexOfKey(id) >= 0) {
                qVar.f15401b.put(id, null);
            } else {
                qVar.f15401b.put(id, view);
            }
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (qVar.f15403d.m3233e(transitionName) >= 0) {
                qVar.f15403d.put(transitionName, null);
            } else {
                qVar.f15403d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                LongSparseArray<View> eVar = qVar.f15402c;
                if (eVar.f20905a) {
                    eVar.m3263d();
                }
                if (ContainerHelpers.m3271b(eVar.f20906b, eVar.f20908d, itemIdAtPosition) >= 0) {
                    View e = qVar.f15402c.m3262e(itemIdAtPosition);
                    if (e != null) {
                        e.setHasTransientState(false);
                        qVar.f15402c.m3258i(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                qVar.f15402c.m3258i(itemIdAtPosition, view);
            }
        }
    }

    /* renamed from: o */
    public static ArrayMap<Animator, C3630b> m6483o() {
        ArrayMap<Animator, C3630b> aVar = f15354w.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C3630b> aVar2 = new ArrayMap<>();
        f15354w.set(aVar2);
        return aVar2;
    }

    /* renamed from: t */
    public static boolean m6478t(TransitionValues pVar, TransitionValues pVar2, String str) {
        Object obj = pVar.f15397a.get(str);
        Object obj2 = pVar2.f15397a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    /* renamed from: A */
    public void mo6473A(AbstractC3631c cVar) {
        this.f15373s = cVar;
    }

    /* renamed from: B */
    public AbstractC3628h mo6472B(TimeInterpolator timeInterpolator) {
        this.f15358d = timeInterpolator;
        return this;
    }

    /* renamed from: C */
    public void mo6471C(PathMotion eVar) {
        if (eVar == null) {
            this.f15374t = f15353v;
        } else {
            this.f15374t = eVar;
        }
    }

    /* renamed from: D */
    public void mo6470D(TransitionPropagation mVar) {
    }

    /* renamed from: E */
    public AbstractC3628h mo6469E(long j) {
        this.f15356b = j;
        return this;
    }

    /* renamed from: F */
    public void m6491F() {
        if (this.f15368n == 0) {
            ArrayList<AbstractC3632d> arrayList = this.f15371q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f15371q.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC3632d) arrayList2.get(i)).mo6449a(this);
                }
            }
            this.f15370p = false;
        }
        this.f15368n++;
    }

    /* renamed from: G */
    public String mo6468G(String str) {
        StringBuilder T = outline.m3646T(str);
        T.append(getClass().getSimpleName());
        T.append("@");
        T.append(Integer.toHexString(hashCode()));
        T.append(": ");
        String sb = T.toString();
        if (this.f15357c != -1) {
            StringBuilder V = outline.m3644V(sb, "dur(");
            V.append(this.f15357c);
            V.append(") ");
            sb = V.toString();
        }
        if (this.f15356b != -1) {
            StringBuilder V2 = outline.m3644V(sb, "dly(");
            V2.append(this.f15356b);
            V2.append(") ");
            sb = V2.toString();
        }
        if (this.f15358d != null) {
            StringBuilder V3 = outline.m3644V(sb, "interp(");
            V3.append(this.f15358d);
            V3.append(") ");
            sb = V3.toString();
        }
        if (this.f15359e.size() <= 0 && this.f15360f.size() <= 0) {
            return sb;
        }
        String D = outline.m3662D(sb, "tgts(");
        if (this.f15359e.size() > 0) {
            for (int i = 0; i < this.f15359e.size(); i++) {
                if (i > 0) {
                    D = outline.m3662D(D, ", ");
                }
                StringBuilder T2 = outline.m3646T(D);
                T2.append(this.f15359e.get(i));
                D = T2.toString();
            }
        }
        if (this.f15360f.size() > 0) {
            for (int i2 = 0; i2 < this.f15360f.size(); i2++) {
                if (i2 > 0) {
                    D = outline.m3662D(D, ", ");
                }
                StringBuilder T3 = outline.m3646T(D);
                T3.append(this.f15360f.get(i2));
                D = T3.toString();
            }
        }
        return outline.m3662D(D, ")");
    }

    /* renamed from: a */
    public AbstractC3628h mo6462a(AbstractC3632d dVar) {
        if (this.f15371q == null) {
            this.f15371q = new ArrayList<>();
        }
        this.f15371q.add(dVar);
        return this;
    }

    /* renamed from: b */
    public AbstractC3628h mo6461b(View view) {
        this.f15360f.add(view);
        return this;
    }

    /* renamed from: d */
    public abstract void mo6460d(TransitionValues pVar);

    /* renamed from: e */
    public final void m6489e(View view, boolean z) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                TransitionValues pVar = new TransitionValues(view);
                if (z) {
                    mo6458g(pVar);
                } else {
                    mo6460d(pVar);
                }
                pVar.f15399c.add(this);
                mo6459f(pVar);
                if (z) {
                    m6490c(this.f15361g, view, pVar);
                } else {
                    m6490c(this.f15362h, view, pVar);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m6489e(viewGroup.getChildAt(i), z);
                }
            }
        }
    }

    /* renamed from: f */
    public void mo6459f(TransitionValues pVar) {
    }

    /* renamed from: g */
    public abstract void mo6458g(TransitionValues pVar);

    /* renamed from: h */
    public void m6488h(ViewGroup viewGroup, boolean z) {
        m6487i(z);
        if (this.f15359e.size() > 0 || this.f15360f.size() > 0) {
            for (int i = 0; i < this.f15359e.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f15359e.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues pVar = new TransitionValues(findViewById);
                    if (z) {
                        mo6458g(pVar);
                    } else {
                        mo6460d(pVar);
                    }
                    pVar.f15399c.add(this);
                    mo6459f(pVar);
                    if (z) {
                        m6490c(this.f15361g, findViewById, pVar);
                    } else {
                        m6490c(this.f15362h, findViewById, pVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f15360f.size(); i2++) {
                View view = this.f15360f.get(i2);
                TransitionValues pVar2 = new TransitionValues(view);
                if (z) {
                    mo6458g(pVar2);
                } else {
                    mo6460d(pVar2);
                }
                pVar2.f15399c.add(this);
                mo6459f(pVar2);
                if (z) {
                    m6490c(this.f15361g, view, pVar2);
                } else {
                    m6490c(this.f15362h, view, pVar2);
                }
            }
            return;
        }
        m6489e(viewGroup, z);
    }

    /* renamed from: i */
    public void m6487i(boolean z) {
        if (z) {
            this.f15361g.f15400a.clear();
            this.f15361g.f15401b.clear();
            this.f15361g.f15402c.m3266a();
            return;
        }
        this.f15362h.f15400a.clear();
        this.f15362h.f15401b.clear();
        this.f15362h.f15402c.m3266a();
    }

    /* renamed from: j */
    public AbstractC3628h clone() {
        try {
            AbstractC3628h hVar = (AbstractC3628h) super.clone();
            hVar.f15372r = new ArrayList<>();
            hVar.f15361g = new TransitionValuesMaps();
            hVar.f15362h = new TransitionValuesMaps();
            hVar.f15365k = null;
            hVar.f15366l = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: k */
    public Animator mo6486k(ViewGroup viewGroup, TransitionValues pVar, TransitionValues pVar2) {
        return null;
    }

    /* renamed from: l */
    public void mo6456l(ViewGroup viewGroup, TransitionValuesMaps qVar, TransitionValuesMaps qVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        int i;
        Animator k;
        Animator animator;
        TransitionValues pVar;
        View view;
        TransitionValues pVar2;
        Animator animator2;
        ArrayMap<Animator, C3630b> o = m6483o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TransitionValues pVar3 = arrayList.get(i2);
            TransitionValues pVar4 = arrayList2.get(i2);
            if (pVar3 != null && !pVar3.f15399c.contains(this)) {
                pVar3 = null;
            }
            if (pVar4 != null && !pVar4.f15399c.contains(this)) {
                pVar4 = null;
            }
            if (!(pVar3 == null && pVar4 == null)) {
                if ((pVar3 == null || pVar4 == null || mo6480r(pVar3, pVar4)) && (k = mo6486k(viewGroup, pVar3, pVar4)) != null) {
                    if (pVar4 != null) {
                        View view2 = pVar4.f15398b;
                        String[] p = mo6482p();
                        if (p != null && p.length > 0) {
                            pVar2 = new TransitionValues(view2);
                            TransitionValues pVar5 = qVar2.f15400a.get(view2);
                            if (pVar5 != null) {
                                for (int i3 = 0; i3 < p.length; i3++) {
                                    Map<String, Object> map = pVar2.f15397a;
                                    k = k;
                                    String str = p[i3];
                                    size = size;
                                    Map<String, Object> map2 = pVar5.f15397a;
                                    pVar5 = pVar5;
                                    map.put(str, map2.get(p[i3]));
                                }
                            }
                            animator2 = k;
                            i = size;
                            int i4 = o.f20933c;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= i4) {
                                    break;
                                }
                                C3630b bVar = o.get(o.m3230h(i5));
                                if (bVar.f15377c != null && bVar.f15375a == view2 && bVar.f15376b.equals(this.f15355a) && bVar.f15377c.equals(pVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            i = size;
                            animator2 = k;
                            pVar2 = null;
                        }
                        view = view2;
                        animator = animator2;
                        pVar = pVar2;
                    } else {
                        i = size;
                        view = pVar3.f15398b;
                        animator = k;
                        pVar = null;
                    }
                    if (animator != null) {
                        String str2 = this.f15355a;
                        ViewUtilsBase yVar = C3640s.f15405a;
                        o.put(animator, new C3630b(view, str2, this, new WindowIdApi18(viewGroup), pVar));
                        this.f15372r.add(animator);
                    }
                    i2++;
                    size = i;
                }
            }
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.f15372r.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay(animator3.getStartDelay() + (sparseIntArray.valueAt(i6) - RecyclerView.FOREVER_NS));
            }
        }
    }

    /* renamed from: m */
    public void m6485m() {
        int i = this.f15368n - 1;
        this.f15368n = i;
        if (i == 0) {
            ArrayList<AbstractC3632d> arrayList = this.f15371q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f15371q.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((AbstractC3632d) arrayList2.get(i2)).mo6435e(this);
                }
            }
            for (int i3 = 0; i3 < this.f15361g.f15402c.m3256k(); i3++) {
                View l = this.f15361g.f15402c.m3255l(i3);
                if (l != null) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    l.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.f15362h.f15402c.m3256k(); i4++) {
                View l2 = this.f15362h.f15402c.m3255l(i4);
                if (l2 != null) {
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    l2.setHasTransientState(false);
                }
            }
            this.f15370p = true;
        }
    }

    /* renamed from: n */
    public TransitionValues m6484n(View view, boolean z) {
        TransitionSet nVar = this.f15363i;
        if (nVar != null) {
            return nVar.m6484n(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f15365k : this.f15366l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            TransitionValues pVar = arrayList.get(i2);
            if (pVar == null) {
                return null;
            }
            if (pVar.f15398b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f15366l : this.f15365k).get(i);
    }

    /* renamed from: p */
    public String[] mo6482p() {
        return null;
    }

    /* renamed from: q */
    public TransitionValues m6481q(View view, boolean z) {
        TransitionSet nVar = this.f15363i;
        if (nVar != null) {
            return nVar.m6481q(view, z);
        }
        return (z ? this.f15361g : this.f15362h).f15400a.getOrDefault(view, null);
    }

    /* renamed from: r */
    public boolean mo6480r(TransitionValues pVar, TransitionValues pVar2) {
        if (pVar == null || pVar2 == null) {
            return false;
        }
        String[] p = mo6482p();
        if (p != null) {
            for (String str : p) {
                if (!m6478t(pVar, pVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : pVar.f15397a.keySet()) {
            if (m6478t(pVar, pVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: s */
    public boolean m6479s(View view) {
        return (this.f15359e.size() == 0 && this.f15360f.size() == 0) || this.f15359e.contains(Integer.valueOf(view.getId())) || this.f15360f.contains(view);
    }

    public String toString() {
        return mo6468G("");
    }

    /* renamed from: u */
    public void mo6455u(View view) {
        if (!this.f15370p) {
            ArrayMap<Animator, C3630b> o = m6483o();
            int i = o.f20933c;
            ViewUtilsBase yVar = C3640s.f15405a;
            WindowIdApi18 b0Var = new WindowIdApi18(view);
            for (int i2 = i - 1; i2 >= 0; i2--) {
                C3630b l = o.m3226l(i2);
                if (l.f15375a != null && b0Var.equals(l.f15378d)) {
                    o.m3230h(i2).pause();
                }
            }
            ArrayList<AbstractC3632d> arrayList = this.f15371q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f15371q.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((AbstractC3632d) arrayList2.get(i3)).mo6437c(this);
                }
            }
            this.f15369o = true;
        }
    }

    /* renamed from: v */
    public AbstractC3628h mo6454v(AbstractC3632d dVar) {
        ArrayList<AbstractC3632d> arrayList = this.f15371q;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f15371q.size() == 0) {
            this.f15371q = null;
        }
        return this;
    }

    /* renamed from: w */
    public AbstractC3628h mo6453w(View view) {
        this.f15360f.remove(view);
        return this;
    }

    /* renamed from: x */
    public void mo6452x(View view) {
        if (this.f15369o) {
            if (!this.f15370p) {
                ArrayMap<Animator, C3630b> o = m6483o();
                int i = o.f20933c;
                ViewUtilsBase yVar = C3640s.f15405a;
                WindowIdApi18 b0Var = new WindowIdApi18(view);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    C3630b l = o.m3226l(i2);
                    if (l.f15375a != null && b0Var.equals(l.f15378d)) {
                        o.m3230h(i2).resume();
                    }
                }
                ArrayList<AbstractC3632d> arrayList = this.f15371q;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f15371q.clone();
                    int size = arrayList2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((AbstractC3632d) arrayList2.get(i3)).mo6436d(this);
                    }
                }
            }
            this.f15369o = false;
        }
    }

    /* renamed from: y */
    public void mo6451y() {
        m6491F();
        ArrayMap<Animator, C3630b> o = m6483o();
        Iterator<Animator> it = this.f15372r.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (o.containsKey(next)) {
                m6491F();
                if (next != null) {
                    next.addListener(new C3633i(this, o));
                    long j = this.f15357c;
                    if (j >= 0) {
                        next.setDuration(j);
                    }
                    long j2 = this.f15356b;
                    if (j2 >= 0) {
                        next.setStartDelay(next.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f15358d;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new C3634j(this));
                    next.start();
                }
            }
        }
        this.f15372r.clear();
        m6485m();
    }

    /* renamed from: z */
    public AbstractC3628h mo6450z(long j) {
        this.f15357c = j;
        return this;
    }
}
