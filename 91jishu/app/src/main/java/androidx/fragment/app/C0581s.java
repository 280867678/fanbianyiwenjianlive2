package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.AbstractC0458l;
import androidx.fragment.app.AbstractC0579r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p006b.p020d.C0926a;
import p006b.p028g.p034h.C1038a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1145r;

/* renamed from: androidx.fragment.app.s */
/* loaded from: classes.dex */
public class C0581s {

    /* renamed from: a */
    private static final int[] f3205a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    private static final AbstractC0596u f3206b;

    /* renamed from: c */
    private static final AbstractC0596u f3207c;

    /* renamed from: androidx.fragment.app.s$a */
    /* loaded from: classes.dex */
    public static class RunnableC0582a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0588g f3208a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3209b;

        /* renamed from: c */
        final /* synthetic */ C1038a f3210c;

        RunnableC0582a(AbstractC0588g abstractC0588g, Fragment fragment, C1038a c1038a) {
            this.f3208a = abstractC0588g;
            this.f3209b = fragment;
            this.f3210c = c1038a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3208a.mo24016a(this.f3209b, this.f3210c);
        }
    }

    /* renamed from: androidx.fragment.app.s$b */
    /* loaded from: classes.dex */
    public static class RunnableC0583b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3211a;

        RunnableC0583b(ArrayList arrayList) {
            this.f3211a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0581s.m24044A(this.f3211a, 4);
        }
    }

    /* renamed from: androidx.fragment.app.s$c */
    /* loaded from: classes.dex */
    public static class RunnableC0584c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0588g f3212a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3213b;

        /* renamed from: c */
        final /* synthetic */ C1038a f3214c;

        RunnableC0584c(AbstractC0588g abstractC0588g, Fragment fragment, C1038a c1038a) {
            this.f3212a = abstractC0588g;
            this.f3213b = fragment;
            this.f3214c = c1038a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3212a.mo24016a(this.f3213b, this.f3214c);
        }
    }

    /* renamed from: androidx.fragment.app.s$d */
    /* loaded from: classes.dex */
    public static class RunnableC0585d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Object f3215a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0596u f3216b;

        /* renamed from: c */
        final /* synthetic */ View f3217c;

        /* renamed from: d */
        final /* synthetic */ Fragment f3218d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3219e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f3220f;

        /* renamed from: g */
        final /* synthetic */ ArrayList f3221g;

        /* renamed from: h */
        final /* synthetic */ Object f3222h;

        RunnableC0585d(Object obj, AbstractC0596u abstractC0596u, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f3215a = obj;
            this.f3216b = abstractC0596u;
            this.f3217c = view;
            this.f3218d = fragment;
            this.f3219e = arrayList;
            this.f3220f = arrayList2;
            this.f3221g = arrayList3;
            this.f3222h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f3215a;
            if (obj != null) {
                this.f3216b.mo21068p(obj, this.f3217c);
                this.f3220f.addAll(C0581s.m24032k(this.f3216b, this.f3215a, this.f3218d, this.f3219e, this.f3217c));
            }
            if (this.f3221g != null) {
                if (this.f3222h != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f3217c);
                    this.f3216b.mo21067q(this.f3222h, this.f3221g, arrayList);
                }
                this.f3221g.clear();
                this.f3221g.add(this.f3217c);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$e */
    /* loaded from: classes.dex */
    public static class RunnableC0586e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Fragment f3223a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3224b;

        /* renamed from: c */
        final /* synthetic */ boolean f3225c;

        /* renamed from: d */
        final /* synthetic */ C0926a f3226d;

        /* renamed from: e */
        final /* synthetic */ View f3227e;

        /* renamed from: f */
        final /* synthetic */ AbstractC0596u f3228f;

        /* renamed from: g */
        final /* synthetic */ Rect f3229g;

        RunnableC0586e(Fragment fragment, Fragment fragment2, boolean z, C0926a c0926a, View view, AbstractC0596u abstractC0596u, Rect rect) {
            this.f3223a = fragment;
            this.f3224b = fragment2;
            this.f3225c = z;
            this.f3226d = c0926a;
            this.f3227e = view;
            this.f3228f = abstractC0596u;
            this.f3229g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0581s.m24037f(this.f3223a, this.f3224b, this.f3225c, this.f3226d, false);
            View view = this.f3227e;
            if (view != null) {
                this.f3228f.m24008k(view, this.f3229g);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$f */
    /* loaded from: classes.dex */
    public static class RunnableC0587f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0596u f3230a;

        /* renamed from: b */
        final /* synthetic */ C0926a f3231b;

        /* renamed from: c */
        final /* synthetic */ Object f3232c;

        /* renamed from: d */
        final /* synthetic */ C0589h f3233d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3234e;

        /* renamed from: f */
        final /* synthetic */ View f3235f;

        /* renamed from: g */
        final /* synthetic */ Fragment f3236g;

        /* renamed from: h */
        final /* synthetic */ Fragment f3237h;

        /* renamed from: i */
        final /* synthetic */ boolean f3238i;

        /* renamed from: j */
        final /* synthetic */ ArrayList f3239j;

        /* renamed from: k */
        final /* synthetic */ Object f3240k;

        /* renamed from: l */
        final /* synthetic */ Rect f3241l;

        RunnableC0587f(AbstractC0596u abstractC0596u, C0926a c0926a, Object obj, C0589h c0589h, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f3230a = abstractC0596u;
            this.f3231b = c0926a;
            this.f3232c = obj;
            this.f3233d = c0589h;
            this.f3234e = arrayList;
            this.f3235f = view;
            this.f3236g = fragment;
            this.f3237h = fragment2;
            this.f3238i = z;
            this.f3239j = arrayList2;
            this.f3240k = obj2;
            this.f3241l = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0926a<String, View> m24035h = C0581s.m24035h(this.f3230a, this.f3231b, this.f3232c, this.f3233d);
            if (m24035h != null) {
                this.f3234e.addAll(m24035h.values());
                this.f3234e.add(this.f3235f);
            }
            C0581s.m24037f(this.f3236g, this.f3237h, this.f3238i, m24035h, false);
            Object obj = this.f3232c;
            if (obj != null) {
                this.f3230a.mo21078A(obj, this.f3239j, this.f3234e);
                View m24024s = C0581s.m24024s(m24035h, this.f3233d, this.f3240k, this.f3238i);
                if (m24024s == null) {
                    return;
                }
                this.f3230a.m24008k(m24024s, this.f3241l);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$g */
    /* loaded from: classes.dex */
    public interface AbstractC0588g {
        /* renamed from: a */
        void mo24016a(Fragment fragment, C1038a c1038a);

        /* renamed from: b */
        void mo24015b(Fragment fragment, C1038a c1038a);
    }

    /* renamed from: androidx.fragment.app.s$h */
    /* loaded from: classes.dex */
    public static class C0589h {

        /* renamed from: a */
        public Fragment f3242a;

        /* renamed from: b */
        public boolean f3243b;

        /* renamed from: c */
        public C0540a f3244c;

        /* renamed from: d */
        public Fragment f3245d;

        /* renamed from: e */
        public boolean f3246e;

        /* renamed from: f */
        public C0540a f3247f;

        C0589h() {
        }
    }

    static {
        f3206b = Build.VERSION.SDK_INT >= 21 ? new C0590t() : null;
        f3207c = m24020w();
    }

    /* renamed from: A */
    static void m24044A(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* renamed from: B */
    public static void m24043B(AbstractC0557j abstractC0557j, ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, AbstractC0588g abstractC0588g) {
        if (abstractC0557j.f3113o < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            C0540a c0540a = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                m24038e(c0540a, sparseArray, z);
            } else {
                m24040c(c0540a, sparseArray, z);
            }
        }
        if (sparseArray.size() == 0) {
            return;
        }
        View view = new View(abstractC0557j.f3114p.m24260f());
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            int keyAt = sparseArray.keyAt(i4);
            C0926a<String, String> m24039d = m24039d(keyAt, arrayList, arrayList2, i, i2);
            C0589h c0589h = (C0589h) sparseArray.valueAt(i4);
            if (z) {
                m24028o(abstractC0557j, keyAt, c0589h, view, m24039d, abstractC0588g);
            } else {
                m24029n(abstractC0557j, keyAt, c0589h, view, m24039d, abstractC0588g);
            }
        }
    }

    /* renamed from: a */
    private static void m24042a(ArrayList<View> arrayList, C0926a<String, View> c0926a, Collection<String> collection) {
        for (int size = c0926a.size() - 1; size >= 0; size--) {
            View m22527m = c0926a.m22527m(size);
            if (collection.contains(C1150w.m21583J(m22527m))) {
                arrayList.add(m22527m);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0039, code lost:
        if (r0.mAdded != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008a, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x006e, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0088, code lost:
        if (r0.mHidden == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m24041b(C0540a c0540a, AbstractC0579r.C0580a c0580a, SparseArray<C0589h> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        C0589h c0589h;
        AbstractC0557j abstractC0557j;
        Fragment fragment = c0580a.f3198b;
        if (fragment == null || (i = fragment.mContainerId) == 0) {
            return;
        }
        int i2 = z ? f3205a[c0580a.f3197a] : c0580a.f3197a;
        boolean z7 = false;
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 == 4) {
                    boolean z8 = !z2 ? false : false;
                    z5 = z8;
                    z4 = false;
                    z6 = true;
                    c0589h = sparseArray.get(i);
                    if (z7) {
                    }
                    if (!z2) {
                    }
                    if (z5) {
                    }
                    if (!z2) {
                    }
                } else if (i2 != 5) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            z4 = false;
                            z6 = false;
                            z5 = false;
                            c0589h = sparseArray.get(i);
                            if (z7) {
                                c0589h = m24027p(c0589h, sparseArray, i);
                                c0589h.f3242a = fragment;
                                c0589h.f3243b = z;
                                c0589h.f3244c = c0540a;
                            }
                            if (!z2 && z4) {
                                if (c0589h != null && c0589h.f3245d == fragment) {
                                    c0589h.f3245d = null;
                                }
                                abstractC0557j = c0540a.f3046t;
                                if (fragment.mState < 1 && abstractC0557j.f3113o >= 1 && !c0540a.f3195r) {
                                    abstractC0557j.m24134w0(fragment);
                                    abstractC0557j.m24229C0(fragment, 1);
                                }
                            }
                            if (z5 && (c0589h == null || c0589h.f3245d == null)) {
                                c0589h = m24027p(c0589h, sparseArray, i);
                                c0589h.f3245d = fragment;
                                c0589h.f3246e = z;
                                c0589h.f3247f = c0540a;
                            }
                            if (!z2 || !z6 || c0589h == null || c0589h.f3242a != fragment) {
                                return;
                            }
                            c0589h.f3242a = null;
                            return;
                        }
                    }
                } else if (z2) {
                    if (fragment.mHiddenChanged) {
                        if (!fragment.mHidden) {
                        }
                    }
                    z3 = false;
                    z7 = z3;
                    z4 = true;
                    z6 = false;
                    z5 = false;
                    c0589h = sparseArray.get(i);
                    if (z7) {
                    }
                    if (!z2) {
                        if (c0589h != null) {
                            c0589h.f3245d = null;
                        }
                        abstractC0557j = c0540a.f3046t;
                        if (fragment.mState < 1) {
                            abstractC0557j.m24134w0(fragment);
                            abstractC0557j.m24229C0(fragment, 1);
                        }
                    }
                    if (z5) {
                        c0589h = m24027p(c0589h, sparseArray, i);
                        c0589h.f3245d = fragment;
                        c0589h.f3246e = z;
                        c0589h.f3247f = c0540a;
                    }
                    if (!z2) {
                        return;
                    }
                    return;
                } else {
                    z3 = fragment.mHidden;
                    z7 = z3;
                    z4 = true;
                    z6 = false;
                    z5 = false;
                    c0589h = sparseArray.get(i);
                    if (z7) {
                    }
                    if (!z2) {
                    }
                    if (z5) {
                    }
                    if (!z2) {
                    }
                }
            }
            boolean z9 = fragment.mAdded;
            if (!z2) {
            }
            z5 = z8;
            z4 = false;
            z6 = true;
            c0589h = sparseArray.get(i);
            if (z7) {
            }
            if (!z2) {
            }
            if (z5) {
            }
            if (!z2) {
            }
        }
        if (z2) {
            z3 = fragment.mIsNewlyAdded;
            z7 = z3;
            z4 = true;
            z6 = false;
            z5 = false;
            c0589h = sparseArray.get(i);
            if (z7) {
            }
            if (!z2) {
            }
            if (z5) {
            }
            if (!z2) {
            }
        } else {
            if (!fragment.mAdded) {
            }
            z3 = false;
            z7 = z3;
            z4 = true;
            z6 = false;
            z5 = false;
            c0589h = sparseArray.get(i);
            if (z7) {
            }
            if (!z2) {
            }
            if (z5) {
            }
            if (!z2) {
            }
        }
    }

    /* renamed from: c */
    public static void m24040c(C0540a c0540a, SparseArray<C0589h> sparseArray, boolean z) {
        int size = c0540a.f3180c.size();
        for (int i = 0; i < size; i++) {
            m24041b(c0540a, c0540a.f3180c.get(i), sparseArray, false, z);
        }
    }

    /* renamed from: d */
    private static C0926a<String, String> m24039d(int i, ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        C0926a<String, String> c0926a = new C0926a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            C0540a c0540a = arrayList.get(i4);
            if (c0540a.m24310D(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = c0540a.f3193p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = c0540a.f3193p;
                        arrayList4 = c0540a.f3194q;
                    } else {
                        ArrayList<String> arrayList6 = c0540a.f3193p;
                        arrayList3 = c0540a.f3194q;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String remove = c0926a.remove(str2);
                        if (remove != null) {
                            c0926a.put(str, remove);
                        } else {
                            c0926a.put(str, str2);
                        }
                    }
                }
            }
        }
        return c0926a;
    }

    /* renamed from: e */
    public static void m24038e(C0540a c0540a, SparseArray<C0589h> sparseArray, boolean z) {
        if (!c0540a.f3046t.f3115q.mo24262c()) {
            return;
        }
        for (int size = c0540a.f3180c.size() - 1; size >= 0; size--) {
            m24041b(c0540a, c0540a.f3180c.get(size), sparseArray, true, z);
        }
    }

    /* renamed from: f */
    static void m24037f(Fragment fragment, Fragment fragment2, boolean z, C0926a<String, View> c0926a, boolean z2) {
        if ((z ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = c0926a == null ? 0 : c0926a.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(c0926a.m22528i(i));
                arrayList.add(c0926a.m22527m(i));
            }
            throw null;
        }
    }

    /* renamed from: g */
    private static boolean m24036g(AbstractC0596u abstractC0596u, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!abstractC0596u.mo21072e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    static C0926a<String, View> m24035h(AbstractC0596u abstractC0596u, C0926a<String, String> c0926a, Object obj, C0589h c0589h) {
        AbstractC0458l enterTransitionCallback;
        ArrayList<String> arrayList;
        Fragment fragment = c0589h.f3242a;
        View view = fragment.getView();
        if (c0926a.isEmpty() || obj == null || view == null) {
            c0926a.clear();
            return null;
        }
        C0926a<String, View> c0926a2 = new C0926a<>();
        abstractC0596u.m24009j(c0926a2, view);
        C0540a c0540a = c0589h.f3244c;
        if (c0589h.f3243b) {
            enterTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = c0540a.f3193p;
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = c0540a.f3194q;
        }
        if (arrayList != null) {
            c0926a2.m22591o(arrayList);
            c0926a2.m22591o(c0926a.values());
        }
        if (enterTransitionCallback != null) {
            throw null;
        }
        m24019x(c0926a, c0926a2);
        return c0926a2;
    }

    /* renamed from: i */
    private static C0926a<String, View> m24034i(AbstractC0596u abstractC0596u, C0926a<String, String> c0926a, Object obj, C0589h c0589h) {
        AbstractC0458l exitTransitionCallback;
        ArrayList<String> arrayList;
        if (c0926a.isEmpty() || obj == null) {
            c0926a.clear();
            return null;
        }
        Fragment fragment = c0589h.f3245d;
        C0926a<String, View> c0926a2 = new C0926a<>();
        abstractC0596u.m24009j(c0926a2, fragment.requireView());
        C0540a c0540a = c0589h.f3247f;
        if (c0589h.f3246e) {
            exitTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = c0540a.f3194q;
        } else {
            exitTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = c0540a.f3193p;
        }
        if (arrayList != null) {
            c0926a2.m22591o(arrayList);
        }
        if (exitTransitionCallback != null) {
            throw null;
        }
        c0926a.m22591o(c0926a2.keySet());
        return c0926a2;
    }

    /* renamed from: j */
    private static AbstractC0596u m24033j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object m24351xbb7ca7e6 = fragment.m24351xbb7ca7e6();
            if (m24351xbb7ca7e6 != null) {
                arrayList.add(m24351xbb7ca7e6);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object m24352x6eee98ec = fragment2.m24352x6eee98ec();
            if (m24352x6eee98ec != null) {
                arrayList.add(m24352x6eee98ec);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC0596u abstractC0596u = f3206b;
        if (abstractC0596u != null && m24036g(abstractC0596u, arrayList)) {
            return abstractC0596u;
        }
        AbstractC0596u abstractC0596u2 = f3207c;
        if (abstractC0596u2 != null && m24036g(abstractC0596u2, arrayList)) {
            return abstractC0596u2;
        }
        if (abstractC0596u != null || abstractC0596u2 != null) {
            throw new IllegalArgumentException("Invalid Transition types");
        }
        return null;
    }

    /* renamed from: k */
    static ArrayList<View> m24032k(AbstractC0596u abstractC0596u, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj != null) {
            ArrayList<View> arrayList2 = new ArrayList<>();
            View view2 = fragment.getView();
            if (view2 != null) {
                abstractC0596u.m24012f(arrayList2, view2);
            }
            if (arrayList != null) {
                arrayList2.removeAll(arrayList);
            }
            if (arrayList2.isEmpty()) {
                return arrayList2;
            }
            arrayList2.add(view);
            abstractC0596u.mo21074b(obj, arrayList2);
            return arrayList2;
        }
        return null;
    }

    /* renamed from: l */
    private static Object m24031l(AbstractC0596u abstractC0596u, ViewGroup viewGroup, View view, C0926a<String, String> c0926a, C0589h c0589h, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object m24023t;
        C0926a<String, String> c0926a2;
        Object obj3;
        Rect rect;
        Fragment fragment = c0589h.f3242a;
        Fragment fragment2 = c0589h.f3245d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0589h.f3243b;
        if (c0926a.isEmpty()) {
            c0926a2 = c0926a;
            m24023t = null;
        } else {
            m24023t = m24023t(abstractC0596u, fragment, fragment2, z);
            c0926a2 = c0926a;
        }
        C0926a<String, View> m24034i = m24034i(abstractC0596u, c0926a2, m24023t, c0589h);
        if (c0926a.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(m24034i.values());
            obj3 = m24023t;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m24037f(fragment, fragment2, z, m24034i, true);
        if (obj3 != null) {
            rect = new Rect();
            abstractC0596u.mo21062z(obj3, view, arrayList);
            m24017z(abstractC0596u, obj3, obj2, m24034i, c0589h.f3246e, c0589h.f3247f);
            if (obj != null) {
                abstractC0596u.mo21064u(obj, rect);
            }
        } else {
            rect = null;
        }
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(viewGroup, new RunnableC0587f(abstractC0596u, c0926a, obj3, c0589h, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj3;
    }

    /* renamed from: m */
    private static Object m24030m(AbstractC0596u abstractC0596u, ViewGroup viewGroup, View view, C0926a<String, String> c0926a, C0589h c0589h, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = c0589h.f3242a;
        Fragment fragment2 = c0589h.f3245d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0589h.f3243b;
        Object m24023t = c0926a.isEmpty() ? null : m24023t(abstractC0596u, fragment, fragment2, z);
        C0926a<String, View> m24034i = m24034i(abstractC0596u, c0926a, m24023t, c0589h);
        C0926a<String, View> m24035h = m24035h(abstractC0596u, c0926a, m24023t, c0589h);
        if (c0926a.isEmpty()) {
            if (m24034i != null) {
                m24034i.clear();
            }
            if (m24035h != null) {
                m24035h.clear();
            }
            obj3 = null;
        } else {
            m24042a(arrayList, m24034i, c0926a.keySet());
            m24042a(arrayList2, m24035h, c0926a.values());
            obj3 = m24023t;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m24037f(fragment, fragment2, z, m24034i, true);
        if (obj3 != null) {
            arrayList2.add(view);
            abstractC0596u.mo21062z(obj3, view, arrayList);
            m24017z(abstractC0596u, obj3, obj2, m24034i, c0589h.f3246e, c0589h.f3247f);
            Rect rect2 = new Rect();
            View m24024s = m24024s(m24035h, c0589h, obj, z);
            if (m24024s != null) {
                abstractC0596u.mo21064u(obj, rect2);
            }
            rect = rect2;
            view2 = m24024s;
        } else {
            view2 = null;
            rect = null;
        }
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(viewGroup, new RunnableC0586e(fragment, fragment2, z, m24035h, view2, abstractC0596u, rect));
        return obj3;
    }

    /* renamed from: n */
    private static void m24029n(AbstractC0557j abstractC0557j, int i, C0589h c0589h, View view, C0926a<String, String> c0926a, AbstractC0588g abstractC0588g) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0596u m24033j;
        Object obj;
        ViewGroup viewGroup = abstractC0557j.f3115q.mo24262c() ? (ViewGroup) abstractC0557j.f3115q.mo24263b(i) : null;
        if (viewGroup == null || (m24033j = m24033j((fragment2 = c0589h.f3245d), (fragment = c0589h.f3242a))) == null) {
            return;
        }
        boolean z = c0589h.f3243b;
        boolean z2 = c0589h.f3246e;
        Object m24026q = m24026q(m24033j, fragment, z);
        Object m24025r = m24025r(m24033j, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object m24031l = m24031l(m24033j, viewGroup, view, c0926a, c0589h, arrayList, arrayList2, m24026q, m24025r);
        if (m24026q == null && m24031l == null) {
            obj = m24025r;
            if (obj == null) {
                return;
            }
        } else {
            obj = m24025r;
        }
        ArrayList<View> m24032k = m24032k(m24033j, obj, fragment2, arrayList, view);
        Object obj2 = (m24032k == null || m24032k.isEmpty()) ? null : obj;
        m24033j.mo21075a(m24026q, view);
        Object m24022u = m24022u(m24033j, m24026q, obj2, m24031l, fragment, c0589h.f3243b);
        if (fragment2 != null && m24032k != null && (m24032k.size() > 0 || arrayList.size() > 0)) {
            C1038a c1038a = new C1038a();
            abstractC0588g.mo24015b(fragment2, c1038a);
            m24033j.mo24004w(fragment2, m24022u, c1038a, new RunnableC0584c(abstractC0588g, fragment2, c1038a));
        }
        if (m24022u == null) {
            return;
        }
        ArrayList<View> arrayList3 = new ArrayList<>();
        m24033j.mo21065t(m24022u, m24026q, arrayList3, obj2, m24032k, m24031l, arrayList2);
        m24018y(m24033j, viewGroup, fragment, view, arrayList2, m24026q, arrayList3, obj2, m24032k);
        m24033j.m24003x(viewGroup, arrayList2, c0926a);
        m24033j.mo21073c(viewGroup, m24022u);
        m24033j.m24005s(viewGroup, arrayList2, c0926a);
    }

    /* renamed from: o */
    private static void m24028o(AbstractC0557j abstractC0557j, int i, C0589h c0589h, View view, C0926a<String, String> c0926a, AbstractC0588g abstractC0588g) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0596u m24033j;
        Object obj;
        ViewGroup viewGroup = abstractC0557j.f3115q.mo24262c() ? (ViewGroup) abstractC0557j.f3115q.mo24263b(i) : null;
        if (viewGroup == null || (m24033j = m24033j((fragment2 = c0589h.f3245d), (fragment = c0589h.f3242a))) == null) {
            return;
        }
        boolean z = c0589h.f3243b;
        boolean z2 = c0589h.f3246e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object m24026q = m24026q(m24033j, fragment, z);
        Object m24025r = m24025r(m24033j, fragment2, z2);
        Object m24030m = m24030m(m24033j, viewGroup, view, c0926a, c0589h, arrayList2, arrayList, m24026q, m24025r);
        if (m24026q == null && m24030m == null) {
            obj = m24025r;
            if (obj == null) {
                return;
            }
        } else {
            obj = m24025r;
        }
        ArrayList<View> m24032k = m24032k(m24033j, obj, fragment2, arrayList2, view);
        ArrayList<View> m24032k2 = m24032k(m24033j, m24026q, fragment, arrayList, view);
        m24044A(m24032k2, 4);
        Object m24022u = m24022u(m24033j, m24026q, obj, m24030m, fragment, z);
        if (fragment2 != null && m24032k != null && (m24032k.size() > 0 || arrayList2.size() > 0)) {
            C1038a c1038a = new C1038a();
            abstractC0588g.mo24015b(fragment2, c1038a);
            m24033j.mo24004w(fragment2, m24022u, c1038a, new RunnableC0582a(abstractC0588g, fragment2, c1038a));
        }
        if (m24022u == null) {
            return;
        }
        m24021v(m24033j, obj, fragment2, m24032k);
        ArrayList<String> m24006o = m24033j.m24006o(arrayList);
        m24033j.mo21065t(m24022u, m24026q, m24032k2, obj, m24032k, m24030m, arrayList);
        m24033j.mo21073c(viewGroup, m24022u);
        m24033j.m24002y(viewGroup, arrayList2, arrayList, m24006o, c0926a);
        m24044A(m24032k2, 0);
        m24033j.mo21078A(m24030m, arrayList2, arrayList);
    }

    /* renamed from: p */
    private static C0589h m24027p(C0589h c0589h, SparseArray<C0589h> sparseArray, int i) {
        if (c0589h == null) {
            C0589h c0589h2 = new C0589h();
            sparseArray.put(i, c0589h2);
            return c0589h2;
        }
        return c0589h;
    }

    /* renamed from: q */
    private static Object m24026q(AbstractC0596u abstractC0596u, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0596u.mo21071g(z ? fragment.getReenterTransition() : fragment.getEnterTransition());
    }

    /* renamed from: r */
    private static Object m24025r(AbstractC0596u abstractC0596u, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0596u.mo21071g(z ? fragment.getReturnTransition() : fragment.getExitTransition());
    }

    /* renamed from: s */
    static View m24024s(C0926a<String, View> c0926a, C0589h c0589h, Object obj, boolean z) {
        ArrayList<String> arrayList;
        C0540a c0540a = c0589h.f3244c;
        if (obj == null || c0926a == null || (arrayList = c0540a.f3193p) == null || arrayList.isEmpty()) {
            return null;
        }
        return c0926a.get((z ? c0540a.f3193p : c0540a.f3194q).get(0));
    }

    /* renamed from: t */
    private static Object m24023t(AbstractC0596u abstractC0596u, Fragment fragment, Fragment fragment2, boolean z) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return abstractC0596u.mo21077B(abstractC0596u.mo21071g(z ? fragment2.m24351xbb7ca7e6() : fragment.m24352x6eee98ec()));
    }

    /* renamed from: u */
    private static Object m24022u(AbstractC0596u abstractC0596u, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        return (obj == null || obj2 == null || fragment == null) ? true : z ? fragment.m24354x754b36cf() : fragment.getAllowEnterTransitionOverlap() ? abstractC0596u.mo21069n(obj2, obj, obj3) : abstractC0596u.mo21070m(obj2, obj, obj3);
    }

    /* renamed from: v */
    private static void m24021v(AbstractC0596u abstractC0596u, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment == null || obj == null || !fragment.mAdded || !fragment.mHidden || !fragment.mHiddenChanged) {
            return;
        }
        fragment.setHideReplaced(true);
        abstractC0596u.mo21066r(obj, fragment.getView(), arrayList);
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(fragment.mContainer, new RunnableC0583b(arrayList));
    }

    /* renamed from: w */
    private static AbstractC0596u m24020w() {
        try {
            return (AbstractC0596u) Class.forName("b.q.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: x */
    private static void m24019x(C0926a<String, String> c0926a, C0926a<String, View> c0926a2) {
        for (int size = c0926a.size() - 1; size >= 0; size--) {
            if (!c0926a2.containsKey(c0926a.m22527m(size))) {
                c0926a.mo12988k(size);
            }
        }
    }

    /* renamed from: y */
    private static void m24018y(AbstractC0596u abstractC0596u, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(viewGroup, new RunnableC0585d(obj, abstractC0596u, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    /* renamed from: z */
    private static void m24017z(AbstractC0596u abstractC0596u, Object obj, Object obj2, C0926a<String, View> c0926a, boolean z, C0540a c0540a) {
        ArrayList<String> arrayList = c0540a.f3193p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = c0926a.get((z ? c0540a.f3194q : c0540a.f3193p).get(0));
        abstractC0596u.mo21063v(obj, view);
        if (obj2 == null) {
            return;
        }
        abstractC0596u.mo21063v(obj2, view);
    }
}
