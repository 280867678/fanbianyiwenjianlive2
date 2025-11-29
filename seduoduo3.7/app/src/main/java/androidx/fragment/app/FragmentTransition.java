package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.p007os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class FragmentTransition {

    /* renamed from: a */
    public static final int[] f4460a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b */
    public static final FragmentTransitionImpl f4461b;

    /* renamed from: c */
    public static final FragmentTransitionImpl f4462c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void mo38336a(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal);

        /* renamed from: b */
        void mo38335b(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FragmentContainerTransition {

        /* renamed from: a */
        public Fragment f4497a;

        /* renamed from: b */
        public boolean f4498b;

        /* renamed from: c */
        public BackStackRecord f4499c;

        /* renamed from: d */
        public Fragment f4500d;

        /* renamed from: e */
        public boolean f4501e;

        /* renamed from: f */
        public BackStackRecord f4502f;
    }

    static {
        f4461b = Build.VERSION.SDK_INT >= 21 ? new FragmentTransitionCompat21() : null;
        f4462c = m38365a();
    }

    /* renamed from: a */
    public static FragmentTransitionImpl m38365a() {
        try {
            return (FragmentTransitionImpl) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m38341b(@NonNull ViewGroup viewGroup, FragmentContainerTransition fragmentContainerTransition, View view, ArrayMap<String, String> arrayMap, final Callback callback) {
        Object obj;
        Fragment fragment = fragmentContainerTransition.f4497a;
        final Fragment fragment2 = fragmentContainerTransition.f4500d;
        FragmentTransitionImpl a = m38356a(fragment2, fragment);
        if (a != null) {
            boolean z = fragmentContainerTransition.f4498b;
            boolean z2 = fragmentContainerTransition.f4501e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a2 = m38349a(a, fragment, z);
            Object b = m38337b(a, fragment2, z2);
            Object b2 = m38339b(a, viewGroup, view, arrayMap, fragmentContainerTransition, arrayList2, arrayList, a2, b);
            if (a2 == null && b2 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a3 = m38347a(a, obj, fragment2, arrayList2, view);
            ArrayList<View> a4 = m38347a(a, a2, fragment, arrayList, view);
            m38343a(a4, 4);
            Object a5 = m38345a(a, a2, obj, b2, fragment, z);
            if (!(fragment2 == null || a3 == null || (a3.size() <= 0 && arrayList2.size() <= 0))) {
                final CancellationSignal cancellationSignal = new CancellationSignal();
                callback.mo38335b(fragment2, cancellationSignal);
                a.mo38329a(fragment2, a5, cancellationSignal, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Callback.this.mo38336a(fragment2, cancellationSignal);
                    }
                });
            }
            if (a5 != null) {
                m38348a(a, obj, fragment2, a3);
                ArrayList<String> a6 = a.m38328a(arrayList);
                a.mo36582a(a5, a2, a4, obj, a3, b2, arrayList);
                a.mo36589a(viewGroup, a5);
                a.m38332a(viewGroup, arrayList2, arrayList, a6, arrayMap);
                m38343a(a4, 0);
                a.mo36575b(b2, arrayList2, arrayList);
            }
        }
    }

    /* renamed from: a */
    public static void m38363a(@NonNull Context context, @NonNull FragmentContainer fragmentContainer, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, Callback callback) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            BackStackRecord backStackRecord = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                m38340b(backStackRecord, sparseArray, z);
            } else {
                m38358a(backStackRecord, sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int keyAt = sparseArray.keyAt(i4);
                ArrayMap<String, String> a = m38364a(keyAt, arrayList, arrayList2, i, i2);
                FragmentContainerTransition fragmentContainerTransition = (FragmentContainerTransition) sparseArray.valueAt(i4);
                if (fragmentContainer.mo38635a() && (viewGroup = (ViewGroup) fragmentContainer.mo38634a(keyAt)) != null) {
                    if (z) {
                        m38341b(viewGroup, fragmentContainerTransition, view, a, callback);
                    } else {
                        m38362a(viewGroup, fragmentContainerTransition, view, a, callback);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static ArrayMap<String, String> m38364a(int i, ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayMap<String, String> arrayMap = new ArrayMap<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            BackStackRecord backStackRecord = arrayList.get(i4);
            if (backStackRecord.m38861b(i)) {
                boolean booleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = backStackRecord.f4448p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = backStackRecord.f4448p;
                        arrayList4 = backStackRecord.f4449q;
                    } else {
                        ArrayList<String> arrayList6 = backStackRecord.f4448p;
                        arrayList3 = backStackRecord.f4449q;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String remove = arrayMap.remove(str2);
                        if (remove != null) {
                            arrayMap.put(str, remove);
                        } else {
                            arrayMap.put(str, str2);
                        }
                    }
                }
            }
        }
        return arrayMap;
    }

    /* renamed from: b */
    public static Object m38337b(FragmentTransitionImpl fragmentTransitionImpl, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.m38803I();
        } else {
            obj = fragment.m38699q();
        }
        return fragmentTransitionImpl.mo36579b(obj);
    }

    /* renamed from: b */
    public static Object m38339b(final FragmentTransitionImpl fragmentTransitionImpl, ViewGroup viewGroup, View view, ArrayMap<String, String> arrayMap, FragmentContainerTransition fragmentContainerTransition, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final Rect rect;
        final View view2;
        final Fragment fragment = fragmentContainerTransition.f4497a;
        final Fragment fragment2 = fragmentContainerTransition.f4500d;
        if (fragment != null) {
            fragment.m38808Fa().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = fragmentContainerTransition.f4498b;
        Object a = arrayMap.isEmpty() ? null : m38350a(fragmentTransitionImpl, fragment, fragment2, z);
        ArrayMap<String, View> b = m38338b(fragmentTransitionImpl, arrayMap, a, fragmentContainerTransition);
        final ArrayMap<String, View> a2 = m38351a(fragmentTransitionImpl, arrayMap, a, fragmentContainerTransition);
        if (arrayMap.isEmpty()) {
            if (b != null) {
                b.clear();
            }
            if (a2 != null) {
                a2.clear();
            }
            obj3 = null;
        } else {
            m38342a(arrayList, b, arrayMap.keySet());
            m38342a(arrayList2, a2, arrayMap.values());
            obj3 = a;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m38355a(fragment, fragment2, z, b, true);
        if (obj3 != null) {
            arrayList2.add(view);
            fragmentTransitionImpl.mo36577b(obj3, view, arrayList);
            m38346a(fragmentTransitionImpl, obj3, obj2, b, fragmentContainerTransition.f4501e, fragmentContainerTransition.f4502f);
            Rect rect2 = new Rect();
            View a3 = m38360a(a2, fragmentContainerTransition, obj, z);
            if (a3 != null) {
                fragmentTransitionImpl.mo36586a(obj, rect2);
            }
            rect = rect2;
            view2 = a3;
        } else {
            view2 = null;
            rect = null;
        }
        OneShotPreDrawListener.m39681a(viewGroup, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.5
            @Override // java.lang.Runnable
            public void run() {
                FragmentTransition.m38355a(Fragment.this, fragment2, z, (ArrayMap<String, View>) a2, false);
                View view3 = view2;
                if (view3 != null) {
                    fragmentTransitionImpl.m38333a(view3, rect);
                }
            }
        });
        return obj3;
    }

    /* renamed from: a */
    public static void m38348a(FragmentTransitionImpl fragmentTransitionImpl, Object obj, Fragment fragment, final ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f4225m && fragment.f4187A && fragment.f4201O) {
            fragment.m38716i(true);
            fragmentTransitionImpl.mo36584a(obj, fragment.m38794R(), arrayList);
            OneShotPreDrawListener.m39681a(fragment.f4194H, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.2
                @Override // java.lang.Runnable
                public void run() {
                    FragmentTransition.m38343a(arrayList, 4);
                }
            });
        }
    }

    /* renamed from: a */
    public static void m38362a(@NonNull ViewGroup viewGroup, FragmentContainerTransition fragmentContainerTransition, View view, ArrayMap<String, String> arrayMap, final Callback callback) {
        Object obj;
        Fragment fragment = fragmentContainerTransition.f4497a;
        final Fragment fragment2 = fragmentContainerTransition.f4500d;
        FragmentTransitionImpl a = m38356a(fragment2, fragment);
        if (a != null) {
            boolean z = fragmentContainerTransition.f4498b;
            boolean z2 = fragmentContainerTransition.f4501e;
            Object a2 = m38349a(a, fragment, z);
            Object b = m38337b(a, fragment2, z2);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object a3 = m38353a(a, viewGroup, view, arrayMap, fragmentContainerTransition, arrayList, arrayList2, a2, b);
            if (a2 == null && a3 == null) {
                obj = b;
                if (obj == null) {
                    return;
                }
            } else {
                obj = b;
            }
            ArrayList<View> a4 = m38347a(a, obj, fragment2, arrayList, view);
            if (a4 == null || a4.isEmpty()) {
                obj = null;
            }
            Object obj2 = obj;
            a.mo36585a(a2, view);
            Object a5 = m38345a(a, a2, obj2, a3, fragment, fragmentContainerTransition.f4498b);
            if (!(fragment2 == null || a4 == null || (a4.size() <= 0 && arrayList.size() <= 0))) {
                final CancellationSignal cancellationSignal = new CancellationSignal();
                callback.mo38335b(fragment2, cancellationSignal);
                a.mo38329a(fragment2, a5, cancellationSignal, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Callback.this.mo38336a(fragment2, cancellationSignal);
                    }
                });
            }
            if (a5 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                a.mo36582a(a5, a2, arrayList3, obj2, a4, a3, arrayList2);
                m38352a(a, viewGroup, fragment, view, arrayList2, a2, arrayList3, obj2, a4);
                a.m38331a((View) viewGroup, arrayList2, (Map<String, String>) arrayMap);
                a.mo36589a(viewGroup, a5);
                a.m38330a(viewGroup, arrayList2, (Map<String, String>) arrayMap);
            }
        }
    }

    /* renamed from: b */
    public static ArrayMap<String, View> m38338b(FragmentTransitionImpl fragmentTransitionImpl, ArrayMap<String, String> arrayMap, Object obj, FragmentContainerTransition fragmentContainerTransition) {
        SharedElementCallback sharedElementCallback;
        ArrayList<String> arrayList;
        if (arrayMap.isEmpty() || obj == null) {
            arrayMap.clear();
            return null;
        }
        Fragment fragment = fragmentContainerTransition.f4500d;
        ArrayMap<String, View> arrayMap2 = new ArrayMap<>();
        fragmentTransitionImpl.m38323a((Map<String, View>) arrayMap2, fragment.m38808Fa());
        BackStackRecord backStackRecord = fragmentContainerTransition.f4502f;
        if (fragmentContainerTransition.f4501e) {
            sharedElementCallback = fragment.m38701o();
            arrayList = backStackRecord.f4449q;
        } else {
            sharedElementCallback = fragment.m38698r();
            arrayList = backStackRecord.f4448p;
        }
        if (arrayList != null) {
            arrayMap2.m41486a((Collection<?>) arrayList);
        }
        if (sharedElementCallback != null) {
            sharedElementCallback.m40159a(arrayList, arrayMap2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = arrayMap2.get(str);
                if (view == null) {
                    arrayMap.remove(str);
                } else if (!str.equals(ViewCompat.m39675B(view))) {
                    arrayMap.put(ViewCompat.m39675B(view), arrayMap.remove(str));
                }
            }
        } else {
            arrayMap.m41486a((Collection<?>) arrayMap2.keySet());
        }
        return arrayMap2;
    }

    /* renamed from: a */
    public static void m38352a(final FragmentTransitionImpl fragmentTransitionImpl, ViewGroup viewGroup, final Fragment fragment, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        OneShotPreDrawListener.m39681a(viewGroup, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.4
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    fragmentTransitionImpl.mo36578b(obj3, view);
                    arrayList2.addAll(FragmentTransition.m38347a(fragmentTransitionImpl, obj, fragment, arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        fragmentTransitionImpl.mo36580a(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    /* renamed from: a */
    public static FragmentTransitionImpl m38356a(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object q = fragment.m38699q();
            if (q != null) {
                arrayList.add(q);
            }
            Object I = fragment.m38803I();
            if (I != null) {
                arrayList.add(I);
            }
            Object K = fragment.m38801K();
            if (K != null) {
                arrayList.add(K);
            }
        }
        if (fragment2 != null) {
            Object n = fragment2.m38702n();
            if (n != null) {
                arrayList.add(n);
            }
            Object F = fragment2.m38809F();
            if (F != null) {
                arrayList.add(F);
            }
            Object J = fragment2.m38802J();
            if (J != null) {
                arrayList.add(J);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        FragmentTransitionImpl fragmentTransitionImpl = f4461b;
        if (fragmentTransitionImpl != null && m38344a(fragmentTransitionImpl, arrayList)) {
            return f4461b;
        }
        FragmentTransitionImpl fragmentTransitionImpl2 = f4462c;
        if (fragmentTransitionImpl2 != null && m38344a(fragmentTransitionImpl2, arrayList)) {
            return f4462c;
        }
        if (f4461b == null && f4462c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: b */
    public static void m38340b(BackStackRecord backStackRecord, SparseArray<FragmentContainerTransition> sparseArray, boolean z) {
        if (backStackRecord.f4120t.m38485x().mo38635a()) {
            for (int size = backStackRecord.f4435c.size() - 1; size >= 0; size--) {
                m38357a(backStackRecord, backStackRecord.f4435c.get(size), sparseArray, true, z);
            }
        }
    }

    /* renamed from: a */
    public static boolean m38344a(FragmentTransitionImpl fragmentTransitionImpl, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!fragmentTransitionImpl.mo36587a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Object m38350a(FragmentTransitionImpl fragmentTransitionImpl, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            obj = fragment2.m38801K();
        } else {
            obj = fragment.m38802J();
        }
        return fragmentTransitionImpl.mo36574c(fragmentTransitionImpl.mo36579b(obj));
    }

    /* renamed from: a */
    public static Object m38349a(FragmentTransitionImpl fragmentTransitionImpl, Fragment fragment, boolean z) {
        Object obj;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.m38809F();
        } else {
            obj = fragment.m38702n();
        }
        return fragmentTransitionImpl.mo36579b(obj);
    }

    /* renamed from: a */
    public static void m38342a(ArrayList<View> arrayList, ArrayMap<String, View> arrayMap, Collection<String> collection) {
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View e = arrayMap.m41421e(size);
            if (collection.contains(ViewCompat.m39675B(e))) {
                arrayList.add(e);
            }
        }
    }

    /* renamed from: a */
    public static Object m38353a(final FragmentTransitionImpl fragmentTransitionImpl, ViewGroup viewGroup, final View view, final ArrayMap<String, String> arrayMap, final FragmentContainerTransition fragmentContainerTransition, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        ArrayMap<String, String> arrayMap2;
        Object obj3;
        Object obj4;
        Rect rect;
        final Fragment fragment = fragmentContainerTransition.f4497a;
        final Fragment fragment2 = fragmentContainerTransition.f4500d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = fragmentContainerTransition.f4498b;
        if (arrayMap.isEmpty()) {
            arrayMap2 = arrayMap;
            obj3 = null;
        } else {
            obj3 = m38350a(fragmentTransitionImpl, fragment, fragment2, z);
            arrayMap2 = arrayMap;
        }
        ArrayMap<String, View> b = m38338b(fragmentTransitionImpl, arrayMap2, obj3, fragmentContainerTransition);
        if (arrayMap.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(b.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        m38355a(fragment, fragment2, z, b, true);
        if (obj4 != null) {
            rect = new Rect();
            fragmentTransitionImpl.mo36577b(obj4, view, arrayList);
            m38346a(fragmentTransitionImpl, obj4, obj2, b, fragmentContainerTransition.f4501e, fragmentContainerTransition.f4502f);
            if (obj != null) {
                fragmentTransitionImpl.mo36586a(obj, rect);
            }
        } else {
            rect = null;
        }
        final Object obj5 = obj4;
        final Rect rect2 = rect;
        OneShotPreDrawListener.m39681a(viewGroup, new Runnable() { // from class: androidx.fragment.app.FragmentTransition.6
            @Override // java.lang.Runnable
            public void run() {
                ArrayMap<String, View> a = FragmentTransition.m38351a(FragmentTransitionImpl.this, arrayMap, obj5, fragmentContainerTransition);
                if (a != null) {
                    arrayList2.addAll(a.values());
                    arrayList2.add(view);
                }
                FragmentTransition.m38355a(fragment, fragment2, z, a, false);
                Object obj6 = obj5;
                if (obj6 != null) {
                    FragmentTransitionImpl.this.mo36575b(obj6, arrayList, arrayList2);
                    View a2 = FragmentTransition.m38360a(a, fragmentContainerTransition, obj, z);
                    if (a2 != null) {
                        FragmentTransitionImpl.this.m38333a(a2, rect2);
                    }
                }
            }
        });
        return obj4;
    }

    /* renamed from: a */
    public static ArrayMap<String, View> m38351a(FragmentTransitionImpl fragmentTransitionImpl, ArrayMap<String, String> arrayMap, Object obj, FragmentContainerTransition fragmentContainerTransition) {
        SharedElementCallback sharedElementCallback;
        ArrayList<String> arrayList;
        String a;
        Fragment fragment = fragmentContainerTransition.f4497a;
        View R = fragment.m38794R();
        if (arrayMap.isEmpty() || obj == null || R == null) {
            arrayMap.clear();
            return null;
        }
        ArrayMap<String, View> arrayMap2 = new ArrayMap<>();
        fragmentTransitionImpl.m38323a((Map<String, View>) arrayMap2, R);
        BackStackRecord backStackRecord = fragmentContainerTransition.f4499c;
        if (fragmentContainerTransition.f4498b) {
            sharedElementCallback = fragment.m38698r();
            arrayList = backStackRecord.f4448p;
        } else {
            sharedElementCallback = fragment.m38701o();
            arrayList = backStackRecord.f4449q;
        }
        if (arrayList != null) {
            arrayMap2.m41486a((Collection<?>) arrayList);
            arrayMap2.m41486a((Collection<?>) arrayMap.values());
        }
        if (sharedElementCallback != null) {
            sharedElementCallback.m40159a(arrayList, arrayMap2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = arrayMap2.get(str);
                if (view == null) {
                    String a2 = m38359a(arrayMap, str);
                    if (a2 != null) {
                        arrayMap.remove(a2);
                    }
                } else if (!str.equals(ViewCompat.m39675B(view)) && (a = m38359a(arrayMap, str)) != null) {
                    arrayMap.put(a, ViewCompat.m39675B(view));
                }
            }
        } else {
            m38361a(arrayMap, arrayMap2);
        }
        return arrayMap2;
    }

    /* renamed from: a */
    public static String m38359a(ArrayMap<String, String> arrayMap, String str) {
        int size = arrayMap.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(arrayMap.m41421e(i))) {
                return arrayMap.m41422c(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static View m38360a(ArrayMap<String, View> arrayMap, FragmentContainerTransition fragmentContainerTransition, Object obj, boolean z) {
        ArrayList<String> arrayList;
        String str;
        BackStackRecord backStackRecord = fragmentContainerTransition.f4499c;
        if (obj == null || arrayMap == null || (arrayList = backStackRecord.f4448p) == null || arrayList.isEmpty()) {
            return null;
        }
        if (z) {
            str = backStackRecord.f4448p.get(0);
        } else {
            str = backStackRecord.f4449q.get(0);
        }
        return arrayMap.get(str);
    }

    /* renamed from: a */
    public static void m38346a(FragmentTransitionImpl fragmentTransitionImpl, Object obj, Object obj2, ArrayMap<String, View> arrayMap, boolean z, BackStackRecord backStackRecord) {
        String str;
        ArrayList<String> arrayList = backStackRecord.f4448p;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z) {
                str = backStackRecord.f4449q.get(0);
            } else {
                str = backStackRecord.f4448p.get(0);
            }
            View view = arrayMap.get(str);
            fragmentTransitionImpl.mo36573c(obj, view);
            if (obj2 != null) {
                fragmentTransitionImpl.mo36573c(obj2, view);
            }
        }
    }

    /* renamed from: a */
    public static void m38361a(@NonNull ArrayMap<String, String> arrayMap, @NonNull ArrayMap<String, View> arrayMap2) {
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            if (!arrayMap2.containsKey(arrayMap.m41421e(size))) {
                arrayMap.mo32105d(size);
            }
        }
    }

    /* renamed from: a */
    public static void m38355a(Fragment fragment, Fragment fragment2, boolean z, ArrayMap<String, View> arrayMap, boolean z2) {
        SharedElementCallback sharedElementCallback;
        if (z) {
            sharedElementCallback = fragment2.m38701o();
        } else {
            sharedElementCallback = fragment.m38701o();
        }
        if (sharedElementCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayMap == null ? 0 : arrayMap.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(arrayMap.m41422c(i));
                arrayList.add(arrayMap.m41421e(i));
            }
            if (z2) {
                sharedElementCallback.m40158b(arrayList2, arrayList, null);
            } else {
                sharedElementCallback.m40160a(arrayList2, arrayList, (List<View>) null);
            }
        }
    }

    /* renamed from: a */
    public static ArrayList<View> m38347a(FragmentTransitionImpl fragmentTransitionImpl, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View R = fragment.m38794R();
        if (R != null) {
            fragmentTransitionImpl.m38327a(arrayList2, R);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        fragmentTransitionImpl.mo36581a(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    public static void m38343a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    public static Object m38345a(FragmentTransitionImpl fragmentTransitionImpl, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean z2;
        if (obj == null || obj2 == null || fragment == null) {
            z2 = true;
        } else if (z) {
            z2 = fragment.m38726g();
        } else {
            z2 = fragment.m38730f();
        }
        if (z2) {
            return fragmentTransitionImpl.mo36576b(obj2, obj, obj3);
        }
        return fragmentTransitionImpl.mo36583a(obj2, obj, obj3);
    }

    /* renamed from: a */
    public static void m38358a(BackStackRecord backStackRecord, SparseArray<FragmentContainerTransition> sparseArray, boolean z) {
        int size = backStackRecord.f4435c.size();
        for (int i = 0; i < size; i++) {
            m38357a(backStackRecord, backStackRecord.f4435c.get(i), sparseArray, false, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0039, code lost:
        if (r0.f4225m != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x006e, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008a, code lost:
        if (r0.f4187A == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008c, code lost:
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m38357a(androidx.fragment.app.BackStackRecord r8, androidx.fragment.app.FragmentTransaction.C0410Op r9, android.util.SparseArray<androidx.fragment.app.FragmentTransition.FragmentContainerTransition> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.m38357a(androidx.fragment.app.BackStackRecord, androidx.fragment.app.FragmentTransaction$Op, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: a */
    public static FragmentContainerTransition m38354a(FragmentContainerTransition fragmentContainerTransition, SparseArray<FragmentContainerTransition> sparseArray, int i) {
        if (fragmentContainerTransition != null) {
            return fragmentContainerTransition;
        }
        FragmentContainerTransition fragmentContainerTransition2 = new FragmentContainerTransition();
        sparseArray.put(i, fragmentContainerTransition2);
        return fragmentContainerTransition2;
    }
}
