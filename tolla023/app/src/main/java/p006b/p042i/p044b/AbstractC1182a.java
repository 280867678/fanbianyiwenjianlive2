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
import com.p385uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p020d.C0948h;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.C1172z;
import p006b.p028g.p038l.p039f0.C1123b;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p028g.p038l.p039f0.C1129d;
import p006b.p028g.p038l.p039f0.C1132e;
import p006b.p042i.p044b.C1186b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.i.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1182a extends C1091a {

    /* renamed from: d */
    private static final Rect f5805d = new Rect(SubsamplingScaleImageView.TILE_SIZE_AUTO, SubsamplingScaleImageView.TILE_SIZE_AUTO, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: e */
    private static final C1186b.AbstractC1187a<C1124c> f5806e = new C1183a();

    /* renamed from: f */
    private static final C1186b.AbstractC1188b<C0948h<C1124c>, C1124c> f5807f = new C1184b();

    /* renamed from: k */
    private final AccessibilityManager f5812k;

    /* renamed from: l */
    private final View f5813l;

    /* renamed from: m */
    private C1185c f5814m;

    /* renamed from: g */
    private final Rect f5808g = new Rect();

    /* renamed from: h */
    private final Rect f5809h = new Rect();

    /* renamed from: i */
    private final Rect f5810i = new Rect();

    /* renamed from: j */
    private final int[] f5811j = new int[2];

    /* renamed from: n */
    int f5815n = Integer.MIN_VALUE;

    /* renamed from: o */
    int f5816o = Integer.MIN_VALUE;

    /* renamed from: p */
    private int f5817p = Integer.MIN_VALUE;

    /* renamed from: b.i.b.a$a */
    /* loaded from: classes.dex */
    static class C1183a implements C1186b.AbstractC1187a<C1124c> {
        C1183a() {
        }

        @Override // p006b.p042i.p044b.C1186b.AbstractC1187a
        /* renamed from: b */
        public void mo22438a(C1124c c1124c, Rect rect) {
            c1124c.m22741m(rect);
        }
    }

    /* renamed from: b.i.b.a$b */
    /* loaded from: classes.dex */
    static class C1184b implements C1186b.AbstractC1188b<C0948h<C1124c>, C1124c> {
        C1184b() {
        }

        @Override // p006b.p042i.p044b.C1186b.AbstractC1188b
        /* renamed from: c */
        public C1124c mo22437a(C0948h<C1124c> c0948h, int i) {
            return c0948h.m23559m(i);
        }

        @Override // p006b.p042i.p044b.C1186b.AbstractC1188b
        /* renamed from: d */
        public int mo22436b(C0948h<C1124c> c0948h) {
            return c0948h.m23560l();
        }
    }

    /* renamed from: b.i.b.a$c */
    /* loaded from: classes.dex */
    private class C1185c extends C1129d {
        C1185c() {
        }

        @Override // p006b.p028g.p038l.p039f0.C1129d
        /* renamed from: a */
        public C1124c mo22456a(int i) {
            return C1124c.m22775Q(AbstractC1182a.this.m22484J(i));
        }

        @Override // p006b.p028g.p038l.p039f0.C1129d
        /* renamed from: c */
        public C1124c mo22455c(int i) {
            int i2 = i == 2 ? AbstractC1182a.this.f5815n : AbstractC1182a.this.f5816o;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo22456a(i2);
        }

        @Override // p006b.p028g.p038l.p039f0.C1129d
        /* renamed from: e */
        public boolean mo22454e(int i, int i2, Bundle bundle) {
            return AbstractC1182a.this.m22480R(i, i2, bundle);
        }
    }

    public AbstractC1182a(View view) {
        if (view != null) {
            this.f5813l = view;
            this.f5812k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (C1158w.m22551z(view) != 0) {
                return;
            }
            C1158w.m22552y0(view, 1);
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    /* renamed from: D */
    private static Rect m22490D(View view, int i, Rect rect) {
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
    private boolean m22487G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f5813l.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f5813l;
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
    private static int m22486H(int i) {
        if (i != 19) {
            if (i == 21) {
                return 17;
            }
            return i != 22 ? 130 : 66;
        }
        return 33;
    }

    /* renamed from: I */
    private boolean m22485I(int i, Rect rect) {
        Object m22450d;
        C0948h<C1124c> m22461y = m22461y();
        int i2 = this.f5816o;
        int i3 = Integer.MIN_VALUE;
        C1124c m23567e = i2 == Integer.MIN_VALUE ? null : m22461y.m23567e(i2);
        if (i == 1 || i == 2) {
            m22450d = C1186b.m22450d(m22461y, f5807f, f5806e, m23567e, i, C1158w.m22644B(this.f5813l) == 1, false);
        } else if (i != 17 && i != 33 && i != 66 && i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            Rect rect2 = new Rect();
            int i4 = this.f5816o;
            if (i4 != Integer.MIN_VALUE) {
                m22460z(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m22490D(this.f5813l, i, rect2);
            }
            m22450d = C1186b.m22451c(m22461y, f5807f, f5806e, m23567e, rect2, i);
        }
        C1124c c1124c = (C1124c) m22450d;
        if (c1124c != null) {
            i3 = m22461y.m23563i(m22461y.m23564h(c1124c));
        }
        return m22476V(i3);
    }

    /* renamed from: S */
    private boolean m22479S(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? mo9962L(i, i2, bundle) : m22472n(i) : m22477U(i) : m22471o(i) : m22476V(i);
    }

    /* renamed from: T */
    private boolean m22478T(int i, Bundle bundle) {
        return C1158w.m22596c0(this.f5813l, i, bundle);
    }

    /* renamed from: U */
    private boolean m22477U(int i) {
        int i2;
        if (!this.f5812k.isEnabled() || !this.f5812k.isTouchExplorationEnabled() || (i2 = this.f5815n) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m22472n(i2);
        }
        this.f5815n = i;
        this.f5813l.invalidate();
        m22475W(i, 32768);
        return true;
    }

    /* renamed from: X */
    private void m22474X(int i) {
        int i2 = this.f5817p;
        if (i2 == i) {
            return;
        }
        this.f5817p = i;
        m22475W(i, 128);
        m22475W(i2, LogType.UNEXP);
    }

    /* renamed from: n */
    private boolean m22472n(int i) {
        if (this.f5815n == i) {
            this.f5815n = Integer.MIN_VALUE;
            this.f5813l.invalidate();
            m22475W(i, BufferedRandomAccessFile.BuffSz_);
            return true;
        }
        return false;
    }

    /* renamed from: p */
    private boolean m22470p() {
        int i = this.f5816o;
        return i != Integer.MIN_VALUE && mo9962L(i, 16, null);
    }

    /* renamed from: q */
    private AccessibilityEvent m22469q(int i, int i2) {
        return i != -1 ? m22468r(i, i2) : m22467s(i2);
    }

    /* renamed from: r */
    private AccessibilityEvent m22468r(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        C1124c m22484J = m22484J(i);
        obtain.getText().add(m22484J.m22719x());
        obtain.setContentDescription(m22484J.m22731r());
        obtain.setScrollable(m22484J.m22781K());
        obtain.setPassword(m22484J.m22782J());
        obtain.setEnabled(m22484J.m22789F());
        obtain.setChecked(m22484J.m22793D());
        m22481N(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(m22484J.m22735p());
            C1132e.m22701c(obtain, this.f5813l, i);
            obtain.setPackageName(this.f5813l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    /* renamed from: s */
    private AccessibilityEvent m22467s(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f5813l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    /* renamed from: t */
    private C1124c m22466t(int i) {
        C1124c m22777O = C1124c.m22777O();
        m22777O.m22748i0(true);
        m22777O.m22744k0(true);
        m22777O.m22760c0("android.view.View");
        Rect rect = f5805d;
        m22777O.m22768X(rect);
        m22777O.m22767Y(rect);
        m22777O.m22726t0(this.f5813l);
        mo9961P(i, m22777O);
        if (m22777O.m22719x() == null && m22777O.m22731r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        m22777O.m22741m(this.f5809h);
        if (this.f5809h.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int m22745k = m22777O.m22745k();
        if ((m22745k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((m22745k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        m22777O.m22730r0(this.f5813l.getContext().getPackageName());
        m22777O.m22794C0(this.f5813l, i);
        if (this.f5815n == i) {
            m22777O.m22770V(true);
            m22777O.m22765a(128);
        } else {
            m22777O.m22770V(false);
            m22777O.m22765a(64);
        }
        boolean z = this.f5816o == i;
        if (z) {
            m22777O.m22765a(2);
        } else if (m22777O.m22787G()) {
            m22777O.m22765a(1);
        }
        m22777O.m22742l0(z);
        this.f5813l.getLocationOnScreen(this.f5811j);
        m22777O.m22739n(this.f5808g);
        if (this.f5808g.equals(rect)) {
            m22777O.m22741m(this.f5808g);
            if (m22777O.f5705c != -1) {
                C1124c m22777O2 = C1124c.m22777O();
                for (int i2 = m22777O.f5705c; i2 != -1; i2 = m22777O2.f5705c) {
                    m22777O2.m22724u0(this.f5813l, -1);
                    m22777O2.m22768X(f5805d);
                    mo9961P(i2, m22777O2);
                    m22777O2.m22741m(this.f5809h);
                    Rect rect2 = this.f5808g;
                    Rect rect3 = this.f5809h;
                    rect2.offset(rect3.left, rect3.top);
                }
                m22777O2.m22773S();
            }
            this.f5808g.offset(this.f5811j[0] - this.f5813l.getScrollX(), this.f5811j[1] - this.f5813l.getScrollY());
        }
        if (this.f5813l.getLocalVisibleRect(this.f5810i)) {
            this.f5810i.offset(this.f5811j[0] - this.f5813l.getScrollX(), this.f5811j[1] - this.f5813l.getScrollY());
            if (this.f5808g.intersect(this.f5810i)) {
                m22777O.m22767Y(this.f5808g);
                if (m22487G(this.f5808g)) {
                    m22777O.m22788F0(true);
                }
            }
        }
        return m22777O;
    }

    /* renamed from: u */
    private C1124c m22465u() {
        C1124c m22776P = C1124c.m22776P(this.f5813l);
        C1158w.m22600a0(this.f5813l, m22776P);
        ArrayList arrayList = new ArrayList();
        mo9963C(arrayList);
        if (m22776P.m22737o() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                m22776P.m22759d(this.f5813l, ((Integer) arrayList.get(i)).intValue());
            }
            return m22776P;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    /* renamed from: y */
    private C0948h<C1124c> m22461y() {
        ArrayList arrayList = new ArrayList();
        mo9963C(arrayList);
        C0948h<C1124c> c0948h = new C0948h<>();
        for (int i = 0; i < arrayList.size(); i++) {
            c0948h.m23562j(i, m22466t(i));
        }
        return c0948h;
    }

    /* renamed from: z */
    private void m22460z(int i, Rect rect) {
        m22484J(i).m22741m(rect);
    }

    /* renamed from: A */
    public final int m22491A() {
        return this.f5816o;
    }

    /* renamed from: B */
    protected abstract int mo9964B(float f, float f2);

    /* renamed from: C */
    protected abstract void mo9963C(List<Integer> list);

    /* renamed from: E */
    public final void m22489E(int i) {
        m22488F(i, 0);
    }

    /* renamed from: F */
    public final void m22488F(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5812k.isEnabled() || (parent = this.f5813l.getParent()) == null) {
            return;
        }
        AccessibilityEvent m22469q = m22469q(i, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        C1123b.m22800b(m22469q, i2);
        C1172z.m22506h(parent, this.f5813l, m22469q);
    }

    /* renamed from: J */
    C1124c m22484J(int i) {
        return i == -1 ? m22465u() : m22466t(i);
    }

    /* renamed from: K */
    public final void m22483K(boolean z, int i, Rect rect) {
        int i2 = this.f5816o;
        if (i2 != Integer.MIN_VALUE) {
            m22471o(i2);
        }
        if (z) {
            m22485I(i, rect);
        }
    }

    /* renamed from: L */
    protected abstract boolean mo9962L(int i, int i2, Bundle bundle);

    /* renamed from: M */
    protected void m22482M(AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: N */
    protected void m22481N(int i, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: O */
    protected void mo10913O(C1124c c1124c) {
    }

    /* renamed from: P */
    protected abstract void mo9961P(int i, C1124c c1124c);

    /* renamed from: Q */
    protected void mo10912Q(int i, boolean z) {
    }

    /* renamed from: R */
    boolean m22480R(int i, int i2, Bundle bundle) {
        return i != -1 ? m22479S(i, i2, bundle) : m22478T(i2, bundle);
    }

    /* renamed from: V */
    public final boolean m22476V(int i) {
        int i2;
        if ((this.f5813l.isFocused() || this.f5813l.requestFocus()) && (i2 = this.f5816o) != i) {
            if (i2 != Integer.MIN_VALUE) {
                m22471o(i2);
            }
            this.f5816o = i;
            mo10912Q(i, true);
            m22475W(i, 8);
            return true;
        }
        return false;
    }

    /* renamed from: W */
    public final boolean m22475W(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5812k.isEnabled() || (parent = this.f5813l.getParent()) == null) {
            return false;
        }
        return C1172z.m22506h(parent, this.f5813l, m22469q(i, i2));
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: b */
    public C1129d mo22473b(View view) {
        if (this.f5814m == null) {
            this.f5814m = new C1185c();
        }
        return this.f5814m;
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: f */
    public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo10394f(view, accessibilityEvent);
        m22482M(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: g */
    public void mo9474g(View view, C1124c c1124c) {
        super.mo9474g(view, c1124c);
        mo10913O(c1124c);
    }

    /* renamed from: o */
    public final boolean m22471o(int i) {
        if (this.f5816o != i) {
            return false;
        }
        this.f5816o = Integer.MIN_VALUE;
        mo10912Q(i, false);
        m22475W(i, 8);
        return true;
    }

    /* renamed from: v */
    public final boolean m22464v(MotionEvent motionEvent) {
        if (!this.f5812k.isEnabled() || !this.f5812k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int mo9964B = mo9964B(motionEvent.getX(), motionEvent.getY());
            m22474X(mo9964B);
            return mo9964B != Integer.MIN_VALUE;
        } else if (action != 10 || this.f5817p == Integer.MIN_VALUE) {
            return false;
        } else {
            m22474X(Integer.MIN_VALUE);
            return true;
        }
    }

    /* renamed from: w */
    public final boolean m22463w(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m22485I(2, null);
                }
                if (!keyEvent.hasModifiers(1)) {
                    return false;
                }
                return m22485I(1, null);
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
                        int m22486H = m22486H(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m22485I(m22486H, null)) {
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
            m22470p();
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public final int m22462x() {
        return this.f5815n;
    }
}
