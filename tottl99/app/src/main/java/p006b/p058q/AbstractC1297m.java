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
import p006b.p020d.C0908a;
import p006b.p020d.C0913d;
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.m */
/* loaded from: classes.dex */
public abstract class AbstractC1297m implements Cloneable {

    /* renamed from: a */
    private static final int[] f6231a = {2, 1, 3, 4};

    /* renamed from: b */
    private static final AbstractC1282g f6232b = new C1298a();

    /* renamed from: c */
    private static ThreadLocal<C0908a<Animator, C1301d>> f6233c = new ThreadLocal<>();

    /* renamed from: I */
    AbstractC1309p f6240I;

    /* renamed from: J */
    private AbstractC1302e f6241J;

    /* renamed from: K */
    private C0908a<String, String> f6242K;

    /* renamed from: w */
    private ArrayList<C1314s> f6263w;

    /* renamed from: x */
    private ArrayList<C1314s> f6264x;

    /* renamed from: d */
    private String f6244d = getClass().getName();

    /* renamed from: e */
    private long f6245e = -1;

    /* renamed from: f */
    long f6246f = -1;

    /* renamed from: g */
    private TimeInterpolator f6247g = null;

    /* renamed from: h */
    ArrayList<Integer> f6248h = new ArrayList<>();

    /* renamed from: i */
    ArrayList<View> f6249i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<String> f6250j = null;

    /* renamed from: k */
    private ArrayList<Class<?>> f6251k = null;

    /* renamed from: l */
    private ArrayList<Integer> f6252l = null;

    /* renamed from: m */
    private ArrayList<View> f6253m = null;

    /* renamed from: n */
    private ArrayList<Class<?>> f6254n = null;

    /* renamed from: o */
    private ArrayList<String> f6255o = null;

    /* renamed from: p */
    private ArrayList<Integer> f6256p = null;

    /* renamed from: q */
    private ArrayList<View> f6257q = null;

    /* renamed from: r */
    private ArrayList<Class<?>> f6258r = null;

    /* renamed from: s */
    private C1315t f6259s = new C1315t();

    /* renamed from: t */
    private C1315t f6260t = new C1315t();

    /* renamed from: u */
    C1310q f6261u = null;

    /* renamed from: v */
    private int[] f6262v = f6231a;

    /* renamed from: y */
    private ViewGroup f6265y = null;

    /* renamed from: z */
    boolean f6266z = false;

    /* renamed from: A */
    ArrayList<Animator> f6234A = new ArrayList<>();

    /* renamed from: B */
    private int f6235B = 0;

    /* renamed from: C */
    private boolean f6236C = false;

    /* renamed from: D */
    private boolean f6237D = false;

    /* renamed from: G */
    private ArrayList<AbstractC1303f> f6238G = null;

    /* renamed from: H */
    private ArrayList<Animator> f6239H = new ArrayList<>();

    /* renamed from: L */
    private AbstractC1282g f6243L = f6232b;

    /* renamed from: b.q.m$a */
    /* loaded from: classes.dex */
    static class C1298a extends AbstractC1282g {
        C1298a() {
        }

        @Override // p006b.p058q.AbstractC1282g
        /* renamed from: a */
        public Path mo6427a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* renamed from: b.q.m$b */
    /* loaded from: classes.dex */
    public class C1299b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0908a f6267a;

        C1299b(C0908a c0908a) {
            AbstractC1297m.this = r1;
            this.f6267a = c0908a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6267a.remove(animator);
            AbstractC1297m.this.f6234A.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1297m.this.f6234A.add(animator);
        }
    }

    /* renamed from: b.q.m$c */
    /* loaded from: classes.dex */
    public class C1300c extends AnimatorListenerAdapter {
        C1300c() {
            AbstractC1297m.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1297m.this.mo6477p();
            animator.removeListener(this);
        }
    }

    /* renamed from: b.q.m$d */
    /* loaded from: classes.dex */
    public static class C1301d {

        /* renamed from: a */
        View f6270a;

        /* renamed from: b */
        String f6271b;

        /* renamed from: c */
        C1314s f6272c;

        /* renamed from: d */
        AbstractC1304m0 f6273d;

        /* renamed from: e */
        AbstractC1297m f6274e;

        C1301d(View view, String str, AbstractC1297m abstractC1297m, AbstractC1304m0 abstractC1304m0, C1314s c1314s) {
            this.f6270a = view;
            this.f6271b = str;
            this.f6272c = c1314s;
            this.f6273d = abstractC1304m0;
            this.f6274e = abstractC1297m;
        }
    }

    /* renamed from: b.q.m$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1302e {
    }

    /* renamed from: b.q.m$f */
    /* loaded from: classes.dex */
    public interface AbstractC1303f {
        /* renamed from: a */
        void mo6423a(AbstractC1297m abstractC1297m);

        /* renamed from: b */
        void mo6401b(AbstractC1297m abstractC1297m);

        /* renamed from: c */
        void mo6402c(AbstractC1297m abstractC1297m);

        /* renamed from: d */
        void mo6403d(AbstractC1297m abstractC1297m);

        /* renamed from: e */
        void mo6404e(AbstractC1297m abstractC1297m);
    }

    /* renamed from: H */
    private static boolean m6953H(C1314s c1314s, C1314s c1314s2, String str) {
        Object obj = c1314s.f6293a.get(str);
        Object obj2 = c1314s2.f6293a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj != null && obj2 != null) {
            return true ^ obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: I */
    private void m6954I(C0908a<View, C1314s> c0908a, C0908a<View, C1314s> c0908a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && mo6452G(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && mo6452G(view)) {
                C1314s c1314s = c0908a.get(valueAt);
                C1314s c1314s2 = c0908a2.get(view);
                if (c1314s != null && c1314s2 != null) {
                    this.f6263w.add(c1314s);
                    this.f6264x.add(c1314s2);
                    c0908a.remove(valueAt);
                    c0908a2.remove(view);
                }
            }
        }
    }

    /* renamed from: J */
    private void m6955J(C0908a<View, C1314s> c0908a, C0908a<View, C1314s> c0908a2) {
        C1314s remove;
        for (int size = c0908a.size() - 1; size >= 0; size--) {
            View mo5384i = c0908a.mo5384i(size);
            if (mo5384i != null && mo6452G(mo5384i) && (remove = c0908a2.remove(mo5384i)) != null && mo6452G(remove.f6294b)) {
                this.f6263w.add(c0908a.mo5387k(size));
                this.f6264x.add(remove);
            }
        }
    }

    /* renamed from: K */
    private void m6956K(C0908a<View, C1314s> c0908a, C0908a<View, C1314s> c0908a2, C0913d<View> c0913d, C0913d<View> c0913d2) {
        View mo5293e;
        int mo5300m = c0913d.mo5300m();
        for (int i = 0; i < mo5300m; i++) {
            View mo5301n = c0913d.mo5301n(i);
            if (mo5301n != null && mo6452G(mo5301n) && (mo5293e = c0913d2.mo5293e(c0913d.mo5296h(i))) != null && mo6452G(mo5293e)) {
                C1314s c1314s = c0908a.get(mo5301n);
                C1314s c1314s2 = c0908a2.get(mo5293e);
                if (c1314s != null && c1314s2 != null) {
                    this.f6263w.add(c1314s);
                    this.f6264x.add(c1314s2);
                    c0908a.remove(mo5301n);
                    c0908a2.remove(mo5293e);
                }
            }
        }
    }

    /* renamed from: L */
    private void m6957L(C0908a<View, C1314s> c0908a, C0908a<View, C1314s> c0908a2, C0908a<String, View> c0908a3, C0908a<String, View> c0908a4) {
        View view;
        int size = c0908a3.size();
        for (int i = 0; i < size; i++) {
            View mo5389m = c0908a3.mo5389m(i);
            if (mo5389m != null && mo6452G(mo5389m) && (view = c0908a4.get(c0908a3.mo5384i(i))) != null && mo6452G(view)) {
                C1314s c1314s = c0908a.get(mo5389m);
                C1314s c1314s2 = c0908a2.get(view);
                if (c1314s != null && c1314s2 != null) {
                    this.f6263w.add(c1314s);
                    this.f6264x.add(c1314s2);
                    c0908a.remove(mo5389m);
                    c0908a2.remove(view);
                }
            }
        }
    }

    /* renamed from: M */
    private void m6958M(C1315t c1315t, C1315t c1315t2) {
        C0908a<View, C1314s> c0908a = new C0908a<>(c1315t.f6296a);
        C0908a<View, C1314s> c0908a2 = new C0908a<>(c1315t2.f6296a);
        int i = 0;
        while (true) {
            int[] iArr = this.f6262v;
            if (i >= iArr.length) {
                m6960c(c0908a, c0908a2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m6955J(c0908a, c0908a2);
            } else if (i2 == 2) {
                m6957L(c0908a, c0908a2, c1315t.f6299d, c1315t2.f6299d);
            } else if (i2 == 3) {
                m6954I(c0908a, c0908a2, c1315t.f6297b, c1315t2.f6297b);
            } else if (i2 == 4) {
                m6956K(c0908a, c0908a2, c1315t.f6298c, c1315t2.f6298c);
            }
            i++;
        }
    }

    /* renamed from: X */
    private void m6959X(Animator animator, C0908a<Animator, C1301d> c0908a) {
        if (animator != null) {
            animator.addListener(new C1299b(c0908a));
            mo6468e(animator);
        }
    }

    /* renamed from: c */
    private void m6960c(C0908a<View, C1314s> c0908a, C0908a<View, C1314s> c0908a2) {
        for (int i = 0; i < c0908a.size(); i++) {
            C1314s mo5389m = c0908a.mo5389m(i);
            if (mo6452G(mo5389m.f6294b)) {
                this.f6263w.add(mo5389m);
                this.f6264x.add(null);
            }
        }
        for (int i2 = 0; i2 < c0908a2.size(); i2++) {
            C1314s mo5389m2 = c0908a2.mo5389m(i2);
            if (mo6452G(mo5389m2.f6294b)) {
                this.f6264x.add(mo5389m2);
                this.f6263w.add(null);
            }
        }
    }

    /* renamed from: d */
    private static void m6961d(C1315t c1315t, View view, C1314s c1314s) {
        c1315t.f6296a.put(view, c1314s);
        int id = view.getId();
        if (id >= 0) {
            if (c1315t.f6297b.indexOfKey(id) >= 0) {
                c1315t.f6297b.put(id, null);
            } else {
                c1315t.f6297b.put(id, view);
            }
        }
        String m6265J = C1132w.m6265J(view);
        if (m6265J != null) {
            if (c1315t.f6299d.containsKey(m6265J)) {
                c1315t.f6299d.put(m6265J, null);
            } else {
                c1315t.f6299d.put(m6265J, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (!listView.getAdapter().hasStableIds()) {
                return;
            }
            long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
            if (c1315t.f6298c.mo5295g(itemIdAtPosition) < 0) {
                C1132w.m6339x0(view, true);
                c1315t.f6298c.mo5297i(itemIdAtPosition, view);
                return;
            }
            View mo5293e = c1315t.f6298c.mo5293e(itemIdAtPosition);
            if (mo5293e == null) {
                return;
            }
            C1132w.m6339x0(mo5293e, false);
            c1315t.f6298c.mo5297i(itemIdAtPosition, null);
        }
    }

    /* renamed from: g */
    private void m6962g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f6252l;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList2 = this.f6253m;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList3 = this.f6254n;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (this.f6254n.get(i).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            C1314s c1314s = new C1314s(view);
            if (z) {
                mo6372i(c1314s);
            } else {
                mo6371f(c1314s);
            }
            c1314s.f6295c.add(this);
            mo6472h(c1314s);
            m6961d(z ? this.f6259s : this.f6260t, view, c1314s);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ArrayList<Integer> arrayList4 = this.f6256p;
        if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList5 = this.f6257q;
        if (arrayList5 != null && arrayList5.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList6 = this.f6258r;
        if (arrayList6 != null) {
            int size2 = arrayList6.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (this.f6258r.get(i2).isInstance(view)) {
                    return;
                }
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            m6962g(viewGroup.getChildAt(i3), z);
        }
    }

    /* renamed from: x */
    private static C0908a<Animator, C1301d> m6963x() {
        C0908a<Animator, C1301d> c0908a = f6233c.get();
        if (c0908a == null) {
            C0908a<Animator, C1301d> c0908a2 = new C0908a<>();
            f6233c.set(c0908a2);
            return c0908a2;
        }
        return c0908a;
    }

    /* renamed from: A */
    public List<String> mo6448A() {
        return this.f6250j;
    }

    /* renamed from: B */
    public List<Class<?>> mo6449B() {
        return this.f6251k;
    }

    /* renamed from: C */
    public List<View> mo6450C() {
        return this.f6249i;
    }

    /* renamed from: D */
    public String[] mo6370D() {
        return null;
    }

    /* renamed from: E */
    public C1314s mo6451E(View view, boolean z) {
        C1310q c1310q = this.f6261u;
        if (c1310q != null) {
            return c1310q.mo6451E(view, z);
        }
        return (z ? this.f6259s : this.f6260t).f6296a.get(view);
    }

    /* renamed from: F */
    public boolean mo6433F(C1314s c1314s, C1314s c1314s2) {
        if (c1314s == null || c1314s2 == null) {
            return false;
        }
        String[] mo6370D = mo6370D();
        if (mo6370D == null) {
            for (String str : c1314s.f6293a.keySet()) {
                if (m6953H(c1314s, c1314s2, str)) {
                }
            }
            return false;
        }
        for (String str2 : mo6370D) {
            if (!m6953H(c1314s, c1314s2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: G */
    public boolean mo6452G(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f6252l;
        if (arrayList3 == null || !arrayList3.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList4 = this.f6253m;
            if (arrayList4 != null && arrayList4.contains(view)) {
                return false;
            }
            ArrayList<Class<?>> arrayList5 = this.f6254n;
            if (arrayList5 != null) {
                int size = arrayList5.size();
                for (int i = 0; i < size; i++) {
                    if (this.f6254n.get(i).isInstance(view)) {
                        return false;
                    }
                }
            }
            if (this.f6255o != null && C1132w.m6265J(view) != null && this.f6255o.contains(C1132w.m6265J(view))) {
                return false;
            }
            if ((this.f6248h.size() == 0 && this.f6249i.size() == 0 && (((arrayList = this.f6251k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6250j) == null || arrayList2.isEmpty()))) || this.f6248h.contains(Integer.valueOf(id)) || this.f6249i.contains(view)) {
                return true;
            }
            ArrayList<String> arrayList6 = this.f6250j;
            if (arrayList6 != null && arrayList6.contains(C1132w.m6265J(view))) {
                return true;
            }
            if (this.f6251k != null) {
                for (int i2 = 0; i2 < this.f6251k.size(); i2++) {
                    if (this.f6251k.get(i2).isInstance(view)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: N */
    public void mo6453N(View view) {
        if (!this.f6237D) {
            C0908a<Animator, C1301d> m6963x = m6963x();
            int size = m6963x.size();
            AbstractC1304m0 m6858d = C1267c0.m6858d(view);
            for (int i = size - 1; i >= 0; i--) {
                C1301d mo5389m = m6963x.mo5389m(i);
                if (mo5389m.f6270a != null && m6858d.equals(mo5389m.f6273d)) {
                    C1250a.m6823b(m6963x.mo5384i(i));
                }
            }
            ArrayList<AbstractC1303f> arrayList = this.f6238G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6238G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC1303f) arrayList2.get(i2)).mo6401b(this);
                }
            }
            this.f6236C = true;
        }
    }

    /* renamed from: O */
    public void mo6454O(ViewGroup viewGroup) {
        C1301d c1301d;
        this.f6263w = new ArrayList<>();
        this.f6264x = new ArrayList<>();
        m6958M(this.f6259s, this.f6260t);
        C0908a<Animator, C1301d> m6963x = m6963x();
        int size = m6963x.size();
        AbstractC1304m0 m6858d = C1267c0.m6858d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator mo5384i = m6963x.mo5384i(i);
            if (mo5384i != null && (c1301d = m6963x.get(mo5384i)) != null && c1301d.f6270a != null && m6858d.equals(c1301d.f6273d)) {
                C1314s c1314s = c1301d.f6272c;
                View view = c1301d.f6270a;
                C1314s mo6451E = mo6451E(view, true);
                C1314s mo6481t = mo6481t(view, true);
                if (mo6451E == null && mo6481t == null) {
                    mo6481t = this.f6260t.f6296a.get(view);
                }
                if (!(mo6451E == null && mo6481t == null) && c1301d.f6274e.mo6433F(c1314s, mo6481t)) {
                    if (mo5384i.isRunning() || mo5384i.isStarted()) {
                        mo5384i.cancel();
                    } else {
                        m6963x.remove(mo5384i);
                    }
                }
            }
        }
        mo6476o(viewGroup, this.f6259s, this.f6260t, this.f6263w, this.f6264x);
        mo6458Y();
    }

    /* renamed from: P */
    public AbstractC1297m mo6455P(AbstractC1303f abstractC1303f) {
        ArrayList<AbstractC1303f> arrayList = this.f6238G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(abstractC1303f);
        if (this.f6238G.size() == 0) {
            this.f6238G = null;
        }
        return this;
    }

    /* renamed from: Q */
    public AbstractC1297m mo6456Q(View view) {
        this.f6249i.remove(view);
        return this;
    }

    /* renamed from: R */
    public void mo6457R(View view) {
        if (this.f6236C) {
            if (!this.f6237D) {
                C0908a<Animator, C1301d> m6963x = m6963x();
                int size = m6963x.size();
                AbstractC1304m0 m6858d = C1267c0.m6858d(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1301d mo5389m = m6963x.mo5389m(i);
                    if (mo5389m.f6270a != null && m6858d.equals(mo5389m.f6273d)) {
                        C1250a.m6824c(m6963x.mo5384i(i));
                    }
                }
                ArrayList<AbstractC1303f> arrayList = this.f6238G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f6238G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC1303f) arrayList2.get(i2)).mo6404e(this);
                    }
                }
            }
            this.f6236C = false;
        }
    }

    /* renamed from: Y */
    public void mo6458Y() {
        mo6470f0();
        C0908a<Animator, C1301d> m6963x = m6963x();
        Iterator<Animator> it = this.f6239H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (m6963x.containsKey(next)) {
                mo6470f0();
                m6959X(next, m6963x);
            }
        }
        this.f6239H.clear();
        mo6477p();
    }

    /* renamed from: Z */
    public AbstractC1297m mo6459Z(long j) {
        this.f6246f = j;
        return this;
    }

    /* renamed from: a */
    public AbstractC1297m mo6460a(AbstractC1303f abstractC1303f) {
        if (this.f6238G == null) {
            this.f6238G = new ArrayList<>();
        }
        this.f6238G.add(abstractC1303f);
        return this;
    }

    /* renamed from: a0 */
    public void mo6461a0(AbstractC1302e abstractC1302e) {
        this.f6241J = abstractC1302e;
    }

    /* renamed from: b */
    public AbstractC1297m mo6462b(View view) {
        this.f6249i.add(view);
        return this;
    }

    /* renamed from: b0 */
    public AbstractC1297m mo6463b0(TimeInterpolator timeInterpolator) {
        this.f6247g = timeInterpolator;
        return this;
    }

    /* renamed from: c0 */
    public void mo6464c0(AbstractC1282g abstractC1282g) {
        if (abstractC1282g == null) {
            abstractC1282g = f6232b;
        }
        this.f6243L = abstractC1282g;
    }

    public void cancel() {
        for (int size = this.f6234A.size() - 1; size >= 0; size--) {
            this.f6234A.get(size).cancel();
        }
        ArrayList<AbstractC1303f> arrayList = this.f6238G;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f6238G.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((AbstractC1303f) arrayList2.get(i)).mo6403d(this);
        }
    }

    /* renamed from: d0 */
    public void mo6467d0(AbstractC1309p abstractC1309p) {
    }

    /* renamed from: e */
    protected void mo6468e(Animator animator) {
        if (animator == null) {
            mo6477p();
            return;
        }
        if (mo6478q() >= 0) {
            animator.setDuration(mo6478q());
        }
        if (mo6486y() >= 0) {
            animator.setStartDelay(mo6486y() + animator.getStartDelay());
        }
        if (mo6480s() != null) {
            animator.setInterpolator(mo6480s());
        }
        animator.addListener(new C1300c());
        animator.start();
    }

    /* renamed from: e0 */
    public AbstractC1297m mo6469e0(long j) {
        this.f6245e = j;
        return this;
    }

    /* renamed from: f */
    public abstract void mo6371f(C1314s c1314s);

    /* renamed from: f0 */
    public void mo6470f0() {
        if (this.f6235B == 0) {
            ArrayList<AbstractC1303f> arrayList = this.f6238G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6238G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1303f) arrayList2.get(i)).mo6423a(this);
                }
            }
            this.f6237D = false;
        }
        this.f6235B++;
    }

    /* renamed from: g0 */
    public String mo6471g0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f6246f != -1) {
            str2 = str2 + "dur(" + this.f6246f + ") ";
        }
        if (this.f6245e != -1) {
            str2 = str2 + "dly(" + this.f6245e + ") ";
        }
        if (this.f6247g != null) {
            str2 = str2 + "interp(" + this.f6247g + ") ";
        }
        if (this.f6248h.size() > 0 || this.f6249i.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.f6248h.size() > 0) {
                for (int i = 0; i < this.f6248h.size(); i++) {
                    if (i > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6248h.get(i);
                }
            }
            if (this.f6249i.size() > 0) {
                for (int i2 = 0; i2 < this.f6249i.size(); i2++) {
                    if (i2 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f6249i.get(i2);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    /* renamed from: h */
    public void mo6472h(C1314s c1314s) {
        if (this.f6240I == null || c1314s.f6293a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* renamed from: i */
    public abstract void mo6372i(C1314s c1314s);

    /* renamed from: j */
    public void mo6473j(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C0908a<String, String> c0908a;
        mo6474k(z);
        if ((this.f6248h.size() > 0 || this.f6249i.size() > 0) && (((arrayList = this.f6250j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6251k) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f6248h.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f6248h.get(i).intValue());
                if (findViewById != null) {
                    C1314s c1314s = new C1314s(findViewById);
                    if (z) {
                        mo6372i(c1314s);
                    } else {
                        mo6371f(c1314s);
                    }
                    c1314s.f6295c.add(this);
                    mo6472h(c1314s);
                    m6961d(z ? this.f6259s : this.f6260t, findViewById, c1314s);
                }
            }
            for (int i2 = 0; i2 < this.f6249i.size(); i2++) {
                View view = this.f6249i.get(i2);
                C1314s c1314s2 = new C1314s(view);
                if (z) {
                    mo6372i(c1314s2);
                } else {
                    mo6371f(c1314s2);
                }
                c1314s2.f6295c.add(this);
                mo6472h(c1314s2);
                m6961d(z ? this.f6259s : this.f6260t, view, c1314s2);
            }
        } else {
            m6962g(viewGroup, z);
        }
        if (z || (c0908a = this.f6242K) == null) {
            return;
        }
        int size = c0908a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.f6259s.f6299d.remove(this.f6242K.mo5384i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.f6259s.f6299d.put(this.f6242K.mo5389m(i4), view2);
            }
        }
    }

    /* renamed from: k */
    public void mo6474k(boolean z) {
        C1315t c1315t;
        if (z) {
            this.f6259s.f6296a.clear();
            this.f6259s.f6297b.clear();
            c1315t = this.f6259s;
        } else {
            this.f6260t.f6296a.clear();
            this.f6260t.f6297b.clear();
            c1315t = this.f6260t;
        }
        c1315t.f6298c.mo5290b();
    }

    @Override // 
    /* renamed from: m */
    public AbstractC1297m clone() {
        try {
            AbstractC1297m abstractC1297m = (AbstractC1297m) super.clone();
            abstractC1297m.f6239H = new ArrayList<>();
            abstractC1297m.f6259s = new C1315t();
            abstractC1297m.f6260t = new C1315t();
            abstractC1297m.f6263w = null;
            abstractC1297m.f6264x = null;
            return abstractC1297m;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: n */
    public Animator mo6373n(ViewGroup viewGroup, C1314s c1314s, C1314s c1314s2) {
        return null;
    }

    /* renamed from: o */
    public void mo6476o(ViewGroup viewGroup, C1315t c1315t, C1315t c1315t2, ArrayList<C1314s> arrayList, ArrayList<C1314s> arrayList2) {
        int i;
        View view;
        Animator animator;
        C1314s c1314s;
        Animator animator2;
        C1314s c1314s2;
        C0908a<Animator, C1301d> m6963x = m6963x();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C1314s c1314s3 = arrayList.get(i2);
            C1314s c1314s4 = arrayList2.get(i2);
            if (c1314s3 != null && !c1314s3.f6295c.contains(this)) {
                c1314s3 = null;
            }
            if (c1314s4 != null && !c1314s4.f6295c.contains(this)) {
                c1314s4 = null;
            }
            if (c1314s3 != null || c1314s4 != null) {
                if (c1314s3 == null || c1314s4 == null || mo6433F(c1314s3, c1314s4)) {
                    Animator mo6373n = mo6373n(viewGroup, c1314s3, c1314s4);
                    if (mo6373n != null) {
                        if (c1314s4 != null) {
                            View view2 = c1314s4.f6294b;
                            String[] mo6370D = mo6370D();
                            if (mo6370D != null && mo6370D.length > 0) {
                                c1314s2 = new C1314s(view2);
                                C1314s c1314s5 = c1315t2.f6296a.get(view2);
                                if (c1314s5 != null) {
                                    int i3 = 0;
                                    while (i3 < mo6370D.length) {
                                        c1314s2.f6293a.put(mo6370D[i3], c1314s5.f6293a.get(mo6370D[i3]));
                                        i3++;
                                        mo6373n = mo6373n;
                                        size = size;
                                        c1314s5 = c1314s5;
                                    }
                                }
                                Animator animator3 = mo6373n;
                                i = size;
                                int size2 = m6963x.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        animator2 = animator3;
                                        break;
                                    }
                                    C1301d c1301d = m6963x.get(m6963x.mo5384i(i4));
                                    if (c1301d.f6272c != null && c1301d.f6270a == view2 && c1301d.f6271b.equals(mo6483u()) && c1301d.f6272c.equals(c1314s2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                i = size;
                                animator2 = mo6373n;
                                c1314s2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            c1314s = c1314s2;
                        } else {
                            i = size;
                            view = c1314s3.f6294b;
                            animator = mo6373n;
                            c1314s = null;
                        }
                        if (animator == null) {
                            continue;
                        } else if (this.f6240I != null) {
                            throw null;
                        } else {
                            m6963x.put(animator, new C1301d(view, mo6483u(), this, C1267c0.m6858d(viewGroup), c1314s));
                            this.f6239H.add(animator);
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
                Animator animator4 = this.f6239H.get(sparseIntArray.keyAt(i5));
                animator4.setStartDelay((sparseIntArray.valueAt(i5) - Long.MAX_VALUE) + animator4.getStartDelay());
            }
        }
    }

    /* renamed from: p */
    public void mo6477p() {
        int i = this.f6235B - 1;
        this.f6235B = i;
        if (i == 0) {
            ArrayList<AbstractC1303f> arrayList = this.f6238G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6238G.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((AbstractC1303f) arrayList2.get(i2)).mo6402c(this);
                }
            }
            for (int i3 = 0; i3 < this.f6259s.f6298c.mo5300m(); i3++) {
                View mo5301n = this.f6259s.f6298c.mo5301n(i3);
                if (mo5301n != null) {
                    C1132w.m6339x0(mo5301n, false);
                }
            }
            for (int i4 = 0; i4 < this.f6260t.f6298c.mo5300m(); i4++) {
                View mo5301n2 = this.f6260t.f6298c.mo5301n(i4);
                if (mo5301n2 != null) {
                    C1132w.m6339x0(mo5301n2, false);
                }
            }
            this.f6237D = true;
        }
    }

    /* renamed from: q */
    public long mo6478q() {
        return this.f6246f;
    }

    /* renamed from: r */
    public AbstractC1302e mo6479r() {
        return this.f6241J;
    }

    /* renamed from: s */
    public TimeInterpolator mo6480s() {
        return this.f6247g;
    }

    /* renamed from: t */
    public C1314s mo6481t(View view, boolean z) {
        C1310q c1310q = this.f6261u;
        if (c1310q != null) {
            return c1310q.mo6481t(view, z);
        }
        ArrayList<C1314s> arrayList = z ? this.f6263w : this.f6264x;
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
            C1314s c1314s = arrayList.get(i2);
            if (c1314s == null) {
                return null;
            }
            if (c1314s.f6294b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f6264x : this.f6263w).get(i);
    }

    public String toString() {
        return mo6471g0("");
    }

    /* renamed from: u */
    public String mo6483u() {
        return this.f6244d;
    }

    /* renamed from: v */
    public AbstractC1282g mo6484v() {
        return this.f6243L;
    }

    /* renamed from: w */
    public AbstractC1309p mo6485w() {
        return this.f6240I;
    }

    /* renamed from: y */
    public long mo6486y() {
        return this.f6245e;
    }

    /* renamed from: z */
    public List<Integer> mo6487z() {
        return this.f6248h;
    }
}
