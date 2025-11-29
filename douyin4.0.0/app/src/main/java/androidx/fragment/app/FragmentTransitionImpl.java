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
    public abstract Object mo35456a(Object obj, Object obj2, Object obj3);

    /* renamed from: a */
    public abstract void mo35462a(ViewGroup viewGroup, Object obj);

    /* renamed from: a */
    public abstract void mo35459a(Object obj, Rect rect);

    /* renamed from: a */
    public abstract void mo35458a(Object obj, View view);

    /* renamed from: a */
    public abstract void mo35457a(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo35455a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: a */
    public abstract void mo35454a(Object obj, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo35453a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: a */
    public abstract boolean mo35460a(Object obj);

    /* renamed from: b */
    public abstract Object mo35452b(Object obj);

    /* renamed from: b */
    public abstract Object mo35449b(Object obj, Object obj2, Object obj3);

    /* renamed from: b */
    public abstract void mo35451b(Object obj, View view);

    /* renamed from: b */
    public abstract void mo35450b(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: b */
    public abstract void mo35448b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: c */
    public abstract Object mo35447c(Object obj);

    /* renamed from: c */
    public abstract void mo35446c(Object obj, View view);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m37466a(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayList<String> m37462a(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(ViewCompat.m39100R(view));
            ViewCompat.m39049a(view, (String) null);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37465a(View view, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final ArrayList<String> arrayList3, Map<String, String> map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String R = ViewCompat.m39100R(view2);
            arrayList4.add(R);
            if (R != null) {
                ViewCompat.m39049a(view2, (String) null);
                String str = map.get(R);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        ViewCompat.m39049a(arrayList2.get(i2), R);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        OneShotPreDrawListener.m38317a(view, new Runnable() { // from class: androidx.fragment.app.p.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < size; i3++) {
                    ViewCompat.m39049a((View) arrayList2.get(i3), (String) arrayList3.get(i3));
                    ViewCompat.m39049a((View) arrayList.get(i3), (String) arrayList4.get(i3));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37461a(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (ViewGroupCompat.m38602b(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m37461a(arrayList, viewGroup.getChildAt(i));
            }
            return;
        }
        arrayList.add(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37457a(Map<String, View> map, @NonNull View view) {
        if (view.getVisibility() == 0) {
            String R = ViewCompat.m39100R(view);
            if (R != null) {
                map.put(R, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m37457a(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37464a(View view, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m38317a(view, new Runnable() { // from class: androidx.fragment.app.p.2
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view2 = (View) arrayList.get(i);
                    String R = ViewCompat.m39100R(view2);
                    if (R != null) {
                        ViewCompat.m39049a(view2, FragmentTransitionImpl.m37456a(map, R));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37463a(ViewGroup viewGroup, final ArrayList<View> arrayList, final Map<String, String> map) {
        OneShotPreDrawListener.m38317a(viewGroup, new Runnable() { // from class: androidx.fragment.app.p.3
            @Override // java.lang.Runnable
            public void run() {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    View view = (View) arrayList.get(i);
                    ViewCompat.m39049a(view, (String) map.get(ViewCompat.m39100R(view)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m37459a(List<View> list, View view) {
        int size = list.size();
        if (!m37458a(list, view, size)) {
            list.add(view);
            for (int i = size; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (!m37458a(list, childAt, size)) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m37458a(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m37460a(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    static String m37456a(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
