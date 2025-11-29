package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.s;
import androidx.core.view.ViewCompat;
import androidx.core.view.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentTransition.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f1310a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b  reason: collision with root package name */
    private static final p f1311b;

    /* renamed from: c  reason: collision with root package name */
    private static final p f1312c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        final /* synthetic */ ArrayList o0;

        a(ArrayList arrayList) {
            this.o0 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a(this.o0, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        final /* synthetic */ Object o0;
        final /* synthetic */ p p0;
        final /* synthetic */ View q0;
        final /* synthetic */ Fragment r0;
        final /* synthetic */ ArrayList s0;
        final /* synthetic */ ArrayList t0;
        final /* synthetic */ ArrayList u0;
        final /* synthetic */ Object v0;

        b(Object obj, p pVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.o0 = obj;
            this.p0 = pVar;
            this.q0 = view;
            this.r0 = fragment;
            this.s0 = arrayList;
            this.t0 = arrayList2;
            this.u0 = arrayList3;
            this.v0 = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.o0;
            if (obj != null) {
                this.p0.b(obj, this.q0);
                this.t0.addAll(n.a(this.p0, this.o0, this.r0, this.s0, this.q0));
            }
            if (this.u0 != null) {
                if (this.v0 != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.q0);
                    this.p0.a(this.v0, this.u0, arrayList);
                }
                this.u0.clear();
                this.u0.add(this.q0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {
        final /* synthetic */ Fragment o0;
        final /* synthetic */ Fragment p0;
        final /* synthetic */ boolean q0;
        final /* synthetic */ b.b.a r0;
        final /* synthetic */ View s0;
        final /* synthetic */ p t0;
        final /* synthetic */ Rect u0;

        c(Fragment fragment, Fragment fragment2, boolean z, b.b.a aVar, View view, p pVar, Rect rect) {
            this.o0 = fragment;
            this.p0 = fragment2;
            this.q0 = z;
            this.r0 = aVar;
            this.s0 = view;
            this.t0 = pVar;
            this.u0 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a(this.o0, this.p0, this.q0, (b.b.a<String, View>) this.r0, false);
            View view = this.s0;
            if (view != null) {
                this.t0.a(view, this.u0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class d implements Runnable {
        final /* synthetic */ p o0;
        final /* synthetic */ b.b.a p0;
        final /* synthetic */ Object q0;
        final /* synthetic */ e r0;
        final /* synthetic */ ArrayList s0;
        final /* synthetic */ View t0;
        final /* synthetic */ Fragment u0;
        final /* synthetic */ Fragment v0;
        final /* synthetic */ boolean w0;
        final /* synthetic */ ArrayList x0;
        final /* synthetic */ Object y0;
        final /* synthetic */ Rect z0;

        d(p pVar, b.b.a aVar, Object obj, e eVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.o0 = pVar;
            this.p0 = aVar;
            this.q0 = obj;
            this.r0 = eVar;
            this.s0 = arrayList;
            this.t0 = view;
            this.u0 = fragment;
            this.v0 = fragment2;
            this.w0 = z;
            this.x0 = arrayList2;
            this.y0 = obj2;
            this.z0 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.b.a<String, View> a2 = n.a(this.o0, this.p0, this.q0, this.r0);
            if (a2 != null) {
                this.s0.addAll(a2.values());
                this.s0.add(this.t0);
            }
            n.a(this.u0, this.v0, this.w0, a2, false);
            Object obj = this.q0;
            if (obj != null) {
                this.o0.b(obj, this.x0, this.s0);
                View a3 = n.a(a2, this.r0, this.y0, this.w0);
                if (a3 != null) {
                    this.o0.a(a3, this.z0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public Fragment f1313a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1314b;

        /* renamed from: c  reason: collision with root package name */
        public androidx.fragment.app.a f1315c;

        /* renamed from: d  reason: collision with root package name */
        public Fragment f1316d;
        public boolean e;
        public androidx.fragment.app.a f;

        e() {
        }
    }

    static {
        f1311b = Build.VERSION.SDK_INT >= 21 ? new o() : null;
        f1312c = a();
    }

    private n() {
    }

    private static p a() {
        try {
            return (p) Class.forName("androidx.transition.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void b(h hVar, int i, e eVar, View view, b.b.a<String, String> aVar) {
        Fragment fragment;
        Fragment fragment2;
        p a2;
        Object obj;
        ViewGroup viewGroup = hVar.G0.a() ? (ViewGroup) hVar.G0.a(i) : null;
        if (viewGroup != null && (a2 = a((fragment2 = eVar.f1316d), (fragment = eVar.f1313a))) != null) {
            boolean z = eVar.f1314b;
            boolean z2 = eVar.e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a3 = a(a2, fragment, z);
            Object b2 = b(a2, fragment2, z2);
            Object b3 = b(a2, viewGroup, view, aVar, eVar, arrayList2, arrayList, a3, b2);
            if (a3 == null && b3 == null) {
                obj = b2;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b2;
            }
            ArrayList<View> a4 = a(a2, obj, fragment2, arrayList2, view);
            ArrayList<View> a5 = a(a2, a3, fragment, arrayList, view);
            a(a5, 4);
            Object a6 = a(a2, a3, obj, b3, fragment, z);
            if (a6 != null) {
                a(a2, obj, fragment2, a4);
                ArrayList<String> a7 = a2.a(arrayList);
                a2.a(a6, a3, a5, obj, a4, b3, arrayList);
                a2.a(viewGroup, a6);
                a2.a(viewGroup, arrayList2, arrayList, a7, aVar);
                a(a5, 0);
                a2.b(b3, arrayList2, arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(h hVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (hVar.E0 >= 1) {
            SparseArray sparseArray = new SparseArray();
            for (int i3 = i; i3 < i2; i3++) {
                androidx.fragment.app.a aVar = arrayList.get(i3);
                if (arrayList2.get(i3).booleanValue()) {
                    b(aVar, sparseArray, z);
                } else {
                    a(aVar, sparseArray, z);
                }
            }
            if (sparseArray.size() != 0) {
                View view = new View(hVar.F0.c());
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    int keyAt = sparseArray.keyAt(i4);
                    b.b.a<String, String> a2 = a(keyAt, arrayList, arrayList2, i, i2);
                    e eVar = (e) sparseArray.valueAt(i4);
                    if (z) {
                        b(hVar, keyAt, eVar, view, a2);
                    } else {
                        a(hVar, keyAt, eVar, view, a2);
                    }
                }
            }
        }
    }

    private static b.b.a<String, String> a(int i, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        b.b.a<String, String> aVar = new b.b.a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i4);
            if (aVar2.f(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = aVar2.o;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = aVar2.o;
                        arrayList4 = aVar2.p;
                    } else {
                        ArrayList<String> arrayList6 = aVar2.o;
                        arrayList3 = aVar2.p;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String remove = aVar.remove(str2);
                        if (remove != null) {
                            aVar.put(str, remove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    private static Object b(p pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReturnTransition();
        } else {
            obj = fragment.getExitTransition();
        }
        return pVar.b(obj);
    }

    private static Object b(p pVar, ViewGroup viewGroup, View view, b.b.a<String, String> aVar, e eVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        View view2;
        Fragment fragment = eVar.f1313a;
        Fragment fragment2 = eVar.f1316d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = eVar.f1314b;
        Object a2 = aVar.isEmpty() ? null : a(pVar, fragment, fragment2, z);
        b.b.a<String, View> b2 = b(pVar, aVar, a2, eVar);
        b.b.a<String, View> a3 = a(pVar, aVar, a2, eVar);
        if (aVar.isEmpty()) {
            if (b2 != null) {
                b2.clear();
            }
            if (a3 != null) {
                a3.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, b2, aVar.keySet());
            a(arrayList2, a3, aVar.values());
            obj3 = a2;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        a(fragment, fragment2, z, b2, true);
        if (obj3 != null) {
            arrayList2.add(view);
            pVar.b(obj3, view, arrayList);
            a(pVar, obj3, obj2, b2, eVar.e, eVar.f);
            Rect rect2 = new Rect();
            View a4 = a(a3, eVar, obj, z);
            if (a4 != null) {
                pVar.a(obj, rect2);
            }
            rect = rect2;
            view2 = a4;
        } else {
            view2 = null;
            rect = null;
        }
        z.a(viewGroup, new c(fragment, fragment2, z, a3, view2, pVar, rect));
        return obj3;
    }

    private static void a(p pVar, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            pVar.a(obj, fragment.getView(), arrayList);
            z.a(fragment.mContainer, new a(arrayList));
        }
    }

    private static void a(h hVar, int i, e eVar, View view, b.b.a<String, String> aVar) {
        Fragment fragment;
        Fragment fragment2;
        p a2;
        Object obj;
        ViewGroup viewGroup = hVar.G0.a() ? (ViewGroup) hVar.G0.a(i) : null;
        if (viewGroup != null && (a2 = a((fragment2 = eVar.f1316d), (fragment = eVar.f1313a))) != null) {
            boolean z = eVar.f1314b;
            boolean z2 = eVar.e;
            Object a3 = a(a2, fragment, z);
            Object b2 = b(a2, fragment2, z2);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a4 = a(a2, viewGroup, view, aVar, eVar, arrayList, arrayList2, a3, b2);
            if (a3 == null && a4 == null) {
                obj = b2;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b2;
            }
            ArrayList<View> a5 = a(a2, obj, fragment2, arrayList, view);
            Object obj2 = (a5 == null || a5.isEmpty()) ? null : obj;
            a2.a(a3, view);
            Object a6 = a(a2, a3, obj2, a4, fragment, eVar.f1314b);
            if (a6 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                a2.a(a6, a3, arrayList3, obj2, a5, a4, arrayList2);
                a(a2, viewGroup, fragment, view, arrayList2, a3, arrayList3, obj2, a5);
                a2.a((View) viewGroup, arrayList2, (Map<String, String>) aVar);
                a2.a(viewGroup, a6);
                a2.a(viewGroup, arrayList2, (Map<String, String>) aVar);
            }
        }
    }

    private static b.b.a<String, View> b(p pVar, b.b.a<String, String> aVar, Object obj, e eVar) {
        s sVar;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = eVar.f1316d;
        b.b.a<String, View> aVar2 = new b.b.a<>();
        pVar.a((Map<String, View>) aVar2, fragment.requireView());
        androidx.fragment.app.a aVar3 = eVar.f;
        if (eVar.e) {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar3.p;
        } else {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar3.o;
        }
        aVar2.c(arrayList);
        if (sVar != null) {
            sVar.a(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar2.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(ViewCompat.V(view))) {
                    aVar.put(ViewCompat.V(view), aVar.remove(str));
                }
            }
        } else {
            aVar.c(aVar2.keySet());
        }
        return aVar2;
    }

    private static void a(p pVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        z.a(viewGroup, new b(obj, pVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static p a(Fragment fragment, Fragment fragment2) {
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
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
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
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        p pVar = f1311b;
        if (pVar != null && a(pVar, arrayList)) {
            return f1311b;
        }
        p pVar2 = f1312c;
        if (pVar2 != null && a(pVar2, arrayList)) {
            return f1312c;
        }
        if (f1311b == null && f1312c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static void b(androidx.fragment.app.a aVar, SparseArray<e> sparseArray, boolean z) {
        if (aVar.K.G0.a()) {
            for (int size = aVar.f1302a.size() - 1; size >= 0; size--) {
                a(aVar, aVar.f1302a.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b() {
        return (f1311b == null && f1312c == null) ? false : true;
    }

    private static boolean a(p pVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!pVar.a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static Object a(p pVar, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            obj = fragment2.getSharedElementReturnTransition();
        } else {
            obj = fragment.getSharedElementEnterTransition();
        }
        return pVar.c(pVar.b(obj));
    }

    private static Object a(p pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReenterTransition();
        } else {
            obj = fragment.getEnterTransition();
        }
        return pVar.b(obj);
    }

    private static void a(ArrayList<View> arrayList, b.b.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View d2 = aVar.d(size);
            if (collection.contains(ViewCompat.V(d2))) {
                arrayList.add(d2);
            }
        }
    }

    private static Object a(p pVar, ViewGroup viewGroup, View view, b.b.a<String, String> aVar, e eVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        b.b.a<String, String> aVar2;
        Object obj3;
        Object obj4;
        Rect rect;
        Fragment fragment = eVar.f1313a;
        Fragment fragment2 = eVar.f1316d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = eVar.f1314b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            obj3 = null;
        } else {
            obj3 = a(pVar, fragment, fragment2, z);
            aVar2 = aVar;
        }
        b.b.a<String, View> b2 = b(pVar, aVar2, obj3, eVar);
        if (aVar.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(b2.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        a(fragment, fragment2, z, b2, true);
        if (obj4 != null) {
            rect = new Rect();
            pVar.b(obj4, view, arrayList);
            a(pVar, obj4, obj2, b2, eVar.e, eVar.f);
            if (obj != null) {
                pVar.a(obj, rect);
            }
        } else {
            rect = null;
        }
        z.a(viewGroup, new d(pVar, aVar, obj4, eVar, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj4;
    }

    static b.b.a<String, View> a(p pVar, b.b.a<String, String> aVar, Object obj, e eVar) {
        s sVar;
        ArrayList<String> arrayList;
        String a2;
        Fragment fragment = eVar.f1313a;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        b.b.a<String, View> aVar2 = new b.b.a<>();
        pVar.a((Map<String, View>) aVar2, view);
        androidx.fragment.app.a aVar3 = eVar.f1315c;
        if (eVar.f1314b) {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar3.o;
        } else {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar3.p;
        }
        if (arrayList != null) {
            aVar2.c(arrayList);
            aVar2.c(aVar.values());
        }
        if (sVar != null) {
            sVar.a(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar2.get(str);
                if (view2 == null) {
                    String a3 = a(aVar, str);
                    if (a3 != null) {
                        aVar.remove(a3);
                    }
                } else if (!str.equals(ViewCompat.V(view2)) && (a2 = a(aVar, str)) != null) {
                    aVar.put(a2, ViewCompat.V(view2));
                }
            }
        } else {
            a(aVar, aVar2);
        }
        return aVar2;
    }

    private static String a(b.b.a<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.d(i))) {
                return aVar.b(i);
            }
        }
        return null;
    }

    static View a(b.b.a<String, View> aVar, e eVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        String str;
        androidx.fragment.app.a aVar2 = eVar.f1315c;
        if (obj == null || aVar == null || (arrayList = aVar2.o) == null || arrayList.isEmpty()) {
            return null;
        }
        if (z) {
            str = aVar2.o.get(0);
        } else {
            str = aVar2.p.get(0);
        }
        return aVar.get(str);
    }

    private static void a(p pVar, Object obj, Object obj2, b.b.a<String, View> aVar, boolean z, androidx.fragment.app.a aVar2) {
        String str;
        ArrayList<String> arrayList = aVar2.o;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z) {
                str = aVar2.p.get(0);
            } else {
                str = aVar2.o.get(0);
            }
            View view = aVar.get(str);
            pVar.c(obj, view);
            if (obj2 != null) {
                pVar.c(obj2, view);
            }
        }
    }

    private static void a(b.b.a<String, String> aVar, b.b.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.d(size))) {
                aVar.c(size);
            }
        }
    }

    static void a(Fragment fragment, Fragment fragment2, boolean z, b.b.a<String, View> aVar, boolean z2) {
        s sVar;
        if (z) {
            sVar = fragment2.getEnterTransitionCallback();
        } else {
            sVar = fragment.getEnterTransitionCallback();
        }
        if (sVar != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(aVar.b(i));
                arrayList.add(aVar.d(i));
            }
            if (z2) {
                sVar.b(arrayList2, arrayList, null);
            } else {
                sVar.a(arrayList2, arrayList, (List<View>) null);
            }
        }
    }

    static ArrayList<View> a(p pVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            pVar.a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        pVar.a(obj, arrayList2);
        return arrayList2;
    }

    static void a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    private static Object a(p pVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean z2;
        if (obj == null || obj2 == null || fragment == null) {
            z2 = true;
        } else if (z) {
            z2 = fragment.getAllowReturnTransitionOverlap();
        } else {
            z2 = fragment.getAllowEnterTransitionOverlap();
        }
        if (z2) {
            return pVar.b(obj2, obj, obj3);
        }
        return pVar.a(obj2, obj, obj3);
    }

    public static void a(androidx.fragment.app.a aVar, SparseArray<e> sparseArray, boolean z) {
        int size = aVar.f1302a.size();
        for (int i = 0; i < size; i++) {
            a(aVar, aVar.f1302a.get(i), sparseArray, false, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0041, code lost:
        if (r10.mAdded != false) goto L_0x0094;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0076, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0092, code lost:
        if (r10.mHidden == false) goto L_0x0094;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0094, code lost:
        r1 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(androidx.fragment.app.a r16, androidx.fragment.app.m.a r17, android.util.SparseArray<androidx.fragment.app.n.e> r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.n.a(androidx.fragment.app.a, androidx.fragment.app.m$a, android.util.SparseArray, boolean, boolean):void");
    }

    private static e a(e eVar, SparseArray<e> sparseArray, int i) {
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        sparseArray.put(i, eVar2);
        return eVar2;
    }
}
