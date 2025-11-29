package android.support.p025v4.app;

import android.graphics.Rect;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewGroupCompat;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: android.support.v4.app.t */
/* loaded from: classes.dex */
public abstract class FragmentTransitionImpl {
    /* renamed from: a */
    public abstract Object mo24554a(Object obj, Object obj2, Object obj3);

    /* renamed from: a */
    public abstract void mo24560a(ViewGroup viewGroup, Object obj);

    /* renamed from: a */
    public abstract void mo24557a(Object obj, Rect rect);

    /* renamed from: a */
    public abstract void mo24556a(Object obj, View view);

    /* renamed from: a */
    public abstract void mo24555a(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo24553a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: a */
    public abstract void mo24552a(Object obj, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo24551a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: a */
    public abstract boolean mo24558a(Object obj);

    /* renamed from: b */
    public abstract Object mo24543b(Object obj);

    /* renamed from: b */
    public abstract Object mo24540b(Object obj, Object obj2, Object obj3);

    /* renamed from: b */
    public abstract void mo24542b(Object obj, View view);

    /* renamed from: b */
    public abstract void mo24541b(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: b */
    public abstract void mo24539b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: c */
    public abstract Object mo24538c(Object obj);

    /* renamed from: c */
    public abstract void mo24537c(Object obj, View view);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m24563a(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayList<String> m24550a(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(ViewCompat.m23661m(view));
            ViewCompat.m23684a(view, (String) null);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24562a(View view, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final ArrayList<String> arrayList3, Map<String, String> map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String m = ViewCompat.m23661m(view2);
            arrayList4.add(m);
            if (m != null) {
                ViewCompat.m23684a(view2, (String) null);
                String str = map.get(m);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        ViewCompat.m23684a(arrayList2.get(i2), m);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        OneShotPreDrawListener.m24847a(view, new Runnable() { // from class: android.support.v4.app.t.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < size; i3++) {
                    ViewCompat.m23684a((View) arrayList2.get(i3), (String) arrayList3.get(i3));
                    ViewCompat.m23684a((View) arrayList.get(i3), (String) arrayList4.get(i3));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24549a(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (ViewGroupCompat.m23634a(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m24549a(arrayList, viewGroup.getChildAt(i));
            }
            return;
        }
        arrayList.add(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24545a(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String m = ViewCompat.m23661m(view);
            if (m != null) {
                map.put(m, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m24545a(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24561a(View view, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m24847a(view, new Runnable() { // from class: android.support.v4.app.t.2
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view2 = (View) arrayList.get(i);
                    String m = ViewCompat.m23661m(view2);
                    if (m != null) {
                        ViewCompat.m23684a(view2, FragmentTransitionImpl.m24544a(map, m));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24559a(ViewGroup viewGroup, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m24847a(viewGroup, new Runnable() { // from class: android.support.v4.app.t.3
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view = (View) arrayList.get(i);
                    ViewCompat.m23684a(view, (String) map.get(ViewCompat.m23661m(view)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m24547a(List<View> list, View view) {
        int size = list.size();
        if (!m24546a(list, view, size)) {
            list.add(view);
            for (int i = size; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (!m24546a(list, childAt, size)) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m24546a(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m24548a(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    static String m24544a(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
