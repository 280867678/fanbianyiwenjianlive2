package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.core.p007os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public abstract class FragmentTransitionImpl {
    /* renamed from: a */
    public abstract Object mo36583a(Object obj, Object obj2, Object obj3);

    /* renamed from: a */
    public void m38333a(View view, Rect rect) {
        if (ViewCompat.m39667J(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: a */
    public abstract void mo36589a(ViewGroup viewGroup, Object obj);

    /* renamed from: a */
    public abstract void mo36586a(Object obj, Rect rect);

    /* renamed from: a */
    public abstract void mo36585a(Object obj, View view);

    /* renamed from: a */
    public abstract void mo36584a(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo36582a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: a */
    public abstract void mo36581a(Object obj, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo36580a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: a */
    public abstract boolean mo36587a(Object obj);

    /* renamed from: b */
    public abstract Object mo36579b(Object obj);

    /* renamed from: b */
    public abstract Object mo36576b(Object obj, Object obj2, Object obj3);

    /* renamed from: b */
    public abstract void mo36578b(Object obj, View view);

    /* renamed from: b */
    public abstract void mo36577b(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: b */
    public abstract void mo36575b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: c */
    public abstract Object mo36574c(Object obj);

    /* renamed from: c */
    public abstract void mo36573c(Object obj, View view);

    /* renamed from: a */
    public ArrayList<String> m38328a(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(ViewCompat.m39675B(view));
            ViewCompat.m39629a(view, (String) null);
        }
        return arrayList2;
    }

    /* renamed from: a */
    public void m38332a(View view, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final ArrayList<String> arrayList3, Map<String, String> map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String B = ViewCompat.m39675B(view2);
            arrayList4.add(B);
            if (B != null) {
                ViewCompat.m39629a(view2, (String) null);
                String str = map.get(B);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        ViewCompat.m39629a(arrayList2.get(i2), B);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        OneShotPreDrawListener.m39681a(view, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < size; i3++) {
                    ViewCompat.m39629a((View) arrayList2.get(i3), (String) arrayList3.get(i3));
                    ViewCompat.m39629a((View) arrayList.get(i3), (String) arrayList4.get(i3));
                }
            }
        });
    }

    /* renamed from: a */
    public void m38327a(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (ViewGroupCompat.m39545a(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m38327a(arrayList, viewGroup.getChildAt(i));
            }
            return;
        }
        arrayList.add(view);
    }

    /* renamed from: a */
    public void m38323a(Map<String, View> map, @NonNull View view) {
        if (view.getVisibility() == 0) {
            String B = ViewCompat.m39675B(view);
            if (B != null) {
                map.put(B, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m38323a(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* renamed from: a */
    public void m38331a(View view, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m39681a(view, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl.2
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view2 = (View) arrayList.get(i);
                    String B = ViewCompat.m39675B(view2);
                    if (B != null) {
                        ViewCompat.m39629a(view2, FragmentTransitionImpl.m38322a(map, B));
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public void mo38329a(@NonNull Fragment fragment, @NonNull Object obj, @NonNull CancellationSignal cancellationSignal, @NonNull Runnable runnable) {
        runnable.run();
    }

    /* renamed from: a */
    public void m38330a(ViewGroup viewGroup, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m39681a(viewGroup, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl.3
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view = (View) arrayList.get(i);
                    ViewCompat.m39629a(view, (String) map.get(ViewCompat.m39675B(view)));
                }
            }
        });
    }

    /* renamed from: a */
    public static void m38325a(List<View> list, View view) {
        int size = list.size();
        if (!m38324a(list, view, size)) {
            if (ViewCompat.m39675B(view) != null) {
                list.add(view);
            }
            for (int i = size; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (!m38324a(list, childAt, size) && ViewCompat.m39675B(childAt) != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m38324a(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m38326a(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    public static String m38322a(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
