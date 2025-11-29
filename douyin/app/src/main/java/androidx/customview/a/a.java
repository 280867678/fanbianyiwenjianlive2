package androidx.customview.a;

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
import androidx.core.view.ViewCompat;
import androidx.core.view.h0;
import androidx.core.view.o0.d;
import androidx.core.view.o0.e;
import androidx.core.view.o0.f;
import androidx.customview.a.b;
import b.b.j;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ExploreByTouchHelper.java */
/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {
    public static final int k = Integer.MIN_VALUE;
    public static final int l = -1;
    private static final String m = "android.view.View";
    private static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final b.a<d> o = new C0037a();
    private static final b.AbstractC0038b<j<d>, d> p = new b();
    private final AccessibilityManager e;
    private final View f;
    private c g;

    /* renamed from: a  reason: collision with root package name */
    private final Rect f1231a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    private final Rect f1232b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    private final Rect f1233c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    private final int[] f1234d = new int[2];
    int h = Integer.MIN_VALUE;
    int i = Integer.MIN_VALUE;
    private int j = Integer.MIN_VALUE;

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0037a implements b.a<d> {
        C0037a() {
        }

        public void a(d dVar, Rect rect) {
            dVar.a(rect);
        }
    }

    public a(@NonNull View view) {
        if (view != null) {
            this.f = view;
            this.e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.u(view) == 0) {
                ViewCompat.l(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    private boolean b(int i, @Nullable Rect rect) {
        d dVar;
        j<d> g = g();
        int i2 = this.i;
        int i3 = Integer.MIN_VALUE;
        d c2 = i2 == Integer.MIN_VALUE ? null : g.c(i2);
        if (i == 1 || i == 2) {
            dVar = (d) androidx.customview.a.b.a(g, p, o, c2, i, ViewCompat.y(this.f) == 1, false);
        } else if (i == 17 || i == 33 || i == 66 || i == 130) {
            Rect rect2 = new Rect();
            int i4 = this.i;
            if (i4 != Integer.MIN_VALUE) {
                a(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                a(this.f, i, rect2);
            }
            dVar = (d) androidx.customview.a.b.a(g, p, o, c2, rect2, i);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        if (dVar != null) {
            i3 = g.e(g.b((j<d>) dVar));
        }
        return d(i3);
    }

    private boolean e() {
        int i = this.i;
        return i != Integer.MIN_VALUE && a(i, 16, (Bundle) null);
    }

    private AccessibilityEvent f(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private j<d> g() {
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        j<d> jVar = new j<>();
        for (int i = 0; i < arrayList.size(); i++) {
            jVar.c(i, g(i));
        }
        return jVar;
    }

    private static int h(int i) {
        if (i == 19) {
            return 33;
        }
        if (i == 21) {
            return 17;
        }
        if (i != 22) {
            return TsExtractor.z;
        }
        return 66;
    }

    private boolean i(int i) {
        int i2;
        if (!this.e.isEnabled() || !this.e.isTouchExplorationEnabled() || (i2 = this.h) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            e(i2);
        }
        this.h = i;
        this.f.invalidate();
        b(i, 32768);
        return true;
    }

    private void j(int i) {
        int i2 = this.j;
        if (i2 != i) {
            this.j = i;
            b(i, 128);
            b(i2, 256);
        }
    }

    protected abstract int a(float f, float f2);

    protected void a(int i, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    protected abstract void a(int i, @NonNull d dVar);

    protected void a(int i, boolean z) {
    }

    protected void a(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    protected void a(@NonNull d dVar) {
    }

    protected abstract void a(List<Integer> list);

    protected abstract boolean a(int i, int i2, @Nullable Bundle bundle);

    public final boolean a(@NonNull MotionEvent motionEvent) {
        if (!this.e.isEnabled() || !this.e.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int a2 = a(motionEvent.getX(), motionEvent.getY());
            j(a2);
            return a2 != Integer.MIN_VALUE;
        } else if (action != 10 || this.j == Integer.MIN_VALUE) {
            return false;
        } else {
            j(Integer.MIN_VALUE);
            return true;
        }
    }

    public final int c() {
        return this.i;
    }

    public final void d() {
        a(-1, 1);
    }

    @Override // androidx.core.view.a
    public e getAccessibilityNodeProvider(View view) {
        if (this.g == null) {
            this.g = new c();
        }
        return this.g;
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        a(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, d dVar) {
        super.onInitializeAccessibilityNodeInfo(view, dVar);
        a(dVar);
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    static class b implements b.AbstractC0038b<j<d>, d> {
        b() {
        }

        public d a(j<d> jVar, int i) {
            return jVar.h(i);
        }

        public int a(j<d> jVar) {
            return jVar.e();
        }
    }

    private AccessibilityEvent c(int i, int i2) {
        if (i != -1) {
            return d(i, i2);
        }
        return f(i2);
    }

    private AccessibilityEvent d(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        d c2 = c(i);
        obtain.getText().add(c2.y());
        obtain.setContentDescription(c2.h());
        obtain.setScrollable(c2.Z());
        obtain.setPassword(c2.X());
        obtain.setEnabled(c2.Q());
        obtain.setChecked(c2.K());
        a(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(c2.e());
            f.a(obtain, this.f, i);
            obtain.setPackageName(this.f.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    private boolean e(int i) {
        if (this.h != i) {
            return false;
        }
        this.h = Integer.MIN_VALUE;
        this.f.invalidate();
        b(i, 65536);
        return true;
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    private class c extends e {
        c() {
        }

        @Override // androidx.core.view.o0.e
        public d a(int i) {
            return d.a(a.this.c(i));
        }

        @Override // androidx.core.view.o0.e
        public d b(int i) {
            int i2 = i == 2 ? a.this.h : a.this.i;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i2);
        }

        @Override // androidx.core.view.o0.e
        public boolean a(int i, int i2, Bundle bundle) {
            return a.this.b(i, i2, bundle);
        }
    }

    @NonNull
    private d f() {
        d k2 = d.k(this.f);
        ViewCompat.a(this.f, k2);
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        if (k2.d() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                k2.a(this.f, ((Integer) arrayList.get(i)).intValue());
            }
            return k2;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    @NonNull
    d c(int i) {
        if (i == -1) {
            return f();
        }
        return g(i);
    }

    private boolean c(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return d(i);
        }
        if (i2 == 2) {
            return a(i);
        }
        if (i2 == 64) {
            return i(i);
        }
        if (i2 != 128) {
            return a(i, i2, bundle);
        }
        return e(i);
    }

    @NonNull
    private d g(int i) {
        d j0 = d.j0();
        j0.j(true);
        j0.k(true);
        j0.a(m);
        j0.c(n);
        j0.d(n);
        j0.e(this.f);
        a(i, j0);
        if (j0.y() == null && j0.h() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        j0.a(this.f1232b);
        if (!this.f1232b.equals(n)) {
            int c2 = j0.c();
            if ((c2 & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((c2 & 128) == 0) {
                j0.e(this.f.getContext().getPackageName());
                j0.f(this.f, i);
                if (this.h == i) {
                    j0.a(true);
                    j0.a(128);
                } else {
                    j0.a(false);
                    j0.a(64);
                }
                boolean z = this.i == i;
                if (z) {
                    j0.a(2);
                } else if (j0.R()) {
                    j0.a(1);
                }
                j0.l(z);
                this.f.getLocationOnScreen(this.f1234d);
                j0.b(this.f1231a);
                if (this.f1231a.equals(n)) {
                    j0.a(this.f1231a);
                    if (j0.f1156b != -1) {
                        d j02 = d.j0();
                        for (int i2 = j0.f1156b; i2 != -1; i2 = j02.f1156b) {
                            j02.e(this.f, -1);
                            j02.c(n);
                            a(i2, j02);
                            j02.a(this.f1232b);
                            Rect rect = this.f1231a;
                            Rect rect2 = this.f1232b;
                            rect.offset(rect2.left, rect2.top);
                        }
                        j02.e0();
                    }
                    this.f1231a.offset(this.f1234d[0] - this.f.getScrollX(), this.f1234d[1] - this.f.getScrollY());
                }
                if (this.f.getLocalVisibleRect(this.f1233c)) {
                    this.f1233c.offset(this.f1234d[0] - this.f.getScrollX(), this.f1234d[1] - this.f.getScrollY());
                    if (this.f1231a.intersect(this.f1233c)) {
                        j0.d(this.f1231a);
                        if (a(this.f1231a)) {
                            j0.w(true);
                        }
                    }
                }
                return j0;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    public final boolean a(@NonNull KeyEvent keyEvent) {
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
                        int h = h(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && b(h, (Rect) null)) {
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
            e();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return b(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return b(1, (Rect) null);
            }
            return false;
        }
    }

    public final boolean d(int i) {
        int i2;
        if ((!this.f.isFocused() && !this.f.requestFocus()) || (i2 = this.i) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            a(i2);
        }
        this.i = i;
        a(i, true);
        b(i, 8);
        return true;
    }

    public final boolean b(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.e.isEnabled() || (parent = this.f.getParent()) == null) {
            return false;
        }
        return h0.a(parent, this.f, c(i, i2));
    }

    public final void a(boolean z, int i, @Nullable Rect rect) {
        int i2 = this.i;
        if (i2 != Integer.MIN_VALUE) {
            a(i2);
        }
        if (z) {
            b(i, rect);
        }
    }

    public final void b(int i) {
        a(i, 0);
    }

    @Deprecated
    public int b() {
        return a();
    }

    public final int a() {
        return this.h;
    }

    boolean b(int i, int i2, Bundle bundle) {
        if (i != -1) {
            return c(i, i2, bundle);
        }
        return a(i2, bundle);
    }

    private void a(int i, Rect rect) {
        c(i).a(rect);
    }

    private static Rect a(@NonNull View view, int i, @NonNull Rect rect) {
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

    public final void a(int i, int i2) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.e.isEnabled() && (parent = this.f.getParent()) != null) {
            AccessibilityEvent c2 = c(i, 2048);
            androidx.core.view.o0.b.c(c2, i2);
            h0.a(parent, this.f, c2);
        }
    }

    private boolean a(int i, Bundle bundle) {
        return ViewCompat.a(this.f, i, bundle);
    }

    private boolean a(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    public final boolean a(int i) {
        if (this.i != i) {
            return false;
        }
        this.i = Integer.MIN_VALUE;
        a(i, false);
        b(i, 8);
        return true;
    }
}
