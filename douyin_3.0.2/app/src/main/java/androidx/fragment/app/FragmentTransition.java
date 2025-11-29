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
    private static final int[] f5177a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    private static final FragmentTransitionImpl f5178b;

    /* renamed from: c */
    private static final FragmentTransitionImpl f5179c;

    static {
        f5178b = Build.VERSION.SDK_INT >= 21 ? new FragmentTransitionCompat21() : null;
        f5179c = m33795b();
    }

    /* renamed from: b */
    private static FragmentTransitionImpl m33795b() {
        try {
            return (FragmentTransitionImpl) Class.forName("androidx.transition.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m33809a(FragmentManagerImpl hVar, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (hVar.f5062s >= 1) {
            SparseArray sparseArray = new SparseArray();
            for (int i3 = i; i3 < i2; i3++) {
                BackStackRecord aVar = arrayList.get(i3);
                if (arrayList2.get(i3).booleanValue()) {
                    m33794b(aVar, sparseArray, z);
                } else {
                    m33812a(aVar, sparseArray, z);
                }
            }
            if (sparseArray.size() != 0) {
                View view = new View(hVar.f5063t.m34025i());
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    int keyAt = sparseArray.keyAt(i4);
                    ArrayMap<String, String> a = m33818a(keyAt, arrayList, arrayList2, i, i2);
                    C0599a aVar2 = (C0599a) sparseArray.valueAt(i4);
                    if (z) {
                        m33810a(hVar, keyAt, aVar2, view, a);
                    } else {
                        m33793b(hVar, keyAt, aVar2, view, a);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static ArrayMap<String, String> m33818a(int i, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayMap<String, String> aVar = new ArrayMap<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            BackStackRecord aVar2 = arrayList.get(i4);
            if (aVar2.m34094b(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                if (aVar2.f5154D != null) {
                    int size = aVar2.f5154D.size();
                    if (booleanValue) {
                        arrayList3 = aVar2.f5154D;
                        arrayList4 = aVar2.f5155E;
                    } else {
                        ArrayList<String> arrayList5 = aVar2.f5154D;
                        arrayList3 = aVar2.f5155E;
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
    private static void m33810a(FragmentManagerImpl hVar, int i, C0599a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = hVar.f5064u.mo34041a() ? (ViewGroup) hVar.f5064u.mo34040a(i) : null;
        if (viewGroup != null && (a = m33814a((fragment2 = aVar.f5211d), (fragment = aVar.f5208a))) != null) {
            boolean z = aVar.f5209b;
            boolean z2 = aVar.f5212e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a2 = m33803a(a, fragment, z);
            Object b = m33790b(a, fragment2, z2);
            Object a3 = m33807a(a, viewGroup, view, aVar2, aVar, arrayList2, arrayList, a2, b);
            if (a2 == null && a3 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a4 = m33801a(a, obj, fragment2, arrayList2, view);
            ArrayList<View> a5 = m33801a(a, a2, fragment, arrayList, view);
            m33797a(a5, 4);
            Object a6 = m33799a(a, a2, obj, a3, fragment, z);
            if (a6 != null) {
                m33802a(a, obj, fragment2, a4);
                ArrayList<String> a7 = a.m33784a(arrayList);
                a.mo31469a(a6, a2, a5, obj, a4, a3, arrayList);
                a.mo31476a(viewGroup, a6);
                a.m33787a(viewGroup, arrayList2, arrayList, a7, aVar2);
                m33797a(a5, 0);
                a.mo31467a(a3, arrayList2, arrayList);
            }
        }
    }

    /* renamed from: a */
    private static void m33802a(FragmentTransitionImpl pVar, Object obj, Fragment fragment, final ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            pVar.mo31464b(obj, fragment.getView(), arrayList);
            OneShotPreDrawListener.m34613a(fragment.mContainer, new Runnable() { // from class: androidx.fragment.app.n.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentTransition.m33797a(arrayList, 4);
                }
            });
        }
    }

    /* renamed from: b */
    private static void m33793b(FragmentManagerImpl hVar, int i, C0599a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = hVar.f5064u.mo34041a() ? (ViewGroup) hVar.f5064u.mo34040a(i) : null;
        if (viewGroup != null && (a = m33814a((fragment2 = aVar.f5211d), (fragment = aVar.f5208a))) != null) {
            boolean z = aVar.f5209b;
            boolean z2 = aVar.f5212e;
            Object a2 = m33803a(a, fragment, z);
            Object b = m33790b(a, fragment2, z2);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object b2 = m33792b(a, viewGroup, view, aVar2, aVar, arrayList, arrayList2, a2, b);
            if (a2 == null && b2 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a3 = m33801a(a, obj, fragment2, arrayList, view);
            Object obj2 = (a3 == null || a3.isEmpty()) ? null : obj;
            a.mo31465b(a2, view);
            Object a4 = m33799a(a, a2, obj2, b2, fragment, aVar.f5209b);
            if (a4 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                a.mo31469a(a4, a2, arrayList3, obj2, a3, b2, arrayList2);
                m33806a(a, viewGroup, fragment, view, arrayList2, a2, arrayList3, obj2, a3);
                a.m33786a((View) viewGroup, arrayList2, (Map<String, String>) aVar2);
                a.mo31476a(viewGroup, a4);
                a.m33785a(viewGroup, arrayList2, (Map<String, String>) aVar2);
            }
        }
    }

    /* renamed from: a */
    private static void m33806a(final FragmentTransitionImpl pVar, ViewGroup viewGroup, final Fragment fragment, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        OneShotPreDrawListener.m34613a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.2
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    pVar.mo31460c(obj3, view);
                    arrayList2.addAll(FragmentTransition.m33801a(pVar, obj, fragment, arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        pVar.mo31462b(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    /* renamed from: a */
    private static FragmentTransitionImpl m33814a(Fragment fragment, Fragment fragment2) {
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
        FragmentTransitionImpl pVar = f5178b;
        if (pVar != null && m33798a(pVar, arrayList)) {
            return f5178b;
        }
        FragmentTransitionImpl pVar2 = f5179c;
        if (pVar2 != null && m33798a(pVar2, arrayList)) {
            return f5179c;
        }
        if (f5178b == null && f5179c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: a */
    private static boolean m33798a(FragmentTransitionImpl pVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!pVar.mo31474a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Object m33804a(FragmentTransitionImpl pVar, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            obj = fragment2.getSharedElementReturnTransition();
        } else {
            obj = fragment.getSharedElementEnterTransition();
        }
        return pVar.mo31461c(pVar.mo31466b(obj));
    }

    /* renamed from: a */
    private static Object m33803a(FragmentTransitionImpl pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReenterTransition();
        } else {
            obj = fragment.getEnterTransition();
        }
        return pVar.mo31466b(obj);
    }

    /* renamed from: b */
    private static Object m33790b(FragmentTransitionImpl pVar, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.getReturnTransition();
        } else {
            obj = fragment.getExitTransition();
        }
        return pVar.mo31466b(obj);
    }

    /* renamed from: a */
    private static Object m33807a(final FragmentTransitionImpl pVar, ViewGroup viewGroup, View view, ArrayMap<String, String> aVar, C0599a aVar2, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final Rect rect;
        final View view2;
        final Fragment fragment = aVar2.f5208a;
        final Fragment fragment2 = aVar2.f5211d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.f5209b;
        Object a = aVar.isEmpty() ? null : m33804a(pVar, fragment, fragment2, z);
        ArrayMap<String, View> b = m33791b(pVar, aVar, a, aVar2);
        final ArrayMap<String, View> a2 = m33805a(pVar, aVar, a, aVar2);
        if (aVar.isEmpty()) {
            if (b != null) {
                b.clear();
            }
            if (a2 != null) {
                a2.clear();
            }
            obj3 = null;
        } else {
            m33796a(arrayList, b, aVar.keySet());
            m33796a(arrayList2, a2, aVar.values());
            obj3 = a;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m33813a(fragment, fragment2, z, b, true);
        if (obj3 != null) {
            arrayList2.add(view);
            pVar.mo31471a(obj3, view, arrayList);
            m33800a(pVar, obj3, obj2, b, aVar2.f5212e, aVar2.f5213f);
            Rect rect2 = new Rect();
            View a3 = m33816a(a2, aVar2, obj, z);
            if (a3 != null) {
                pVar.mo31473a(obj, rect2);
            }
            rect = rect2;
            view2 = a3;
        } else {
            view2 = null;
            rect = null;
        }
        OneShotPreDrawListener.m34613a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentTransition.m33813a(Fragment.this, fragment2, z, (ArrayMap<String, View>) a2, false);
                View view3 = view2;
                if (view3 != null) {
                    pVar.m33788a(view3, rect);
                }
            }
        });
        return obj3;
    }

    /* renamed from: a */
    private static void m33796a(ArrayList<View> arrayList, ArrayMap<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View c = aVar.m37277c(size);
            if (collection.contains(ViewCompat.m35332R(c))) {
                arrayList.add(c);
            }
        }
    }

    /* renamed from: b */
    private static Object m33792b(final FragmentTransitionImpl pVar, ViewGroup viewGroup, final View view, final ArrayMap<String, String> aVar, final C0599a aVar2, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        ArrayMap<String, String> aVar3;
        Object obj3;
        final Object obj4;
        final Rect rect;
        final Fragment fragment = aVar2.f5208a;
        final Fragment fragment2 = aVar2.f5211d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.f5209b;
        if (aVar.isEmpty()) {
            aVar3 = aVar;
            obj3 = null;
        } else {
            obj3 = m33804a(pVar, fragment, fragment2, z);
            aVar3 = aVar;
        }
        ArrayMap<String, View> b = m33791b(pVar, aVar3, obj3, aVar2);
        if (aVar.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(b.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        m33813a(fragment, fragment2, z, b, true);
        if (obj4 != null) {
            rect = new Rect();
            pVar.mo31471a(obj4, view, arrayList);
            m33800a(pVar, obj4, obj2, b, aVar2.f5212e, aVar2.f5213f);
            if (obj != null) {
                pVar.mo31473a(obj, rect);
            }
        } else {
            rect = null;
        }
        OneShotPreDrawListener.m34613a(viewGroup, new Runnable() { // from class: androidx.fragment.app.n.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayMap<String, View> a = FragmentTransition.m33805a(FragmentTransitionImpl.this, aVar, obj4, aVar2);
                if (a != null) {
                    arrayList2.addAll(a.values());
                    arrayList2.add(view);
                }
                FragmentTransition.m33813a(fragment, fragment2, z, a, false);
                Object obj5 = obj4;
                if (obj5 != null) {
                    FragmentTransitionImpl.this.mo31467a(obj5, arrayList, arrayList2);
                    View a2 = FragmentTransition.m33816a(a, aVar2, obj, z);
                    if (a2 != null) {
                        FragmentTransitionImpl.this.m33788a(a2, rect);
                    }
                }
            }
        });
        return obj4;
    }

    /* renamed from: b */
    private static ArrayMap<String, View> m33791b(FragmentTransitionImpl pVar, ArrayMap<String, String> aVar, Object obj, C0599a aVar2) {
        SharedElementCallback sVar;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = aVar2.f5211d;
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        pVar.m33779a((Map<String, View>) aVar3, fragment.requireView());
        BackStackRecord aVar4 = aVar2.f5213f;
        if (aVar2.f5212e) {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar4.f5155E;
        } else {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar4.f5154D;
        }
        aVar3.m37389c(arrayList);
        if (sVar != null) {
            sVar.m35999a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar3.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(ViewCompat.m35332R(view))) {
                    aVar.put(ViewCompat.m35332R(view), aVar.remove(str));
                }
            }
        } else {
            aVar.m37389c(aVar3.keySet());
        }
        return aVar3;
    }

    /* renamed from: a */
    static ArrayMap<String, View> m33805a(FragmentTransitionImpl pVar, ArrayMap<String, String> aVar, Object obj, C0599a aVar2) {
        SharedElementCallback sVar;
        ArrayList<String> arrayList;
        String a;
        Fragment fragment = aVar2.f5208a;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        pVar.m33779a((Map<String, View>) aVar3, view);
        BackStackRecord aVar4 = aVar2.f5210c;
        if (aVar2.f5209b) {
            sVar = fragment.getExitTransitionCallback();
            arrayList = aVar4.f5154D;
        } else {
            sVar = fragment.getEnterTransitionCallback();
            arrayList = aVar4.f5155E;
        }
        if (arrayList != null) {
            aVar3.m37389c(arrayList);
            aVar3.m37389c(aVar.values());
        }
        if (sVar != null) {
            sVar.m35999a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar3.get(str);
                if (view2 == null) {
                    String a2 = m33815a(aVar, str);
                    if (a2 != null) {
                        aVar.remove(a2);
                    }
                } else if (!str.equals(ViewCompat.m35332R(view2)) && (a = m33815a(aVar, str)) != null) {
                    aVar.put(a, ViewCompat.m35332R(view2));
                }
            }
        } else {
            m33817a(aVar, aVar3);
        }
        return aVar3;
    }

    /* renamed from: a */
    private static String m33815a(ArrayMap<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.m37277c(i))) {
                return aVar.m37279b(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    static View m33816a(ArrayMap<String, View> aVar, C0599a aVar2, Object obj, boolean z) {
        String str;
        BackStackRecord aVar3 = aVar2.f5210c;
        if (obj == null || aVar == null || aVar3.f5154D == null || aVar3.f5154D.isEmpty()) {
            return null;
        }
        if (z) {
            str = aVar3.f5154D.get(0);
        } else {
            str = aVar3.f5155E.get(0);
        }
        return aVar.get(str);
    }

    /* renamed from: a */
    private static void m33800a(FragmentTransitionImpl pVar, Object obj, Object obj2, ArrayMap<String, View> aVar, boolean z, BackStackRecord aVar2) {
        String str;
        if (aVar2.f5154D != null && !aVar2.f5154D.isEmpty()) {
            if (z) {
                str = aVar2.f5155E.get(0);
            } else {
                str = aVar2.f5154D.get(0);
            }
            View view = aVar.get(str);
            pVar.mo31472a(obj, view);
            if (obj2 != null) {
                pVar.mo31472a(obj2, view);
            }
        }
    }

    /* renamed from: a */
    private static void m33817a(ArrayMap<String, String> aVar, ArrayMap<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m37277c(size))) {
                aVar.mo24221d(size);
            }
        }
    }

    /* renamed from: a */
    static void m33813a(Fragment fragment, Fragment fragment2, boolean z, ArrayMap<String, View> aVar, boolean z2) {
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
                arrayList2.add(aVar.m37279b(i));
                arrayList.add(aVar.m37277c(i));
            }
            if (z2) {
                sVar.m36000a(arrayList2, arrayList, (List<View>) null);
            } else {
                sVar.m35998b(arrayList2, arrayList, null);
            }
        }
    }

    /* renamed from: a */
    static ArrayList<View> m33801a(FragmentTransitionImpl pVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            pVar.m33783a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        pVar.mo31468a(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    static void m33797a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    private static Object m33799a(FragmentTransitionImpl pVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean z2;
        if (obj == null || obj2 == null || fragment == null) {
            z2 = true;
        } else if (z) {
            z2 = fragment.getAllowReturnTransitionOverlap();
        } else {
            z2 = fragment.getAllowEnterTransitionOverlap();
        }
        if (z2) {
            return pVar.mo31470a(obj2, obj, obj3);
        }
        return pVar.mo31463b(obj2, obj, obj3);
    }

    /* renamed from: a */
    public static void m33812a(BackStackRecord aVar, SparseArray<C0599a> sparseArray, boolean z) {
        int size = aVar.f5158p.size();
        for (int i = 0; i < size; i++) {
            m33811a(aVar, aVar.f5158p.get(i), sparseArray, false, z);
        }
    }

    /* renamed from: b */
    public static void m33794b(BackStackRecord aVar, SparseArray<C0599a> sparseArray, boolean z) {
        if (aVar.f5010b.f5064u.mo34041a()) {
            for (int size = aVar.f5158p.size() - 1; size >= 0; size--) {
                m33811a(aVar, aVar.f5158p.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m33819a() {
        return (f5178b == null && f5179c == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m33811a(androidx.fragment.app.BackStackRecord r16, androidx.fragment.app.FragmentTransaction.C0594a r17, android.util.SparseArray<androidx.fragment.app.FragmentTransition.C0599a> r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.m33811a(androidx.fragment.app.a, androidx.fragment.app.m$a, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: a */
    private static C0599a m33808a(C0599a aVar, SparseArray<C0599a> sparseArray, int i) {
        if (aVar != null) {
            return aVar;
        }
        C0599a aVar2 = new C0599a();
        sparseArray.put(i, aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* renamed from: androidx.fragment.app.n$a */
    /* loaded from: classes.dex */
    public static class C0599a {

        /* renamed from: a */
        public Fragment f5208a;

        /* renamed from: b */
        public boolean f5209b;

        /* renamed from: c */
        public BackStackRecord f5210c;

        /* renamed from: d */
        public Fragment f5211d;

        /* renamed from: e */
        public boolean f5212e;

        /* renamed from: f */
        public BackStackRecord f5213f;

        C0599a() {
        }
    }

    private FragmentTransition() {
    }
}
