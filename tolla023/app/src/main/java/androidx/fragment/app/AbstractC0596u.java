package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p034h.C1046a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.C1171y;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1153r;

@SuppressLint({"UnknownNullness"})
/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
public abstract class AbstractC0596u {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$a */
    /* loaded from: classes.dex */
    public class RunnableC0597a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f3264a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3265b;

        /* renamed from: c */
        final /* synthetic */ ArrayList f3266c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f3267d;

        /* renamed from: e */
        final /* synthetic */ ArrayList f3268e;

        RunnableC0597a(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            AbstractC0596u.this = r1;
            this.f3264a = i;
            this.f3265b = arrayList;
            this.f3266c = arrayList2;
            this.f3267d = arrayList3;
            this.f3268e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f3264a; i++) {
                C1158w.m22621M0((View) this.f3265b.get(i), (String) this.f3266c.get(i));
                C1158w.m22621M0((View) this.f3267d.get(i), (String) this.f3268e.get(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$b */
    /* loaded from: classes.dex */
    public class RunnableC0598b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3270a;

        /* renamed from: b */
        final /* synthetic */ Map f3271b;

        RunnableC0598b(ArrayList arrayList, Map map) {
            AbstractC0596u.this = r1;
            this.f3270a = arrayList;
            this.f3271b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3270a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f3270a.get(i);
                String m22628J = C1158w.m22628J(view);
                if (m22628J != null) {
                    C1158w.m22621M0(view, AbstractC0596u.m25045i(this.f3271b, m22628J));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.u$c */
    /* loaded from: classes.dex */
    public class RunnableC0599c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3273a;

        /* renamed from: b */
        final /* synthetic */ Map f3274b;

        RunnableC0599c(ArrayList arrayList, Map map) {
            AbstractC0596u.this = r1;
            this.f3273a = arrayList;
            this.f3274b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3273a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f3273a.get(i);
                C1158w.m22621M0(view, (String) this.f3274b.get(C1158w.m22628J(view)));
            }
        }
    }

    /* renamed from: d */
    public static void m25048d(List<View> list, View view) {
        int size = list.size();
        if (m25046h(list, view, size)) {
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
                    if (!m25046h(list, childAt, size)) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private static boolean m25046h(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    static String m25045i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: l */
    public static boolean m25042l(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: A */
    public abstract void mo22123A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: B */
    public abstract Object mo22122B(Object obj);

    /* renamed from: a */
    public abstract void mo22120a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo22119b(Object obj, ArrayList<View> arrayList);

    /* renamed from: c */
    public abstract void mo22118c(ViewGroup viewGroup, Object obj);

    /* renamed from: e */
    public abstract boolean mo22117e(Object obj);

    /* renamed from: f */
    public void m25047f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z = view instanceof ViewGroup;
            ViewGroup viewGroup = view;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                boolean m22514a = C1171y.m22514a(viewGroup2);
                viewGroup = viewGroup2;
                if (!m22514a) {
                    int childCount = viewGroup2.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        m25047f(arrayList, viewGroup2.getChildAt(i));
                    }
                    return;
                }
            }
            arrayList.add(viewGroup);
        }
    }

    /* renamed from: g */
    public abstract Object mo22116g(Object obj);

    /* renamed from: j */
    public void m25044j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String m22628J = C1158w.m22628J(view);
            if (m22628J != null) {
                map.put(m22628J, view);
            }
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m25044j(map, viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: k */
    public void m25043k(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* renamed from: m */
    public abstract Object mo22115m(Object obj, Object obj2, Object obj3);

    /* renamed from: n */
    public abstract Object mo22114n(Object obj, Object obj2, Object obj3);

    /* renamed from: o */
    public ArrayList<String> m25041o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(C1158w.m22628J(view));
            C1158w.m22621M0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: p */
    public abstract void mo22113p(Object obj, View view);

    /* renamed from: q */
    public abstract void mo22112q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: r */
    public abstract void mo22111r(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: s */
    public void m25040s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1153r.m22651a(viewGroup, new RunnableC0599c(arrayList, map));
    }

    /* renamed from: t */
    public abstract void mo22110t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: u */
    public abstract void mo22109u(Object obj, Rect rect);

    /* renamed from: v */
    public abstract void mo22108v(Object obj, View view);

    /* renamed from: w */
    public void mo25039w(Fragment fragment, Object obj, C1046a c1046a, Runnable runnable) {
        runnable.run();
    }

    /* renamed from: x */
    public void m25038x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1153r.m22651a(view, new RunnableC0598b(arrayList, map));
    }

    /* renamed from: y */
    public void m25037y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String m22628J = C1158w.m22628J(view2);
            arrayList4.add(m22628J);
            if (m22628J != null) {
                C1158w.m22621M0(view2, null);
                String str = map.get(m22628J);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        C1158w.m22621M0(arrayList2.get(i2), m22628J);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        ViewTreeObserver$OnPreDrawListenerC1153r.m22651a(view, new RunnableC0597a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: z */
    public abstract void mo22107z(Object obj, View view, ArrayList<View> arrayList);
}
