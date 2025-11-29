package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewParentCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.customview.widget.FocusStrategy;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* renamed from: d */
    public static final Rect f3870d = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: e */
    public static final FocusStrategy.BoundsAdapter<AccessibilityNodeInfoCompat> f3871e = new FocusStrategy.BoundsAdapter<AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo39097a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, Rect rect) {
            accessibilityNodeInfoCompat.m39429a(rect);
        }
    };

    /* renamed from: f */
    public static final FocusStrategy.CollectionAdapter<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> f3872f = new FocusStrategy.CollectionAdapter<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AccessibilityNodeInfoCompat mo39095a(SparseArrayCompat<AccessibilityNodeInfoCompat> sparseArrayCompat, int i) {
            return sparseArrayCompat.m41413c(i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo39096a(SparseArrayCompat<AccessibilityNodeInfoCompat> sparseArrayCompat) {
            return sparseArrayCompat.m41411d();
        }
    };

    /* renamed from: k */
    public final AccessibilityManager f3877k;

    /* renamed from: l */
    public final View f3878l;

    /* renamed from: m */
    public MyNodeProvider f3879m;

    /* renamed from: g */
    public final Rect f3873g = new Rect();

    /* renamed from: h */
    public final Rect f3874h = new Rect();

    /* renamed from: i */
    public final Rect f3875i = new Rect();

    /* renamed from: j */
    public final int[] f3876j = new int[2];

    /* renamed from: n */
    public int f3880n = Integer.MIN_VALUE;

    /* renamed from: o */
    public int f3881o = Integer.MIN_VALUE;

    /* renamed from: p */
    public int f3882p = Integer.MIN_VALUE;

    public ExploreByTouchHelper(@NonNull View view) {
        if (view != null) {
            this.f3878l = view;
            this.f3877k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.m39593p(view) == 0) {
                ViewCompat.m39602h(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    /* renamed from: f */
    public static int m39123f(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    /* renamed from: a */
    public abstract int mo19937a(float f, float f2);

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public AccessibilityNodeProviderCompat mo37189a(View view) {
        if (this.f3879m == null) {
            this.f3879m = new MyNodeProvider();
        }
        return this.f3879m;
    }

    /* renamed from: a */
    public void m39145a(int i, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    public abstract void mo19935a(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    /* renamed from: a */
    public void mo21248a(int i, boolean z) {
    }

    /* renamed from: a */
    public void m39140a(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    public void mo21247a(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    /* renamed from: a */
    public abstract void mo19934a(List<Integer> list);

    /* renamed from: a */
    public abstract boolean mo19936a(int i, int i2, @Nullable Bundle bundle);

    /* renamed from: b */
    public final boolean m39134b(int i, @Nullable Rect rect) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        SparseArrayCompat<AccessibilityNodeInfoCompat> e = m39126e();
        int i2 = this.f3881o;
        int i3 = Integer.MIN_VALUE;
        AccessibilityNodeInfoCompat a = i2 == Integer.MIN_VALUE ? null : e.m41419a(i2);
        if (i == 1 || i == 2) {
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m39108a(e, f3872f, f3871e, a, i, ViewCompat.m39591r(this.f3878l) == 1, false);
        } else if (i == 17 || i == 33 || i == 66 || i == 130) {
            Rect rect2 = new Rect();
            int i4 = this.f3881o;
            if (i4 != Integer.MIN_VALUE) {
                m39147a(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m39141a(this.f3878l, i, rect2);
            }
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m39107a(e, f3872f, f3871e, a, rect2, i);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        if (accessibilityNodeInfoCompat != null) {
            i3 = e.m41416b(e.m41417a((SparseArrayCompat<AccessibilityNodeInfoCompat>) accessibilityNodeInfoCompat));
        }
        return m39120i(i3);
    }

    /* renamed from: c */
    public final void m39131c(int i, int i2) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.f3877k.isEnabled() && (parent = this.f3878l.getParent()) != null) {
            AccessibilityEvent a = m39148a(i, 2048);
            AccessibilityEventCompat.m39436a(a, i2);
            ViewParentCompat.m39538a(parent, this.f3878l, a);
        }
    }

    /* renamed from: d */
    public final int m39129d() {
        return this.f3880n;
    }

    /* renamed from: e */
    public final SparseArrayCompat<AccessibilityNodeInfoCompat> m39126e() {
        ArrayList arrayList = new ArrayList();
        mo19934a(arrayList);
        SparseArrayCompat<AccessibilityNodeInfoCompat> sparseArrayCompat = new SparseArrayCompat<>();
        for (int i = 0; i < arrayList.size(); i++) {
            sparseArrayCompat.m41412c(i, m39128d(i));
        }
        return sparseArrayCompat;
    }

    /* renamed from: f */
    public final int m39124f() {
        return this.f3881o;
    }

    @NonNull
    /* renamed from: g */
    public AccessibilityNodeInfoCompat m39122g(int i) {
        if (i == -1) {
            return m39133c();
        }
        return m39128d(i);
    }

    /* renamed from: h */
    public final boolean m39121h(int i) {
        int i2;
        if (!this.f3877k.isEnabled() || !this.f3877k.isTouchExplorationEnabled() || (i2 = this.f3880n) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m39149a(i2);
        }
        this.f3880n = i;
        this.f3878l.invalidate();
        m39127d(i, SKWinNTUtils.MEM_RELEASE);
        return true;
    }

    /* renamed from: i */
    public final boolean m39120i(int i) {
        int i2;
        if ((!this.f3878l.isFocused() && !this.f3878l.requestFocus()) || (i2 = this.f3881o) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m39137b(i2);
        }
        this.f3881o = i;
        mo21248a(i, true);
        m39127d(i, 8);
        return true;
    }

    /* renamed from: j */
    public final void m39119j(int i) {
        int i2 = this.f3882p;
        if (i2 != i) {
            this.f3882p = i;
            m39127d(i, 128);
            m39127d(i2, 256);
        }
    }

    /* renamed from: d */
    public final boolean m39127d(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f3877k.isEnabled() || (parent = this.f3878l.getParent()) == null) {
            return false;
        }
        return ViewParentCompat.m39538a(parent, this.f3878l, m39148a(i, i2));
    }

    /* loaded from: classes.dex */
    private class MyNodeProvider extends AccessibilityNodeProviderCompat {
        public MyNodeProvider() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public AccessibilityNodeInfoCompat mo39115a(int i) {
            return AccessibilityNodeInfoCompat.m39421a(ExploreByTouchHelper.this.m39122g(i));
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* renamed from: b */
        public AccessibilityNodeInfoCompat mo39113b(int i) {
            int i2 = i == 2 ? ExploreByTouchHelper.this.f3880n : ExploreByTouchHelper.this.f3881o;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo39115a(i2);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public boolean mo39114a(int i, int i2, Bundle bundle) {
            return ExploreByTouchHelper.this.m39135b(i, i2, bundle);
        }
    }

    /* renamed from: a */
    public final boolean m39142a(@NonNull MotionEvent motionEvent) {
        if (!this.f3877k.isEnabled() || !this.f3877k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int a = mo19937a(motionEvent.getX(), motionEvent.getY());
            m39119j(a);
            return a != Integer.MIN_VALUE;
        } else if (action != 10 || this.f3882p == Integer.MIN_VALUE) {
            return false;
        } else {
            m39119j(Integer.MIN_VALUE);
            return true;
        }
    }

    /* renamed from: c */
    public final AccessibilityEvent m39132c(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f3878l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    @NonNull
    /* renamed from: d */
    public final AccessibilityNodeInfoCompat m39128d(int i) {
        AccessibilityNodeInfoCompat z = AccessibilityNodeInfoCompat.m39349z();
        z.m39381g(true);
        z.m39377h(true);
        z.m39409b("android.view.View");
        z.m39404c(f3870d);
        z.m39397d(f3870d);
        z.m39387f(this.f3878l);
        mo19935a(i, z);
        if (z.m39373j() == null && z.m39388f() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        z.m39429a(this.f3874h);
        if (!this.f3874h.equals(f3870d)) {
            int c = z.m39406c();
            if ((c & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((c & 128) == 0) {
                z.m39386f(this.f3878l.getContext().getPackageName());
                z.m39402c(this.f3878l, i);
                if (this.f3880n == i) {
                    z.m39416a(true);
                    z.m39432a(128);
                } else {
                    z.m39416a(false);
                    z.m39432a(64);
                }
                boolean z2 = this.f3881o == i;
                if (z2) {
                    z.m39432a(2);
                } else if (z.m39357r()) {
                    z.m39432a(1);
                }
                z.m39374i(z2);
                this.f3878l.getLocationOnScreen(this.f3876j);
                z.m39413b(this.f3873g);
                if (this.f3873g.equals(f3870d)) {
                    z.m39429a(this.f3873g);
                    if (z.f3703c != -1) {
                        AccessibilityNodeInfoCompat z3 = AccessibilityNodeInfoCompat.m39349z();
                        for (int i2 = z.f3703c; i2 != -1; i2 = z3.f3703c) {
                            z3.m39411b(this.f3878l, -1);
                            z3.m39404c(f3870d);
                            mo19935a(i2, z3);
                            z3.m39429a(this.f3874h);
                            Rect rect = this.f3873g;
                            Rect rect2 = this.f3874h;
                            rect.offset(rect2.left, rect2.top);
                        }
                        z3.m39435A();
                    }
                    this.f3873g.offset(this.f3876j[0] - this.f3878l.getScrollX(), this.f3876j[1] - this.f3878l.getScrollY());
                }
                if (this.f3878l.getLocalVisibleRect(this.f3875i)) {
                    this.f3875i.offset(this.f3876j[0] - this.f3878l.getScrollX(), this.f3876j[1] - this.f3878l.getScrollY());
                    if (this.f3873g.intersect(this.f3875i)) {
                        z.m39397d(this.f3873g);
                        if (m39144a(this.f3873g)) {
                            z.m39359p(true);
                        }
                    }
                }
                return z;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    /* renamed from: e */
    public final void m39125e(int i) {
        m39131c(i, 0);
    }

    @NonNull
    /* renamed from: c */
    public final AccessibilityNodeInfoCompat m39133c() {
        AccessibilityNodeInfoCompat d = AccessibilityNodeInfoCompat.m39396d(this.f3878l);
        ViewCompat.m39634a(this.f3878l, d);
        ArrayList arrayList = new ArrayList();
        mo19934a(arrayList);
        if (d.m39399d() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d.m39425a(this.f3878l, ((Integer) arrayList.get(i)).intValue());
            }
            return d;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    /* renamed from: a */
    public final boolean m39143a(@NonNull KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int f = m39123f(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m39134b(f, (Rect) null)) {
                            i++;
                            z = true;
                        }
                        return z;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            m39138b();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return m39134b(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return m39134b(1, (Rect) null);
            }
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m39138b() {
        int i = this.f3881o;
        return i != Integer.MIN_VALUE && mo19936a(i, 16, (Bundle) null);
    }

    /* renamed from: c */
    public final boolean m39130c(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return m39120i(i);
        }
        if (i2 == 2) {
            return m39137b(i);
        }
        if (i2 == 64) {
            return m39121h(i);
        }
        if (i2 != 128) {
            return mo19936a(i, i2, bundle);
        }
        return m39149a(i);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: b */
    public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
        super.mo20675b(view, accessibilityEvent);
        m39140a(accessibilityEvent);
    }

    /* renamed from: b */
    public final AccessibilityEvent m39136b(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat g = m39122g(i);
        obtain.getText().add(g.m39373j());
        obtain.setContentDescription(g.m39388f());
        obtain.setScrollable(g.m39353v());
        obtain.setPassword(g.m39354u());
        obtain.setEnabled(g.m39358q());
        obtain.setChecked(g.m39362o());
        m39145a(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(g.m39393e());
            AccessibilityRecordCompat.m39336a(obtain, this.f3878l, i);
            obtain.setPackageName(this.f3878l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    /* renamed from: a */
    public final void m39139a(boolean z, int i, @Nullable Rect rect) {
        int i2 = this.f3881o;
        if (i2 != Integer.MIN_VALUE) {
            m39137b(i2);
        }
        if (z) {
            m39134b(i, rect);
        }
    }

    /* renamed from: a */
    public final void m39147a(int i, Rect rect) {
        m39122g(i).m39429a(rect);
    }

    /* renamed from: a */
    public static Rect m39141a(@NonNull View view, int i, @NonNull Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i == 130) {
            rect.set(0, -1, width, -1);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return rect;
    }

    /* renamed from: b */
    public boolean m39135b(int i, int i2, Bundle bundle) {
        if (i != -1) {
            return m39130c(i, i2, bundle);
        }
        return m39146a(i2, bundle);
    }

    /* renamed from: a */
    public final AccessibilityEvent m39148a(int i, int i2) {
        if (i != -1) {
            return m39136b(i, i2);
        }
        return m39132c(i2);
    }

    /* renamed from: b */
    public final boolean m39137b(int i) {
        if (this.f3881o != i) {
            return false;
        }
        this.f3881o = Integer.MIN_VALUE;
        mo21248a(i, false);
        m39127d(i, 8);
        return true;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo19505a(view, accessibilityNodeInfoCompat);
        mo21247a(accessibilityNodeInfoCompat);
    }

    /* renamed from: a */
    public final boolean m39146a(int i, Bundle bundle) {
        return ViewCompat.m39650a(this.f3878l, i, bundle);
    }

    /* renamed from: a */
    public final boolean m39144a(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f3878l.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.f3878l.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* renamed from: a */
    public final boolean m39149a(int i) {
        if (this.f3880n != i) {
            return false;
        }
        this.f3880n = Integer.MIN_VALUE;
        this.f3878l.invalidate();
        m39127d(i, 65536);
        return true;
    }
}
