package p006b.p042i.p044b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p020d.C0940h;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.C1164z;
import p006b.p028g.p038l.p039f0.C1115b;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p028g.p038l.p039f0.C1121d;
import p006b.p028g.p038l.p039f0.C1124e;
import p006b.p042i.p044b.C1178b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.i.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1174a extends C1083a {

    /* renamed from: d */
    private static final Rect f5820d = new Rect(SubsamplingScaleImageView.TILE_SIZE_AUTO, SubsamplingScaleImageView.TILE_SIZE_AUTO, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: e */
    private static final C1178b.AbstractC1179a<C1116c> f5821e = new C1175a();

    /* renamed from: f */
    private static final C1178b.AbstractC1180b<C0940h<C1116c>, C1116c> f5822f = new C1176b();

    /* renamed from: k */
    private final AccessibilityManager f5827k;

    /* renamed from: l */
    private final View f5828l;

    /* renamed from: m */
    private C1177c f5829m;

    /* renamed from: g */
    private final Rect f5823g = new Rect();

    /* renamed from: h */
    private final Rect f5824h = new Rect();

    /* renamed from: i */
    private final Rect f5825i = new Rect();

    /* renamed from: j */
    private final int[] f5826j = new int[2];

    /* renamed from: n */
    int f5830n = Integer.MIN_VALUE;

    /* renamed from: o */
    int f5831o = Integer.MIN_VALUE;

    /* renamed from: p */
    private int f5832p = Integer.MIN_VALUE;

    /* renamed from: b.i.b.a$a */
    /* loaded from: classes.dex */
    static class C1175a implements C1178b.AbstractC1179a<C1116c> {
        C1175a() {
        }

        @Override // p006b.p042i.p044b.C1178b.AbstractC1179a
        /* renamed from: b */
        public void mo21393a(C1116c c1116c, Rect rect) {
            c1116c.m21696m(rect);
        }
    }

    /* renamed from: b.i.b.a$b */
    /* loaded from: classes.dex */
    static class C1176b implements C1178b.AbstractC1180b<C0940h<C1116c>, C1116c> {
        C1176b() {
        }

        @Override // p006b.p042i.p044b.C1178b.AbstractC1180b
        /* renamed from: c */
        public C1116c mo21392a(C0940h<C1116c> c0940h, int i) {
            return c0940h.m22514n(i);
        }

        @Override // p006b.p042i.p044b.C1178b.AbstractC1180b
        /* renamed from: d */
        public int mo21391b(C0940h<C1116c> c0940h) {
            return c0940h.m22515m();
        }
    }

    /* renamed from: b.i.b.a$c */
    /* loaded from: classes.dex */
    private class C1177c extends C1121d {
        C1177c() {
        }

        @Override // p006b.p028g.p038l.p039f0.C1121d
        /* renamed from: a */
        public C1116c mo21411a(int i) {
            return C1116c.m21730Q(AbstractC1174a.this.m21439J(i));
        }

        @Override // p006b.p028g.p038l.p039f0.C1121d
        /* renamed from: c */
        public C1116c mo21410c(int i) {
            int i2 = i == 2 ? AbstractC1174a.this.f5830n : AbstractC1174a.this.f5831o;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo21411a(i2);
        }

        @Override // p006b.p028g.p038l.p039f0.C1121d
        /* renamed from: e */
        public boolean mo21409e(int i, int i2, Bundle bundle) {
            return AbstractC1174a.this.m21435R(i, i2, bundle);
        }
    }

    public AbstractC1174a(View view) {
        if (view != null) {
            this.f5828l = view;
            this.f5827k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (C1150w.m21506z(view) != 0) {
                return;
            }
            C1150w.m21507y0(view, 1);
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    /* renamed from: D */
    private static Rect m21445D(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    /* renamed from: G */
    private boolean m21442G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f5828l.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f5828l;
        do {
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return parent != null;
            }
            view = (View) parent;
            if (view.getAlpha() <= 0.0f) {
                break;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    /* renamed from: H */
    private static int m21441H(int i) {
        if (i != 19) {
            if (i == 21) {
                return 17;
            }
            return i != 22 ? 130 : 66;
        }
        return 33;
    }

    /* renamed from: I */
    private boolean m21440I(int i, Rect rect) {
        Object m21405d;
        C0940h<C1116c> m21416y = m21416y();
        int i2 = this.f5831o;
        int i3 = Integer.MIN_VALUE;
        C1116c m22522e = i2 == Integer.MIN_VALUE ? null : m21416y.m22522e(i2);
        if (i == 1 || i == 2) {
            m21405d = C1178b.m21405d(m21416y, f5822f, f5821e, m22522e, i, C1150w.m21599B(this.f5828l) == 1, false);
        } else if (i != 17 && i != 33 && i != 66 && i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            Rect rect2 = new Rect();
            int i4 = this.f5831o;
            if (i4 != Integer.MIN_VALUE) {
                m21415z(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m21445D(this.f5828l, i, rect2);
            }
            m21405d = C1178b.m21406c(m21416y, f5822f, f5821e, m22522e, rect2, i);
        }
        C1116c c1116c = (C1116c) m21405d;
        if (c1116c != null) {
            i3 = m21416y.m22518i(m21416y.m22519h(c1116c));
        }
        return m21431V(i3);
    }

    /* renamed from: S */
    private boolean m21434S(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? mo9052L(i, i2, bundle) : m21427n(i) : m21432U(i) : m21426o(i) : m21431V(i);
    }

    /* renamed from: T */
    private boolean m21433T(int i, Bundle bundle) {
        return C1150w.m21551c0(this.f5828l, i, bundle);
    }

    /* renamed from: U */
    private boolean m21432U(int i) {
        int i2;
        if (!this.f5827k.isEnabled() || !this.f5827k.isTouchExplorationEnabled() || (i2 = this.f5830n) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m21427n(i2);
        }
        this.f5830n = i;
        this.f5828l.invalidate();
        m21430W(i, 32768);
        return true;
    }

    /* renamed from: X */
    private void m21429X(int i) {
        int i2 = this.f5832p;
        if (i2 == i) {
            return;
        }
        this.f5832p = i;
        m21430W(i, 128);
        m21430W(i2, LogType.UNEXP);
    }

    /* renamed from: n */
    private boolean m21427n(int i) {
        if (this.f5830n == i) {
            this.f5830n = Integer.MIN_VALUE;
            this.f5828l.invalidate();
            m21430W(i, BufferedRandomAccessFile.BuffSz_);
            return true;
        }
        return false;
    }

    /* renamed from: p */
    private boolean m21425p() {
        int i = this.f5831o;
        return i != Integer.MIN_VALUE && mo9052L(i, 16, null);
    }

    /* renamed from: q */
    private AccessibilityEvent m21424q(int i, int i2) {
        return i != -1 ? m21423r(i, i2) : m21422s(i2);
    }

    /* renamed from: r */
    private AccessibilityEvent m21423r(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        C1116c m21439J = m21439J(i);
        obtain.getText().add(m21439J.m21674x());
        obtain.setContentDescription(m21439J.m21686r());
        obtain.setScrollable(m21439J.m21736K());
        obtain.setPassword(m21439J.m21737J());
        obtain.setEnabled(m21439J.m21744F());
        obtain.setChecked(m21439J.m21748D());
        m21436N(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(m21439J.m21690p());
            C1124e.m21656c(obtain, this.f5828l, i);
            obtain.setPackageName(this.f5828l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    /* renamed from: s */
    private AccessibilityEvent m21422s(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f5828l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    /* renamed from: t */
    private C1116c m21421t(int i) {
        C1116c m21732O = C1116c.m21732O();
        m21732O.m21703i0(true);
        m21732O.m21699k0(true);
        m21732O.m21715c0("android.view.View");
        Rect rect = f5820d;
        m21732O.m21723X(rect);
        m21732O.m21722Y(rect);
        m21732O.m21681t0(this.f5828l);
        mo9051P(i, m21732O);
        if (m21732O.m21674x() == null && m21732O.m21686r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        m21732O.m21696m(this.f5824h);
        if (this.f5824h.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int m21700k = m21732O.m21700k();
        if ((m21700k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((m21700k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        m21732O.m21685r0(this.f5828l.getContext().getPackageName());
        m21732O.m21749C0(this.f5828l, i);
        if (this.f5830n == i) {
            m21732O.m21725V(true);
            m21732O.m21720a(128);
        } else {
            m21732O.m21725V(false);
            m21732O.m21720a(64);
        }
        boolean z = this.f5831o == i;
        if (z) {
            m21732O.m21720a(2);
        } else if (m21732O.m21742G()) {
            m21732O.m21720a(1);
        }
        m21732O.m21697l0(z);
        this.f5828l.getLocationOnScreen(this.f5826j);
        m21732O.m21694n(this.f5823g);
        if (this.f5823g.equals(rect)) {
            m21732O.m21696m(this.f5823g);
            if (m21732O.f5720c != -1) {
                C1116c m21732O2 = C1116c.m21732O();
                for (int i2 = m21732O.f5720c; i2 != -1; i2 = m21732O2.f5720c) {
                    m21732O2.m21679u0(this.f5828l, -1);
                    m21732O2.m21723X(f5820d);
                    mo9051P(i2, m21732O2);
                    m21732O2.m21696m(this.f5824h);
                    Rect rect2 = this.f5823g;
                    Rect rect3 = this.f5824h;
                    rect2.offset(rect3.left, rect3.top);
                }
                m21732O2.m21728S();
            }
            this.f5823g.offset(this.f5826j[0] - this.f5828l.getScrollX(), this.f5826j[1] - this.f5828l.getScrollY());
        }
        if (this.f5828l.getLocalVisibleRect(this.f5825i)) {
            this.f5825i.offset(this.f5826j[0] - this.f5828l.getScrollX(), this.f5826j[1] - this.f5828l.getScrollY());
            if (this.f5823g.intersect(this.f5825i)) {
                m21732O.m21722Y(this.f5823g);
                if (m21442G(this.f5823g)) {
                    m21732O.m21743F0(true);
                }
            }
        }
        return m21732O;
    }

    /* renamed from: u */
    private C1116c m21420u() {
        C1116c m21731P = C1116c.m21731P(this.f5828l);
        C1150w.m21555a0(this.f5828l, m21731P);
        ArrayList arrayList = new ArrayList();
        mo9053C(arrayList);
        if (m21731P.m21692o() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                m21731P.m21714d(this.f5828l, ((Integer) arrayList.get(i)).intValue());
            }
            return m21731P;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    /* renamed from: y */
    private C0940h<C1116c> m21416y() {
        ArrayList arrayList = new ArrayList();
        mo9053C(arrayList);
        C0940h<C1116c> c0940h = new C0940h<>();
        for (int i = 0; i < arrayList.size(); i++) {
            c0940h.m22517j(i, m21421t(i));
        }
        return c0940h;
    }

    /* renamed from: z */
    private void m21415z(int i, Rect rect) {
        m21439J(i).m21696m(rect);
    }

    /* renamed from: A */
    public final int m21446A() {
        return this.f5831o;
    }

    /* renamed from: B */
    protected abstract int mo9054B(float f, float f2);

    /* renamed from: C */
    protected abstract void mo9053C(List<Integer> list);

    /* renamed from: E */
    public final void m21444E(int i) {
        m21443F(i, 0);
    }

    /* renamed from: F */
    public final void m21443F(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5827k.isEnabled() || (parent = this.f5828l.getParent()) == null) {
            return;
        }
        AccessibilityEvent m21424q = m21424q(i, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        C1115b.m21755b(m21424q, i2);
        C1164z.m21461h(parent, this.f5828l, m21424q);
    }

    /* renamed from: J */
    C1116c m21439J(int i) {
        return i == -1 ? m21420u() : m21421t(i);
    }

    /* renamed from: K */
    public final void m21438K(boolean z, int i, Rect rect) {
        int i2 = this.f5831o;
        if (i2 != Integer.MIN_VALUE) {
            m21426o(i2);
        }
        if (z) {
            m21440I(i, rect);
        }
    }

    /* renamed from: L */
    protected abstract boolean mo9052L(int i, int i2, Bundle bundle);

    /* renamed from: M */
    protected void m21437M(AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: N */
    protected void m21436N(int i, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: O */
    protected void mo10003O(C1116c c1116c) {
    }

    /* renamed from: P */
    protected abstract void mo9051P(int i, C1116c c1116c);

    /* renamed from: Q */
    protected void mo10002Q(int i, boolean z) {
    }

    /* renamed from: R */
    boolean m21435R(int i, int i2, Bundle bundle) {
        return i != -1 ? m21434S(i, i2, bundle) : m21433T(i2, bundle);
    }

    /* renamed from: V */
    public final boolean m21431V(int i) {
        int i2;
        if ((this.f5828l.isFocused() || this.f5828l.requestFocus()) && (i2 = this.f5831o) != i) {
            if (i2 != Integer.MIN_VALUE) {
                m21426o(i2);
            }
            this.f5831o = i;
            mo10002Q(i, true);
            m21430W(i, 8);
            return true;
        }
        return false;
    }

    /* renamed from: W */
    public final boolean m21430W(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5827k.isEnabled() || (parent = this.f5828l.getParent()) == null) {
            return false;
        }
        return C1164z.m21461h(parent, this.f5828l, m21424q(i, i2));
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: b */
    public C1121d mo21428b(View view) {
        if (this.f5829m == null) {
            this.f5829m = new C1177c();
        }
        return this.f5829m;
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: f */
    public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo9484f(view, accessibilityEvent);
        m21437M(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: g */
    public void mo8564g(View view, C1116c c1116c) {
        super.mo8564g(view, c1116c);
        mo10003O(c1116c);
    }

    /* renamed from: o */
    public final boolean m21426o(int i) {
        if (this.f5831o != i) {
            return false;
        }
        this.f5831o = Integer.MIN_VALUE;
        mo10002Q(i, false);
        m21430W(i, 8);
        return true;
    }

    /* renamed from: v */
    public final boolean m21419v(MotionEvent motionEvent) {
        if (!this.f5827k.isEnabled() || !this.f5827k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int mo9054B = mo9054B(motionEvent.getX(), motionEvent.getY());
            m21429X(mo9054B);
            return mo9054B != Integer.MIN_VALUE;
        } else if (action != 10 || this.f5832p == Integer.MIN_VALUE) {
            return false;
        } else {
            m21429X(Integer.MIN_VALUE);
            return true;
        }
    }

    /* renamed from: w */
    public final boolean m21418w(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m21440I(2, null);
                }
                if (!keyEvent.hasModifiers(1)) {
                    return false;
                }
                return m21440I(1, null);
            }
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int m21441H = m21441H(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m21440I(m21441H, null)) {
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
            m21425p();
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public final int m21417x() {
        return this.f5830n;
    }
}
