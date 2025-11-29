package tencent.p768y0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p334k0.CancellationSignal;
import tencent.p458o0.OneShotPreDrawListener;
import tencent.p458o0.ViewCompat;
import tencent.p643u.SimpleArrayMap;

@SuppressLint({"UnknownNullness"})
/* renamed from: tencent.y0.s0 */
/* loaded from: classes.dex */
public abstract class FragmentTransitionImpl {

    /* compiled from: FragmentTransitionImpl.java */
    /* renamed from: tencent.y0.s0$a */
    /* loaded from: classes.dex */
    public class RunnableC6917a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f26117a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f26118b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f26119c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f26120d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f26121e;

        public RunnableC6917a(FragmentTransitionImpl s0Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f26117a = i;
            this.f26118b = arrayList;
            this.f26119c = arrayList2;
            this.f26120d = arrayList3;
            this.f26121e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f26117a; i++) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                ((View) this.f26118b.get(i)).setTransitionName((String) this.f26119c.get(i));
                ((View) this.f26120d.get(i)).setTransitionName((String) this.f26121e.get(i));
            }
        }
    }

    /* renamed from: d */
    public static void m865d(List<View> list, View view) {
        int size = list.size();
        if (!m861h(list, view, size)) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (view.getTransitionName() != null) {
                list.add(view);
            }
            for (int i = size; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (!m861h(list, childAt, size) && childAt.getTransitionName() != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public static boolean m861h(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m858k(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    public abstract void mo868a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo867b(Object obj, ArrayList<View> arrayList);

    /* renamed from: c */
    public abstract void mo866c(ViewGroup viewGroup, Object obj);

    /* renamed from: e */
    public abstract boolean mo864e(Object obj);

    /* renamed from: f */
    public void m863f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.isTransitionGroup()) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m863f(arrayList, viewGroup.getChildAt(i));
            }
            return;
        }
        arrayList.add(view);
    }

    /* renamed from: g */
    public abstract Object mo862g(Object obj);

    /* renamed from: i */
    public void m860i(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                map.put(transitionName, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m860i(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* renamed from: j */
    public void m859j(View view, Rect rect) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (view.isAttachedToWindow()) {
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

    /* renamed from: l */
    public abstract Object mo857l(Object obj, Object obj2, Object obj3);

    /* renamed from: m */
    public abstract Object mo856m(Object obj, Object obj2, Object obj3);

    /* renamed from: n */
    public ArrayList<String> m855n(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            arrayList2.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        return arrayList2;
    }

    /* renamed from: o */
    public abstract void mo854o(Object obj, View view);

    /* renamed from: p */
    public abstract void mo853p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: q */
    public abstract void mo852q(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: r */
    public abstract void mo851r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: s */
    public abstract void mo850s(Object obj, Rect rect);

    /* renamed from: t */
    public abstract void mo849t(Object obj, View view);

    /* renamed from: u */
    public void mo848u(Fragment mVar, Object obj, CancellationSignal aVar, Runnable runnable) {
        runnable.run();
    }

    /* renamed from: v */
    public void m847v(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            String transitionName = view2.getTransitionName();
            arrayList4.add(transitionName);
            if (transitionName != null) {
                view2.setTransitionName(null);
                String str = (String) ((SimpleArrayMap) map).getOrDefault(transitionName, null);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i2))) {
                        arrayList2.get(i2).setTransitionName(transitionName);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        OneShotPreDrawListener.m6540a(view, new RunnableC6917a(this, size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: w */
    public abstract void mo846w(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: x */
    public abstract void mo845x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: y */
    public abstract Object mo844y(Object obj);
}
