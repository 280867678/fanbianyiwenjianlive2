package tencent.p644u0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p489p0.AccessibilityNodeProviderCompat;
import tencent.p643u.SparseArrayCompat;

/* renamed from: tencent.u0.a */
/* loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* renamed from: n */
    public static final Rect f20938n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    public static final FocusStrategy<AccessibilityNodeInfoCompat> f20939o = new C5544a();

    /* renamed from: p */
    public static final AbstractC5547c<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> f20940p = new C5545b();

    /* renamed from: h */
    public final AccessibilityManager f20945h;

    /* renamed from: i */
    public final View f20946i;

    /* renamed from: j */
    public C5546c f20947j;

    /* renamed from: d */
    public final Rect f20941d = new Rect();

    /* renamed from: e */
    public final Rect f20942e = new Rect();

    /* renamed from: f */
    public final Rect f20943f = new Rect();

    /* renamed from: g */
    public final int[] f20944g = new int[2];

    /* renamed from: k */
    public int f20948k = Integer.MIN_VALUE;

    /* renamed from: l */
    public int f20949l = Integer.MIN_VALUE;

    /* renamed from: m */
    private int f20950m = Integer.MIN_VALUE;

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: tencent.u0.a$a */
    /* loaded from: classes.dex */
    public static class C5544a implements FocusStrategy<AccessibilityNodeInfoCompat> {
        /* renamed from: a */
        public void m3198a(Object obj, Rect rect) {
            ((AccessibilityNodeInfoCompat) obj).f16854a.getBoundsInParent(rect);
        }
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: tencent.u0.a$b */
    /* loaded from: classes.dex */
    public static class C5545b implements AbstractC5547c<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> {
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: tencent.u0.a$c */
    /* loaded from: classes.dex */
    public class C5546c extends AccessibilityNodeProviderCompat {
        public C5546c() {
        }

        @Override // tencent.p489p0.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public AccessibilityNodeInfoCompat mo3197a(int i) {
            return new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(ExploreByTouchHelper.this.m3206s(i).f16854a));
        }

        @Override // tencent.p489p0.AccessibilityNodeProviderCompat
        /* renamed from: b */
        public AccessibilityNodeInfoCompat mo3196b(int i) {
            int i2 = i == 2 ? ExploreByTouchHelper.this.f20948k : ExploreByTouchHelper.this.f20949l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(ExploreByTouchHelper.this.m3206s(i2).f16854a));
        }

        @Override // tencent.p489p0.AccessibilityNodeProviderCompat
        /* renamed from: c */
        public boolean mo3195c(int i, int i2, Bundle bundle) {
            int i3;
            ExploreByTouchHelper aVar = ExploreByTouchHelper.this;
            if (i != -1) {
                boolean z = true;
                if (i2 == 1) {
                    return aVar.m3201x(i);
                }
                if (i2 == 2) {
                    return aVar.m3214k(i);
                }
                if (i2 == 64) {
                    z = false;
                    if (aVar.f20945h.isEnabled() && aVar.f20945h.isTouchExplorationEnabled() && (i3 = aVar.f20948k) != i) {
                        if (i3 != Integer.MIN_VALUE) {
                            aVar.m3215j(i3);
                        }
                        aVar.f20948k = i;
                        aVar.f20946i.invalidate();
                        aVar.m3200y(i, 32768);
                    }
                    return z;
                } else if (i2 != 128) {
                    return aVar.mo3205t(i, i2, bundle);
                } else {
                    return aVar.m3215j(i);
                }
            } else {
                View view = aVar.f20946i;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                return view.performAccessibilityAction(i2, bundle);
            }
        }
    }

    public ExploreByTouchHelper(View view) {
        if (view != null) {
            this.f20946i = view;
            this.f20945h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: b */
    public AccessibilityNodeProviderCompat mo3217b(View view) {
        if (this.f20947j == null) {
            this.f20947j = new C5546c();
        }
        return this.f20947j;
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: c */
    public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
        this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
        mo3204u(bVar);
    }

    /* renamed from: j */
    public final boolean m3215j(int i) {
        if (this.f20948k != i) {
            return false;
        }
        this.f20948k = Integer.MIN_VALUE;
        this.f20946i.invalidate();
        m3200y(i, 65536);
        return true;
    }

    /* renamed from: k */
    public final boolean m3214k(int i) {
        if (this.f20949l != i) {
            return false;
        }
        this.f20949l = Integer.MIN_VALUE;
        mo3202w(i, false);
        m3200y(i, 8);
        return true;
    }

    /* renamed from: l */
    public final AccessibilityEvent m3213l(int i, int i2) {
        if (i != -1) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
            AccessibilityNodeInfoCompat s = m3206s(i);
            obtain.getText().add(s.m5050j());
            obtain.setContentDescription(s.m5053g());
            obtain.setScrollable(s.f16854a.isScrollable());
            obtain.setPassword(s.f16854a.isPassword());
            obtain.setEnabled(s.m5048l());
            obtain.setChecked(s.f16854a.isChecked());
            if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
                obtain.setClassName(s.m5055e());
                obtain.setSource(this.f20946i, i);
                obtain.setPackageName(this.f20946i.getContext().getPackageName());
                return obtain;
            }
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        AccessibilityEvent obtain2 = AccessibilityEvent.obtain(i2);
        this.f20946i.onInitializeAccessibilityEvent(obtain2);
        return obtain2;
    }

    /* renamed from: m */
    public final AccessibilityNodeInfoCompat m3212m(int i) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        AccessibilityNodeInfoCompat bVar = new AccessibilityNodeInfoCompat(obtain);
        obtain.setEnabled(true);
        bVar.f16854a.setFocusable(true);
        bVar.f16854a.setClassName("android.view.View");
        Rect rect = f20938n;
        bVar.f16854a.setBoundsInParent(rect);
        bVar.f16854a.setBoundsInScreen(rect);
        bVar.m5039u(this.f20946i);
        mo3203v(i, bVar);
        if (bVar.m5050j() == null && bVar.m5053g() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.f16854a.getBoundsInParent(this.f20942e);
        if (!this.f20942e.equals(rect)) {
            int d = bVar.m5056d();
            if ((d & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((d & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 0) {
                bVar.f16854a.setPackageName(this.f20946i.getContext().getPackageName());
                View view = this.f20946i;
                bVar.f16856c = i;
                bVar.f16854a.setSource(view, i);
                boolean z = false;
                if (this.f20948k == i) {
                    bVar.f16854a.setAccessibilityFocused(true);
                    bVar.f16854a.addAction(RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                } else {
                    bVar.f16854a.setAccessibilityFocused(false);
                    bVar.f16854a.addAction(64);
                }
                boolean z2 = this.f20949l == i;
                if (z2) {
                    bVar.f16854a.addAction(2);
                } else if (bVar.m5047m()) {
                    bVar.f16854a.addAction(1);
                }
                bVar.f16854a.setFocused(z2);
                this.f20946i.getLocationOnScreen(this.f20944g);
                bVar.f16854a.getBoundsInScreen(this.f20941d);
                if (this.f20941d.equals(rect)) {
                    bVar.f16854a.getBoundsInParent(this.f20941d);
                    if (bVar.f16855b != -1) {
                        AccessibilityNodeInfoCompat bVar2 = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                        for (int i2 = bVar.f16855b; i2 != -1; i2 = bVar2.f16855b) {
                            View view2 = this.f20946i;
                            bVar2.f16855b = -1;
                            bVar2.f16854a.setParent(view2, -1);
                            bVar2.f16854a.setBoundsInParent(f20938n);
                            mo3203v(i2, bVar2);
                            bVar2.f16854a.getBoundsInParent(this.f20942e);
                            Rect rect2 = this.f20941d;
                            Rect rect3 = this.f20942e;
                            rect2.offset(rect3.left, rect3.top);
                        }
                        bVar2.f16854a.recycle();
                    }
                    this.f20941d.offset(this.f20944g[0] - this.f20946i.getScrollX(), this.f20944g[1] - this.f20946i.getScrollY());
                }
                if (this.f20946i.getLocalVisibleRect(this.f20943f)) {
                    this.f20943f.offset(this.f20944g[0] - this.f20946i.getScrollX(), this.f20944g[1] - this.f20946i.getScrollY());
                    if (this.f20941d.intersect(this.f20943f)) {
                        bVar.f16854a.setBoundsInScreen(this.f20941d);
                        Rect rect4 = this.f20941d;
                        if (rect4 != null && !rect4.isEmpty() && this.f20946i.getWindowVisibility() == 0) {
                            ViewParent parent = this.f20946i.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    View view3 = (View) parent;
                                    if (view3.getAlpha() <= 0.0f || view3.getVisibility() != 0) {
                                        break;
                                    }
                                    parent = view3.getParent();
                                } else if (parent != null) {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            bVar.f16854a.setVisibleToUser(true);
                        }
                    }
                }
                return bVar;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    /* renamed from: n */
    public final boolean m3211n(MotionEvent motionEvent) {
        int i;
        if (!this.f20945h.isEnabled() || !this.f20945h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int o = mo3210o(motionEvent.getX(), motionEvent.getY());
            int i2 = this.f20950m;
            if (i2 != o) {
                this.f20950m = o;
                m3200y(o, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                m3200y(i2, 256);
            }
            return o != Integer.MIN_VALUE;
        } else if (action != 10 || (i = this.f20950m) == Integer.MIN_VALUE) {
            return false;
        } else {
            if (i != Integer.MIN_VALUE) {
                this.f20950m = Integer.MIN_VALUE;
                m3200y(Integer.MIN_VALUE, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                m3200y(i, 256);
            }
            return true;
        }
    }

    /* renamed from: o */
    public abstract int mo3210o(float f, float f2);

    /* renamed from: p */
    public abstract void mo3209p(List<Integer> list);

    /* renamed from: q */
    public final void m3208q(int i) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.f20945h.isEnabled() && (parent = this.f20946i.getParent()) != null) {
            AccessibilityEvent l = m3213l(i, 2048);
            l.setContentChangeTypes(0);
            parent.requestSendAccessibilityEvent(this.f20946i, l);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x012e, code lost:
        if (r13 < ((r17 * r17) + ((r12 * 13) * r12))) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3207r(int r20, android.graphics.Rect r21) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p644u0.ExploreByTouchHelper.m3207r(int, android.graphics.Rect):boolean");
    }

    /* renamed from: s */
    public AccessibilityNodeInfoCompat m3206s(int i) {
        if (i != -1) {
            return m3212m(i);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.f20946i);
        AccessibilityNodeInfoCompat bVar = new AccessibilityNodeInfoCompat(obtain);
        View view = this.f20946i;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        mo3209p(arrayList);
        if (bVar.f16854a.getChildCount() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                bVar.f16854a.addChild(this.f20946i, ((Integer) arrayList.get(i2)).intValue());
            }
            return bVar;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    /* renamed from: t */
    public abstract boolean mo3205t(int i, int i2, Bundle bundle);

    /* renamed from: u */
    public void mo3204u(AccessibilityNodeInfoCompat bVar) {
    }

    /* renamed from: v */
    public abstract void mo3203v(int i, AccessibilityNodeInfoCompat bVar);

    /* renamed from: w */
    public void mo3202w(int i, boolean z) {
    }

    /* renamed from: x */
    public final boolean m3201x(int i) {
        int i2;
        if ((!this.f20946i.isFocused() && !this.f20946i.requestFocus()) || (i2 = this.f20949l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m3214k(i2);
        }
        this.f20949l = i;
        mo3202w(i, true);
        m3200y(i, 8);
        return true;
    }

    /* renamed from: y */
    public final boolean m3200y(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f20945h.isEnabled() || (parent = this.f20946i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f20946i, m3213l(i, i2));
    }

    /* renamed from: z */
    public final void m3199z(int i) {
        int i2 = this.f20950m;
        if (i2 != i) {
            this.f20950m = i;
            m3200y(i, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            m3200y(i2, 256);
        }
    }
}
