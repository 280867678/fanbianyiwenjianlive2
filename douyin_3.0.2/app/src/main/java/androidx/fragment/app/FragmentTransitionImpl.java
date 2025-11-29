package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.fragment.app.p */
/* loaded from: classes.dex */
public abstract class FragmentTransitionImpl {
    /* renamed from: a */
    public abstract Object mo31470a(Object obj, Object obj2, Object obj3);

    /* renamed from: a */
    public abstract void mo31476a(ViewGroup viewGroup, Object obj);

    /* renamed from: a */
    public abstract void mo31473a(Object obj, Rect rect);

    /* renamed from: a */
    public abstract void mo31472a(Object obj, View view);

    /* renamed from: a */
    public abstract void mo31471a(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo31469a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: a */
    public abstract void mo31468a(Object obj, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo31467a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: a */
    public abstract boolean mo31474a(Object obj);

    /* renamed from: b */
    public abstract Object mo31466b(Object obj);

    /* renamed from: b */
    public abstract Object mo31463b(Object obj, Object obj2, Object obj3);

    /* renamed from: b */
    public abstract void mo31465b(Object obj, View view);

    /* renamed from: b */
    public abstract void mo31464b(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: b */
    public abstract void mo31462b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: c */
    public abstract Object mo31461c(Object obj);

    /* renamed from: c */
    public abstract void mo31460c(Object obj, View view);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m33788a(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayList<String> m33784a(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(ViewCompat.m35332R(view));
            ViewCompat.m35283a(view, (String) null);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33787a(View view, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final ArrayList<String> arrayList3, Map<String, String> map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String R = ViewCompat.m35332R(view2);
            arrayList4.add(R);
            if (R != null) {
                ViewCompat.m35283a(view2, (String) null);
                String str = map.get(R);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        ViewCompat.m35283a(arrayList2.get(i2), R);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        OneShotPreDrawListener.m34613a(view, new Runnable() { // from class: androidx.fragment.app.p.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < size; i3++) {
                    ViewCompat.m35283a((View) arrayList2.get(i3), (String) arrayList3.get(i3));
                    ViewCompat.m35283a((View) arrayList.get(i3), (String) arrayList4.get(i3));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33783a(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (ViewGroupCompat.m34850b(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m33783a(arrayList, viewGroup.getChildAt(i));
            }
            return;
        }
        arrayList.add(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33779a(Map<String, View> map, @NonNull View view) {
        if (view.getVisibility() == 0) {
            String R = ViewCompat.m35332R(view);
            if (R != null) {
                map.put(R, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m33779a(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33786a(View view, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m34613a(view, new Runnable() { // from class: androidx.fragment.app.p.2
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view2 = (View) arrayList.get(i);
                    String R = ViewCompat.m35332R(view2);
                    if (R != null) {
                        ViewCompat.m35283a(view2, FragmentTransitionImpl.m33778a(map, R));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33785a(ViewGroup viewGroup, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m34613a(viewGroup, new Runnable() { // from class: androidx.fragment.app.p.3
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view = (View) arrayList.get(i);
                    ViewCompat.m35283a(view, (String) map.get(ViewCompat.m35332R(view)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m33781a(List<View> list, View view) {
        int size = list.size();
        if (!m33780a(list, view, size)) {
            list.add(view);
            for (int i = size; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (!m33780a(list, childAt, size)) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m33780a(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m33782a(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    static String m33778a(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
