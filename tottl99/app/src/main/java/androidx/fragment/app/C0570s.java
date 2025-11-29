package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.AbstractC0447l;
import androidx.fragment.app.AbstractC0568r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p006b.p020d.C0908a;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1127r;

/* renamed from: androidx.fragment.app.s */
/* loaded from: classes.dex */
public class C0570s {

    /* renamed from: a */
    private static final int[] f3204a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    private static final AbstractC0585u f3205b;

    /* renamed from: c */
    private static final AbstractC0585u f3206c;

    /* renamed from: androidx.fragment.app.s$a */
    /* loaded from: classes.dex */
    public static class RunnableC0571a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0577g f3207a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3208b;

        /* renamed from: c */
        final /* synthetic */ C1020a f3209c;

        RunnableC0571a(AbstractC0577g abstractC0577g, Fragment fragment, C1020a c1020a) {
            this.f3207a = abstractC0577g;
            this.f3208b = fragment;
            this.f3209c = c1020a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3207a.mo3386a(this.f3208b, this.f3209c);
        }
    }

    /* renamed from: androidx.fragment.app.s$b */
    /* loaded from: classes.dex */
    public static class RunnableC0572b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3210a;

        RunnableC0572b(ArrayList arrayList) {
            this.f3210a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0570s.m3138A(this.f3210a, 4);
        }
    }

    /* renamed from: androidx.fragment.app.s$c */
    /* loaded from: classes.dex */
    public static class RunnableC0573c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0577g f3211a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3212b;

        /* renamed from: c */
        final /* synthetic */ C1020a f3213c;

        RunnableC0573c(AbstractC0577g abstractC0577g, Fragment fragment, C1020a c1020a) {
            this.f3211a = abstractC0577g;
            this.f3212b = fragment;
            this.f3213c = c1020a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3211a.mo3386a(this.f3212b, this.f3213c);
        }
    }

    /* renamed from: androidx.fragment.app.s$d */
    /* loaded from: classes.dex */
    public static class RunnableC0574d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Object f3214a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0585u f3215b;

        /* renamed from: c */
        final /* synthetic */ View f3216c;

        /* renamed from: d */
        final /* synthetic */ Fragment f3217d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3218e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f3219f;

        /* renamed from: g */
        final /* synthetic */ ArrayList f3220g;

        /* renamed from: h */
        final /* synthetic */ Object f3221h;

        RunnableC0574d(Object obj, AbstractC0585u abstractC0585u, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f3214a = obj;
            this.f3215b = abstractC0585u;
            this.f3216c = view;
            this.f3217d = fragment;
            this.f3218e = arrayList;
            this.f3219f = arrayList2;
            this.f3220g = arrayList3;
            this.f3221h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f3214a;
            if (obj != null) {
                this.f3215b.mo3494p(obj, this.f3216c);
                this.f3219f.addAll(C0570s.m3150k(this.f3215b, this.f3214a, this.f3217d, this.f3218e, this.f3216c));
            }
            if (this.f3220g != null) {
                if (this.f3221h != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f3216c);
                    this.f3215b.mo3495q(this.f3221h, this.f3220g, arrayList);
                }
                this.f3220g.clear();
                this.f3220g.add(this.f3216c);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$e */
    /* loaded from: classes.dex */
    public static class RunnableC0575e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Fragment f3222a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3223b;

        /* renamed from: c */
        final /* synthetic */ boolean f3224c;

        /* renamed from: d */
        final /* synthetic */ C0908a f3225d;

        /* renamed from: e */
        final /* synthetic */ View f3226e;

        /* renamed from: f */
        final /* synthetic */ AbstractC0585u f3227f;

        /* renamed from: g */
        final /* synthetic */ Rect f3228g;

        RunnableC0575e(Fragment fragment, Fragment fragment2, boolean z, C0908a c0908a, View view, AbstractC0585u abstractC0585u, Rect rect) {
            this.f3222a = fragment;
            this.f3223b = fragment2;
            this.f3224c = z;
            this.f3225d = c0908a;
            this.f3226e = view;
            this.f3227f = abstractC0585u;
            this.f3228g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0570s.m3145f(this.f3222a, this.f3223b, this.f3224c, this.f3225d, false);
            View view = this.f3226e;
            if (view != null) {
                this.f3227f.mo3521k(view, this.f3228g);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$f */
    /* loaded from: classes.dex */
    public static class RunnableC0576f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC0585u f3229a;

        /* renamed from: b */
        final /* synthetic */ C0908a f3230b;

        /* renamed from: c */
        final /* synthetic */ Object f3231c;

        /* renamed from: d */
        final /* synthetic */ C0578h f3232d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3233e;

        /* renamed from: f */
        final /* synthetic */ View f3234f;

        /* renamed from: g */
        final /* synthetic */ Fragment f3235g;

        /* renamed from: h */
        final /* synthetic */ Fragment f3236h;

        /* renamed from: i */
        final /* synthetic */ boolean f3237i;

        /* renamed from: j */
        final /* synthetic */ ArrayList f3238j;

        /* renamed from: k */
        final /* synthetic */ Object f3239k;

        /* renamed from: l */
        final /* synthetic */ Rect f3240l;

        RunnableC0576f(AbstractC0585u abstractC0585u, C0908a c0908a, Object obj, C0578h c0578h, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f3229a = abstractC0585u;
            this.f3230b = c0908a;
            this.f3231c = obj;
            this.f3232d = c0578h;
            this.f3233e = arrayList;
            this.f3234f = view;
            this.f3235g = fragment;
            this.f3236h = fragment2;
            this.f3237i = z;
            this.f3238j = arrayList2;
            this.f3239k = obj2;
            this.f3240l = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0908a<String, View> m3147h = C0570s.m3147h(this.f3229a, this.f3230b, this.f3231c, this.f3232d);
            if (m3147h != null) {
                this.f3233e.addAll(m3147h.values());
                this.f3233e.add(this.f3234f);
            }
            C0570s.m3145f(this.f3235g, this.f3236h, this.f3237i, m3147h, false);
            Object obj = this.f3231c;
            if (obj != null) {
                this.f3229a.mo3485A(obj, this.f3238j, this.f3233e);
                View m3158s = C0570s.m3158s(m3147h, this.f3232d, this.f3239k, this.f3237i);
                if (m3158s == null) {
                    return;
                }
                this.f3229a.mo3521k(m3158s, this.f3240l);
            }
        }
    }

    /* renamed from: androidx.fragment.app.s$g */
    /* loaded from: classes.dex */
    public interface AbstractC0577g {
        /* renamed from: a */
        void mo3386a(Fragment fragment, C1020a c1020a);

        /* renamed from: b */
        void mo3387b(Fragment fragment, C1020a c1020a);
    }

    /* renamed from: androidx.fragment.app.s$h */
    /* loaded from: classes.dex */
    public static class C0578h {

        /* renamed from: a */
        public Fragment f3241a;

        /* renamed from: b */
        public boolean f3242b;

        /* renamed from: c */
        public C0529a f3243c;

        /* renamed from: d */
        public Fragment f3244d;

        /* renamed from: e */
        public boolean f3245e;

        /* renamed from: f */
        public C0529a f3246f;

        C0578h() {
        }
    }

    static {
        f3205b = Build.VERSION.SDK_INT >= 21 ? new C0579t() : null;
        f3206c = m3162w();
    }

    /* renamed from: A */
    static void m3138A(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* renamed from: B */
    public static void m3139B(AbstractC0546j abstractC0546j, ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, AbstractC0577g abstractC0577g) {
        if (abstractC0546j.f3112o < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            C0529a c0529a = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                m3144e(c0529a, sparseArray, z);
            } else {
                m3142c(c0529a, sparseArray, z);
            }
        }
        if (sparseArray.size() == 0) {
            return;
        }
        View view = new View(abstractC0546j.f3113p.mo3292f());
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            int keyAt = sparseArray.keyAt(i4);
            C0908a<String, String> m3143d = m3143d(keyAt, arrayList, arrayList2, i, i2);
            C0578h c0578h = (C0578h) sparseArray.valueAt(i4);
            if (z) {
                m3154o(abstractC0546j, keyAt, c0578h, view, m3143d, abstractC0577g);
            } else {
                m3153n(abstractC0546j, keyAt, c0578h, view, m3143d, abstractC0577g);
            }
        }
    }

    /* renamed from: a */
    private static void m3140a(ArrayList<View> arrayList, C0908a<String, View> c0908a, Collection<String> collection) {
        for (int size = c0908a.size() - 1; size >= 0; size--) {
            View mo5389m = c0908a.mo5389m(size);
            if (collection.contains(C1132w.m6265J(mo5389m))) {
                arrayList.add(mo5389m);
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
    private static void m3141b(C0529a c0529a, AbstractC0568r.C0569a c0569a, SparseArray<C0578h> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        C0578h c0578h;
        AbstractC0546j abstractC0546j;
        Fragment fragment = c0569a.f3197b;
        if (fragment == null || (i = fragment.mContainerId) == 0) {
            return;
        }
        int i2 = z ? f3204a[c0569a.f3196a] : c0569a.f3196a;
        boolean z7 = false;
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 == 4) {
                    boolean z8 = !z2 ? false : false;
                    z5 = z8;
                    z4 = false;
                    z6 = true;
                    c0578h = sparseArray.get(i);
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
                            c0578h = sparseArray.get(i);
                            if (z7) {
                                c0578h = m3155p(c0578h, sparseArray, i);
                                c0578h.f3241a = fragment;
                                c0578h.f3242b = z;
                                c0578h.f3243c = c0529a;
                            }
                            if (!z2 && z4) {
                                if (c0578h != null && c0578h.f3244d == fragment) {
                                    c0578h.f3244d = null;
                                }
                                abstractC0546j = c0529a.f3045t;
                                if (fragment.mState < 1 && abstractC0546j.f3112o >= 1 && !c0529a.f3194r) {
                                    abstractC0546j.mo3381w0(fragment);
                                    abstractC0546j.mo3314C0(fragment, 1);
                                }
                            }
                            if (z5 && (c0578h == null || c0578h.f3244d == null)) {
                                c0578h = m3155p(c0578h, sparseArray, i);
                                c0578h.f3244d = fragment;
                                c0578h.f3245e = z;
                                c0578h.f3246f = c0529a;
                            }
                            if (!z2 || !z6 || c0578h == null || c0578h.f3241a != fragment) {
                                return;
                            }
                            c0578h.f3241a = null;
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
                    c0578h = sparseArray.get(i);
                    if (z7) {
                    }
                    if (!z2) {
                        if (c0578h != null) {
                            c0578h.f3244d = null;
                        }
                        abstractC0546j = c0529a.f3045t;
                        if (fragment.mState < 1) {
                            abstractC0546j.mo3381w0(fragment);
                            abstractC0546j.mo3314C0(fragment, 1);
                        }
                    }
                    if (z5) {
                        c0578h = m3155p(c0578h, sparseArray, i);
                        c0578h.f3244d = fragment;
                        c0578h.f3245e = z;
                        c0578h.f3246f = c0529a;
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
                    c0578h = sparseArray.get(i);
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
            c0578h = sparseArray.get(i);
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
            c0578h = sparseArray.get(i);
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
            c0578h = sparseArray.get(i);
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
    public static void m3142c(C0529a c0529a, SparseArray<C0578h> sparseArray, boolean z) {
        int size = c0529a.f3179c.size();
        for (int i = 0; i < size; i++) {
            m3141b(c0529a, c0529a.f3179c.get(i), sparseArray, false, z);
        }
    }

    /* renamed from: d */
    private static C0908a<String, String> m3143d(int i, ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        C0908a<String, String> c0908a = new C0908a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            C0529a c0529a = arrayList.get(i4);
            if (c0529a.mo3226D(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = c0529a.f3192p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = c0529a.f3192p;
                        arrayList4 = c0529a.f3193q;
                    } else {
                        ArrayList<String> arrayList6 = c0529a.f3192p;
                        arrayList3 = c0529a.f3193q;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String remove = c0908a.remove(str2);
                        if (remove != null) {
                            c0908a.put(str, remove);
                        } else {
                            c0908a.put(str, str2);
                        }
                    }
                }
            }
        }
        return c0908a;
    }

    /* renamed from: e */
    public static void m3144e(C0529a c0529a, SparseArray<C0578h> sparseArray, boolean z) {
        if (!c0529a.f3045t.f3114q.mo3143c()) {
            return;
        }
        for (int size = c0529a.f3179c.size() - 1; size >= 0; size--) {
            m3141b(c0529a, c0529a.f3179c.get(size), sparseArray, true, z);
        }
    }

    /* renamed from: f */
    static void m3145f(Fragment fragment, Fragment fragment2, boolean z, C0908a<String, View> c0908a, boolean z2) {
        if ((z ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = c0908a == null ? 0 : c0908a.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(c0908a.mo5384i(i));
                arrayList.add(c0908a.mo5389m(i));
            }
            throw null;
        }
    }

    /* renamed from: g */
    private static boolean m3146g(AbstractC0585u abstractC0585u, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!abstractC0585u.mo3490e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    static C0908a<String, View> m3147h(AbstractC0585u abstractC0585u, C0908a<String, String> c0908a, Object obj, C0578h c0578h) {
        AbstractC0447l enterTransitionCallback;
        ArrayList<String> arrayList;
        Fragment fragment = c0578h.f3241a;
        View view = fragment.getView();
        if (c0908a.isEmpty() || obj == null || view == null) {
            c0908a.clear();
            return null;
        }
        C0908a<String, View> c0908a2 = new C0908a<>();
        abstractC0585u.mo3520j(c0908a2, view);
        C0529a c0529a = c0578h.f3243c;
        if (c0578h.f3242b) {
            enterTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = c0529a.f3192p;
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = c0529a.f3193q;
        }
        if (arrayList != null) {
            c0908a2.mo5257o(arrayList);
            c0908a2.mo5257o(c0908a.values());
        }
        if (enterTransitionCallback != null) {
            throw null;
        }
        m3163x(c0908a, c0908a2);
        return c0908a2;
    }

    /* renamed from: i */
    private static C0908a<String, View> m3148i(AbstractC0585u abstractC0585u, C0908a<String, String> c0908a, Object obj, C0578h c0578h) {
        AbstractC0447l exitTransitionCallback;
        ArrayList<String> arrayList;
        if (c0908a.isEmpty() || obj == null) {
            c0908a.clear();
            return null;
        }
        Fragment fragment = c0578h.f3244d;
        C0908a<String, View> c0908a2 = new C0908a<>();
        abstractC0585u.mo3520j(c0908a2, fragment.requireView());
        C0529a c0529a = c0578h.f3246f;
        if (c0578h.f3245e) {
            exitTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = c0529a.f3193q;
        } else {
            exitTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = c0529a.f3192p;
        }
        if (arrayList != null) {
            c0908a2.mo5257o(arrayList);
        }
        if (exitTransitionCallback != null) {
            throw null;
        }
        c0908a.mo5257o(c0908a2.keySet());
        return c0908a2;
    }

    /* renamed from: j */
    private static AbstractC0585u m3149j(Fragment fragment, Fragment fragment2) {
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
            Object m33006xbb7ca7e6 = fragment.m33006xbb7ca7e6();
            if (m33006xbb7ca7e6 != null) {
                arrayList.add(m33006xbb7ca7e6);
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
            Object m33007x6eee98ec = fragment2.m33007x6eee98ec();
            if (m33007x6eee98ec != null) {
                arrayList.add(m33007x6eee98ec);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC0585u abstractC0585u = f3205b;
        if (abstractC0585u != null && m3146g(abstractC0585u, arrayList)) {
            return abstractC0585u;
        }
        AbstractC0585u abstractC0585u2 = f3206c;
        if (abstractC0585u2 != null && m3146g(abstractC0585u2, arrayList)) {
            return abstractC0585u2;
        }
        if (abstractC0585u != null || abstractC0585u2 != null) {
            throw new IllegalArgumentException("Invalid Transition types");
        }
        return null;
    }

    /* renamed from: k */
    static ArrayList<View> m3150k(AbstractC0585u abstractC0585u, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj != null) {
            ArrayList<View> arrayList2 = new ArrayList<>();
            View view2 = fragment.getView();
            if (view2 != null) {
                abstractC0585u.mo3519f(arrayList2, view2);
            }
            if (arrayList != null) {
                arrayList2.removeAll(arrayList);
            }
            if (arrayList2.isEmpty()) {
                return arrayList2;
            }
            arrayList2.add(view);
            abstractC0585u.mo3488b(obj, arrayList2);
            return arrayList2;
        }
        return null;
    }

    /* renamed from: l */
    private static Object m3151l(AbstractC0585u abstractC0585u, ViewGroup viewGroup, View view, C0908a<String, String> c0908a, C0578h c0578h, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object m3159t;
        C0908a<String, String> c0908a2;
        Object obj3;
        Rect rect;
        Fragment fragment = c0578h.f3241a;
        Fragment fragment2 = c0578h.f3244d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0578h.f3242b;
        if (c0908a.isEmpty()) {
            c0908a2 = c0908a;
            m3159t = null;
        } else {
            m3159t = m3159t(abstractC0585u, fragment, fragment2, z);
            c0908a2 = c0908a;
        }
        C0908a<String, View> m3148i = m3148i(abstractC0585u, c0908a2, m3159t, c0578h);
        if (c0908a.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(m3148i.values());
            obj3 = m3159t;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m3145f(fragment, fragment2, z, m3148i, true);
        if (obj3 != null) {
            rect = new Rect();
            abstractC0585u.mo3501z(obj3, view, arrayList);
            m3165z(abstractC0585u, obj3, obj2, m3148i, c0578h.f3245e, c0578h.f3246f);
            if (obj != null) {
                abstractC0585u.mo3498u(obj, rect);
            }
        } else {
            rect = null;
        }
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(viewGroup, new RunnableC0576f(abstractC0585u, c0908a, obj3, c0578h, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj3;
    }

    /* renamed from: m */
    private static Object m3152m(AbstractC0585u abstractC0585u, ViewGroup viewGroup, View view, C0908a<String, String> c0908a, C0578h c0578h, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = c0578h.f3241a;
        Fragment fragment2 = c0578h.f3244d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0578h.f3242b;
        Object m3159t = c0908a.isEmpty() ? null : m3159t(abstractC0585u, fragment, fragment2, z);
        C0908a<String, View> m3148i = m3148i(abstractC0585u, c0908a, m3159t, c0578h);
        C0908a<String, View> m3147h = m3147h(abstractC0585u, c0908a, m3159t, c0578h);
        if (c0908a.isEmpty()) {
            if (m3148i != null) {
                m3148i.clear();
            }
            if (m3147h != null) {
                m3147h.clear();
            }
            obj3 = null;
        } else {
            m3140a(arrayList, m3148i, c0908a.keySet());
            m3140a(arrayList2, m3147h, c0908a.values());
            obj3 = m3159t;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m3145f(fragment, fragment2, z, m3148i, true);
        if (obj3 != null) {
            arrayList2.add(view);
            abstractC0585u.mo3501z(obj3, view, arrayList);
            m3165z(abstractC0585u, obj3, obj2, m3148i, c0578h.f3245e, c0578h.f3246f);
            Rect rect2 = new Rect();
            View m3158s = m3158s(m3147h, c0578h, obj, z);
            if (m3158s != null) {
                abstractC0585u.mo3498u(obj, rect2);
            }
            rect = rect2;
            view2 = m3158s;
        } else {
            view2 = null;
            rect = null;
        }
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(viewGroup, new RunnableC0575e(fragment, fragment2, z, m3147h, view2, abstractC0585u, rect));
        return obj3;
    }

    /* renamed from: n */
    private static void m3153n(AbstractC0546j abstractC0546j, int i, C0578h c0578h, View view, C0908a<String, String> c0908a, AbstractC0577g abstractC0577g) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0585u m3149j;
        Object obj;
        ViewGroup viewGroup = abstractC0546j.f3114q.mo3143c() ? (ViewGroup) abstractC0546j.f3114q.mo3142b(i) : null;
        if (viewGroup == null || (m3149j = m3149j((fragment2 = c0578h.f3244d), (fragment = c0578h.f3241a))) == null) {
            return;
        }
        boolean z = c0578h.f3242b;
        boolean z2 = c0578h.f3245e;
        Object m3156q = m3156q(m3149j, fragment, z);
        Object m3157r = m3157r(m3149j, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object m3151l = m3151l(m3149j, viewGroup, view, c0908a, c0578h, arrayList, arrayList2, m3156q, m3157r);
        if (m3156q == null && m3151l == null) {
            obj = m3157r;
            if (obj == null) {
                return;
            }
        } else {
            obj = m3157r;
        }
        ArrayList<View> m3150k = m3150k(m3149j, obj, fragment2, arrayList, view);
        Object obj2 = (m3150k == null || m3150k.isEmpty()) ? null : obj;
        m3149j.mo3487a(m3156q, view);
        Object m3160u = m3160u(m3149j, m3156q, obj2, m3151l, fragment, c0578h.f3242b);
        if (fragment2 != null && m3150k != null && (m3150k.size() > 0 || arrayList.size() > 0)) {
            C1020a c1020a = new C1020a();
            abstractC0577g.mo3387b(fragment2, c1020a);
            m3149j.mo3500w(fragment2, m3160u, c1020a, new RunnableC0573c(abstractC0577g, fragment2, c1020a));
        }
        if (m3160u == null) {
            return;
        }
        ArrayList<View> arrayList3 = new ArrayList<>();
        m3149j.mo3497t(m3160u, m3156q, arrayList3, obj2, m3150k, m3151l, arrayList2);
        m3164y(m3149j, viewGroup, fragment, view, arrayList2, m3156q, arrayList3, obj2, m3150k);
        m3149j.mo3524x(viewGroup, arrayList2, c0908a);
        m3149j.mo3489c(viewGroup, m3160u);
        m3149j.mo3523s(viewGroup, arrayList2, c0908a);
    }

    /* renamed from: o */
    private static void m3154o(AbstractC0546j abstractC0546j, int i, C0578h c0578h, View view, C0908a<String, String> c0908a, AbstractC0577g abstractC0577g) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0585u m3149j;
        Object obj;
        ViewGroup viewGroup = abstractC0546j.f3114q.mo3143c() ? (ViewGroup) abstractC0546j.f3114q.mo3142b(i) : null;
        if (viewGroup == null || (m3149j = m3149j((fragment2 = c0578h.f3244d), (fragment = c0578h.f3241a))) == null) {
            return;
        }
        boolean z = c0578h.f3242b;
        boolean z2 = c0578h.f3245e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object m3156q = m3156q(m3149j, fragment, z);
        Object m3157r = m3157r(m3149j, fragment2, z2);
        Object m3152m = m3152m(m3149j, viewGroup, view, c0908a, c0578h, arrayList2, arrayList, m3156q, m3157r);
        if (m3156q == null && m3152m == null) {
            obj = m3157r;
            if (obj == null) {
                return;
            }
        } else {
            obj = m3157r;
        }
        ArrayList<View> m3150k = m3150k(m3149j, obj, fragment2, arrayList2, view);
        ArrayList<View> m3150k2 = m3150k(m3149j, m3156q, fragment, arrayList, view);
        m3138A(m3150k2, 4);
        Object m3160u = m3160u(m3149j, m3156q, obj, m3152m, fragment, z);
        if (fragment2 != null && m3150k != null && (m3150k.size() > 0 || arrayList2.size() > 0)) {
            C1020a c1020a = new C1020a();
            abstractC0577g.mo3387b(fragment2, c1020a);
            m3149j.mo3500w(fragment2, m3160u, c1020a, new RunnableC0571a(abstractC0577g, fragment2, c1020a));
        }
        if (m3160u == null) {
            return;
        }
        m3161v(m3149j, obj, fragment2, m3150k);
        ArrayList<String> mo3522o = m3149j.mo3522o(arrayList);
        m3149j.mo3497t(m3160u, m3156q, m3150k2, obj, m3150k, m3152m, arrayList);
        m3149j.mo3489c(viewGroup, m3160u);
        m3149j.mo3525y(viewGroup, arrayList2, arrayList, mo3522o, c0908a);
        m3138A(m3150k2, 0);
        m3149j.mo3485A(m3152m, arrayList2, arrayList);
    }

    /* renamed from: p */
    private static C0578h m3155p(C0578h c0578h, SparseArray<C0578h> sparseArray, int i) {
        if (c0578h == null) {
            C0578h c0578h2 = new C0578h();
            sparseArray.put(i, c0578h2);
            return c0578h2;
        }
        return c0578h;
    }

    /* renamed from: q */
    private static Object m3156q(AbstractC0585u abstractC0585u, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0585u.mo3491g(z ? fragment.getReenterTransition() : fragment.getEnterTransition());
    }

    /* renamed from: r */
    private static Object m3157r(AbstractC0585u abstractC0585u, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0585u.mo3491g(z ? fragment.getReturnTransition() : fragment.getExitTransition());
    }

    /* renamed from: s */
    static View m3158s(C0908a<String, View> c0908a, C0578h c0578h, Object obj, boolean z) {
        ArrayList<String> arrayList;
        C0529a c0529a = c0578h.f3243c;
        if (obj == null || c0908a == null || (arrayList = c0529a.f3192p) == null || arrayList.isEmpty()) {
            return null;
        }
        return c0908a.get((z ? c0529a.f3192p : c0529a.f3193q).get(0));
    }

    /* renamed from: t */
    private static Object m3159t(AbstractC0585u abstractC0585u, Fragment fragment, Fragment fragment2, boolean z) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return abstractC0585u.mo3486B(abstractC0585u.mo3491g(z ? fragment2.m33006xbb7ca7e6() : fragment.m33007x6eee98ec()));
    }

    /* renamed from: u */
    private static Object m3160u(AbstractC0585u abstractC0585u, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        return (obj == null || obj2 == null || fragment == null) ? true : z ? fragment.m33009x754b36cf() : fragment.getAllowEnterTransitionOverlap() ? abstractC0585u.mo3493n(obj2, obj, obj3) : abstractC0585u.mo3492m(obj2, obj, obj3);
    }

    /* renamed from: v */
    private static void m3161v(AbstractC0585u abstractC0585u, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment == null || obj == null || !fragment.mAdded || !fragment.mHidden || !fragment.mHiddenChanged) {
            return;
        }
        fragment.setHideReplaced(true);
        abstractC0585u.mo3496r(obj, fragment.getView(), arrayList);
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(fragment.mContainer, new RunnableC0572b(arrayList));
    }

    /* renamed from: w */
    private static AbstractC0585u m3162w() {
        try {
            return (AbstractC0585u) Class.forName("b.q.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: x */
    private static void m3163x(C0908a<String, String> c0908a, C0908a<String, View> c0908a2) {
        for (int size = c0908a.size() - 1; size >= 0; size--) {
            if (!c0908a2.containsKey(c0908a.mo5389m(size))) {
                c0908a.mo5387k(size);
            }
        }
    }

    /* renamed from: y */
    private static void m3164y(AbstractC0585u abstractC0585u, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(viewGroup, new RunnableC0574d(obj, abstractC0585u, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    /* renamed from: z */
    private static void m3165z(AbstractC0585u abstractC0585u, Object obj, Object obj2, C0908a<String, View> c0908a, boolean z, C0529a c0529a) {
        ArrayList<String> arrayList = c0529a.f3192p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = c0908a.get((z ? c0529a.f3193q : c0529a.f3192p).get(0));
        abstractC0585u.mo3499v(obj, view);
        if (obj2 == null) {
            return;
        }
        abstractC0585u.mo3499v(obj2, view);
    }
}
