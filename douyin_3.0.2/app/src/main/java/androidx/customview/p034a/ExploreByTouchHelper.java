package androidx.customview.p034a;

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
import androidx.core.view.p031a.AccessibilityEventCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.view.p031a.AccessibilityNodeProviderCompat;
import androidx.core.view.p031a.AccessibilityRecordCompat;
import androidx.customview.p034a.FocusStrategy;
import androidx.p013b.SparseArrayCompat;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.customview.a.a */
/* loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* renamed from: a */
    public static final int f4319a = Integer.MIN_VALUE;

    /* renamed from: b */
    public static final int f4320b = -1;

    /* renamed from: e */
    private static final String f4321e = "android.view.View";

    /* renamed from: f */
    private static final Rect f4322f = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    private static final FocusStrategy.AbstractC0525a<AccessibilityNodeInfoCompat> f4323o = new FocusStrategy.AbstractC0525a<AccessibilityNodeInfoCompat>() { // from class: androidx.customview.a.a.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo34385a(AccessibilityNodeInfoCompat dVar, Rect rect) {
            dVar.m35094a(rect);
        }
    };

    /* renamed from: p */
    private static final FocusStrategy.AbstractC0526b<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> f4324p = new FocusStrategy.AbstractC0526b<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat>() { // from class: androidx.customview.a.a.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AccessibilityNodeInfoCompat mo34383a(SparseArrayCompat<AccessibilityNodeInfoCompat> jVar, int i) {
            return jVar.m37255f(i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo34384a(SparseArrayCompat<AccessibilityNodeInfoCompat> jVar) {
            return jVar.m37268b();
        }
    };

    /* renamed from: k */
    private final AccessibilityManager f4331k;

    /* renamed from: l */
    private final View f4332l;

    /* renamed from: m */
    private C0524a f4333m;

    /* renamed from: g */
    private final Rect f4327g = new Rect();

    /* renamed from: h */
    private final Rect f4328h = new Rect();

    /* renamed from: i */
    private final Rect f4329i = new Rect();

    /* renamed from: j */
    private final int[] f4330j = new int[2];

    /* renamed from: c */
    int f4325c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f4326d = Integer.MIN_VALUE;

    /* renamed from: n */
    private int f4334n = Integer.MIN_VALUE;

    /* renamed from: e */
    private static int m34414e(int i) {
        switch (i) {
            case 19:
                return 33;
            case 20:
            default:
                return TsExtractor.f14780n;
            case 21:
                return 17;
            case 22:
                return 66;
        }
    }

    /* renamed from: a */
    protected abstract int mo15185a(float f, float f2);

    /* renamed from: a */
    protected void m34434a(int i, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    protected abstract void mo15184a(int i, @NonNull AccessibilityNodeInfoCompat dVar);

    /* renamed from: a */
    protected void m34433a(int i, boolean z) {
    }

    /* renamed from: a */
    protected void m34428a(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: a */
    protected void mo15183a(@NonNull AccessibilityNodeInfoCompat dVar) {
    }

    /* renamed from: a */
    protected abstract void mo15182a(List<Integer> list);

    /* renamed from: b */
    protected abstract boolean mo15181b(int i, int i2, @Nullable Bundle bundle);

    public ExploreByTouchHelper(@NonNull View view) {
        if (view != null) {
            this.f4332l = view;
            this.f4331k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.m35213i(view) == 0) {
                ViewCompat.m35228e(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        if (this.f4333m == null) {
            this.f4333m = new C0524a();
        }
        return this.f4333m;
    }

    /* renamed from: a */
    public final boolean m34430a(@NonNull MotionEvent motionEvent) {
        if (!this.f4331k.isEnabled() || !this.f4331k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            switch (action) {
                case 9:
                    break;
                case 10:
                    if (this.f4334n == Integer.MIN_VALUE) {
                        return false;
                    }
                    m34412f(Integer.MIN_VALUE);
                    return true;
                default:
                    return false;
            }
        }
        int a = mo15185a(motionEvent.getX(), motionEvent.getY());
        m34412f(a);
        return a != Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final boolean m34431a(@NonNull KeyEvent keyEvent) {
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
                        int e = m34414e(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m34423b(e, (Rect) null)) {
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
            m34413f();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return m34423b(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return m34423b(1, (Rect) null);
            }
            return false;
        }
    }

    /* renamed from: a */
    public final void m34427a(boolean z, int i, @Nullable Rect rect) {
        int i2 = this.f4326d;
        if (i2 != Integer.MIN_VALUE) {
            m34417d(i2);
        }
        if (z) {
            m34423b(i, rect);
        }
    }

    /* renamed from: a */
    public final int m34440a() {
        return this.f4325c;
    }

    /* renamed from: b */
    public final int m34426b() {
        return this.f4326d;
    }

    /* renamed from: a */
    private void m34436a(int i, Rect rect) {
        m34425b(i).m35094a(rect);
    }

    /* renamed from: b */
    private boolean m34423b(int i, @Nullable Rect rect) {
        AccessibilityNodeInfoCompat dVar;
        SparseArrayCompat<AccessibilityNodeInfoCompat> e = m34415e();
        int i2 = this.f4326d;
        int i3 = Integer.MIN_VALUE;
        AccessibilityNodeInfoCompat a = i2 == Integer.MIN_VALUE ? null : e.m37274a(i2);
        if (i == 17 || i == 33 || i == 66 || i == 130) {
            Rect rect2 = new Rect();
            int i4 = this.f4326d;
            if (i4 != Integer.MIN_VALUE) {
                m34436a(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m34429a(this.f4332l, i, rect2);
            }
            dVar = (AccessibilityNodeInfoCompat) FocusStrategy.m34395a(e, f4324p, f4323o, a, rect2, i);
        } else {
            switch (i) {
                case 1:
                case 2:
                    dVar = (AccessibilityNodeInfoCompat) FocusStrategy.m34396a(e, f4324p, f4323o, a, i, ViewCompat.m35191p(this.f4332l) == 1, false);
                    break;
                default:
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
        if (dVar != null) {
            i3 = e.m37257e(e.m37269a((SparseArrayCompat<AccessibilityNodeInfoCompat>) dVar));
        }
        return m34421c(i3);
    }

    /* renamed from: e */
    private SparseArrayCompat<AccessibilityNodeInfoCompat> m34415e() {
        ArrayList arrayList = new ArrayList();
        mo15182a(arrayList);
        SparseArrayCompat<AccessibilityNodeInfoCompat> jVar = new SparseArrayCompat<>();
        for (int i = 0; i < arrayList.size(); i++) {
            jVar.m37259d(i, m34409h(i));
        }
        return jVar;
    }

    /* renamed from: a */
    private static Rect m34429a(@NonNull View view, int i, @NonNull Rect rect) {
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
    private boolean m34413f() {
        int i = this.f4326d;
        return i != Integer.MIN_VALUE && mo15181b(i, 16, null);
    }

    /* renamed from: a */
    public final boolean m34438a(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f4331k.isEnabled() || (parent = this.f4332l.getParent()) == null) {
            return false;
        }
        return ViewParentCompat.m34835a(parent, this.f4332l, m34420c(i, i2));
    }

    /* renamed from: c */
    public final void m34422c() {
        m34424b(-1, 1);
    }

    /* renamed from: a */
    public final void m34439a(int i) {
        m34424b(i, 0);
    }

    /* renamed from: b */
    public final void m34424b(int i, int i2) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.f4331k.isEnabled() && (parent = this.f4332l.getParent()) != null) {
            AccessibilityEvent c = m34420c(i, 2048);
            AccessibilityEventCompat.m35139b(c, i2);
            ViewParentCompat.m34835a(parent, this.f4332l, c);
        }
    }

    @Deprecated
    /* renamed from: d */
    public int m34418d() {
        return m34440a();
    }

    /* renamed from: f */
    private void m34412f(int i) {
        int i2 = this.f4334n;
        if (i2 != i) {
            this.f4334n = i;
            m34438a(i, 128);
            m34438a(i2, 256);
        }
    }

    /* renamed from: c */
    private AccessibilityEvent m34420c(int i, int i2) {
        if (i != -1) {
            return m34416d(i, i2);
        }
        return m34410g(i2);
    }

    /* renamed from: g */
    private AccessibilityEvent m34410g(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f4332l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        m34428a(accessibilityEvent);
    }

    /* renamed from: d */
    private AccessibilityEvent m34416d(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat b = m34425b(i);
        obtain.getText().add(b.m34978x());
        obtain.setContentDescription(b.m34977y());
        obtain.setScrollable(b.m34986t());
        obtain.setPassword(b.m34988s());
        obtain.setEnabled(b.m34990r());
        obtain.setChecked(b.m35013j());
        m34434a(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(b.m34980w());
            AccessibilityRecordCompat.m34943a(obtain, this.f4332l, i);
            obtain.setPackageName(this.f4332l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    @NonNull
    /* renamed from: b */
    AccessibilityNodeInfoCompat m34425b(int i) {
        if (i == -1) {
            return m34411g();
        }
        return m34409h(i);
    }

    @NonNull
    /* renamed from: g */
    private AccessibilityNodeInfoCompat m34411g() {
        AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m35091a(this.f4332l);
        ViewCompat.m35292a(this.f4332l, a);
        ArrayList arrayList = new ArrayList();
        mo15182a(arrayList);
        if (a.m35044e() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                a.m35057c(this.f4332l, ((Integer) arrayList.get(i)).intValue());
            }
            return a;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
        super.onInitializeAccessibilityNodeInfo(view, dVar);
        mo15183a(dVar);
    }

    @NonNull
    /* renamed from: h */
    private AccessibilityNodeInfoCompat m34409h(int i) {
        AccessibilityNodeInfoCompat c = AccessibilityNodeInfoCompat.m35061c();
        c.m35009j(true);
        c.m35053c(true);
        c.m35065b(f4321e);
        c.m35069b(f4322f);
        c.m35050d(f4322f);
        c.m35042e(this.f4332l);
        mo15184a(i, c);
        if (c.m34978x() == null && c.m34977y() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c.m35094a(this.f4328h);
        if (!this.f4328h.equals(f4322f)) {
            int f = c.m35037f();
            if ((f & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((f & 128) == 0) {
                c.m35085a((CharSequence) this.f4332l.getContext().getPackageName());
                c.m35067b(this.f4332l, i);
                if (this.f4325c == i) {
                    c.m35032f(true);
                    c.m35051d(128);
                } else {
                    c.m35032f(false);
                    c.m35051d(64);
                }
                boolean z = this.f4326d == i;
                if (z) {
                    c.m35051d(2);
                } else if (c.m35008k()) {
                    c.m35051d(1);
                }
                c.m35045d(z);
                this.f4332l.getLocationOnScreen(this.f4330j);
                c.m35059c(this.f4327g);
                if (this.f4327g.equals(f4322f)) {
                    c.m35094a(this.f4327g);
                    if (c.f3906a != -1) {
                        AccessibilityNodeInfoCompat c2 = AccessibilityNodeInfoCompat.m35061c();
                        for (int i2 = c.f3906a; i2 != -1; i2 = c2.f3906a) {
                            c2.m35041e(this.f4332l, -1);
                            c2.m35069b(f4322f);
                            mo15184a(i2, c2);
                            c2.m35094a(this.f4328h);
                            this.f4327g.offset(this.f4328h.left, this.f4328h.top);
                        }
                        c2.m34976z();
                    }
                    this.f4327g.offset(this.f4330j[0] - this.f4332l.getScrollX(), this.f4330j[1] - this.f4332l.getScrollY());
                }
                if (this.f4332l.getLocalVisibleRect(this.f4329i)) {
                    this.f4329i.offset(this.f4330j[0] - this.f4332l.getScrollX(), this.f4330j[1] - this.f4332l.getScrollY());
                    if (this.f4327g.intersect(this.f4329i)) {
                        c.m35050d(this.f4327g);
                        if (m34432a(this.f4327g)) {
                            c.m35038e(true);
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
    boolean m34437a(int i, int i2, Bundle bundle) {
        if (i != -1) {
            return m34419c(i, i2, bundle);
        }
        return m34435a(i2, bundle);
    }

    /* renamed from: a */
    private boolean m34435a(int i, Bundle bundle) {
        return ViewCompat.m35306a(this.f4332l, i, bundle);
    }

    /* renamed from: c */
    private boolean m34419c(int i, int i2, Bundle bundle) {
        if (i2 == 64) {
            return m34408i(i);
        }
        if (i2 == 128) {
            return m34407j(i);
        }
        switch (i2) {
            case 1:
                return m34421c(i);
            case 2:
                return m34417d(i);
            default:
                return mo15181b(i, i2, bundle);
        }
    }

    /* renamed from: a */
    private boolean m34432a(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f4332l.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.f4332l.getParent();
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
    private boolean m34408i(int i) {
        int i2;
        if (!this.f4331k.isEnabled() || !this.f4331k.isTouchExplorationEnabled() || (i2 = this.f4325c) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m34407j(i2);
        }
        this.f4325c = i;
        this.f4332l.invalidate();
        m34438a(i, 32768);
        return true;
    }

    /* renamed from: j */
    private boolean m34407j(int i) {
        if (this.f4325c != i) {
            return false;
        }
        this.f4325c = Integer.MIN_VALUE;
        this.f4332l.invalidate();
        m34438a(i, 65536);
        return true;
    }

    /* renamed from: c */
    public final boolean m34421c(int i) {
        int i2;
        if ((!this.f4332l.isFocused() && !this.f4332l.requestFocus()) || (i2 = this.f4326d) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m34417d(i2);
        }
        this.f4326d = i;
        m34433a(i, true);
        m34438a(i, 8);
        return true;
    }

    /* renamed from: d */
    public final boolean m34417d(int i) {
        if (this.f4326d != i) {
            return false;
        }
        this.f4326d = Integer.MIN_VALUE;
        m34433a(i, false);
        m34438a(i, 8);
        return true;
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.a.a$a */
    /* loaded from: classes.dex */
    private class C0524a extends AccessibilityNodeProviderCompat {
        C0524a() {
        }

        @Override // androidx.core.view.p031a.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public AccessibilityNodeInfoCompat mo34403a(int i) {
            return AccessibilityNodeInfoCompat.m35086a(ExploreByTouchHelper.this.m34425b(i));
        }

        @Override // androidx.core.view.p031a.AccessibilityNodeProviderCompat
        /* renamed from: a */
        public boolean mo34402a(int i, int i2, Bundle bundle) {
            return ExploreByTouchHelper.this.m34437a(i, i2, bundle);
        }

        @Override // androidx.core.view.p031a.AccessibilityNodeProviderCompat
        /* renamed from: b */
        public AccessibilityNodeInfoCompat mo34401b(int i) {
            int i2 = i == 2 ? ExploreByTouchHelper.this.f4325c : ExploreByTouchHelper.this.f4326d;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo34403a(i2);
        }
    }
}
