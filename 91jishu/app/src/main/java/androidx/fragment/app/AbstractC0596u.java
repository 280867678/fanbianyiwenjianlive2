package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p034h.C1038a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.C1163y;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1145r;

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
                C1150w.m21576M0((View) this.f3265b.get(i), (String) this.f3266c.get(i));
                C1150w.m21576M0((View) this.f3267d.get(i), (String) this.f3268e.get(i));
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
                String m21583J = C1150w.m21583J(view);
                if (m21583J != null) {
                    C1150w.m21576M0(view, AbstractC0596u.m24010i(this.f3271b, m21583J));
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
                C1150w.m21576M0(view, (String) this.f3274b.get(C1150w.m21583J(view)));
            }
        }
    }

    /* renamed from: d */
    public static void m24013d(List<View> list, View view) {
        int size = list.size();
        if (m24011h(list, view, size)) {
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
                    if (!m24011h(list, childAt, size)) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private static boolean m24011h(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    static String m24010i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: l */
    public static boolean m24007l(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: A */
    public abstract void mo21078A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: B */
    public abstract Object mo21077B(Object obj);

    /* renamed from: a */
    public abstract void mo21075a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo21074b(Object obj, ArrayList<View> arrayList);

    /* renamed from: c */
    public abstract void mo21073c(ViewGroup viewGroup, Object obj);

    /* renamed from: e */
    public abstract boolean mo21072e(Object obj);

    /* renamed from: f */
    public void m24012f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z = view instanceof ViewGroup;
            ViewGroup viewGroup = view;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                boolean m21469a = C1163y.m21469a(viewGroup2);
                viewGroup = viewGroup2;
                if (!m21469a) {
                    int childCount = viewGroup2.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        m24012f(arrayList, viewGroup2.getChildAt(i));
                    }
                    return;
                }
            }
            arrayList.add(viewGroup);
        }
    }

    /* renamed from: g */
    public abstract Object mo21071g(Object obj);

    /* renamed from: j */
    public void m24009j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String m21583J = C1150w.m21583J(view);
            if (m21583J != null) {
                map.put(m21583J, view);
            }
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m24009j(map, viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: k */
    public void m24008k(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* renamed from: m */
    public abstract Object mo21070m(Object obj, Object obj2, Object obj3);

    /* renamed from: n */
    public abstract Object mo21069n(Object obj, Object obj2, Object obj3);

    /* renamed from: o */
    public ArrayList<String> m24006o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(C1150w.m21583J(view));
            C1150w.m21576M0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: p */
    public abstract void mo21068p(Object obj, View view);

    /* renamed from: q */
    public abstract void mo21067q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: r */
    public abstract void mo21066r(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: s */
    public void m24005s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(viewGroup, new RunnableC0599c(arrayList, map));
    }

    /* renamed from: t */
    public abstract void mo21065t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: u */
    public abstract void mo21064u(Object obj, Rect rect);

    /* renamed from: v */
    public abstract void mo21063v(Object obj, View view);

    /* renamed from: w */
    public void mo24004w(Fragment fragment, Object obj, C1038a c1038a, Runnable runnable) {
        runnable.run();
    }

    /* renamed from: x */
    public void m24003x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(view, new RunnableC0598b(arrayList, map));
    }

    /* renamed from: y */
    public void m24002y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String m21583J = C1150w.m21583J(view2);
            arrayList4.add(m21583J);
            if (m21583J != null) {
                C1150w.m21576M0(view2, null);
                String str = map.get(m21583J);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        C1150w.m21576M0(arrayList2.get(i2), m21583J);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        ViewTreeObserver$OnPreDrawListenerC1145r.m21606a(view, new RunnableC0597a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: z */
    public abstract void mo21062z(Object obj, View view, ArrayList<View> arrayList);
}
