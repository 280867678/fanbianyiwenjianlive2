package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.C1145y;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1127r;

@SuppressLint({"UnknownNullness"})
/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
public abstract class AbstractC0585u {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$a */
    /* loaded from: classes.dex */
    public class RunnableC0586a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f3263a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3264b;

        /* renamed from: c */
        final /* synthetic */ ArrayList f3265c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f3266d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3267e;

        RunnableC0586a(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            AbstractC0585u.this = r1;
            this.f3263a = i;
            this.f3264b = arrayList;
            this.f3265c = arrayList2;
            this.f3266d = arrayList3;
            this.f3267e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f3263a; i++) {
                C1132w.m6272M0((View) this.f3264b.get(i), (String) this.f3265c.get(i));
                C1132w.m6272M0((View) this.f3266d.get(i), (String) this.f3267e.get(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$b */
    /* loaded from: classes.dex */
    public class RunnableC0587b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3269a;

        /* renamed from: b */
        final /* synthetic */ Map f3270b;

        RunnableC0587b(ArrayList arrayList, Map map) {
            AbstractC0585u.this = r1;
            this.f3269a = arrayList;
            this.f3270b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3269a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f3269a.get(i);
                String m6265J = C1132w.m6265J(view);
                if (m6265J != null) {
                    C1132w.m6272M0(view, AbstractC0585u.m3188i(this.f3270b, m6265J));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$c */
    /* loaded from: classes.dex */
    public class RunnableC0588c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3272a;

        /* renamed from: b */
        final /* synthetic */ Map f3273b;

        RunnableC0588c(ArrayList arrayList, Map map) {
            AbstractC0585u.this = r1;
            this.f3272a = arrayList;
            this.f3273b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3272a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f3272a.get(i);
                C1132w.m6272M0(view, (String) this.f3273b.get(C1132w.m6265J(view)));
            }
        }
    }

    /* renamed from: d */
    public static void m3186d(List<View> list, View view) {
        int size = list.size();
        if (m3187h(list, view, size)) {
            return;
        }
        list.add(view);
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!m3187h(list, childAt, size)) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private static boolean m3187h(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    static String m3188i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: l */
    public static boolean m3189l(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: A */
    public abstract void mo3485A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: B */
    public abstract Object mo3486B(Object obj);

    /* renamed from: a */
    public abstract void mo3487a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo3488b(Object obj, ArrayList<View> arrayList);

    /* renamed from: c */
    public abstract void mo3489c(ViewGroup viewGroup, Object obj);

    /* renamed from: e */
    public abstract boolean mo3490e(Object obj);

    /* renamed from: f */
    public void mo3519f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z = view instanceof ViewGroup;
            ViewGroup viewGroup = view;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                boolean m6388a = C1145y.m6388a(viewGroup2);
                viewGroup = viewGroup2;
                if (!m6388a) {
                    int childCount = viewGroup2.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        mo3519f(arrayList, viewGroup2.getChildAt(i));
                    }
                    return;
                }
            }
            arrayList.add(viewGroup);
        }
    }

    /* renamed from: g */
    public abstract Object mo3491g(Object obj);

    /* renamed from: j */
    public void mo3520j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String m6265J = C1132w.m6265J(view);
            if (m6265J != null) {
                map.put(m6265J, view);
            }
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                mo3520j(map, viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: k */
    public void mo3521k(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* renamed from: m */
    public abstract Object mo3492m(Object obj, Object obj2, Object obj3);

    /* renamed from: n */
    public abstract Object mo3493n(Object obj, Object obj2, Object obj3);

    /* renamed from: o */
    public ArrayList<String> mo3522o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(C1132w.m6265J(view));
            C1132w.m6272M0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: p */
    public abstract void mo3494p(Object obj, View view);

    /* renamed from: q */
    public abstract void mo3495q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: r */
    public abstract void mo3496r(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: s */
    public void mo3523s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(viewGroup, new RunnableC0588c(arrayList, map));
    }

    /* renamed from: t */
    public abstract void mo3497t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: u */
    public abstract void mo3498u(Object obj, Rect rect);

    /* renamed from: v */
    public abstract void mo3499v(Object obj, View view);

    /* renamed from: w */
    public void mo3500w(Fragment fragment, Object obj, C1020a c1020a, Runnable runnable) {
        runnable.run();
    }

    /* renamed from: x */
    public void mo3524x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(view, new RunnableC0587b(arrayList, map));
    }

    /* renamed from: y */
    public void mo3525y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String m6265J = C1132w.m6265J(view2);
            arrayList4.add(m6265J);
            if (m6265J != null) {
                C1132w.m6272M0(view2, null);
                String str = map.get(m6265J);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        C1132w.m6272M0(arrayList2.get(i2), m6265J);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(view, new RunnableC0586a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: z */
    public abstract void mo3501z(Object obj, View view, ArrayList<View> arrayList);
}
