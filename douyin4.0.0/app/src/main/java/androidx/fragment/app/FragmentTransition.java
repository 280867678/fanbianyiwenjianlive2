package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.p013b.ArrayMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.n */
/* loaded from: classes.dex */
public class FragmentTransition {

    /* renamed from: a */
    private static final int[] f6624a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    private static final FragmentTransitionImpl f6625b;

    /* renamed from: c */
    private static final FragmentTransitionImpl f6626c;

    static {
        f6625b = Build.VERSION.SDK_INT >= 21 ? new FragmentTransitionCompat21() : null;
        f6626c = m37473b();
    }

    /* renamed from: b */
    private static FragmentTransitionImpl m37473b() {
        try {
            return (FragmentTransitionImpl) Class.forName("androidx.transition.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m37487a(FragmentManagerImpl hVar, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (hVar.f6509s >= 1) {
            SparseArray sparseArray = new SparseArray();
            for (int i3 = i; i3 < i2; i3++) {
                BackStackRecord aVar = arrayList.get(i3);
                if (arrayList2.get(i3).booleanValue()) {
                    m37472b(aVar, sparseArray, z);
                } else {
                    m37490a(aVar, sparseArray, z);
                }
            }
            if (sparseArray.size() != 0) {
                View view = new View(hVar.f6510t.m37703i());
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    int keyAt = sparseArray.keyAt(i4);
                    ArrayMap<String, String> a = m37496a(keyAt, arrayList, arrayList2, i, i2);
                    C0734a aVar2 = (C0734a) sparseArray.valueAt(i4);
                    if (z) {
                        m37488a(hVar, keyAt, aVar2, view, a);
                    } else {
                        m37471b(hVar, keyAt, aVar2, view, a);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static ArrayMap<String, String> m37496a(int i, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayMap<String, String> aVar = new ArrayMap<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            BackStackRecord aVar2 = arrayList.get(i4);
            if (aVar2.m37772b(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                if (aVar2.f6601D != null) {
                    int size = aVar2.f6601D.size();
                    if (booleanValue) {
                        arrayList3 = aVar2.f6601D;
                        arrayList4 = aVar2.f6602E;
                    } else {
                        ArrayList<String> arrayList5 = aVar2.f6601D;
                        arrayList3 = aVar2.f6602E;
                        arrayList4 = arrayList5;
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

    /* renamed from: a */
    private static void m37488a(FragmentManagerImpl hVar, int i, C0734a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = hVar.f6511u.mo37719a() ? (ViewGroup) hVar.f6511u.mo37718a(i) : null;
        if (viewGroup != null && (a = m37492a((fragment2 = aVar.f6658d), (fragment = aVar.f6655a))) != null) {
            boolean z = aVar.f6656b;
            boolean z2 = aVar.f6659e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a2 = m37481a(a, fragment, z);
            Object b = m37468b(a, fragment2, z2);
            Object a3 = m37485a(a, viewGroup, view, aVar2, aVar, arrayList2, arrayList, a2, b);
            if (a2 == null && a3 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a4 = m37479a(a, obj, fragment2, arrayList2, view);
            ArrayList<View> a5 = m37479a(a, a2, fragment, arrayList, view);
            m37475a(a5, 4);
            Object a6 = m37477a(a, a2, obj, a3, fragment, z);
            if (a6 != null) {
                m37480a(a, obj, fragment2, a4);
                ArrayList<String> a7 = a.m37462a(arrayList);
                a.mo35455a(a6, a2, a5, obj, a4, a3, arrayList);
                a.mo35462a(viewGroup, a6);
                a.m37465a(viewGroup, arrayList2, arrayList, a7, aVar2);
                m37475a(a5, 0);
                a.mo35453a(a3, arrayList2, arrayList);
            }
        }
    }

    /* renamed from: a */
    private static void m37480a(FragmentTransitionImpl pVar, Object obj, Fragment fragment, final ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            pVar.mo35450b(obj, fragment.getView(), arrayList);
            OneShotPreDrawListener.m38317a(fragment.mContainer, new Runnable() { // from class: androidx.fragment.app.n.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentTransition.m37475a(arrayList, 4);
                }
            });
        }
    }

    /* renamed from: b */
    private static void m37471b(FragmentManagerImpl hVar, int i, C0734a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = hVar.f6511u.mo37719a() ? (ViewGroup) hVar.f6511u.mo37718a(i) : null;
        if (viewGroup != null && (a = m37492a((fragment2 = aVar.f6658d), (fragment = aVar.f6655a))) != null) {
            boolean z = aVar.f6656b;
            boolean z2 = aVar.f6659e;
            Object a2 = m37481a(a, fragment, z);
            Object b = m37468b(a, fragment2, z2);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object b2 = m37470b(a, viewGroup, view, aVar2, aVar, arrayList, arrayList2, a2, b);
            if (a2 == null && b2 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a3 = m37479a(a, obj, fragment2, arrayList, view);
            Object obj2 = (a3 == null || a3.isEmpty()) ? null : obj;
            a.mo35451b(a2, view);
            Object a4 = m37477a(a, a2, obj2, b2, fragment, aVar.f6656b);
            if (a4 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                a.mo35455a(a4, a2, arrayList3, obj2, a3, b2, arrayList2);
                m37484a(a, viewGroup, fragment, view, arrayList2, a2, arrayList3, obj2, a3);
                a.m37464a((View) viewGroup, arrayList2, (Map<String, String>) aVar2);
                a.mo35462a(viewGroup, a4);
                a.m37463a(viewGroup, arrayList2, (Map<String, String>) aVar2);
            }
        }
    }

    /* renamed from: a */
    private static void m37484a(final FragmentTransitionImpl pVar, ViewGroup viewGroup, final Fragment fragment, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        OneShotPreDrawListener.m38317a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.2
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    pVar.mo35446c(obj3, view);
                    arrayList2.addAll(FragmentTransition.m37479a(pVar, obj, fragment, arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        pVar.mo35448b(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    /* renamed from: a */
    private static FragmentTransitionImpl m37492a(Fragment fragment, Fragment fragment2) {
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
        FragmentTransitionImpl pVar = f6625b;
        if (pVar != null && m37476a(pVar, arrayList)) {
            return f6625b;
        }
        FragmentTransitionImpl pVar2 = f6626c;
        if (pVar2 != null && m37476a(pVar2, arrayList)) {
            return f6626c;
        }
        if (f6625b == null && f6626c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: a */
    private static boolean m37476a(FragmentTransitionImpl pVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!pVar.mo35460a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Object m37482a(FragmentTransitionImpl pVar, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            obj = fragment2.getSharedElementReturnTransition();
        } else {
            obj = fragment.getSharedElementEnterTransition();
        }
        return pVar.mo35447c(pVar.mo35452b(obj));
    }

    /* renamed from: a */
    private static Object m37481a(FragmentTransitionImpl pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReenterTransition();
        } else {
            obj = fragment.getEnterTransition();
        }
        return pVar.mo35452b(obj);
    }

    /* renamed from: b */
    private static Object m37468b(FragmentTransitionImpl pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReturnTransition();
        } else {
            obj = fragment.getExitTransition();
        }
        return pVar.mo35452b(obj);
    }

    /* renamed from: a */
    private static Object m37485a(final FragmentTransitionImpl pVar, ViewGroup viewGroup, View view, ArrayMap<String, String> aVar, C0734a aVar2, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final Rect rect;
        final View view2;
        final Fragment fragment = aVar2.f6655a;
        final Fragment fragment2 = aVar2.f6658d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.f6656b;
        Object a = aVar.isEmpty() ? null : m37482a(pVar, fragment, fragment2, z);
        ArrayMap<String, View> b = m37469b(pVar, aVar, a, aVar2);
        final ArrayMap<String, View> a2 = m37483a(pVar, aVar, a, aVar2);
        if (aVar.isEmpty()) {
            if (b != null) {
                b.clear();
            }
            if (a2 != null) {
                a2.clear();
            }
            obj3 = null;
        } else {
            m37474a(arrayList, b, aVar.keySet());
            m37474a(arrayList2, a2, aVar.values());
            obj3 = a;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m37491a(fragment, fragment2, z, b, true);
        if (obj3 != null) {
            arrayList2.add(view);
            pVar.mo35457a(obj3, view, arrayList);
            m37478a(pVar, obj3, obj2, b, aVar2.f6659e, aVar2.f6660f);
            Rect rect2 = new Rect();
            View a3 = m37494a(a2, aVar2, obj, z);
            if (a3 != null) {
                pVar.mo35459a(obj, rect2);
            }
            rect = rect2;
            view2 = a3;
        } else {
            view2 = null;
            rect = null;
        }
        OneShotPreDrawListener.m38317a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentTransition.m37491a(Fragment.this, fragment2, z, (ArrayMap<String, View>) a2, false);
                View view3 = view2;
                if (view3 != null) {
                    pVar.m37466a(view3, rect);
                }
            }
        });
        return obj3;
    }

    /* renamed from: a */
    private static void m37474a(ArrayList<View> arrayList, ArrayMap<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View c = aVar.m42199c(size);
            if (collection.contains(ViewCompat.m39100R(c))) {
                arrayList.add(c);
            }
        }
    }

    /* renamed from: b */
    private static Object m37470b(final FragmentTransitionImpl pVar, ViewGroup viewGroup, final View view, final ArrayMap<String, String> aVar, final C0734a aVar2, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        ArrayMap<String, String> aVar3;
        Object obj3;
        final Object obj4;
        final Rect rect;
        final Fragment fragment = aVar2.f6655a;
        final Fragment fragment2 = aVar2.f6658d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.f6656b;
        if (aVar.isEmpty()) {
            aVar3 = aVar;
            obj3 = null;
        } else {
            obj3 = m37482a(pVar, fragment, fragment2, z);
            aVar3 = aVar;
        }
        ArrayMap<String, View> b = m37469b(pVar, aVar3, obj3, aVar2);
        if (aVar.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(b.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        m37491a(fragment, fragment2, z, b, true);
        if (obj4 != null) {
            rect = new Rect();
            pVar.mo35457a(obj4, view, arrayList);
            m37478a(pVar, obj4, obj2, b, aVar2.f6659e, aVar2.f6660f);
            if (obj != null) {
                pVar.mo35459a(obj, rect);
            }
        } else {
            rect = null;
        }
        OneShotPreDrawListener.m38317a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayMap<String, View> a = FragmentTransition.m37483a(FragmentTransitionImpl.this, aVar, obj4, aVar2);
                if (a != null) {
                    arrayList2.addAll(a.values());
                    arrayList2.add(view);
                }
                FragmentTransition.m37491a(fragment, fragment2, z, a, false);
                Object obj5 = obj4;
                if (obj5 != null) {
                    FragmentTransitionImpl.this.mo35453a(obj5, arrayList, arrayList2);
                    View a2 = FragmentTransition.m37494a(a, aVar2, obj, z);
                    if (a2 != null) {
                        FragmentTransitionImpl.this.m37466a(a2, rect);
                    }
                }
            }
        });
        return obj4;
    }

    /* renamed from: b */
    private static ArrayMap<String, View> m37469b(FragmentTransitionImpl pVar, ArrayMap<String, String> aVar, Object obj, C0734a aVar2) {
        SharedElementCallback sVar;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = aVar2.f6658d;
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        pVar.m37457a((Map<String, View>) aVar3, fragment.requireView());
        BackStackRecord aVar4 = aVar2.f6660f;
        if (aVar2.f6659e) {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar4.f6602E;
        } else {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar4.f6601D;
        }
        aVar3.m42311c(arrayList);
        if (sVar != null) {
            sVar.m39796a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar3.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(ViewCompat.m39100R(view))) {
                    aVar.put(ViewCompat.m39100R(view), aVar.remove(str));
                }
            }
        } else {
            aVar.m42311c(aVar3.keySet());
        }
        return aVar3;
    }

    /* renamed from: a */
    static ArrayMap<String, View> m37483a(FragmentTransitionImpl pVar, ArrayMap<String, String> aVar, Object obj, C0734a aVar2) {
        SharedElementCallback sVar;
        ArrayList<String> arrayList;
        String a;
        Fragment fragment = aVar2.f6655a;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        pVar.m37457a((Map<String, View>) aVar3, view);
        BackStackRecord aVar4 = aVar2.f6657c;
        if (aVar2.f6656b) {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar4.f6601D;
        } else {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar4.f6602E;
        }
        if (arrayList != null) {
            aVar3.m42311c(arrayList);
            aVar3.m42311c(aVar.values());
        }
        if (sVar != null) {
            sVar.m39796a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar3.get(str);
                if (view2 == null) {
                    String a2 = m37493a(aVar, str);
                    if (a2 != null) {
                        aVar.remove(a2);
                    }
                } else if (!str.equals(ViewCompat.m39100R(view2)) && (a = m37493a(aVar, str)) != null) {
                    aVar.put(a, ViewCompat.m39100R(view2));
                }
            }
        } else {
            m37495a(aVar, aVar3);
        }
        return aVar3;
    }

    /* renamed from: a */
    private static String m37493a(ArrayMap<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.m42199c(i))) {
                return aVar.m42201b(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    static View m37494a(ArrayMap<String, View> aVar, C0734a aVar2, Object obj, boolean z) {
        String str;
        BackStackRecord aVar3 = aVar2.f6657c;
        if (obj == null || aVar == null || aVar3.f6601D == null || aVar3.f6601D.isEmpty()) {
            return null;
        }
        if (z) {
            str = aVar3.f6601D.get(0);
        } else {
            str = aVar3.f6602E.get(0);
        }
        return aVar.get(str);
    }

    /* renamed from: a */
    private static void m37478a(FragmentTransitionImpl pVar, Object obj, Object obj2, ArrayMap<String, View> aVar, boolean z, BackStackRecord aVar2) {
        String str;
        if (aVar2.f6601D != null && !aVar2.f6601D.isEmpty()) {
            if (z) {
                str = aVar2.f6602E.get(0);
            } else {
                str = aVar2.f6601D.get(0);
            }
            View view = aVar.get(str);
            pVar.mo35458a(obj, view);
            if (obj2 != null) {
                pVar.mo35458a(obj2, view);
            }
        }
    }

    /* renamed from: a */
    private static void m37495a(ArrayMap<String, String> aVar, ArrayMap<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m42199c(size))) {
                aVar.mo27354d(size);
            }
        }
    }

    /* renamed from: a */
    static void m37491a(Fragment fragment, Fragment fragment2, boolean z, ArrayMap<String, View> aVar, boolean z2) {
        SharedElementCallback sVar;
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
                arrayList2.add(aVar.m42201b(i));
                arrayList.add(aVar.m42199c(i));
            }
            if (z2) {
                sVar.m39797a(arrayList2, arrayList, (List<View>) null);
            } else {
                sVar.m39795b(arrayList2, arrayList, null);
            }
        }
    }

    /* renamed from: a */
    static ArrayList<View> m37479a(FragmentTransitionImpl pVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            pVar.m37461a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        pVar.mo35454a(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    static void m37475a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    private static Object m37477a(FragmentTransitionImpl pVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean z2;
        if (obj == null || obj2 == null || fragment == null) {
            z2 = true;
        } else if (z) {
            z2 = fragment.getAllowReturnTransitionOverlap();
        } else {
            z2 = fragment.getAllowEnterTransitionOverlap();
        }
        if (z2) {
            return pVar.mo35456a(obj2, obj, obj3);
        }
        return pVar.mo35449b(obj2, obj, obj3);
    }

    /* renamed from: a */
    public static void m37490a(BackStackRecord aVar, SparseArray<C0734a> sparseArray, boolean z) {
        int size = aVar.f6605p.size();
        for (int i = 0; i < size; i++) {
            m37489a(aVar, aVar.f6605p.get(i), sparseArray, false, z);
        }
    }

    /* renamed from: b */
    public static void m37472b(BackStackRecord aVar, SparseArray<C0734a> sparseArray, boolean z) {
        if (aVar.f6457b.f6511u.mo37719a()) {
            for (int size = aVar.f6605p.size() - 1; size >= 0; size--) {
                m37489a(aVar, aVar.f6605p.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m37497a() {
        return (f6625b == null && f6626c == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m37489a(androidx.fragment.app.BackStackRecord r16, androidx.fragment.app.FragmentTransaction.C0729a r17, android.util.SparseArray<androidx.fragment.app.FragmentTransition.C0734a> r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.m37489a(androidx.fragment.app.a, androidx.fragment.app.m$a, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: a */
    private static C0734a m37486a(C0734a aVar, SparseArray<C0734a> sparseArray, int i) {
        if (aVar != null) {
            return aVar;
        }
        C0734a aVar2 = new C0734a();
        sparseArray.put(i, aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* renamed from: androidx.fragment.app.n$a */
    /* loaded from: classes.dex */
    public static class C0734a {

        /* renamed from: a */
        public Fragment f6655a;

        /* renamed from: b */
        public boolean f6656b;

        /* renamed from: c */
        public BackStackRecord f6657c;

        /* renamed from: d */
        public Fragment f6658d;

        /* renamed from: e */
        public boolean f6659e;

        /* renamed from: f */
        public BackStackRecord f6660f;

        C0734a() {
        }
    }

    private FragmentTransition() {
    }
}
