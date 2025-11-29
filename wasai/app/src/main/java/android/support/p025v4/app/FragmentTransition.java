package android.support.p025v4.app;

import android.graphics.Rect;
import android.os.Build;
import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.view.ViewCompat;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.app.r */
/* loaded from: classes.dex */
public class FragmentTransition {

    /* renamed from: a */
    private static final int[] f1765a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8};

    /* renamed from: b */
    private static final FragmentTransitionImpl f1766b;

    /* renamed from: c */
    private static final FragmentTransitionImpl f1767c;

    static {
        f1766b = Build.VERSION.SDK_INT >= 21 ? new FragmentTransitionCompat21() : null;
        f1767c = m24593a();
    }

    /* renamed from: a */
    private static FragmentTransitionImpl m24593a() {
        try {
            return (FragmentTransitionImpl) Class.forName("android.support.d.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m24586a(LayoutInflater$Factory2C0264k kVar, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (kVar.f1692l >= 1) {
            SparseArray sparseArray = new SparseArray();
            for (int i3 = i; i3 < i2; i3++) {
                BackStackRecord cVar = arrayList.get(i3);
                if (arrayList2.get(i3).booleanValue()) {
                    m24569b(cVar, sparseArray, z);
                } else {
                    m24590a(cVar, sparseArray, z);
                }
            }
            if (sparseArray.size() != 0) {
                View view = new View(kVar.f1693m.m24751i());
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    int keyAt = sparseArray.keyAt(i4);
                    ArrayMap<String, String> a = m24592a(keyAt, arrayList, arrayList2, i, i2);
                    C0288a aVar = (C0288a) sparseArray.valueAt(i4);
                    if (z) {
                        m24587a(kVar, keyAt, aVar, view, a);
                    } else {
                        m24568b(kVar, keyAt, aVar, view, a);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static ArrayMap<String, String> m24592a(int i, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayMap<String, String> aVar = new ArrayMap<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            BackStackRecord cVar = arrayList.get(i4);
            if (cVar.m24810b(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                if (cVar.f1615r != null) {
                    int size = cVar.f1615r.size();
                    if (booleanValue) {
                        arrayList3 = cVar.f1615r;
                        arrayList4 = cVar.f1616s;
                    } else {
                        ArrayList<String> arrayList5 = cVar.f1615r;
                        arrayList3 = cVar.f1616s;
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
    private static void m24587a(LayoutInflater$Factory2C0264k kVar, int i, C0288a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fVar;
        Fragment fVar2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = kVar.f1694n.mo24766a() ? (ViewGroup) kVar.f1694n.mo24765a(i) : null;
        if (viewGroup != null && (a = m24589a((fVar2 = aVar.f1799d), (fVar = aVar.f1796a))) != null) {
            boolean z = aVar.f1797b;
            boolean z2 = aVar.f1800e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a2 = m24583a(a, fVar, z);
            Object b = m24567b(a, fVar2, z2);
            Object a3 = m24580a(a, viewGroup, view, aVar2, aVar, arrayList2, arrayList, a2, b);
            if (a2 == null && a3 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a4 = m24578a(a, obj, fVar2, arrayList2, view);
            ArrayList<View> a5 = m24578a(a, a2, fVar, arrayList, view);
            m24571a(a5, 4);
            Object a6 = m24576a(a, a2, obj, a3, fVar, z);
            if (a6 != null) {
                m24579a(a, obj, fVar2, a4);
                ArrayList<String> a7 = a.m24550a(arrayList);
                a.mo24553a(a6, a2, a5, obj, a4, a3, arrayList);
                a.mo24560a(viewGroup, a6);
                a.m24562a(viewGroup, arrayList2, arrayList, a7, aVar2);
                m24571a(a5, 0);
                a.mo24551a(a3, arrayList2, arrayList);
            }
        }
    }

    /* renamed from: a */
    private static void m24579a(FragmentTransitionImpl tVar, Object obj, Fragment fVar, final ArrayList<View> arrayList) {
        if (fVar != null && obj != null && fVar.mAdded && fVar.mHidden && fVar.mHiddenChanged) {
            fVar.setHideReplaced(true);
            tVar.mo24541b(obj, fVar.getView(), arrayList);
            OneShotPreDrawListener.m24847a(fVar.mContainer, new Runnable() { // from class: android.support.v4.app.r.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentTransition.m24571a(arrayList, 4);
                }
            });
        }
    }

    /* renamed from: b */
    private static void m24568b(LayoutInflater$Factory2C0264k kVar, int i, C0288a aVar, View view, ArrayMap<String, String> aVar2) {
        Fragment fVar;
        Fragment fVar2;
        FragmentTransitionImpl a;
        Object obj;
        ViewGroup viewGroup = kVar.f1694n.mo24766a() ? (ViewGroup) kVar.f1694n.mo24765a(i) : null;
        if (viewGroup != null && (a = m24589a((fVar2 = aVar.f1799d), (fVar = aVar.f1796a))) != null) {
            boolean z = aVar.f1797b;
            boolean z2 = aVar.f1800e;
            Object a2 = m24583a(a, fVar, z);
            Object b = m24567b(a, fVar2, z2);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object b2 = m24565b(a, viewGroup, view, aVar2, aVar, arrayList, arrayList2, a2, b);
            if (a2 == null && b2 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a3 = m24578a(a, obj, fVar2, arrayList, view);
            Object obj2 = (a3 == null || a3.isEmpty()) ? null : obj;
            a.mo24542b(a2, view);
            Object a4 = m24576a(a, a2, obj2, b2, fVar, aVar.f1797b);
            if (a4 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                a.mo24553a(a4, a2, arrayList3, obj2, a3, b2, arrayList2);
                m24581a(a, viewGroup, fVar, view, arrayList2, a2, arrayList3, obj2, a3);
                a.m24561a((View) viewGroup, arrayList2, (Map<String, String>) aVar2);
                a.mo24560a(viewGroup, a4);
                a.m24559a(viewGroup, arrayList2, (Map<String, String>) aVar2);
            }
        }
    }

    /* renamed from: a */
    private static void m24581a(final FragmentTransitionImpl tVar, ViewGroup viewGroup, final Fragment fVar, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        OneShotPreDrawListener.m24847a(viewGroup, new Runnable() { // from class: android.support.v4.app.r.2
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    tVar.mo24537c(obj3, view);
                    arrayList2.addAll(FragmentTransition.m24578a(tVar, obj, fVar, arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        tVar.mo24539b(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    /* renamed from: a */
    private static FragmentTransitionImpl m24589a(Fragment fVar, Fragment fVar2) {
        ArrayList arrayList = new ArrayList();
        if (fVar != null) {
            Object exitTransition = fVar.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fVar.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fVar.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fVar2 != null) {
            Object enterTransition = fVar2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fVar2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fVar2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        FragmentTransitionImpl tVar = f1766b;
        if (tVar != null && m24575a(tVar, arrayList)) {
            return f1766b;
        }
        FragmentTransitionImpl tVar2 = f1767c;
        if (tVar2 != null && m24575a(tVar2, arrayList)) {
            return f1767c;
        }
        if (f1766b == null && f1767c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: a */
    private static boolean m24575a(FragmentTransitionImpl tVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!tVar.mo24558a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Object m24584a(FragmentTransitionImpl tVar, Fragment fVar, Fragment fVar2, boolean z) {
        Object obj;
        if (fVar == null || fVar2 == null) {
            return null;
        }
        if (z) {
            obj = fVar2.getSharedElementReturnTransition();
        } else {
            obj = fVar.getSharedElementEnterTransition();
        }
        return tVar.mo24538c(tVar.mo24543b(obj));
    }

    /* renamed from: a */
    private static Object m24583a(FragmentTransitionImpl tVar, Fragment fVar, boolean z) {
        Object obj;
        if (fVar == null) {
            return null;
        }
        if (z) {
            obj = fVar.getReenterTransition();
        } else {
            obj = fVar.getEnterTransition();
        }
        return tVar.mo24543b(obj);
    }

    /* renamed from: b */
    private static Object m24567b(FragmentTransitionImpl tVar, Fragment fVar, boolean z) {
        Object obj;
        if (fVar == null) {
            return null;
        }
        if (z) {
            obj = fVar.getReturnTransition();
        } else {
            obj = fVar.getExitTransition();
        }
        return tVar.mo24543b(obj);
    }

    /* renamed from: a */
    private static Object m24580a(final FragmentTransitionImpl tVar, ViewGroup viewGroup, View view, ArrayMap<String, String> aVar, C0288a aVar2, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final Rect rect;
        final View view2;
        final Fragment fVar = aVar2.f1796a;
        final Fragment fVar2 = aVar2.f1799d;
        if (fVar != null) {
            fVar.getView().setVisibility(0);
        }
        if (fVar == null || fVar2 == null) {
            return null;
        }
        final boolean z = aVar2.f1797b;
        Object a = aVar.isEmpty() ? null : m24584a(tVar, fVar, fVar2, z);
        ArrayMap<String, View> b = m24566b(tVar, aVar, a, aVar2);
        final ArrayMap<String, View> a2 = m24582a(tVar, aVar, a, aVar2);
        if (aVar.isEmpty()) {
            if (b != null) {
                b.clear();
            }
            if (a2 != null) {
                a2.clear();
            }
            obj3 = null;
        } else {
            m24570a(arrayList, b, aVar.keySet());
            m24570a(arrayList2, a2, aVar.values());
            obj3 = a;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m24588a(fVar, fVar2, z, b, true);
        if (obj3 != null) {
            arrayList2.add(view);
            tVar.mo24555a(obj3, view, arrayList);
            m24577a(tVar, obj3, obj2, b, aVar2.f1800e, aVar2.f1801f);
            Rect rect2 = new Rect();
            View a3 = m24574a(a2, aVar2, obj, z);
            if (a3 != null) {
                tVar.mo24557a(obj, rect2);
            }
            rect = rect2;
            view2 = a3;
        } else {
            view2 = null;
            rect = null;
        }
        OneShotPreDrawListener.m24847a(viewGroup, new Runnable() { // from class: android.support.v4.app.r.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentTransition.m24588a(Fragment.this, fVar2, z, (ArrayMap<String, View>) a2, false);
                View view3 = view2;
                if (view3 != null) {
                    tVar.m24563a(view3, rect);
                }
            }
        });
        return obj3;
    }

    /* renamed from: a */
    private static void m24570a(ArrayList<View> arrayList, ArrayMap<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View c = aVar.m24255c(size);
            if (collection.contains(ViewCompat.m23661m(c))) {
                arrayList.add(c);
            }
        }
    }

    /* renamed from: b */
    private static Object m24565b(final FragmentTransitionImpl tVar, ViewGroup viewGroup, final View view, final ArrayMap<String, String> aVar, final C0288a aVar2, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        ArrayMap<String, String> aVar3;
        Object obj3;
        final Object obj4;
        final Rect rect;
        final Fragment fVar = aVar2.f1796a;
        final Fragment fVar2 = aVar2.f1799d;
        if (fVar == null || fVar2 == null) {
            return null;
        }
        final boolean z = aVar2.f1797b;
        if (aVar.isEmpty()) {
            aVar3 = aVar;
            obj3 = null;
        } else {
            obj3 = m24584a(tVar, fVar, fVar2, z);
            aVar3 = aVar;
        }
        ArrayMap<String, View> b = m24566b(tVar, aVar3, obj3, aVar2);
        if (aVar.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(b.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        m24588a(fVar, fVar2, z, b, true);
        if (obj4 != null) {
            rect = new Rect();
            tVar.mo24555a(obj4, view, arrayList);
            m24577a(tVar, obj4, obj2, b, aVar2.f1800e, aVar2.f1801f);
            if (obj != null) {
                tVar.mo24557a(obj, rect);
            }
        } else {
            rect = null;
        }
        OneShotPreDrawListener.m24847a(viewGroup, new Runnable() { // from class: android.support.v4.app.r.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayMap<String, View> a = FragmentTransition.m24582a(FragmentTransitionImpl.this, aVar, obj4, aVar2);
                if (a != null) {
                    arrayList2.addAll(a.values());
                    arrayList2.add(view);
                }
                FragmentTransition.m24588a(fVar, fVar2, z, a, false);
                Object obj5 = obj4;
                if (obj5 != null) {
                    FragmentTransitionImpl.this.mo24551a(obj5, arrayList, arrayList2);
                    View a2 = FragmentTransition.m24574a(a, aVar2, obj, z);
                    if (a2 != null) {
                        FragmentTransitionImpl.this.m24563a(a2, rect);
                    }
                }
            }
        });
        return obj4;
    }

    /* renamed from: b */
    private static ArrayMap<String, View> m24566b(FragmentTransitionImpl tVar, ArrayMap<String, String> aVar, Object obj, C0288a aVar2) {
        SharedElementCallback adVar;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fVar = aVar2.f1799d;
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        tVar.m24545a((Map<String, View>) aVar3, fVar.getView());
        BackStackRecord cVar = aVar2.f1801f;
        if (aVar2.f1800e) {
            adVar = fVar.getEnterTransitionCallback();
            arrayList = cVar.f1616s;
        } else {
            adVar = fVar.getExitTransitionCallback();
            arrayList = cVar.f1615r;
        }
        aVar3.m24328a((Collection<?>) arrayList);
        if (adVar != null) {
            adVar.m24832a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar3.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(ViewCompat.m23661m(view))) {
                    aVar.put(ViewCompat.m23661m(view), aVar.remove(str));
                }
            }
        } else {
            aVar.m24328a((Collection<?>) aVar3.keySet());
        }
        return aVar3;
    }

    /* renamed from: a */
    static ArrayMap<String, View> m24582a(FragmentTransitionImpl tVar, ArrayMap<String, String> aVar, Object obj, C0288a aVar2) {
        SharedElementCallback adVar;
        ArrayList<String> arrayList;
        String a;
        Fragment fVar = aVar2.f1796a;
        View view = fVar.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        ArrayMap<String, View> aVar3 = new ArrayMap<>();
        tVar.m24545a((Map<String, View>) aVar3, view);
        BackStackRecord cVar = aVar2.f1798c;
        if (aVar2.f1797b) {
            adVar = fVar.getExitTransitionCallback();
            arrayList = cVar.f1615r;
        } else {
            adVar = fVar.getEnterTransitionCallback();
            arrayList = cVar.f1616s;
        }
        if (arrayList != null) {
            aVar3.m24328a((Collection<?>) arrayList);
            aVar3.m24328a((Collection<?>) aVar.values());
        }
        if (adVar != null) {
            adVar.m24832a(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar3.get(str);
                if (view2 == null) {
                    String a2 = m24572a(aVar, str);
                    if (a2 != null) {
                        aVar.remove(a2);
                    }
                } else if (!str.equals(ViewCompat.m23661m(view2)) && (a = m24572a(aVar, str)) != null) {
                    aVar.put(a, ViewCompat.m23661m(view2));
                }
            }
        } else {
            m24573a(aVar, aVar3);
        }
        return aVar3;
    }

    /* renamed from: a */
    private static String m24572a(ArrayMap<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.m24255c(i))) {
                return aVar.m24257b(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    static View m24574a(ArrayMap<String, View> aVar, C0288a aVar2, Object obj, boolean z) {
        String str;
        BackStackRecord cVar = aVar2.f1798c;
        if (obj == null || aVar == null || cVar.f1615r == null || cVar.f1615r.isEmpty()) {
            return null;
        }
        if (z) {
            str = cVar.f1615r.get(0);
        } else {
            str = cVar.f1616s.get(0);
        }
        return aVar.get(str);
    }

    /* renamed from: a */
    private static void m24577a(FragmentTransitionImpl tVar, Object obj, Object obj2, ArrayMap<String, View> aVar, boolean z, BackStackRecord cVar) {
        String str;
        if (cVar.f1615r != null && !cVar.f1615r.isEmpty()) {
            if (z) {
                str = cVar.f1616s.get(0);
            } else {
                str = cVar.f1615r.get(0);
            }
            View view = aVar.get(str);
            tVar.mo24556a(obj, view);
            if (obj2 != null) {
                tVar.mo24556a(obj2, view);
            }
        }
    }

    /* renamed from: a */
    private static void m24573a(ArrayMap<String, String> aVar, ArrayMap<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m24255c(size))) {
                aVar.mo11235d(size);
            }
        }
    }

    /* renamed from: a */
    static void m24588a(Fragment fVar, Fragment fVar2, boolean z, ArrayMap<String, View> aVar, boolean z2) {
        SharedElementCallback adVar;
        if (z) {
            adVar = fVar2.getEnterTransitionCallback();
        } else {
            adVar = fVar.getEnterTransitionCallback();
        }
        if (adVar != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(aVar.m24257b(i));
                arrayList.add(aVar.m24255c(i));
            }
            if (z2) {
                adVar.m24833a(arrayList2, arrayList, (List<View>) null);
            } else {
                adVar.m24831b(arrayList2, arrayList, null);
            }
        }
    }

    /* renamed from: a */
    static ArrayList<View> m24578a(FragmentTransitionImpl tVar, Object obj, Fragment fVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fVar.getView();
        if (view2 != null) {
            tVar.m24549a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        tVar.mo24552a(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    static void m24571a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    private static Object m24576a(FragmentTransitionImpl tVar, Object obj, Object obj2, Object obj3, Fragment fVar, boolean z) {
        boolean z2;
        if (obj == null || obj2 == null || fVar == null) {
            z2 = true;
        } else if (z) {
            z2 = fVar.getAllowReturnTransitionOverlap();
        } else {
            z2 = fVar.getAllowEnterTransitionOverlap();
        }
        if (z2) {
            return tVar.mo24554a(obj2, obj, obj3);
        }
        return tVar.mo24540b(obj2, obj, obj3);
    }

    /* renamed from: a */
    public static void m24590a(BackStackRecord cVar, SparseArray<C0288a> sparseArray, boolean z) {
        int size = cVar.f1599b.size();
        for (int i = 0; i < size; i++) {
            m24591a(cVar, cVar.f1599b.get(i), sparseArray, false, z);
        }
    }

    /* renamed from: b */
    public static void m24569b(BackStackRecord cVar, SparseArray<C0288a> sparseArray, boolean z) {
        if (cVar.f1598a.f1694n.mo24766a()) {
            for (int size = cVar.f1599b.size() - 1; size >= 0; size--) {
                m24591a(cVar, cVar.f1599b.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m24591a(android.support.p025v4.app.BackStackRecord r16, android.support.p025v4.app.BackStackRecord.C0250a r17, android.util.SparseArray<android.support.p025v4.app.FragmentTransition.C0288a> r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.app.FragmentTransition.m24591a(android.support.v4.app.c, android.support.v4.app.c$a, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: a */
    private static C0288a m24585a(C0288a aVar, SparseArray<C0288a> sparseArray, int i) {
        if (aVar != null) {
            return aVar;
        }
        C0288a aVar2 = new C0288a();
        sparseArray.put(i, aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransition.java */
    /* renamed from: android.support.v4.app.r$a */
    /* loaded from: classes.dex */
    public static class C0288a {

        /* renamed from: a */
        public Fragment f1796a;

        /* renamed from: b */
        public boolean f1797b;

        /* renamed from: c */
        public BackStackRecord f1798c;

        /* renamed from: d */
        public Fragment f1799d;

        /* renamed from: e */
        public boolean f1800e;

        /* renamed from: f */
        public BackStackRecord f1801f;

        C0288a() {
        }
    }
}
