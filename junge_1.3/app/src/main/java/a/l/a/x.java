package a.l.a;

import a.e.g;
import a.h.j.m;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f1109a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b  reason: collision with root package name */
    public static final c0 f1110b;

    /* renamed from: c  reason: collision with root package name */
    public static final c0 f1111c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Fragment f1112a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1113b;

        /* renamed from: c  reason: collision with root package name */
        public a.l.a.a f1114c;

        /* renamed from: d  reason: collision with root package name */
        public Fragment f1115d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1116e;

        /* renamed from: f  reason: collision with root package name */
        public a.l.a.a f1117f;
    }

    static {
        c0 c0Var = null;
        f1110b = Build.VERSION.SDK_INT >= 21 ? new y() : null;
        try {
            c0Var = (c0) Class.forName("a.t.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
        f1111c = c0Var;
    }

    public static void a(ArrayList<View> arrayList, a.e.a<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.f601d - 1; i >= 0; i--) {
            View k = aVar.k(i);
            if (collection.contains(m.k(k))) {
                arrayList.add(k);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0038, code lost:
        if (r6.l != false) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0074, code lost:
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0086, code lost:
        if (r6.z == false) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0088, code lost:
        r12 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00eb A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(a.l.a.a r11, a.l.a.s.a r12, android.util.SparseArray<a.l.a.x.a> r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.l.a.x.b(a.l.a.a, a.l.a.s$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(Fragment fragment, Fragment fragment2, boolean z, a.e.a<String, View> aVar, boolean z2) {
        if (z) {
            fragment2.l();
        } else {
            fragment.l();
        }
    }

    public static boolean d(c0 c0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!c0Var.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static a.e.a<String, View> e(c0 c0Var, a.e.a<String, String> aVar, Object obj, a aVar2) {
        ArrayList<String> arrayList;
        Fragment fragment = aVar2.f1112a;
        View view = fragment.F;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        a.e.a<String, View> aVar3 = new a.e.a<>();
        c0Var.i(aVar3, view);
        a.l.a.a aVar4 = aVar2.f1114c;
        if (aVar2.f1113b) {
            arrayList = aVar4.o;
        } else {
            fragment.l();
            arrayList = aVar4.p;
        }
        if (arrayList != null) {
            g.k(aVar3, arrayList);
            g.k(aVar3, aVar.values());
        }
        int i = aVar.f601d;
        while (true) {
            i--;
            if (i < 0) {
                return aVar3;
            }
            if (!aVar3.containsKey(aVar.k(i))) {
                aVar.i(i);
            }
        }
    }

    public static a.e.a<String, View> f(c0 c0Var, a.e.a<String, String> aVar, Object obj, a aVar2) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = aVar2.f1115d;
        a.e.a<String, View> aVar3 = new a.e.a<>();
        c0Var.i(aVar3, fragment.S());
        a.l.a.a aVar4 = aVar2.f1117f;
        if (aVar2.f1116e) {
            fragment.l();
            arrayList = aVar4.p;
        } else {
            arrayList = aVar4.o;
        }
        g.k(aVar3, arrayList);
        g.k(aVar, aVar3.keySet());
        return aVar3;
    }

    public static c0 g(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            fragment.m();
            Object r = fragment.r();
            if (r != null) {
                arrayList.add(r);
            }
            Object t = fragment.t();
            if (t != null) {
                arrayList.add(t);
            }
        }
        if (fragment2 != null) {
            fragment2.k();
            Object q = fragment2.q();
            if (q != null) {
                arrayList.add(q);
            }
            fragment2.s();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        c0 c0Var = f1110b;
        if (c0Var != null && d(c0Var, arrayList)) {
            return c0Var;
        }
        c0 c0Var2 = f1111c;
        if (c0Var2 != null && d(c0Var2, arrayList)) {
            return c0Var2;
        }
        if (c0Var == null && c0Var2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList<View> h(c0 c0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.F;
        if (view2 != null) {
            c0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        c0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(c0 c0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.q();
        } else {
            fragment.k();
        }
        return c0Var.g(obj);
    }

    public static Object j(c0 c0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.r();
        } else {
            fragment.m();
        }
        return c0Var.g(obj);
    }

    public static View k(a.e.a<String, View> aVar, a aVar2, Object obj, boolean z) {
        ArrayList<String> arrayList;
        a.l.a.a aVar3 = aVar2.f1114c;
        if (obj == null || aVar == null || (arrayList = aVar3.o) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z ? aVar3.o : aVar3.p).get(0));
    }

    public static Object l(c0 c0Var, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (z) {
            obj = fragment2.t();
        } else {
            fragment.s();
            obj = null;
        }
        return c0Var.u(c0Var.g(obj));
    }

    public static void m(c0 c0Var, Object obj, Object obj2, a.e.a<String, View> aVar, boolean z, a.l.a.a aVar2) {
        ArrayList<String> arrayList = aVar2.o;
        if (arrayList != null && !arrayList.isEmpty()) {
            View view = aVar.get((z ? aVar2.p : aVar2.o).get(0));
            c0Var.r(obj, view);
            if (obj2 != null) {
                c0Var.r(obj2, view);
            }
        }
    }

    public static void n(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0431 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(a.l.a.k r38, java.util.ArrayList<a.l.a.a> r39, java.util.ArrayList<java.lang.Boolean> r40, int r41, int r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.l.a.x.o(a.l.a.k, java.util.ArrayList, java.util.ArrayList, int, int, boolean):void");
    }
}
