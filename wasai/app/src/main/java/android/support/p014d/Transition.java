package android.support.p014d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.LongSparseArray;
import android.support.p025v4.view.ViewCompat;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.d.m */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: H */
    private AbstractC0094b f753H;

    /* renamed from: I */
    private ArrayMap<String, String> f754I;

    /* renamed from: g */
    TransitionPropagation f762g;

    /* renamed from: y */
    private ArrayList<TransitionValues> f778y;

    /* renamed from: z */
    private ArrayList<TransitionValues> f779z;

    /* renamed from: h */
    private static final int[] f745h = {2, 1, 3, 4};

    /* renamed from: i */
    private static final PathMotion f746i = new PathMotion() { // from class: android.support.d.m.1
        @Override // android.support.p014d.PathMotion
        /* renamed from: a */
        public Path mo25710a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: A */
    private static ThreadLocal<ArrayMap<Animator, C0093a>> f744A = new ThreadLocal<>();

    /* renamed from: j */
    private String f763j = getClass().getName();

    /* renamed from: k */
    private long f764k = -1;

    /* renamed from: a */
    long f756a = -1;

    /* renamed from: l */
    private TimeInterpolator f765l = null;

    /* renamed from: b */
    ArrayList<Integer> f757b = new ArrayList<>();

    /* renamed from: c */
    ArrayList<View> f758c = new ArrayList<>();

    /* renamed from: m */
    private ArrayList<String> f766m = null;

    /* renamed from: n */
    private ArrayList<Class> f767n = null;

    /* renamed from: o */
    private ArrayList<Integer> f768o = null;

    /* renamed from: p */
    private ArrayList<View> f769p = null;

    /* renamed from: q */
    private ArrayList<Class> f770q = null;

    /* renamed from: r */
    private ArrayList<String> f771r = null;

    /* renamed from: s */
    private ArrayList<Integer> f772s = null;

    /* renamed from: t */
    private ArrayList<View> f773t = null;

    /* renamed from: u */
    private ArrayList<Class> f774u = null;

    /* renamed from: v */
    private TransitionValuesMaps f775v = new TransitionValuesMaps();

    /* renamed from: w */
    private TransitionValuesMaps f776w = new TransitionValuesMaps();

    /* renamed from: d */
    TransitionSet f759d = null;

    /* renamed from: x */
    private int[] f777x = f745h;

    /* renamed from: B */
    private ViewGroup f747B = null;

    /* renamed from: e */
    boolean f760e = false;

    /* renamed from: f */
    ArrayList<Animator> f761f = new ArrayList<>();

    /* renamed from: C */
    private int f748C = 0;

    /* renamed from: D */
    private boolean f749D = false;

    /* renamed from: E */
    private boolean f750E = false;

    /* renamed from: F */
    private ArrayList<AbstractC0095c> f751F = null;

    /* renamed from: G */
    private ArrayList<Animator> f752G = new ArrayList<>();

    /* renamed from: J */
    private PathMotion f755J = f746i;

    /* compiled from: Transition.java */
    /* renamed from: android.support.d.m$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0094b {
    }

    /* compiled from: Transition.java */
    /* renamed from: android.support.d.m$c */
    /* loaded from: classes.dex */
    public interface AbstractC0095c {
        /* renamed from: a */
        void mo25668a(Transition mVar);

        /* renamed from: b */
        void mo25709b(Transition mVar);

        /* renamed from: c */
        void mo25708c(Transition mVar);

        /* renamed from: d */
        void mo25667d(Transition mVar);
    }

    /* renamed from: a */
    public Animator mo25730a(ViewGroup viewGroup, TransitionValues sVar, TransitionValues sVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo25691a(TransitionValues sVar);

    /* renamed from: a */
    public String[] mo25744a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo25684b(TransitionValues sVar);

    /* renamed from: a */
    public Transition mo25698a(long j) {
        this.f756a = j;
        return this;
    }

    /* renamed from: b */
    public long m25727b() {
        return this.f756a;
    }

    /* renamed from: b */
    public Transition mo25687b(long j) {
        this.f764k = j;
        return this;
    }

    /* renamed from: c */
    public long m25724c() {
        return this.f764k;
    }

    /* renamed from: a */
    public Transition mo25697a(TimeInterpolator timeInterpolator) {
        this.f765l = timeInterpolator;
        return this;
    }

    /* renamed from: d */
    public TimeInterpolator m25722d() {
        return this.f765l;
    }

    /* renamed from: a */
    private void m25737a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        TransitionValues remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b = aVar.m24257b(size);
            if (!(b == null || !m25733a(b) || (remove = aVar2.remove(b)) == null || remove.f807b == null || !m25733a(remove.f807b))) {
                this.f778y.add(aVar.mo11235d(size));
                this.f779z.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m25735a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, LongSparseArray<View> fVar, LongSparseArray<View> fVar2) {
        View a;
        int b = fVar.m24305b();
        for (int i = 0; i < b; i++) {
            View c = fVar.m24300c(i);
            if (c != null && m25733a(c) && (a = fVar2.m24307a(fVar.m24304b(i))) != null && m25733a(a)) {
                TransitionValues sVar = aVar.get(c);
                TransitionValues sVar2 = aVar2.get(a);
                if (!(sVar == null || sVar2 == null)) {
                    this.f778y.add(sVar);
                    this.f779z.add(sVar2);
                    aVar.remove(c);
                    aVar2.remove(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25734a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m25733a(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m25733a(view)) {
                TransitionValues sVar = aVar.get(valueAt);
                TransitionValues sVar2 = aVar2.get(view);
                if (!(sVar == null || sVar2 == null)) {
                    this.f778y.add(sVar);
                    this.f779z.add(sVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25736a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, ArrayMap<String, View> aVar3, ArrayMap<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View c = aVar3.m24255c(i);
            if (c != null && m25733a(c) && (view = aVar4.get(aVar3.m24257b(i))) != null && m25733a(view)) {
                TransitionValues sVar = aVar.get(c);
                TransitionValues sVar2 = aVar2.get(view);
                if (!(sVar == null || sVar2 == null)) {
                    this.f778y.add(sVar);
                    this.f779z.add(sVar2);
                    aVar.remove(c);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m25726b(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            TransitionValues c = aVar.m24255c(i);
            if (m25733a(c.f807b)) {
                this.f778y.add(c);
                this.f779z.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            TransitionValues c2 = aVar2.m24255c(i2);
            if (m25733a(c2.f807b)) {
                this.f779z.add(c2);
                this.f778y.add(null);
            }
        }
    }

    /* renamed from: a */
    private void m25739a(TransitionValuesMaps tVar, TransitionValuesMaps tVar2) {
        ArrayMap<View, TransitionValues> aVar = new ArrayMap<>(tVar.f809a);
        ArrayMap<View, TransitionValues> aVar2 = new ArrayMap<>(tVar2.f809a);
        int i = 0;
        while (true) {
            int[] iArr = this.f777x;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        m25737a(aVar, aVar2);
                        break;
                    case 2:
                        m25736a(aVar, aVar2, tVar.f812d, tVar2.f812d);
                        break;
                    case 3:
                        m25734a(aVar, aVar2, tVar.f810b, tVar2.f810b);
                        break;
                    case 4:
                        m25735a(aVar, aVar2, tVar.f811c, tVar2.f811c);
                        break;
                }
                i++;
            } else {
                m25726b(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo25690a(ViewGroup viewGroup, TransitionValuesMaps tVar, TransitionValuesMaps tVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        int i;
        View view;
        Animator animator;
        TransitionValues sVar;
        ArrayMap<Animator, C0093a> q = m25711q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            TransitionValues sVar2 = arrayList.get(i2);
            TransitionValues sVar3 = arrayList2.get(i2);
            if (sVar2 != null && !sVar2.f808c.contains(this)) {
                sVar2 = null;
            }
            if (sVar3 != null && !sVar3.f808c.contains(this)) {
                sVar3 = null;
            }
            if (sVar2 == null && sVar3 == null) {
                size = size;
                i = i2;
            } else if (sVar2 == null || sVar3 == null || mo25741a(sVar2, sVar3)) {
                Animator a = mo25730a(viewGroup, sVar2, sVar3);
                if (a != null) {
                    if (sVar3 != null) {
                        view = sVar3.f807b;
                        String[] a2 = mo25744a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            size = size;
                            i = i2;
                            animator = a;
                            sVar = null;
                        } else {
                            sVar = new TransitionValues();
                            sVar.f807b = view;
                            size = size;
                            TransitionValues sVar4 = tVar2.f809a.get(view);
                            if (sVar4 != null) {
                                int i3 = 0;
                                while (i3 < a2.length) {
                                    sVar.f806a.put(a2[i3], sVar4.f806a.get(a2[i3]));
                                    i3++;
                                    i2 = i2;
                                    sVar4 = sVar4;
                                }
                                i = i2;
                            } else {
                                i = i2;
                            }
                            int size2 = q.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator = a;
                                    break;
                                }
                                C0093a aVar = q.get(q.m24257b(i4));
                                if (aVar.f785c != null && aVar.f783a == view && aVar.f784b.equals(m25712p()) && aVar.f785c.equals(sVar)) {
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        }
                    } else {
                        size = size;
                        i = i2;
                        view = sVar2.f807b;
                        animator = a;
                        sVar = null;
                    }
                    if (animator != null) {
                        TransitionPropagation pVar = this.f762g;
                        if (pVar != null) {
                            long a3 = pVar.m25700a(viewGroup, this, sVar2, sVar3);
                            sparseIntArray.put(this.f752G.size(), (int) a3);
                            j = Math.min(a3, j);
                        } else {
                            j = j;
                        }
                        q.put(animator, new C0093a(view, m25712p(), this, ViewUtils.m25803b(viewGroup), sVar));
                        this.f752G.add(animator);
                    }
                } else {
                    size = size;
                    i = i2;
                }
            } else {
                size = size;
                i = i2;
            }
            i2 = i + 1;
        }
        if (j != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator2 = this.f752G.get(sparseIntArray.keyAt(i5));
                animator2.setStartDelay((sparseIntArray.valueAt(i5) - j) + animator2.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m25733a(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f768o;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f769p;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f770q;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f770q.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f771r == null || ViewCompat.m23661m(view) == null || !this.f771r.contains(ViewCompat.m23661m(view)))) {
            return false;
        }
        if ((this.f757b.size() == 0 && this.f758c.size() == 0 && (((arrayList = this.f767n) == null || arrayList.isEmpty()) && ((arrayList2 = this.f766m) == null || arrayList2.isEmpty()))) || this.f757b.contains(Integer.valueOf(id)) || this.f758c.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f766m;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m23661m(view))) {
            return true;
        }
        if (this.f767n != null) {
            for (int i2 = 0; i2 < this.f767n.size(); i2++) {
                if (this.f767n.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    private static ArrayMap<Animator, C0093a> m25711q() {
        ArrayMap<Animator, C0093a> aVar = f744A.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C0093a> aVar2 = new ArrayMap<>();
        f744A.set(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo25675e() {
        m25717j();
        ArrayMap<Animator, C0093a> q = m25711q();
        Iterator<Animator> it2 = this.f752G.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (q.containsKey(next)) {
                m25717j();
                m25742a(next, q);
            }
        }
        this.f752G.clear();
        m25716k();
    }

    /* renamed from: a */
    private void m25742a(Animator animator, final ArrayMap<Animator, C0093a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.d.m.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f761f.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.f761f.remove(animator2);
                }
            });
            m25743a(animator);
        }
    }

    /* renamed from: b */
    public Transition mo25683b(View view) {
        this.f758c.add(view);
        return this;
    }

    /* renamed from: c */
    public Transition mo25679c(View view) {
        this.f758c.remove(view);
        return this;
    }

    /* renamed from: f */
    public List<Integer> m25721f() {
        return this.f757b;
    }

    /* renamed from: g */
    public List<View> m25720g() {
        return this.f758c;
    }

    /* renamed from: h */
    public List<String> m25719h() {
        return this.f766m;
    }

    /* renamed from: i */
    public List<Class> m25718i() {
        return this.f767n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25729a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m25728a(z);
        if ((this.f757b.size() > 0 || this.f758c.size() > 0) && (((arrayList = this.f766m) == null || arrayList.isEmpty()) && ((arrayList2 = this.f767n) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f757b.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f757b.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues sVar = new TransitionValues();
                    sVar.f807b = findViewById;
                    if (z) {
                        mo25691a(sVar);
                    } else {
                        mo25684b(sVar);
                    }
                    sVar.f808c.add(this);
                    mo25680c(sVar);
                    if (z) {
                        m25738a(this.f775v, findViewById, sVar);
                    } else {
                        m25738a(this.f776w, findViewById, sVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f758c.size(); i2++) {
                View view = this.f758c.get(i2);
                TransitionValues sVar2 = new TransitionValues();
                sVar2.f807b = view;
                if (z) {
                    mo25691a(sVar2);
                } else {
                    mo25684b(sVar2);
                }
                sVar2.f808c.add(this);
                mo25680c(sVar2);
                if (z) {
                    m25738a(this.f775v, view, sVar2);
                } else {
                    m25738a(this.f776w, view, sVar2);
                }
            }
        } else {
            m25723c(viewGroup, z);
        }
        if (!(z || (aVar = this.f754I) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f775v.f812d.remove(this.f754I.m24257b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f775v.f812d.put(this.f754I.m24255c(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m25738a(TransitionValuesMaps tVar, View view, TransitionValues sVar) {
        tVar.f809a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f810b.indexOfKey(id) >= 0) {
                tVar.f810b.put(id, null);
            } else {
                tVar.f810b.put(id, view);
            }
        }
        String m = ViewCompat.m23661m(view);
        if (m != null) {
            if (tVar.f812d.containsKey(m)) {
                tVar.f812d.put(m, null);
            } else {
                tVar.f812d.put(m, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f811c.m24299c(itemIdAtPosition) >= 0) {
                    View a = tVar.f811c.m24307a(itemIdAtPosition);
                    if (a != null) {
                        ViewCompat.m23683a(a, false);
                        tVar.f811c.m24302b(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.m23683a(view, true);
                tVar.f811c.m24302b(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25728a(boolean z) {
        if (z) {
            this.f775v.f809a.clear();
            this.f775v.f810b.clear();
            this.f775v.f811c.m24301c();
            return;
        }
        this.f776w.f809a.clear();
        this.f776w.f810b.clear();
        this.f776w.f811c.m24301c();
    }

    /* renamed from: c */
    private void m25723c(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f768o;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f769p;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f770q;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f770q.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues sVar = new TransitionValues();
                        sVar.f807b = view;
                        if (z) {
                            mo25691a(sVar);
                        } else {
                            mo25684b(sVar);
                        }
                        sVar.f808c.add(this);
                        mo25680c(sVar);
                        if (z) {
                            m25738a(this.f775v, view, sVar);
                        } else {
                            m25738a(this.f776w, view, sVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f772s;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f773t;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f774u;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f774u.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m25723c(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public TransitionValues m25732a(View view, boolean z) {
        TransitionSet qVar = this.f759d;
        if (qVar != null) {
            return qVar.m25732a(view, z);
        }
        return (z ? this.f775v : this.f776w).f809a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public TransitionValues m25725b(View view, boolean z) {
        TransitionSet qVar = this.f759d;
        if (qVar != null) {
            return qVar.m25725b(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f778y : this.f779z;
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
            TransitionValues sVar = arrayList.get(i2);
            if (sVar == null) {
                return null;
            }
            if (sVar.f807b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f779z : this.f778y).get(i);
    }

    /* renamed from: d */
    public void mo25676d(View view) {
        if (!this.f750E) {
            ArrayMap<Animator, C0093a> q = m25711q();
            int size = q.size();
            WindowIdImpl b = ViewUtils.m25803b(view);
            for (int i = size - 1; i >= 0; i--) {
                C0093a c = q.m24255c(i);
                if (c.f783a != null && b.equals(c.f786d)) {
                    AnimatorUtils.m25820a(q.m24257b(i));
                }
            }
            ArrayList<AbstractC0095c> arrayList = this.f751F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f751F.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC0095c) arrayList2.get(i2)).mo25709b(this);
                }
            }
            this.f749D = true;
        }
    }

    /* renamed from: e */
    public void mo25674e(View view) {
        if (this.f749D) {
            if (!this.f750E) {
                ArrayMap<Animator, C0093a> q = m25711q();
                int size = q.size();
                WindowIdImpl b = ViewUtils.m25803b(view);
                for (int i = size - 1; i >= 0; i--) {
                    C0093a c = q.m24255c(i);
                    if (c.f783a != null && b.equals(c.f786d)) {
                        AnimatorUtils.m25818b(q.m24257b(i));
                    }
                }
                ArrayList<AbstractC0095c> arrayList = this.f751F;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f751F.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC0095c) arrayList2.get(i2)).mo25708c(this);
                    }
                }
            }
            this.f749D = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25731a(ViewGroup viewGroup) {
        C0093a aVar;
        this.f778y = new ArrayList<>();
        this.f779z = new ArrayList<>();
        m25739a(this.f775v, this.f776w);
        ArrayMap<Animator, C0093a> q = m25711q();
        int size = q.size();
        WindowIdImpl b = ViewUtils.m25803b(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator b2 = q.m24257b(i);
            if (!(b2 == null || (aVar = q.get(b2)) == null || aVar.f783a == null || !b.equals(aVar.f786d))) {
                TransitionValues sVar = aVar.f785c;
                View view = aVar.f783a;
                TransitionValues a = m25732a(view, true);
                TransitionValues b3 = m25725b(view, true);
                if (!(a == null && b3 == null) && aVar.f787e.mo25741a(sVar, b3)) {
                    if (b2.isRunning() || b2.isStarted()) {
                        b2.cancel();
                    } else {
                        q.remove(b2);
                    }
                }
            }
        }
        mo25690a(viewGroup, this.f775v, this.f776w, this.f778y, this.f779z);
        mo25675e();
    }

    /* renamed from: a */
    public boolean mo25741a(TransitionValues sVar, TransitionValues sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] a = mo25744a();
        if (a != null) {
            for (String str : a) {
                if (m25740a(sVar, sVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        for (String str2 : sVar.f806a.keySet()) {
            if (m25740a(sVar, sVar2, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m25740a(TransitionValues sVar, TransitionValues sVar2, String str) {
        Object obj = sVar.f806a.get(str);
        Object obj2 = sVar2.f806a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    /* renamed from: a */
    protected void m25743a(Animator animator) {
        if (animator == null) {
            m25716k();
            return;
        }
        if (m25727b() >= 0) {
            animator.setDuration(m25727b());
        }
        if (m25724c() >= 0) {
            animator.setStartDelay(m25724c());
        }
        if (m25722d() != null) {
            animator.setInterpolator(m25722d());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.d.m.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m25716k();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void m25717j() {
        if (this.f748C == 0) {
            ArrayList<AbstractC0095c> arrayList = this.f751F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f751F.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0095c) arrayList2.get(i)).mo25667d(this);
                }
            }
            this.f750E = false;
        }
        this.f748C++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public void m25716k() {
        this.f748C--;
        if (this.f748C == 0) {
            ArrayList<AbstractC0095c> arrayList = this.f751F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f751F.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0095c) arrayList2.get(i)).mo25668a(this);
                }
            }
            for (int i2 = 0; i2 < this.f775v.f811c.m24305b(); i2++) {
                View c = this.f775v.f811c.m24300c(i2);
                if (c != null) {
                    ViewCompat.m23683a(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f776w.f811c.m24305b(); i3++) {
                View c2 = this.f776w.f811c.m24300c(i3);
                if (c2 != null) {
                    ViewCompat.m23683a(c2, false);
                }
            }
            this.f750E = true;
        }
    }

    /* renamed from: a */
    public Transition mo25694a(AbstractC0095c cVar) {
        if (this.f751F == null) {
            this.f751F = new ArrayList<>();
        }
        this.f751F.add(cVar);
        return this;
    }

    /* renamed from: b */
    public Transition mo25685b(AbstractC0095c cVar) {
        ArrayList<AbstractC0095c> arrayList = this.f751F;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(cVar);
        if (this.f751F.size() == 0) {
            this.f751F = null;
        }
        return this;
    }

    /* renamed from: a */
    public void mo25696a(PathMotion gVar) {
        if (gVar == null) {
            this.f755J = f746i;
        } else {
            this.f755J = gVar;
        }
    }

    /* renamed from: l */
    public PathMotion m25715l() {
        return this.f755J;
    }

    /* renamed from: a */
    public void mo25695a(AbstractC0094b bVar) {
        this.f753H = bVar;
    }

    /* renamed from: m */
    public AbstractC0094b m25714m() {
        return this.f753H;
    }

    /* renamed from: a */
    public void mo25692a(TransitionPropagation pVar) {
        this.f762g = pVar;
    }

    /* renamed from: n */
    public TransitionPropagation m25713n() {
        return this.f762g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo25680c(TransitionValues sVar) {
        String[] a;
        if (this.f762g != null && !sVar.f806a.isEmpty() && (a = this.f762g.m25702a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!sVar.f806a.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f762g.m25701a(sVar);
            }
        }
    }

    public String toString() {
        return mo25689a("");
    }

    /* renamed from: o */
    public Transition clone() {
        try {
            Transition mVar = (Transition) super.clone();
            mVar.f752G = new ArrayList<>();
            mVar.f775v = new TransitionValuesMaps();
            mVar.f776w = new TransitionValuesMaps();
            mVar.f778y = null;
            mVar.f779z = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: p */
    public String m25712p() {
        return this.f763j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String mo25689a(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f756a != -1) {
            str2 = str2 + "dur(" + this.f756a + ") ";
        }
        if (this.f764k != -1) {
            str2 = str2 + "dly(" + this.f764k + ") ";
        }
        if (this.f765l != null) {
            str2 = str2 + "interp(" + this.f765l + ") ";
        }
        if (this.f757b.size() <= 0 && this.f758c.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f757b.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f757b.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f757b.get(i);
            }
            str3 = str4;
        }
        if (this.f758c.size() > 0) {
            for (int i2 = 0; i2 < this.f758c.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f758c.get(i2);
            }
        }
        return str3 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Transition.java */
    /* renamed from: android.support.d.m$a */
    /* loaded from: classes.dex */
    public static class C0093a {

        /* renamed from: a */
        View f783a;

        /* renamed from: b */
        String f784b;

        /* renamed from: c */
        TransitionValues f785c;

        /* renamed from: d */
        WindowIdImpl f786d;

        /* renamed from: e */
        Transition f787e;

        C0093a(View view, String str, Transition mVar, WindowIdImpl alVar, TransitionValues sVar) {
            this.f783a = view;
            this.f784b = str;
            this.f785c = sVar;
            this.f786d = alVar;
            this.f787e = mVar;
        }
    }
}
