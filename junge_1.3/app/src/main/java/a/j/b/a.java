package a.j.b;

import a.e.i;
import a.h.j.m;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class a extends a.h.j.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final a.j.b.b<a.h.j.w.b> o = new C0021a();
    public static final a.j.b.c<i<a.h.j.w.b>, a.h.j.w.b> p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f981d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final Rect f982e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final Rect f983f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    public final int[] f984g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    private int m = Integer.MIN_VALUE;

    /* renamed from: a.j.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0021a implements a.j.b.b<a.h.j.w.b> {
        public void a(Object obj, Rect rect) {
            ((a.h.j.w.b) obj).f935a.getBoundsInParent(rect);
        }
    }

    /* loaded from: classes.dex */
    public static class b implements a.j.b.c<i<a.h.j.w.b>, a.h.j.w.b> {
    }

    /* loaded from: classes.dex */
    public class c extends a.h.j.w.c {
        public c() {
        }

        @Override // a.h.j.w.c
        public a.h.j.w.b a(int i) {
            return new a.h.j.w.b(AccessibilityNodeInfo.obtain(a.this.q(i).f935a));
        }

        @Override // a.h.j.w.c
        public a.h.j.w.b b(int i) {
            int i2 = i == 2 ? a.this.k : a.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new a.h.j.w.b(AccessibilityNodeInfo.obtain(a.this.q(i2).f935a));
        }

        @Override // a.h.j.w.c
        public boolean c(int i, int i2, Bundle bundle) {
            int i3;
            a aVar = a.this;
            if (i != -1) {
                boolean z = true;
                if (i2 == 1) {
                    return aVar.v(i);
                }
                if (i2 == 2) {
                    return aVar.k(i);
                }
                if (i2 != 64) {
                    return i2 != 128 ? aVar.r(i, i2, bundle) : aVar.j(i);
                }
                if (!aVar.h.isEnabled() || !aVar.h.isTouchExplorationEnabled() || (i3 = aVar.k) == i) {
                    z = false;
                } else {
                    if (i3 != Integer.MIN_VALUE) {
                        aVar.j(i3);
                    }
                    aVar.k = i;
                    aVar.i.invalidate();
                    aVar.w(i, 32768);
                }
                return z;
            }
            View view = aVar.i;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            return view.performAccessibilityAction(i2, bundle);
        }
    }

    public a(View view) {
        if (view != null) {
            this.i = view;
            this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            WeakHashMap<View, String> weakHashMap = m.f910a;
            if (view.getImportantForAccessibility() == 0) {
                m.z(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // a.h.j.a
    public a.h.j.w.c b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // a.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // a.h.j.a
    public void d(View view, a.h.j.w.b bVar) {
        this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
        s(bVar);
    }

    public final boolean j(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = Integer.MIN_VALUE;
        this.i.invalidate();
        w(i, 65536);
        return true;
    }

    public final boolean k(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        u(i, false);
        w(i, 8);
        return true;
    }

    public final a.h.j.w.b l(int i) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        a.h.j.w.b bVar = new a.h.j.w.b(obtain);
        obtain.setEnabled(true);
        bVar.f935a.setFocusable(true);
        bVar.f935a.setClassName("android.view.View");
        Rect rect = n;
        bVar.f935a.setBoundsInParent(rect);
        bVar.f935a.setBoundsInScreen(rect);
        bVar.q(this.i);
        t(i, bVar);
        if (bVar.i() == null && bVar.g() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.f935a.getBoundsInParent(this.f982e);
        if (!this.f982e.equals(rect)) {
            int d2 = bVar.d();
            if ((d2 & 64) == 0) {
                int i2 = 128;
                if ((d2 & 128) == 0) {
                    bVar.f935a.setPackageName(this.i.getContext().getPackageName());
                    View view = this.i;
                    bVar.f937c = i;
                    bVar.f935a.setSource(view, i);
                    boolean z = false;
                    if (this.k == i) {
                        bVar.f935a.setAccessibilityFocused(true);
                        accessibilityNodeInfo = bVar.f935a;
                    } else {
                        bVar.f935a.setAccessibilityFocused(false);
                        accessibilityNodeInfo = bVar.f935a;
                        i2 = 64;
                    }
                    accessibilityNodeInfo.addAction(i2);
                    boolean z2 = this.l == i;
                    if (z2) {
                        bVar.f935a.addAction(2);
                    } else if (bVar.k()) {
                        bVar.f935a.addAction(1);
                    }
                    bVar.f935a.setFocused(z2);
                    this.i.getLocationOnScreen(this.f984g);
                    bVar.f935a.getBoundsInScreen(this.f981d);
                    if (this.f981d.equals(rect)) {
                        bVar.f935a.getBoundsInParent(this.f981d);
                        if (bVar.f936b != -1) {
                            a.h.j.w.b bVar2 = new a.h.j.w.b(AccessibilityNodeInfo.obtain());
                            for (int i3 = bVar.f936b; i3 != -1; i3 = bVar2.f936b) {
                                View view2 = this.i;
                                bVar2.f936b = -1;
                                bVar2.f935a.setParent(view2, -1);
                                bVar2.f935a.setBoundsInParent(n);
                                t(i3, bVar2);
                                bVar2.f935a.getBoundsInParent(this.f982e);
                                Rect rect2 = this.f981d;
                                Rect rect3 = this.f982e;
                                rect2.offset(rect3.left, rect3.top);
                            }
                            bVar2.f935a.recycle();
                        }
                        this.f981d.offset(this.f984g[0] - this.i.getScrollX(), this.f984g[1] - this.i.getScrollY());
                    }
                    if (this.i.getLocalVisibleRect(this.f983f)) {
                        this.f983f.offset(this.f984g[0] - this.i.getScrollX(), this.f984g[1] - this.i.getScrollY());
                        if (this.f981d.intersect(this.f983f)) {
                            bVar.f935a.setBoundsInScreen(this.f981d);
                            Rect rect4 = this.f981d;
                            if (rect4 != null && !rect4.isEmpty() && this.i.getWindowVisibility() == 0) {
                                View view3 = this.i;
                                while (true) {
                                    ViewParent parent = view3.getParent();
                                    if (parent instanceof View) {
                                        view3 = (View) parent;
                                        if (view3.getAlpha() > 0.0f) {
                                            if (view3.getVisibility() != 0) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else if (parent != null) {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                bVar.f935a.setVisibleToUser(true);
                            }
                        }
                    }
                    return bVar;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    public final boolean m(MotionEvent motionEvent) {
        int i;
        if (this.h.isEnabled() && this.h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int n2 = n(motionEvent.getX(), motionEvent.getY());
                int i2 = this.m;
                if (i2 != n2) {
                    this.m = n2;
                    w(n2, 128);
                    w(i2, 256);
                }
                if (n2 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action != 10 || (i = this.m) == Integer.MIN_VALUE) {
                return false;
            } else {
                if (i != Integer.MIN_VALUE) {
                    this.m = Integer.MIN_VALUE;
                    w(Integer.MIN_VALUE, 128);
                    w(i, 256);
                }
                return true;
            }
        }
        return false;
    }

    public abstract int n(float f2, float f3);

    public abstract void o(List<Integer> list);

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
        if (r13 < ((r17 * r17) + ((r12 * 13) * r12))) goto L_0x0134;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(int r20, android.graphics.Rect r21) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.j.b.a.p(int, android.graphics.Rect):boolean");
    }

    public a.h.j.w.b q(int i) {
        if (i != -1) {
            return l(i);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.i);
        a.h.j.w.b bVar = new a.h.j.w.b(obtain);
        View view = this.i;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (bVar.f935a.getChildCount() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                bVar.f935a.addChild(this.i, ((Integer) arrayList.get(i2)).intValue());
            }
            return bVar;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public abstract boolean r(int i, int i2, Bundle bundle);

    public void s(a.h.j.w.b bVar) {
    }

    public abstract void t(int i, a.h.j.w.b bVar);

    public void u(int i, boolean z) {
    }

    public final boolean v(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            k(i2);
        }
        this.l = i;
        u(i, true);
        w(i, 8);
        return true;
    }

    public final boolean w(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent accessibilityEvent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        if (i != -1) {
            accessibilityEvent = AccessibilityEvent.obtain(i2);
            a.h.j.w.b q = q(i);
            accessibilityEvent.getText().add(q.i());
            accessibilityEvent.setContentDescription(q.g());
            accessibilityEvent.setScrollable(q.f935a.isScrollable());
            accessibilityEvent.setPassword(q.f935a.isPassword());
            accessibilityEvent.setEnabled(q.j());
            accessibilityEvent.setChecked(q.f935a.isChecked());
            if (!accessibilityEvent.getText().isEmpty() || accessibilityEvent.getContentDescription() != null) {
                accessibilityEvent.setClassName(q.e());
                accessibilityEvent.setSource(this.i, i);
                accessibilityEvent.setPackageName(this.i.getContext().getPackageName());
            } else {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
        } else {
            accessibilityEvent = AccessibilityEvent.obtain(i2);
            this.i.onInitializeAccessibilityEvent(accessibilityEvent);
        }
        return parent.requestSendAccessibilityEvent(this.i, accessibilityEvent);
    }

    public final void x(int i) {
        int i2 = this.m;
        if (i2 != i) {
            this.m = i;
            w(i, 128);
            w(i2, 256);
        }
    }
}
