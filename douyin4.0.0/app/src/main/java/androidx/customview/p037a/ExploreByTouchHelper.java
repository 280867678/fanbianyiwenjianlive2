package androidx.customview.p037a;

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
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewParentCompat;
import androidx.core.view.p034a.AccessibilityEventCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.view.p034a.AccessibilityNodeProviderCompat;
import androidx.core.view.p034a.AccessibilityRecordCompat;
import androidx.customview.p037a.FocusStrategy;
import androidx.p013b.SparseArrayCompat;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.customview.a.a */
/* loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* renamed from: a */
    public static final int f5724a = Integer.MIN_VALUE;

    /* renamed from: b */
    public static final int f5725b = -1;

    /* renamed from: e */
    private static final String f5726e = "android.view.View";

    /* renamed from: f */
    private static final Rect f5727f = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    private static final FocusStrategy.AbstractC0659a<AccessibilityNodeInfoCompat> f5728o = new FocusStrategy.AbstractC0659a<AccessibilityNodeInfoCompat>() { // from class: androidx.customview.a.a.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo38089a(AccessibilityNodeInfoCompat dVar, Rect rect) {
            dVar.m38853a(rect);
        }
    };

    /* renamed from: p */
    private static final FocusStrategy.AbstractC0660b<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> f5729p = new FocusStrategy.AbstractC0660b<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat>() { // from class: androidx.customview.a.a.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AccessibilityNodeInfoCompat mo38087a(SparseArrayCompat<AccessibilityNodeInfoCompat> jVar, int i) {
            return jVar.m42177f(i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo38088a(SparseArrayCompat<AccessibilityNodeInfoCompat> jVar) {
            return jVar.m42190b();
        }
    };

    /* renamed from: k */
    private final AccessibilityManager f5736k;

    /* renamed from: l */
    private final View f5737l;

    /* renamed from: m */
    private C0658a f5738m;

    /* renamed from: g */
    private final Rect f5732g = new Rect();

    /* renamed from: h */
    private final Rect f5733h = new Rect();

    /* renamed from: i */
    private final Rect f5734i = new Rect();

    /* renamed from: j */
    private final int[] f5735j = new int[2];

    /* renamed from: c */
    int f5730c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f5731d = Integer.MIN_VALUE;

    /* renamed from: n */
    private int f5739n = Integer.MIN_VALUE;

    /* renamed from: e */
    private static int m38118e(int i) {
        switch (i) {
            case 19:
                return 33;
            case 20:
            default:
                return TsExtractor.f16806n;
            case 21:
                return 17;
            case 22:
                return 66;
        }
    }

    /* renamed from: a */
    protected abstract int mo17770a(float f, float f2);

    /* renamed from: a */
    protected void m38138a(int i, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    protected abstract void mo17769a(int i, @NonNull AccessibilityNodeInfoCompat dVar);

    /* renamed from: a */
    protected void m38137a(int i, boolean z) {
    }

    /* renamed from: a */
    protected void m38132a(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    protected void mo17768a(@NonNull AccessibilityNodeInfoCompat dVar) {
    }

    /* renamed from: a */
    protected abstract void mo17767a(List<Integer> list);

    /* renamed from: b */
    protected abstract boolean mo17766b(int i, int i2, @Nullable Bundle bundle);

    public ExploreByTouchHelper(@NonNull View view) {
        if (view != null) {
            this.f5737l = view;
            this.f5736k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.m38975i(view) == 0) {
                ViewCompat.m38990e(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        if (this.f5738m == null) {
            this.f5738m = new C0658a();
        }
        return this.f5738m;
    }

    /* renamed from: a */
    public final boolean m38134a(@NonNull MotionEvent motionEvent) {
        if (!this.f5736k.isEnabled() || !this.f5736k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            switch (action) {
                case 9:
                    break;
                case 10:
                    if (this.f5739n == Integer.MIN_VALUE) {
                        return false;
                    }
                    m38116f(Integer.MIN_VALUE);
                    return true;
                default:
                    return false;
            }
        }
        int a = mo17770a(motionEvent.getX(), motionEvent.getY());
        m38116f(a);
        return a != Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final boolean m38135a(@NonNull KeyEvent keyEvent) {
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
                        int e = m38118e(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m38127b(e, (Rect) null)) {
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
            m38117f();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return m38127b(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return m38127b(1, (Rect) null);
            }
            return false;
        }
    }

    /* renamed from: a */
    public final void m38131a(boolean z, int i, @Nullable Rect rect) {
        int i2 = this.f5731d;
        if (i2 != Integer.MIN_VALUE) {
            m38121d(i2);
        }
        if (z) {
            m38127b(i, rect);
        }
    }

    /* renamed from: a */
    public final int m38144a() {
        return this.f5730c;
    }

    /* renamed from: b */
    public final int m38130b() {
        return this.f5731d;
    }

    /* renamed from: a */
    private void m38140a(int i, Rect rect) {
        m38129b(i).m38853a(rect);
    }

    /* renamed from: b */
    private boolean m38127b(int i, @Nullable Rect rect) {
        AccessibilityNodeInfoCompat dVar;
        SparseArrayCompat<AccessibilityNodeInfoCompat> e = m38119e();
        int i2 = this.f5731d;
        int i3 = Integer.MIN_VALUE;
        AccessibilityNodeInfoCompat a = i2 == Integer.MIN_VALUE ? null : e.m42196a(i2);
        if (i == 17 || i == 33 || i == 66 || i == 130) {
            Rect rect2 = new Rect();
            int i4 = this.f5731d;
            if (i4 != Integer.MIN_VALUE) {
                m38140a(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m38133a(this.f5737l, i, rect2);
            }
            dVar = (AccessibilityNodeInfoCompat) FocusStrategy.m38099a(e, f5729p, f5728o, a, rect2, i);
        } else {
            switch (i) {
                case 1:
                case 2:
                    dVar = (AccessibilityNodeInfoCompat) FocusStrategy.m38100a(e, f5729p, f5728o, a, i, ViewCompat.m38953p(this.f5737l) == 1, false);
                    break;
                default:
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
        if (dVar != null) {
            i3 = e.m42179e(e.m42191a((SparseArrayCompat<AccessibilityNodeInfoCompat>) dVar));
        }
        return m38125c(i3);
    }

    /* renamed from: e */
    private SparseArrayCompat<AccessibilityNodeInfoCompat> m38119e() {
        ArrayList arrayList = new ArrayList();
        mo17767a(arrayList);
        SparseArrayCompat<AccessibilityNodeInfoCompat> jVar = new SparseArrayCompat<>();
        for (int i = 0; i < arrayList.size(); i++) {
            jVar.m42181d(i, m38113h(i));
        }
        return jVar;
    }

    /* renamed from: a */
    private static Rect m38133a(@NonNull View view, int i, @NonNull Rect rect) {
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

    /* renamed from: f */
    private boolean m38117f() {
        int i = this.f5731d;
        return i != Integer.MIN_VALUE && mo17766b(i, 16, null);
    }

    /* renamed from: a */
    public final boolean m38142a(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5736k.isEnabled() || (parent = this.f5737l.getParent()) == null) {
            return false;
        }
        return ViewParentCompat.m38587a(parent, this.f5737l, m38124c(i, i2));
    }

    /* renamed from: c */
    public final void m38126c() {
        m38128b(-1, 1);
    }

    /* renamed from: a */
    public final void m38143a(int i) {
        m38128b(i, 0);
    }

    /* renamed from: b */
    public final void m38128b(int i, int i2) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.f5736k.isEnabled() && (parent = this.f5737l.getParent()) != null) {
            AccessibilityEvent c = m38124c(i, 2048);
            AccessibilityEventCompat.m38898b(c, i2);
            ViewParentCompat.m38587a(parent, this.f5737l, c);
        }
    }

    @Deprecated
    /* renamed from: d */
    public int m38122d() {
        return m38144a();
    }

    /* renamed from: f */
    private void m38116f(int i) {
        int i2 = this.f5739n;
        if (i2 != i) {
            this.f5739n = i;
            m38142a(i, 128);
            m38142a(i2, 256);
        }
    }

    /* renamed from: c */
    private AccessibilityEvent m38124c(int i, int i2) {
        if (i != -1) {
            return m38120d(i, i2);
        }
        return m38114g(i2);
    }

    /* renamed from: g */
    private AccessibilityEvent m38114g(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f5737l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        m38132a(accessibilityEvent);
    }

    /* renamed from: d */
    private AccessibilityEvent m38120d(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat b = m38129b(i);
        obtain.getText().add(b.m38736x());
        obtain.setContentDescription(b.m38735y());
        obtain.setScrollable(b.m38744t());
        obtain.setPassword(b.m38746s());
        obtain.setEnabled(b.m38748r());
        obtain.setChecked(b.m38771j());
        m38138a(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(b.m38738w());
            AccessibilityRecordCompat.m38698a(obtain, this.f5737l, i);
            obtain.setPackageName(this.f5737l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    @NonNull
    /* renamed from: b */
    AccessibilityNodeInfoCompat m38129b(int i) {
        if (i == -1) {
            return m38115g();
        }
        return m38113h(i);
    }

    @NonNull
    /* renamed from: g */
    private AccessibilityNodeInfoCompat m38115g() {
        AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m38850a(this.f5737l);
        ViewCompat.m39059a(this.f5737l, a);
        ArrayList arrayList = new ArrayList();
        mo17767a(arrayList);
        if (a.m38801e() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                a.m38814c(this.f5737l, ((Integer) arrayList.get(i)).intValue());
            }
            return a;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
        super.onInitializeAccessibilityNodeInfo(view, dVar);
        mo17768a(dVar);
    }

    @NonNull
    /* renamed from: h */
    private AccessibilityNodeInfoCompat m38113h(int i) {
        AccessibilityNodeInfoCompat c = AccessibilityNodeInfoCompat.m38818c();
        c.m38767j(true);
        c.m38810c(true);
        c.m38822b(f5726e);
        c.m38826b(f5727f);
        c.m38807d(f5727f);
        c.m38799e(this.f5737l);
        mo17769a(i, c);
        if (c.m38736x() == null && c.m38735y() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c.m38853a(this.f5733h);
        if (!this.f5733h.equals(f5727f)) {
            int f = c.m38795f();
            if ((f & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((f & 128) == 0) {
                c.m38843a((CharSequence) this.f5737l.getContext().getPackageName());
                c.m38824b(this.f5737l, i);
                if (this.f5730c == i) {
                    c.m38790f(true);
                    c.m38808d(128);
                } else {
                    c.m38790f(false);
                    c.m38808d(64);
                }
                boolean z = this.f5731d == i;
                if (z) {
                    c.m38808d(2);
                } else if (c.m38766k()) {
                    c.m38808d(1);
                }
                c.m38802d(z);
                this.f5737l.getLocationOnScreen(this.f5735j);
                c.m38816c(this.f5732g);
                if (this.f5732g.equals(f5727f)) {
                    c.m38853a(this.f5732g);
                    if (c.f5285a != -1) {
                        AccessibilityNodeInfoCompat c2 = AccessibilityNodeInfoCompat.m38818c();
                        for (int i2 = c.f5285a; i2 != -1; i2 = c2.f5285a) {
                            c2.m38798e(this.f5737l, -1);
                            c2.m38826b(f5727f);
                            mo17769a(i2, c2);
                            c2.m38853a(this.f5733h);
                            this.f5732g.offset(this.f5733h.left, this.f5733h.top);
                        }
                        c2.m38734z();
                    }
                    this.f5732g.offset(this.f5735j[0] - this.f5737l.getScrollX(), this.f5735j[1] - this.f5737l.getScrollY());
                }
                if (this.f5737l.getLocalVisibleRect(this.f5734i)) {
                    this.f5734i.offset(this.f5735j[0] - this.f5737l.getScrollX(), this.f5735j[1] - this.f5737l.getScrollY());
                    if (this.f5732g.intersect(this.f5734i)) {
                        c.m38807d(this.f5732g);
                        if (m38136a(this.f5732g)) {
                            c.m38796e(true);
                        }
                    }
                }
                return c;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    /* renamed from: a */
    boolean m38141a(int i, int i2, Bundle bundle) {
        if (i != -1) {
            return m38123c(i, i2, bundle);
        }
        return m38139a(i2, bundle);
    }

    /* renamed from: a */
    private boolean m38139a(int i, Bundle bundle) {
        return ViewCompat.m39074a(this.f5737l, i, bundle);
    }

    /* renamed from: c */
    private boolean m38123c(int i, int i2, Bundle bundle) {
        if (i2 == 64) {
            return m38112i(i);
        }
        if (i2 == 128) {
            return m38111j(i);
        }
        switch (i2) {
            case 1:
                return m38125c(i);
            case 2:
                return m38121d(i);
            default:
                return mo17766b(i, i2, bundle);
        }
    }

    /* renamed from: a */
    private boolean m38136a(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f5737l.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.f5737l.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* renamed from: i */
    private boolean m38112i(int i) {
        int i2;
        if (!this.f5736k.isEnabled() || !this.f5736k.isTouchExplorationEnabled() || (i2 = this.f5730c) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m38111j(i2);
        }
        this.f5730c = i;
        this.f5737l.invalidate();
        m38142a(i, 32768);
        return true;
    }

    /* renamed from: j */
    private boolean m38111j(int i) {
        if (this.f5730c != i) {
            return false;
        }
        this.f5730c = Integer.MIN_VALUE;
        this.f5737l.invalidate();
        m38142a(i, 65536);
        return true;
    }

    /* renamed from: c */
    public final boolean m38125c(int i) {
        int i2;
        if ((!this.f5737l.isFocused() && !this.f5737l.requestFocus()) || (i2 = this.f5731d) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m38121d(i2);
        }
        this.f5731d = i;
        m38137a(i, true);
        m38142a(i, 8);
        return true;
    }

    /* renamed from: d */
    public final boolean m38121d(int i) {
        if (this.f5731d != i) {
            return false;
        }
        this.f5731d = Integer.MIN_VALUE;
        m38137a(i, false);
        m38142a(i, 8);
        return true;
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.a.a$a */
    /* loaded from: classes.dex */
    private class C0658a extends AccessibilityNodeProviderCompat {
        C0658a() {
        }

        @Override // androidx.core.view.p034a.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public AccessibilityNodeInfoCompat mo38107a(int i) {
            return AccessibilityNodeInfoCompat.m38844a(ExploreByTouchHelper.this.m38129b(i));
        }

        @Override // androidx.core.view.p034a.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public boolean mo38106a(int i, int i2, Bundle bundle) {
            return ExploreByTouchHelper.this.m38141a(i, i2, bundle);
        }

        @Override // androidx.core.view.p034a.AccessibilityNodeProviderCompat
        /* renamed from: b */
        public AccessibilityNodeInfoCompat mo38105b(int i) {
            int i2 = i == 2 ? ExploreByTouchHelper.this.f5730c : ExploreByTouchHelper.this.f5731d;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo38107a(i2);
        }
    }
}
