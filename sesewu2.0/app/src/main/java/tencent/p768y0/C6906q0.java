package tencent.p768y0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p643u.ArrayMap;
import tencent.p643u.MapCollections;

/* compiled from: FragmentTransition.java */
/* renamed from: tencent.y0.q0 */
/* loaded from: classes.dex */
public class C6906q0 {

    /* renamed from: a */
    public static final int[] f26088a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    public static final FragmentTransitionImpl f26089b = new FragmentTransitionCompat21();

    /* renamed from: c */
    public static final FragmentTransitionImpl f26090c;

    /* compiled from: FragmentTransition.java */
    /* renamed from: tencent.y0.q0$a */
    /* loaded from: classes.dex */
    public interface AbstractC6907a {
    }

    /* compiled from: FragmentTransition.java */
    /* renamed from: tencent.y0.q0$b */
    /* loaded from: classes.dex */
    public static class C6908b {

        /* renamed from: a */
        public Fragment f26091a;

        /* renamed from: b */
        public boolean f26092b;

        /* renamed from: c */
        public BackStackRecord f26093c;

        /* renamed from: d */
        public Fragment f26094d;

        /* renamed from: e */
        public boolean f26095e;

        /* renamed from: f */
        public BackStackRecord f26096f;
    }

    static {
        FragmentTransitionImpl s0Var;
        try {
            s0Var = (FragmentTransitionImpl) Class.forName("tencent.o1.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s0Var = null;
        }
        f26090c = s0Var;
    }

    /* renamed from: a */
    public static void m885a(ArrayList<View> arrayList, ArrayMap<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.f20933c - 1; i >= 0; i--) {
            View l = aVar.m3226l(i);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (collection.contains(l.getTransitionName())) {
                arrayList.add(l);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0039, code lost:
        if (r0.f26018k != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0077, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0089, code lost:
        if (r0.f26032y != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008b, code lost:
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m884b(tencent.p768y0.BackStackRecord r8, tencent.p768y0.FragmentTransaction.C6884a r9, android.util.SparseArray<tencent.p768y0.C6906q0.C6908b> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.C6906q0.m884b(tencent.y0.a, tencent.y0.j0$a, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: c */
    public static void m883c(Fragment mVar, Fragment mVar2, boolean z, ArrayMap<String, View> aVar, boolean z2) {
        if (z) {
            mVar2.m963E();
        } else {
            mVar.m963E();
        }
    }

    /* renamed from: d */
    public static boolean m882d(FragmentTransitionImpl s0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!s0Var.mo864e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static ArrayMap<String, View> m881e(FragmentTransitionImpl s0Var, ArrayMap<String, String> aVar, Object obj, C6908b bVar) {
        ArrayList<String> arrayList;
        Fragment mVar = bVar.f26091a;
        View view = mVar.f25994P;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        ArrayMap<String, View> aVar2 = new ArrayMap<>();
        s0Var.m860i(aVar2, view);
        BackStackRecord aVar3 = bVar.f26093c;
        if (bVar.f26092b) {
            mVar.m957H();
            arrayList = aVar3.f25955m;
        } else {
            mVar.m963E();
            arrayList = aVar3.f25956n;
        }
        if (arrayList != null) {
            MapCollections.m3240k(aVar2, arrayList);
            MapCollections.m3240k(aVar2, aVar.values());
        }
        m873m(aVar, aVar2);
        return aVar2;
    }

    /* renamed from: f */
    public static ArrayMap<String, View> m880f(FragmentTransitionImpl s0Var, ArrayMap<String, String> aVar, Object obj, C6908b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment mVar = bVar.f26094d;
        ArrayMap<String, View> aVar2 = new ArrayMap<>();
        s0Var.m860i(aVar2, mVar.m944N0());
        BackStackRecord aVar3 = bVar.f26096f;
        if (bVar.f26095e) {
            mVar.m963E();
            arrayList = aVar3.f25956n;
        } else {
            mVar.m957H();
            arrayList = aVar3.f25955m;
        }
        if (arrayList != null) {
            MapCollections.m3240k(aVar2, arrayList);
        }
        MapCollections.m3240k(aVar, aVar2.keySet());
        return aVar2;
    }

    /* renamed from: g */
    public static FragmentTransitionImpl m879g(Fragment mVar, Fragment mVar2) {
        ArrayList arrayList = new ArrayList();
        if (mVar != null) {
            mVar.m959G();
            Object R = mVar.m937R();
            if (R != null) {
                arrayList.add(R);
            }
            Object T = mVar.m933T();
            if (T != null) {
                arrayList.add(T);
            }
        }
        if (mVar2 != null) {
            mVar2.m964D();
            Object P = mVar2.m941P();
            if (P != null) {
                arrayList.add(P);
            }
            mVar2.m935S();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        FragmentTransitionImpl s0Var = f26089b;
        if (m882d(s0Var, arrayList)) {
            return s0Var;
        }
        FragmentTransitionImpl s0Var2 = f26090c;
        if (s0Var2 != null && m882d(s0Var2, arrayList)) {
            return s0Var2;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: h */
    public static ArrayList<View> m878h(FragmentTransitionImpl s0Var, Object obj, Fragment mVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = mVar.f25994P;
        if (view2 != null) {
            s0Var.m863f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        s0Var.mo867b(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: i */
    public static Object m877i(FragmentTransitionImpl s0Var, Fragment mVar, boolean z) {
        Object obj = null;
        if (mVar == null) {
            return null;
        }
        if (z) {
            obj = mVar.m941P();
        } else {
            mVar.m964D();
        }
        return s0Var.mo862g(obj);
    }

    /* renamed from: j */
    public static Object m876j(FragmentTransitionImpl s0Var, Fragment mVar, boolean z) {
        Object obj = null;
        if (mVar == null) {
            return null;
        }
        if (z) {
            obj = mVar.m937R();
        } else {
            mVar.m959G();
        }
        return s0Var.mo862g(obj);
    }

    /* renamed from: k */
    public static View m875k(ArrayMap<String, View> aVar, C6908b bVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        String str;
        BackStackRecord aVar2 = bVar.f26093c;
        if (obj == null || aVar == null || (arrayList = aVar2.f25955m) == null || arrayList.isEmpty()) {
            return null;
        }
        if (z) {
            str = aVar2.f25955m.get(0);
        } else {
            str = aVar2.f25956n.get(0);
        }
        return aVar.get(str);
    }

    /* renamed from: l */
    public static Object m874l(FragmentTransitionImpl s0Var, Fragment mVar, Fragment mVar2, boolean z) {
        Object obj;
        if (z) {
            obj = mVar2.m933T();
        } else {
            mVar.m935S();
            obj = null;
        }
        return s0Var.mo844y(s0Var.mo862g(obj));
    }

    /* renamed from: m */
    public static void m873m(ArrayMap<String, String> aVar, ArrayMap<String, View> aVar2) {
        int i = aVar.f20933c;
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            if (!aVar2.containsKey(aVar.m3226l(i))) {
                aVar.mo3228j(i);
            }
        }
    }

    /* renamed from: n */
    public static void m872n(FragmentTransitionImpl s0Var, Object obj, Object obj2, ArrayMap<String, View> aVar, boolean z, BackStackRecord aVar2) {
        String str;
        ArrayList<String> arrayList = aVar2.f25955m;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z) {
                str = aVar2.f25956n.get(0);
            } else {
                str = aVar2.f25955m.get(0);
            }
            View view = aVar.get(str);
            s0Var.mo849t(obj, view);
            if (obj2 != null) {
                s0Var.mo849t(obj2, view);
            }
        }
    }

    /* renamed from: o */
    public static void m871o(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0230  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m870p(android.content.Context r37, tencent.p768y0.FragmentContainer r38, java.util.ArrayList<tencent.p768y0.BackStackRecord> r39, java.util.ArrayList<java.lang.Boolean> r40, int r41, int r42, boolean r43, tencent.p768y0.C6906q0.AbstractC6907a r44) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.C6906q0.m870p(android.content.Context, tencent.y0.v, java.util.ArrayList, java.util.ArrayList, int, int, boolean, tencent.y0.q0$a):void");
    }
}
