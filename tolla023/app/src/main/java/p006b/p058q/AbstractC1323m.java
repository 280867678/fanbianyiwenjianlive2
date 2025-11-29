package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006b.p020d.C0934a;
import p006b.p020d.C0939d;
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.m */
/* loaded from: classes.dex */
public abstract class AbstractC1323m implements Cloneable {

    /* renamed from: a */
    private static final int[] f6224a = {2, 1, 3, 4};

    /* renamed from: b */
    private static final AbstractC1308g f6225b = new C1324a();

    /* renamed from: c */
    private static ThreadLocal<C0934a<Animator, C1327d>> f6226c = new ThreadLocal<>();

    /* renamed from: I */
    AbstractC1335p f6233I;

    /* renamed from: J */
    private AbstractC1328e f6234J;

    /* renamed from: K */
    private C0934a<String, String> f6235K;

    /* renamed from: w */
    private ArrayList<C1340s> f6256w;

    /* renamed from: x */
    private ArrayList<C1340s> f6257x;

    /* renamed from: d */
    private String f6237d = getClass().getName();

    /* renamed from: e */
    private long f6238e = -1;

    /* renamed from: f */
    long f6239f = -1;

    /* renamed from: g */
    private TimeInterpolator f6240g = null;

    /* renamed from: h */
    ArrayList<Integer> f6241h = new ArrayList<>();

    /* renamed from: i */
    ArrayList<View> f6242i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<String> f6243j = null;

    /* renamed from: k */
    private ArrayList<Class<?>> f6244k = null;

    /* renamed from: l */
    private ArrayList<Integer> f6245l = null;

    /* renamed from: m */
    private ArrayList<View> f6246m = null;

    /* renamed from: n */
    private ArrayList<Class<?>> f6247n = null;

    /* renamed from: o */
    private ArrayList<String> f6248o = null;

    /* renamed from: p */
    private ArrayList<Integer> f6249p = null;

    /* renamed from: q */
    private ArrayList<View> f6250q = null;

    /* renamed from: r */
    private ArrayList<Class<?>> f6251r = null;

    /* renamed from: s */
    private C1341t f6252s = new C1341t();

    /* renamed from: t */
    private C1341t f6253t = new C1341t();

    /* renamed from: u */
    C1336q f6254u = null;

    /* renamed from: v */
    private int[] f6255v = f6224a;

    /* renamed from: y */
    private ViewGroup f6258y = null;

    /* renamed from: z */
    boolean f6259z = false;

    /* renamed from: A */
    ArrayList<Animator> f6227A = new ArrayList<>();

    /* renamed from: B */
    private int f6228B = 0;

    /* renamed from: C */
    private boolean f6229C = false;

    /* renamed from: D */
    private boolean f6230D = false;

    /* renamed from: G */
    private ArrayList<AbstractC1329f> f6231G = null;

    /* renamed from: H */
    private ArrayList<Animator> f6232H = new ArrayList<>();

    /* renamed from: L */
    private AbstractC1308g f6236L = f6225b;

    /* renamed from: b.q.m$a */
    /* loaded from: classes.dex */
    static class C1324a extends AbstractC1308g {
        C1324a() {
        }

        @Override // p006b.p058q.AbstractC1308g
        /* renamed from: a */
        public Path mo22047a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* renamed from: b.q.m$b */
    /* loaded from: classes.dex */
    public class C1325b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0934a f6260a;

        C1325b(C0934a c0934a) {
            AbstractC1323m.this = r1;
            this.f6260a = c0934a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6260a.remove(animator);
            AbstractC1323m.this.f6227A.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1323m.this.f6227A.add(animator);
        }
    }

    /* renamed from: b.q.m$c */
    /* loaded from: classes.dex */
    public class C1326c extends AnimatorListenerAdapter {
        C1326c() {
            AbstractC1323m.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1323m.this.m22058p();
            animator.removeListener(this);
        }
    }

    /* renamed from: b.q.m$d */
    /* loaded from: classes.dex */
    public static class C1327d {

        /* renamed from: a */
        View f6263a;

        /* renamed from: b */
        String f6264b;

        /* renamed from: c */
        C1340s f6265c;

        /* renamed from: d */
        AbstractC1330m0 f6266d;

        /* renamed from: e */
        AbstractC1323m f6267e;

        C1327d(View view, String str, AbstractC1323m abstractC1323m, AbstractC1330m0 abstractC1330m0, C1340s c1340s) {
            this.f6263a = view;
            this.f6264b = str;
            this.f6265c = c1340s;
            this.f6266d = abstractC1330m0;
            this.f6267e = abstractC1323m;
        }
    }

    /* renamed from: b.q.m$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1328e {
    }

    /* renamed from: b.q.m$f */
    /* loaded from: classes.dex */
    public interface AbstractC1329f {
        /* renamed from: a */
        void mo22007a(AbstractC1323m abstractC1323m);

        /* renamed from: b */
        void mo22046b(AbstractC1323m abstractC1323m);

        /* renamed from: c */
        void mo22006c(AbstractC1323m abstractC1323m);

        /* renamed from: d */
        void mo22045d(AbstractC1323m abstractC1323m);

        /* renamed from: e */
        void mo22044e(AbstractC1323m abstractC1323m);
    }

    /* renamed from: H */
    private static boolean m22073H(C1340s c1340s, C1340s c1340s2, String str) {
        Object obj = c1340s.f6286a.get(str);
        Object obj2 = c1340s2.f6286a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj != null && obj2 != null) {
            return true ^ obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: I */
    private void m22072I(C0934a<View, C1340s> c0934a, C0934a<View, C1340s> c0934a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m22074G(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m22074G(view)) {
                C1340s c1340s = c0934a.get(valueAt);
                C1340s c1340s2 = c0934a2.get(view);
                if (c1340s != null && c1340s2 != null) {
                    this.f6256w.add(c1340s);
                    this.f6257x.add(c1340s2);
                    c0934a.remove(valueAt);
                    c0934a2.remove(view);
                }
            }
        }
    }

    /* renamed from: J */
    private void m22071J(C0934a<View, C1340s> c0934a, C0934a<View, C1340s> c0934a2) {
        C1340s remove;
        for (int size = c0934a.size() - 1; size >= 0; size--) {
            View m23573i = c0934a.m23573i(size);
            if (m23573i != null && m22074G(m23573i) && (remove = c0934a2.remove(m23573i)) != null && m22074G(remove.f6287b)) {
                this.f6256w.add(c0934a.mo13899k(size));
                this.f6257x.add(remove);
            }
        }
    }

    /* renamed from: K */
    private void m22070K(C0934a<View, C1340s> c0934a, C0934a<View, C1340s> c0934a2, C0939d<View> c0939d, C0939d<View> c0939d2) {
        View m23617e;
        int m23610l = c0939d.m23610l();
        for (int i = 0; i < m23610l; i++) {
            View m23609m = c0939d.m23609m(i);
            if (m23609m != null && m22074G(m23609m) && (m23617e = c0939d2.m23617e(c0939d.m23614h(i))) != null && m22074G(m23617e)) {
                C1340s c1340s = c0934a.get(m23609m);
                C1340s c1340s2 = c0934a2.get(m23617e);
                if (c1340s != null && c1340s2 != null) {
                    this.f6256w.add(c1340s);
                    this.f6257x.add(c1340s2);
                    c0934a.remove(m23609m);
                    c0934a2.remove(m23617e);
                }
            }
        }
    }

    /* renamed from: L */
    private void m22069L(C0934a<View, C1340s> c0934a, C0934a<View, C1340s> c0934a2, C0934a<String, View> c0934a3, C0934a<String, View> c0934a4) {
        View view;
        int size = c0934a3.size();
        for (int i = 0; i < size; i++) {
            View m23572m = c0934a3.m23572m(i);
            if (m23572m != null && m22074G(m23572m) && (view = c0934a4.get(c0934a3.m23573i(i))) != null && m22074G(view)) {
                C1340s c1340s = c0934a.get(m23572m);
                C1340s c1340s2 = c0934a2.get(view);
                if (c1340s != null && c1340s2 != null) {
                    this.f6256w.add(c1340s);
                    this.f6257x.add(c1340s2);
                    c0934a.remove(m23572m);
                    c0934a2.remove(view);
                }
            }
        }
    }

    /* renamed from: M */
    private void m22068M(C1341t c1341t, C1341t c1341t2) {
        C0934a<View, C1340s> c0934a = new C0934a<>(c1341t.f6289a);
        C0934a<View, C1340s> c0934a2 = new C0934a<>(c1341t2.f6289a);
        int i = 0;
        while (true) {
            int[] iArr = this.f6255v;
            if (i >= iArr.length) {
                m22065c(c0934a, c0934a2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m22071J(c0934a, c0934a2);
            } else if (i2 == 2) {
                m22069L(c0934a, c0934a2, c1341t.f6292d, c1341t2.f6292d);
            } else if (i2 == 3) {
                m22072I(c0934a, c0934a2, c1341t.f6290b, c1341t2.f6290b);
            } else if (i2 == 4) {
                m22070K(c0934a, c0934a2, c1341t.f6291c, c1341t2.f6291c);
            }
            i++;
        }
    }

    /* renamed from: X */
    private void m22066X(Animator animator, C0934a<Animator, C1327d> c0934a) {
        if (animator != null) {
            animator.addListener(new C1325b(c0934a));
            m22063e(animator);
        }
    }

    /* renamed from: c */
    private void m22065c(C0934a<View, C1340s> c0934a, C0934a<View, C1340s> c0934a2) {
        for (int i = 0; i < c0934a.size(); i++) {
            C1340s m23572m = c0934a.m23572m(i);
            if (m22074G(m23572m.f6287b)) {
                this.f6256w.add(m23572m);
                this.f6257x.add(null);
            }
        }
        for (int i2 = 0; i2 < c0934a2.size(); i2++) {
            C1340s m23572m2 = c0934a2.m23572m(i2);
            if (m22074G(m23572m2.f6287b)) {
                this.f6257x.add(m23572m2);
                this.f6256w.add(null);
            }
        }
    }

    /* renamed from: d */
    private static void m22064d(C1341t c1341t, View view, C1340s c1340s) {
        c1341t.f6289a.put(view, c1340s);
        int id = view.getId();
        if (id >= 0) {
            if (c1341t.f6290b.indexOfKey(id) >= 0) {
                c1341t.f6290b.put(id, null);
            } else {
                c1341t.f6290b.put(id, view);
            }
        }
        String m22628J = C1158w.m22628J(view);
        if (m22628J != null) {
            if (c1341t.f6292d.containsKey(m22628J)) {
                c1341t.f6292d.put(m22628J, null);
            } else {
                c1341t.f6292d.put(m22628J, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (!listView.getAdapter().hasStableIds()) {
                return;
            }
            long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
            if (c1341t.f6291c.m23615g(itemIdAtPosition) < 0) {
                C1158w.m22554x0(view, true);
                c1341t.f6291c.m23613i(itemIdAtPosition, view);
                return;
            }
            View m23617e = c1341t.f6291c.m23617e(itemIdAtPosition);
            if (m23617e == null) {
                return;
            }
            C1158w.m22554x0(m23617e, false);
            c1341t.f6291c.m23613i(itemIdAtPosition, null);
        }
    }

    /* renamed from: g */
    private void m22061g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f6245l;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList2 = this.f6246m;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList3 = this.f6247n;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (this.f6247n.get(i).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            C1340s c1340s = new C1340s(view);
            if (z) {
                mo10223i(c1340s);
            } else {
                mo10225f(c1340s);
            }
            c1340s.f6288c.add(this);
            mo22023h(c1340s);
            m22064d(z ? this.f6252s : this.f6253t, view, c1340s);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ArrayList<Integer> arrayList4 = this.f6249p;
        if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList5 = this.f6250q;
        if (arrayList5 != null && arrayList5.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList6 = this.f6251r;
        if (arrayList6 != null) {
            int size2 = arrayList6.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (this.f6251r.get(i2).isInstance(view)) {
                    return;
                }
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            m22061g(viewGroup.getChildAt(i3), z);
        }
    }

    /* renamed from: x */
    private static C0934a<Animator, C1327d> m22050x() {
        C0934a<Animator, C1327d> c0934a = f6226c.get();
        if (c0934a == null) {
            C0934a<Animator, C1327d> c0934a2 = new C0934a<>();
            f6226c.set(c0934a2);
            return c0934a2;
        }
        return c0934a;
    }

    /* renamed from: A */
    public List<String> m22080A() {
        return this.f6243j;
    }

    /* renamed from: B */
    public List<Class<?>> m22079B() {
        return this.f6244k;
    }

    /* renamed from: C */
    public List<View> m22078C() {
        return this.f6242i;
    }

    /* renamed from: D */
    public String[] mo22077D() {
        return null;
    }

    /* renamed from: E */
    public C1340s m22076E(View view, boolean z) {
        C1336q c1336q = this.f6254u;
        if (c1336q != null) {
            return c1336q.m22076E(view, z);
        }
        return (z ? this.f6252s : this.f6253t).f6289a.get(view);
    }

    /* renamed from: F */
    public boolean mo22075F(C1340s c1340s, C1340s c1340s2) {
        if (c1340s == null || c1340s2 == null) {
            return false;
        }
        String[] mo22077D = mo22077D();
        if (mo22077D == null) {
            for (String str : c1340s.f6286a.keySet()) {
                if (m22073H(c1340s, c1340s2, str)) {
                }
            }
            return false;
        }
        for (String str2 : mo22077D) {
            if (!m22073H(c1340s, c1340s2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: G */
    public boolean m22074G(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f6245l;
        if (arrayList3 == null || !arrayList3.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList4 = this.f6246m;
            if (arrayList4 != null && arrayList4.contains(view)) {
                return false;
            }
            ArrayList<Class<?>> arrayList5 = this.f6247n;
            if (arrayList5 != null) {
                int size = arrayList5.size();
                for (int i = 0; i < size; i++) {
                    if (this.f6247n.get(i).isInstance(view)) {
                        return false;
                    }
                }
            }
            if (this.f6248o != null && C1158w.m22628J(view) != null && this.f6248o.contains(C1158w.m22628J(view))) {
                return false;
            }
            if ((this.f6241h.size() == 0 && this.f6242i.size() == 0 && (((arrayList = this.f6244k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6243j) == null || arrayList2.isEmpty()))) || this.f6241h.contains(Integer.valueOf(id)) || this.f6242i.contains(view)) {
                return true;
            }
            ArrayList<String> arrayList6 = this.f6243j;
            if (arrayList6 != null && arrayList6.contains(C1158w.m22628J(view))) {
                return true;
            }
            if (this.f6244k != null) {
                for (int i2 = 0; i2 < this.f6244k.size(); i2++) {
                    if (this.f6244k.get(i2).isInstance(view)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: N */
    public void mo22037N(View view) {
        if (!this.f6230D) {
            C0934a<Animator, C1327d> m22050x = m22050x();
            int size = m22050x.size();
            AbstractC1330m0 m22136d = C1293c0.m22136d(view);
            for (int i = size - 1; i >= 0; i--) {
                C1327d m23572m = m22050x.m23572m(i);
                if (m23572m.f6263a != null && m22136d.equals(m23572m.f6266d)) {
                    C1276a.m22159b(m22050x.m23573i(i));
                }
            }
            ArrayList<AbstractC1329f> arrayList = this.f6231G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6231G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC1329f) arrayList2.get(i2)).mo22046b(this);
                }
            }
            this.f6229C = true;
        }
    }

    /* renamed from: O */
    public void m22067O(ViewGroup viewGroup) {
        C1327d c1327d;
        this.f6256w = new ArrayList<>();
        this.f6257x = new ArrayList<>();
        m22068M(this.f6252s, this.f6253t);
        C0934a<Animator, C1327d> m22050x = m22050x();
        int size = m22050x.size();
        AbstractC1330m0 m22136d = C1293c0.m22136d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator m23573i = m22050x.m23573i(i);
            if (m23573i != null && (c1327d = m22050x.get(m23573i)) != null && c1327d.f6263a != null && m22136d.equals(c1327d.f6266d)) {
                C1340s c1340s = c1327d.f6265c;
                View view = c1327d.f6263a;
                C1340s m22076E = m22076E(view, true);
                C1340s m22054t = m22054t(view, true);
                if (m22076E == null && m22054t == null) {
                    m22054t = this.f6253t.f6289a.get(view);
                }
                if (!(m22076E == null && m22054t == null) && c1327d.f6267e.mo22075F(c1340s, m22054t)) {
                    if (m23573i.isRunning() || m23573i.isStarted()) {
                        m23573i.cancel();
                    } else {
                        m22050x.remove(m23573i);
                    }
                }
            }
        }
        mo22014o(viewGroup, this.f6252s, this.f6253t, this.f6256w, this.f6257x);
        mo22033Y();
    }

    /* renamed from: P */
    public AbstractC1323m mo22036P(AbstractC1329f abstractC1329f) {
        ArrayList<AbstractC1329f> arrayList = this.f6231G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(abstractC1329f);
        if (this.f6231G.size() == 0) {
            this.f6231G = null;
        }
        return this;
    }

    /* renamed from: Q */
    public AbstractC1323m mo22035Q(View view) {
        this.f6242i.remove(view);
        return this;
    }

    /* renamed from: R */
    public void mo22034R(View view) {
        if (this.f6229C) {
            if (!this.f6230D) {
                C0934a<Animator, C1327d> m22050x = m22050x();
                int size = m22050x.size();
                AbstractC1330m0 m22136d = C1293c0.m22136d(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1327d m23572m = m22050x.m23572m(i);
                    if (m23572m.f6263a != null && m22136d.equals(m23572m.f6266d)) {
                        C1276a.m22158c(m22050x.m23573i(i));
                    }
                }
                ArrayList<AbstractC1329f> arrayList = this.f6231G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f6231G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC1329f) arrayList2.get(i2)).mo22044e(this);
                    }
                }
            }
            this.f6229C = false;
        }
    }

    /* renamed from: Y */
    public void mo22033Y() {
        m22062f0();
        C0934a<Animator, C1327d> m22050x = m22050x();
        Iterator<Animator> it = this.f6232H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (m22050x.containsKey(next)) {
                m22062f0();
                m22066X(next, m22050x);
            }
        }
        this.f6232H.clear();
        m22058p();
    }

    /* renamed from: Z */
    public AbstractC1323m mo22032Z(long j) {
        this.f6239f = j;
        return this;
    }

    /* renamed from: a */
    public AbstractC1323m mo22031a(AbstractC1329f abstractC1329f) {
        if (this.f6231G == null) {
            this.f6231G = new ArrayList<>();
        }
        this.f6231G.add(abstractC1329f);
        return this;
    }

    /* renamed from: a0 */
    public void mo22030a0(AbstractC1328e abstractC1328e) {
        this.f6234J = abstractC1328e;
    }

    /* renamed from: b */
    public AbstractC1323m mo22029b(View view) {
        this.f6242i.add(view);
        return this;
    }

    /* renamed from: b0 */
    public AbstractC1323m mo22028b0(TimeInterpolator timeInterpolator) {
        this.f6240g = timeInterpolator;
        return this;
    }

    /* renamed from: c0 */
    public void mo22027c0(AbstractC1308g abstractC1308g) {
        if (abstractC1308g == null) {
            abstractC1308g = f6225b;
        }
        this.f6236L = abstractC1308g;
    }

    public void cancel() {
        for (int size = this.f6227A.size() - 1; size >= 0; size--) {
            this.f6227A.get(size).cancel();
        }
        ArrayList<AbstractC1329f> arrayList = this.f6231G;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f6231G.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((AbstractC1329f) arrayList2.get(i)).mo22045d(this);
        }
    }

    /* renamed from: d0 */
    public void mo22026d0(AbstractC1335p abstractC1335p) {
    }

    /* renamed from: e */
    protected void m22063e(Animator animator) {
        if (animator == null) {
            m22058p();
            return;
        }
        if (m22057q() >= 0) {
            animator.setDuration(m22057q());
        }
        if (m22049y() >= 0) {
            animator.setStartDelay(m22049y() + animator.getStartDelay());
        }
        if (m22055s() != null) {
            animator.setInterpolator(m22055s());
        }
        animator.addListener(new C1326c());
        animator.start();
    }

    /* renamed from: e0 */
    public AbstractC1323m mo22025e0(long j) {
        this.f6238e = j;
        return this;
    }

    /* renamed from: f */
    public abstract void mo10225f(C1340s c1340s);

    /* renamed from: f0 */
    public void m22062f0() {
        if (this.f6228B == 0) {
            ArrayList<AbstractC1329f> arrayList = this.f6231G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6231G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1329f) arrayList2.get(i)).mo22007a(this);
                }
            }
            this.f6230D = false;
        }
        this.f6228B++;
    }

    /* renamed from: g0 */
    public String mo22024g0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f6239f != -1) {
            str2 = str2 + "dur(" + this.f6239f + ") ";
        }
        if (this.f6238e != -1) {
            str2 = str2 + "dly(" + this.f6238e + ") ";
        }
        if (this.f6240g != null) {
            str2 = str2 + "interp(" + this.f6240g + ") ";
        }
        if (this.f6241h.size() > 0 || this.f6242i.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.f6241h.size() > 0) {
                for (int i = 0; i < this.f6241h.size(); i++) {
                    if (i > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6241h.get(i);
                }
            }
            if (this.f6242i.size() > 0) {
                for (int i2 = 0; i2 < this.f6242i.size(); i2++) {
                    if (i2 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6242i.get(i2);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    /* renamed from: h */
    public void mo22023h(C1340s c1340s) {
        if (this.f6233I == null || c1340s.f6286a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* renamed from: i */
    public abstract void mo10223i(C1340s c1340s);

    /* renamed from: j */
    public void m22060j(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C0934a<String, String> c0934a;
        m22059k(z);
        if ((this.f6241h.size() > 0 || this.f6242i.size() > 0) && (((arrayList = this.f6243j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6244k) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f6241h.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f6241h.get(i).intValue());
                if (findViewById != null) {
                    C1340s c1340s = new C1340s(findViewById);
                    if (z) {
                        mo10223i(c1340s);
                    } else {
                        mo10225f(c1340s);
                    }
                    c1340s.f6288c.add(this);
                    mo22023h(c1340s);
                    m22064d(z ? this.f6252s : this.f6253t, findViewById, c1340s);
                }
            }
            for (int i2 = 0; i2 < this.f6242i.size(); i2++) {
                View view = this.f6242i.get(i2);
                C1340s c1340s2 = new C1340s(view);
                if (z) {
                    mo10223i(c1340s2);
                } else {
                    mo10225f(c1340s2);
                }
                c1340s2.f6288c.add(this);
                mo22023h(c1340s2);
                m22064d(z ? this.f6252s : this.f6253t, view, c1340s2);
            }
        } else {
            m22061g(viewGroup, z);
        }
        if (z || (c0934a = this.f6235K) == null) {
            return;
        }
        int size = c0934a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.f6252s.f6292d.remove(this.f6235K.m23573i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.f6252s.f6292d.put(this.f6235K.m23572m(i4), view2);
            }
        }
    }

    /* renamed from: k */
    public void m22059k(boolean z) {
        C1341t c1341t;
        if (z) {
            this.f6252s.f6289a.clear();
            this.f6252s.f6290b.clear();
            c1341t = this.f6252s;
        } else {
            this.f6253t.f6289a.clear();
            this.f6253t.f6290b.clear();
            c1341t = this.f6253t;
        }
        c1341t.f6291c.m23620b();
    }

    @Override // 
    /* renamed from: l */
    public AbstractC1323m clone() {
        try {
            AbstractC1323m abstractC1323m = (AbstractC1323m) super.clone();
            abstractC1323m.f6232H = new ArrayList<>();
            abstractC1323m.f6252s = new C1341t();
            abstractC1323m.f6253t = new C1341t();
            abstractC1323m.f6256w = null;
            abstractC1323m.f6257x = null;
            return abstractC1323m;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public Animator mo10222m(ViewGroup viewGroup, C1340s c1340s, C1340s c1340s2) {
        return null;
    }

    /* renamed from: o */
    public void mo22014o(ViewGroup viewGroup, C1341t c1341t, C1341t c1341t2, ArrayList<C1340s> arrayList, ArrayList<C1340s> arrayList2) {
        int i;
        View view;
        Animator animator;
        C1340s c1340s;
        Animator animator2;
        C1340s c1340s2;
        C0934a<Animator, C1327d> m22050x = m22050x();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C1340s c1340s3 = arrayList.get(i2);
            C1340s c1340s4 = arrayList2.get(i2);
            if (c1340s3 != null && !c1340s3.f6288c.contains(this)) {
                c1340s3 = null;
            }
            if (c1340s4 != null && !c1340s4.f6288c.contains(this)) {
                c1340s4 = null;
            }
            if (c1340s3 != null || c1340s4 != null) {
                if (c1340s3 == null || c1340s4 == null || mo22075F(c1340s3, c1340s4)) {
                    Animator mo10222m = mo10222m(viewGroup, c1340s3, c1340s4);
                    if (mo10222m != null) {
                        if (c1340s4 != null) {
                            View view2 = c1340s4.f6287b;
                            String[] mo22077D = mo22077D();
                            if (mo22077D != null && mo22077D.length > 0) {
                                c1340s2 = new C1340s(view2);
                                C1340s c1340s5 = c1341t2.f6289a.get(view2);
                                if (c1340s5 != null) {
                                    int i3 = 0;
                                    while (i3 < mo22077D.length) {
                                        c1340s2.f6286a.put(mo22077D[i3], c1340s5.f6286a.get(mo22077D[i3]));
                                        i3++;
                                        mo10222m = mo10222m;
                                        size = size;
                                        c1340s5 = c1340s5;
                                    }
                                }
                                Animator animator3 = mo10222m;
                                i = size;
                                int size2 = m22050x.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        animator2 = animator3;
                                        break;
                                    }
                                    C1327d c1327d = m22050x.get(m22050x.m23573i(i4));
                                    if (c1327d.f6265c != null && c1327d.f6263a == view2 && c1327d.f6264b.equals(m22053u()) && c1327d.f6265c.equals(c1340s2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                i = size;
                                animator2 = mo10222m;
                                c1340s2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            c1340s = c1340s2;
                        } else {
                            i = size;
                            view = c1340s3.f6287b;
                            animator = mo10222m;
                            c1340s = null;
                        }
                        if (animator == null) {
                            continue;
                        } else if (this.f6233I != null) {
                            throw null;
                        } else {
                            m22050x.put(animator, new C1327d(view, m22053u(), this, C1293c0.m22136d(viewGroup), c1340s));
                            this.f6232H.add(animator);
                        }
                        i2++;
                        size = i;
                    }
                    i = size;
                    i2++;
                    size = i;
                }
            }
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator4 = this.f6232H.get(sparseIntArray.keyAt(i5));
                animator4.setStartDelay((sparseIntArray.valueAt(i5) - Long.MAX_VALUE) + animator4.getStartDelay());
            }
        }
    }

    /* renamed from: p */
    public void m22058p() {
        int i = this.f6228B - 1;
        this.f6228B = i;
        if (i == 0) {
            ArrayList<AbstractC1329f> arrayList = this.f6231G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6231G.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((AbstractC1329f) arrayList2.get(i2)).mo22006c(this);
                }
            }
            for (int i3 = 0; i3 < this.f6252s.f6291c.m23610l(); i3++) {
                View m23609m = this.f6252s.f6291c.m23609m(i3);
                if (m23609m != null) {
                    C1158w.m22554x0(m23609m, false);
                }
            }
            for (int i4 = 0; i4 < this.f6253t.f6291c.m23610l(); i4++) {
                View m23609m2 = this.f6253t.f6291c.m23609m(i4);
                if (m23609m2 != null) {
                    C1158w.m22554x0(m23609m2, false);
                }
            }
            this.f6230D = true;
        }
    }

    /* renamed from: q */
    public long m22057q() {
        return this.f6239f;
    }

    /* renamed from: r */
    public AbstractC1328e m22056r() {
        return this.f6234J;
    }

    /* renamed from: s */
    public TimeInterpolator m22055s() {
        return this.f6240g;
    }

    /* renamed from: t */
    public C1340s m22054t(View view, boolean z) {
        C1336q c1336q = this.f6254u;
        if (c1336q != null) {
            return c1336q.m22054t(view, z);
        }
        ArrayList<C1340s> arrayList = z ? this.f6256w : this.f6257x;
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
            C1340s c1340s = arrayList.get(i2);
            if (c1340s == null) {
                return null;
            }
            if (c1340s.f6287b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f6257x : this.f6256w).get(i);
    }

    public String toString() {
        return mo22024g0("");
    }

    /* renamed from: u */
    public String m22053u() {
        return this.f6237d;
    }

    /* renamed from: v */
    public AbstractC1308g m22052v() {
        return this.f6236L;
    }

    /* renamed from: w */
    public AbstractC1335p m22051w() {
        return this.f6233I;
    }

    /* renamed from: y */
    public long m22049y() {
        return this.f6238e;
    }

    /* renamed from: z */
    public List<Integer> m22048z() {
        return this.f6241h;
    }
}
