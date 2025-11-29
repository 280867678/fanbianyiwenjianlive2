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
import p006b.p020d.C0926a;
import p006b.p020d.C0931d;
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.m */
/* loaded from: classes.dex */
public abstract class AbstractC1315m implements Cloneable {

    /* renamed from: a */
    private static final int[] f6237a = {2, 1, 3, 4};

    /* renamed from: b */
    private static final AbstractC1300g f6238b = new C1316a();

    /* renamed from: c */
    private static ThreadLocal<C0926a<Animator, C1319d>> f6239c = new ThreadLocal<>();

    /* renamed from: I */
    AbstractC1327p f6246I;

    /* renamed from: J */
    private AbstractC1320e f6247J;

    /* renamed from: K */
    private C0926a<String, String> f6248K;

    /* renamed from: w */
    private ArrayList<C1332s> f6269w;

    /* renamed from: x */
    private ArrayList<C1332s> f6270x;

    /* renamed from: d */
    private String f6250d = getClass().getName();

    /* renamed from: e */
    private long f6251e = -1;

    /* renamed from: f */
    long f6252f = -1;

    /* renamed from: g */
    private TimeInterpolator f6253g = null;

    /* renamed from: h */
    ArrayList<Integer> f6254h = new ArrayList<>();

    /* renamed from: i */
    ArrayList<View> f6255i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<String> f6256j = null;

    /* renamed from: k */
    private ArrayList<Class<?>> f6257k = null;

    /* renamed from: l */
    private ArrayList<Integer> f6258l = null;

    /* renamed from: m */
    private ArrayList<View> f6259m = null;

    /* renamed from: n */
    private ArrayList<Class<?>> f6260n = null;

    /* renamed from: o */
    private ArrayList<String> f6261o = null;

    /* renamed from: p */
    private ArrayList<Integer> f6262p = null;

    /* renamed from: q */
    private ArrayList<View> f6263q = null;

    /* renamed from: r */
    private ArrayList<Class<?>> f6264r = null;

    /* renamed from: s */
    private C1333t f6265s = new C1333t();

    /* renamed from: t */
    private C1333t f6266t = new C1333t();

    /* renamed from: u */
    C1328q f6267u = null;

    /* renamed from: v */
    private int[] f6268v = f6237a;

    /* renamed from: y */
    private ViewGroup f6271y = null;

    /* renamed from: z */
    boolean f6272z = false;

    /* renamed from: A */
    ArrayList<Animator> f6240A = new ArrayList<>();

    /* renamed from: B */
    private int f6241B = 0;

    /* renamed from: C */
    private boolean f6242C = false;

    /* renamed from: D */
    private boolean f6243D = false;

    /* renamed from: G */
    private ArrayList<AbstractC1321f> f6244G = null;

    /* renamed from: H */
    private ArrayList<Animator> f6245H = new ArrayList<>();

    /* renamed from: L */
    private AbstractC1300g f6249L = f6238b;

    /* renamed from: b.q.m$a */
    /* loaded from: classes.dex */
    static class C1316a extends AbstractC1300g {
        C1316a() {
        }

        @Override // p006b.p058q.AbstractC1300g
        /* renamed from: a */
        public Path mo21002a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* renamed from: b.q.m$b */
    /* loaded from: classes.dex */
    public class C1317b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0926a f6273a;

        C1317b(C0926a c0926a) {
            AbstractC1315m.this = r1;
            this.f6273a = c0926a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6273a.remove(animator);
            AbstractC1315m.this.f6240A.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1315m.this.f6240A.add(animator);
        }
    }

    /* renamed from: b.q.m$c */
    /* loaded from: classes.dex */
    public class C1318c extends AnimatorListenerAdapter {
        C1318c() {
            AbstractC1315m.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1315m.this.m21013p();
            animator.removeListener(this);
        }
    }

    /* renamed from: b.q.m$d */
    /* loaded from: classes.dex */
    public static class C1319d {

        /* renamed from: a */
        View f6276a;

        /* renamed from: b */
        String f6277b;

        /* renamed from: c */
        C1332s f6278c;

        /* renamed from: d */
        AbstractC1322m0 f6279d;

        /* renamed from: e */
        AbstractC1315m f6280e;

        C1319d(View view, String str, AbstractC1315m abstractC1315m, AbstractC1322m0 abstractC1322m0, C1332s c1332s) {
            this.f6276a = view;
            this.f6277b = str;
            this.f6278c = c1332s;
            this.f6279d = abstractC1322m0;
            this.f6280e = abstractC1315m;
        }
    }

    /* renamed from: b.q.m$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1320e {
    }

    /* renamed from: b.q.m$f */
    /* loaded from: classes.dex */
    public interface AbstractC1321f {
        /* renamed from: a */
        void mo20962a(AbstractC1315m abstractC1315m);

        /* renamed from: b */
        void mo21001b(AbstractC1315m abstractC1315m);

        /* renamed from: c */
        void mo20961c(AbstractC1315m abstractC1315m);

        /* renamed from: d */
        void mo21000d(AbstractC1315m abstractC1315m);

        /* renamed from: e */
        void mo20999e(AbstractC1315m abstractC1315m);
    }

    /* renamed from: H */
    private static boolean m21028H(C1332s c1332s, C1332s c1332s2, String str) {
        Object obj = c1332s.f6299a.get(str);
        Object obj2 = c1332s2.f6299a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj != null && obj2 != null) {
            return true ^ obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: I */
    private void m21027I(C0926a<View, C1332s> c0926a, C0926a<View, C1332s> c0926a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m21029G(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m21029G(view)) {
                C1332s c1332s = c0926a.get(valueAt);
                C1332s c1332s2 = c0926a2.get(view);
                if (c1332s != null && c1332s2 != null) {
                    this.f6269w.add(c1332s);
                    this.f6270x.add(c1332s2);
                    c0926a.remove(valueAt);
                    c0926a2.remove(view);
                }
            }
        }
    }

    /* renamed from: J */
    private void m21026J(C0926a<View, C1332s> c0926a, C0926a<View, C1332s> c0926a2) {
        C1332s remove;
        for (int size = c0926a.size() - 1; size >= 0; size--) {
            View m22528i = c0926a.m22528i(size);
            if (m22528i != null && m21029G(m22528i) && (remove = c0926a2.remove(m22528i)) != null && m21029G(remove.f6300b)) {
                this.f6269w.add(c0926a.mo12988k(size));
                this.f6270x.add(remove);
            }
        }
    }

    /* renamed from: K */
    private void m21025K(C0926a<View, C1332s> c0926a, C0926a<View, C1332s> c0926a2, C0931d<View> c0931d, C0931d<View> c0931d2) {
        View m22572e;
        int m22565m = c0931d.m22565m();
        for (int i = 0; i < m22565m; i++) {
            View m22564n = c0931d.m22564n(i);
            if (m22564n != null && m21029G(m22564n) && (m22572e = c0931d2.m22572e(c0931d.m22569h(i))) != null && m21029G(m22572e)) {
                C1332s c1332s = c0926a.get(m22564n);
                C1332s c1332s2 = c0926a2.get(m22572e);
                if (c1332s != null && c1332s2 != null) {
                    this.f6269w.add(c1332s);
                    this.f6270x.add(c1332s2);
                    c0926a.remove(m22564n);
                    c0926a2.remove(m22572e);
                }
            }
        }
    }

    /* renamed from: L */
    private void m21024L(C0926a<View, C1332s> c0926a, C0926a<View, C1332s> c0926a2, C0926a<String, View> c0926a3, C0926a<String, View> c0926a4) {
        View view;
        int size = c0926a3.size();
        for (int i = 0; i < size; i++) {
            View m22527m = c0926a3.m22527m(i);
            if (m22527m != null && m21029G(m22527m) && (view = c0926a4.get(c0926a3.m22528i(i))) != null && m21029G(view)) {
                C1332s c1332s = c0926a.get(m22527m);
                C1332s c1332s2 = c0926a2.get(view);
                if (c1332s != null && c1332s2 != null) {
                    this.f6269w.add(c1332s);
                    this.f6270x.add(c1332s2);
                    c0926a.remove(m22527m);
                    c0926a2.remove(view);
                }
            }
        }
    }

    /* renamed from: M */
    private void m21023M(C1333t c1333t, C1333t c1333t2) {
        C0926a<View, C1332s> c0926a = new C0926a<>(c1333t.f6302a);
        C0926a<View, C1332s> c0926a2 = new C0926a<>(c1333t2.f6302a);
        int i = 0;
        while (true) {
            int[] iArr = this.f6268v;
            if (i >= iArr.length) {
                m21020c(c0926a, c0926a2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m21026J(c0926a, c0926a2);
            } else if (i2 == 2) {
                m21024L(c0926a, c0926a2, c1333t.f6305d, c1333t2.f6305d);
            } else if (i2 == 3) {
                m21027I(c0926a, c0926a2, c1333t.f6303b, c1333t2.f6303b);
            } else if (i2 == 4) {
                m21025K(c0926a, c0926a2, c1333t.f6304c, c1333t2.f6304c);
            }
            i++;
        }
    }

    /* renamed from: X */
    private void m21021X(Animator animator, C0926a<Animator, C1319d> c0926a) {
        if (animator != null) {
            animator.addListener(new C1317b(c0926a));
            m21018e(animator);
        }
    }

    /* renamed from: c */
    private void m21020c(C0926a<View, C1332s> c0926a, C0926a<View, C1332s> c0926a2) {
        for (int i = 0; i < c0926a.size(); i++) {
            C1332s m22527m = c0926a.m22527m(i);
            if (m21029G(m22527m.f6300b)) {
                this.f6269w.add(m22527m);
                this.f6270x.add(null);
            }
        }
        for (int i2 = 0; i2 < c0926a2.size(); i2++) {
            C1332s m22527m2 = c0926a2.m22527m(i2);
            if (m21029G(m22527m2.f6300b)) {
                this.f6270x.add(m22527m2);
                this.f6269w.add(null);
            }
        }
    }

    /* renamed from: d */
    private static void m21019d(C1333t c1333t, View view, C1332s c1332s) {
        c1333t.f6302a.put(view, c1332s);
        int id = view.getId();
        if (id >= 0) {
            if (c1333t.f6303b.indexOfKey(id) >= 0) {
                c1333t.f6303b.put(id, null);
            } else {
                c1333t.f6303b.put(id, view);
            }
        }
        String m21583J = C1150w.m21583J(view);
        if (m21583J != null) {
            if (c1333t.f6305d.containsKey(m21583J)) {
                c1333t.f6305d.put(m21583J, null);
            } else {
                c1333t.f6305d.put(m21583J, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (!listView.getAdapter().hasStableIds()) {
                return;
            }
            long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
            if (c1333t.f6304c.m22570g(itemIdAtPosition) < 0) {
                C1150w.m21509x0(view, true);
                c1333t.f6304c.m22568i(itemIdAtPosition, view);
                return;
            }
            View m22572e = c1333t.f6304c.m22572e(itemIdAtPosition);
            if (m22572e == null) {
                return;
            }
            C1150w.m21509x0(m22572e, false);
            c1333t.f6304c.m22568i(itemIdAtPosition, null);
        }
    }

    /* renamed from: g */
    private void m21016g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f6258l;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList2 = this.f6259m;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList3 = this.f6260n;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (this.f6260n.get(i).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            C1332s c1332s = new C1332s(view);
            if (z) {
                mo9313i(c1332s);
            } else {
                mo9315f(c1332s);
            }
            c1332s.f6301c.add(this);
            mo20978h(c1332s);
            m21019d(z ? this.f6265s : this.f6266t, view, c1332s);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ArrayList<Integer> arrayList4 = this.f6262p;
        if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList5 = this.f6263q;
        if (arrayList5 != null && arrayList5.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList6 = this.f6264r;
        if (arrayList6 != null) {
            int size2 = arrayList6.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (this.f6264r.get(i2).isInstance(view)) {
                    return;
                }
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            m21016g(viewGroup.getChildAt(i3), z);
        }
    }

    /* renamed from: x */
    private static C0926a<Animator, C1319d> m21005x() {
        C0926a<Animator, C1319d> c0926a = f6239c.get();
        if (c0926a == null) {
            C0926a<Animator, C1319d> c0926a2 = new C0926a<>();
            f6239c.set(c0926a2);
            return c0926a2;
        }
        return c0926a;
    }

    /* renamed from: A */
    public List<String> m21035A() {
        return this.f6256j;
    }

    /* renamed from: B */
    public List<Class<?>> m21034B() {
        return this.f6257k;
    }

    /* renamed from: C */
    public List<View> m21033C() {
        return this.f6255i;
    }

    /* renamed from: D */
    public String[] mo21032D() {
        return null;
    }

    /* renamed from: E */
    public C1332s m21031E(View view, boolean z) {
        C1328q c1328q = this.f6267u;
        if (c1328q != null) {
            return c1328q.m21031E(view, z);
        }
        return (z ? this.f6265s : this.f6266t).f6302a.get(view);
    }

    /* renamed from: F */
    public boolean mo21030F(C1332s c1332s, C1332s c1332s2) {
        if (c1332s == null || c1332s2 == null) {
            return false;
        }
        String[] mo21032D = mo21032D();
        if (mo21032D == null) {
            for (String str : c1332s.f6299a.keySet()) {
                if (m21028H(c1332s, c1332s2, str)) {
                }
            }
            return false;
        }
        for (String str2 : mo21032D) {
            if (!m21028H(c1332s, c1332s2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: G */
    public boolean m21029G(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f6258l;
        if (arrayList3 == null || !arrayList3.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList4 = this.f6259m;
            if (arrayList4 != null && arrayList4.contains(view)) {
                return false;
            }
            ArrayList<Class<?>> arrayList5 = this.f6260n;
            if (arrayList5 != null) {
                int size = arrayList5.size();
                for (int i = 0; i < size; i++) {
                    if (this.f6260n.get(i).isInstance(view)) {
                        return false;
                    }
                }
            }
            if (this.f6261o != null && C1150w.m21583J(view) != null && this.f6261o.contains(C1150w.m21583J(view))) {
                return false;
            }
            if ((this.f6254h.size() == 0 && this.f6255i.size() == 0 && (((arrayList = this.f6257k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6256j) == null || arrayList2.isEmpty()))) || this.f6254h.contains(Integer.valueOf(id)) || this.f6255i.contains(view)) {
                return true;
            }
            ArrayList<String> arrayList6 = this.f6256j;
            if (arrayList6 != null && arrayList6.contains(C1150w.m21583J(view))) {
                return true;
            }
            if (this.f6257k != null) {
                for (int i2 = 0; i2 < this.f6257k.size(); i2++) {
                    if (this.f6257k.get(i2).isInstance(view)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: N */
    public void mo20992N(View view) {
        if (!this.f6243D) {
            C0926a<Animator, C1319d> m21005x = m21005x();
            int size = m21005x.size();
            AbstractC1322m0 m21091d = C1285c0.m21091d(view);
            for (int i = size - 1; i >= 0; i--) {
                C1319d m22527m = m21005x.m22527m(i);
                if (m22527m.f6276a != null && m21091d.equals(m22527m.f6279d)) {
                    C1268a.m21114b(m21005x.m22528i(i));
                }
            }
            ArrayList<AbstractC1321f> arrayList = this.f6244G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6244G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC1321f) arrayList2.get(i2)).mo21001b(this);
                }
            }
            this.f6242C = true;
        }
    }

    /* renamed from: O */
    public void m21022O(ViewGroup viewGroup) {
        C1319d c1319d;
        this.f6269w = new ArrayList<>();
        this.f6270x = new ArrayList<>();
        m21023M(this.f6265s, this.f6266t);
        C0926a<Animator, C1319d> m21005x = m21005x();
        int size = m21005x.size();
        AbstractC1322m0 m21091d = C1285c0.m21091d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator m22528i = m21005x.m22528i(i);
            if (m22528i != null && (c1319d = m21005x.get(m22528i)) != null && c1319d.f6276a != null && m21091d.equals(c1319d.f6279d)) {
                C1332s c1332s = c1319d.f6278c;
                View view = c1319d.f6276a;
                C1332s m21031E = m21031E(view, true);
                C1332s m21009t = m21009t(view, true);
                if (m21031E == null && m21009t == null) {
                    m21009t = this.f6266t.f6302a.get(view);
                }
                if (!(m21031E == null && m21009t == null) && c1319d.f6280e.mo21030F(c1332s, m21009t)) {
                    if (m22528i.isRunning() || m22528i.isStarted()) {
                        m22528i.cancel();
                    } else {
                        m21005x.remove(m22528i);
                    }
                }
            }
        }
        mo20969o(viewGroup, this.f6265s, this.f6266t, this.f6269w, this.f6270x);
        mo20988Y();
    }

    /* renamed from: P */
    public AbstractC1315m mo20991P(AbstractC1321f abstractC1321f) {
        ArrayList<AbstractC1321f> arrayList = this.f6244G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(abstractC1321f);
        if (this.f6244G.size() == 0) {
            this.f6244G = null;
        }
        return this;
    }

    /* renamed from: Q */
    public AbstractC1315m mo20990Q(View view) {
        this.f6255i.remove(view);
        return this;
    }

    /* renamed from: R */
    public void mo20989R(View view) {
        if (this.f6242C) {
            if (!this.f6243D) {
                C0926a<Animator, C1319d> m21005x = m21005x();
                int size = m21005x.size();
                AbstractC1322m0 m21091d = C1285c0.m21091d(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1319d m22527m = m21005x.m22527m(i);
                    if (m22527m.f6276a != null && m21091d.equals(m22527m.f6279d)) {
                        C1268a.m21113c(m21005x.m22528i(i));
                    }
                }
                ArrayList<AbstractC1321f> arrayList = this.f6244G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f6244G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC1321f) arrayList2.get(i2)).mo20999e(this);
                    }
                }
            }
            this.f6242C = false;
        }
    }

    /* renamed from: Y */
    public void mo20988Y() {
        m21017f0();
        C0926a<Animator, C1319d> m21005x = m21005x();
        Iterator<Animator> it = this.f6245H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (m21005x.containsKey(next)) {
                m21017f0();
                m21021X(next, m21005x);
            }
        }
        this.f6245H.clear();
        m21013p();
    }

    /* renamed from: Z */
    public AbstractC1315m mo20987Z(long j) {
        this.f6252f = j;
        return this;
    }

    /* renamed from: a */
    public AbstractC1315m mo20986a(AbstractC1321f abstractC1321f) {
        if (this.f6244G == null) {
            this.f6244G = new ArrayList<>();
        }
        this.f6244G.add(abstractC1321f);
        return this;
    }

    /* renamed from: a0 */
    public void mo20985a0(AbstractC1320e abstractC1320e) {
        this.f6247J = abstractC1320e;
    }

    /* renamed from: b */
    public AbstractC1315m mo20984b(View view) {
        this.f6255i.add(view);
        return this;
    }

    /* renamed from: b0 */
    public AbstractC1315m mo20983b0(TimeInterpolator timeInterpolator) {
        this.f6253g = timeInterpolator;
        return this;
    }

    /* renamed from: c0 */
    public void mo20982c0(AbstractC1300g abstractC1300g) {
        if (abstractC1300g == null) {
            abstractC1300g = f6238b;
        }
        this.f6249L = abstractC1300g;
    }

    public void cancel() {
        for (int size = this.f6240A.size() - 1; size >= 0; size--) {
            this.f6240A.get(size).cancel();
        }
        ArrayList<AbstractC1321f> arrayList = this.f6244G;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f6244G.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((AbstractC1321f) arrayList2.get(i)).mo21000d(this);
        }
    }

    /* renamed from: d0 */
    public void mo20981d0(AbstractC1327p abstractC1327p) {
    }

    /* renamed from: e */
    protected void m21018e(Animator animator) {
        if (animator == null) {
            m21013p();
            return;
        }
        if (m21012q() >= 0) {
            animator.setDuration(m21012q());
        }
        if (m21004y() >= 0) {
            animator.setStartDelay(m21004y() + animator.getStartDelay());
        }
        if (m21010s() != null) {
            animator.setInterpolator(m21010s());
        }
        animator.addListener(new C1318c());
        animator.start();
    }

    /* renamed from: e0 */
    public AbstractC1315m mo20980e0(long j) {
        this.f6251e = j;
        return this;
    }

    /* renamed from: f */
    public abstract void mo9315f(C1332s c1332s);

    /* renamed from: f0 */
    public void m21017f0() {
        if (this.f6241B == 0) {
            ArrayList<AbstractC1321f> arrayList = this.f6244G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6244G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1321f) arrayList2.get(i)).mo20962a(this);
                }
            }
            this.f6243D = false;
        }
        this.f6241B++;
    }

    /* renamed from: g0 */
    public String mo20979g0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f6252f != -1) {
            str2 = str2 + "dur(" + this.f6252f + ") ";
        }
        if (this.f6251e != -1) {
            str2 = str2 + "dly(" + this.f6251e + ") ";
        }
        if (this.f6253g != null) {
            str2 = str2 + "interp(" + this.f6253g + ") ";
        }
        if (this.f6254h.size() > 0 || this.f6255i.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.f6254h.size() > 0) {
                for (int i = 0; i < this.f6254h.size(); i++) {
                    if (i > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6254h.get(i);
                }
            }
            if (this.f6255i.size() > 0) {
                for (int i2 = 0; i2 < this.f6255i.size(); i2++) {
                    if (i2 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6255i.get(i2);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    /* renamed from: h */
    public void mo20978h(C1332s c1332s) {
        if (this.f6246I == null || c1332s.f6299a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* renamed from: i */
    public abstract void mo9313i(C1332s c1332s);

    /* renamed from: j */
    public void m21015j(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C0926a<String, String> c0926a;
        m21014k(z);
        if ((this.f6254h.size() > 0 || this.f6255i.size() > 0) && (((arrayList = this.f6256j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6257k) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f6254h.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f6254h.get(i).intValue());
                if (findViewById != null) {
                    C1332s c1332s = new C1332s(findViewById);
                    if (z) {
                        mo9313i(c1332s);
                    } else {
                        mo9315f(c1332s);
                    }
                    c1332s.f6301c.add(this);
                    mo20978h(c1332s);
                    m21019d(z ? this.f6265s : this.f6266t, findViewById, c1332s);
                }
            }
            for (int i2 = 0; i2 < this.f6255i.size(); i2++) {
                View view = this.f6255i.get(i2);
                C1332s c1332s2 = new C1332s(view);
                if (z) {
                    mo9313i(c1332s2);
                } else {
                    mo9315f(c1332s2);
                }
                c1332s2.f6301c.add(this);
                mo20978h(c1332s2);
                m21019d(z ? this.f6265s : this.f6266t, view, c1332s2);
            }
        } else {
            m21016g(viewGroup, z);
        }
        if (z || (c0926a = this.f6248K) == null) {
            return;
        }
        int size = c0926a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.f6265s.f6305d.remove(this.f6248K.m22528i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.f6265s.f6305d.put(this.f6248K.m22527m(i4), view2);
            }
        }
    }

    /* renamed from: k */
    public void m21014k(boolean z) {
        C1333t c1333t;
        if (z) {
            this.f6265s.f6302a.clear();
            this.f6265s.f6303b.clear();
            c1333t = this.f6265s;
        } else {
            this.f6266t.f6302a.clear();
            this.f6266t.f6303b.clear();
            c1333t = this.f6266t;
        }
        c1333t.f6304c.m22575b();
    }

    @Override // 
    /* renamed from: m */
    public AbstractC1315m clone() {
        try {
            AbstractC1315m abstractC1315m = (AbstractC1315m) super.clone();
            abstractC1315m.f6245H = new ArrayList<>();
            abstractC1315m.f6265s = new C1333t();
            abstractC1315m.f6266t = new C1333t();
            abstractC1315m.f6269w = null;
            abstractC1315m.f6270x = null;
            return abstractC1315m;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: n */
    public Animator mo9312n(ViewGroup viewGroup, C1332s c1332s, C1332s c1332s2) {
        return null;
    }

    /* renamed from: o */
    public void mo20969o(ViewGroup viewGroup, C1333t c1333t, C1333t c1333t2, ArrayList<C1332s> arrayList, ArrayList<C1332s> arrayList2) {
        int i;
        View view;
        Animator animator;
        C1332s c1332s;
        Animator animator2;
        C1332s c1332s2;
        C0926a<Animator, C1319d> m21005x = m21005x();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C1332s c1332s3 = arrayList.get(i2);
            C1332s c1332s4 = arrayList2.get(i2);
            if (c1332s3 != null && !c1332s3.f6301c.contains(this)) {
                c1332s3 = null;
            }
            if (c1332s4 != null && !c1332s4.f6301c.contains(this)) {
                c1332s4 = null;
            }
            if (c1332s3 != null || c1332s4 != null) {
                if (c1332s3 == null || c1332s4 == null || mo21030F(c1332s3, c1332s4)) {
                    Animator mo9312n = mo9312n(viewGroup, c1332s3, c1332s4);
                    if (mo9312n != null) {
                        if (c1332s4 != null) {
                            View view2 = c1332s4.f6300b;
                            String[] mo21032D = mo21032D();
                            if (mo21032D != null && mo21032D.length > 0) {
                                c1332s2 = new C1332s(view2);
                                C1332s c1332s5 = c1333t2.f6302a.get(view2);
                                if (c1332s5 != null) {
                                    int i3 = 0;
                                    while (i3 < mo21032D.length) {
                                        c1332s2.f6299a.put(mo21032D[i3], c1332s5.f6299a.get(mo21032D[i3]));
                                        i3++;
                                        mo9312n = mo9312n;
                                        size = size;
                                        c1332s5 = c1332s5;
                                    }
                                }
                                Animator animator3 = mo9312n;
                                i = size;
                                int size2 = m21005x.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        animator2 = animator3;
                                        break;
                                    }
                                    C1319d c1319d = m21005x.get(m21005x.m22528i(i4));
                                    if (c1319d.f6278c != null && c1319d.f6276a == view2 && c1319d.f6277b.equals(m21008u()) && c1319d.f6278c.equals(c1332s2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                i = size;
                                animator2 = mo9312n;
                                c1332s2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            c1332s = c1332s2;
                        } else {
                            i = size;
                            view = c1332s3.f6300b;
                            animator = mo9312n;
                            c1332s = null;
                        }
                        if (animator == null) {
                            continue;
                        } else if (this.f6246I != null) {
                            throw null;
                        } else {
                            m21005x.put(animator, new C1319d(view, m21008u(), this, C1285c0.m21091d(viewGroup), c1332s));
                            this.f6245H.add(animator);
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
                Animator animator4 = this.f6245H.get(sparseIntArray.keyAt(i5));
                animator4.setStartDelay((sparseIntArray.valueAt(i5) - Long.MAX_VALUE) + animator4.getStartDelay());
            }
        }
    }

    /* renamed from: p */
    public void m21013p() {
        int i = this.f6241B - 1;
        this.f6241B = i;
        if (i == 0) {
            ArrayList<AbstractC1321f> arrayList = this.f6244G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6244G.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((AbstractC1321f) arrayList2.get(i2)).mo20961c(this);
                }
            }
            for (int i3 = 0; i3 < this.f6265s.f6304c.m22565m(); i3++) {
                View m22564n = this.f6265s.f6304c.m22564n(i3);
                if (m22564n != null) {
                    C1150w.m21509x0(m22564n, false);
                }
            }
            for (int i4 = 0; i4 < this.f6266t.f6304c.m22565m(); i4++) {
                View m22564n2 = this.f6266t.f6304c.m22564n(i4);
                if (m22564n2 != null) {
                    C1150w.m21509x0(m22564n2, false);
                }
            }
            this.f6243D = true;
        }
    }

    /* renamed from: q */
    public long m21012q() {
        return this.f6252f;
    }

    /* renamed from: r */
    public AbstractC1320e m21011r() {
        return this.f6247J;
    }

    /* renamed from: s */
    public TimeInterpolator m21010s() {
        return this.f6253g;
    }

    /* renamed from: t */
    public C1332s m21009t(View view, boolean z) {
        C1328q c1328q = this.f6267u;
        if (c1328q != null) {
            return c1328q.m21009t(view, z);
        }
        ArrayList<C1332s> arrayList = z ? this.f6269w : this.f6270x;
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
            C1332s c1332s = arrayList.get(i2);
            if (c1332s == null) {
                return null;
            }
            if (c1332s.f6300b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f6270x : this.f6269w).get(i);
    }

    public String toString() {
        return mo20979g0("");
    }

    /* renamed from: u */
    public String m21008u() {
        return this.f6250d;
    }

    /* renamed from: v */
    public AbstractC1300g m21007v() {
        return this.f6249L;
    }

    /* renamed from: w */
    public AbstractC1327p m21006w() {
        return this.f6246I;
    }

    /* renamed from: y */
    public long m21004y() {
        return this.f6251e;
    }

    /* renamed from: z */
    public List<Integer> m21003z() {
        return this.f6254h;
    }
}
