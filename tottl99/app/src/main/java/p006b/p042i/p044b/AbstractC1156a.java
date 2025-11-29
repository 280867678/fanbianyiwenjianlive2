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
import com.p381uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p020d.C0922h;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.C1146z;
import p006b.p028g.p038l.p039f0.C1097b;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p028g.p038l.p039f0.C1103d;
import p006b.p028g.p038l.p039f0.C1106e;
import p006b.p042i.p044b.C1160b;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.i.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1156a extends C1065a {

    /* renamed from: d */
    private static final Rect f5814d = new Rect(SubsamplingScaleImageView.TILE_SIZE_AUTO, SubsamplingScaleImageView.TILE_SIZE_AUTO, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: e */
    private static final C1160b.AbstractC1161a<C1098c> f5815e = new C1157a();

    /* renamed from: f */
    private static final C1160b.AbstractC1162b<C0922h<C1098c>, C1098c> f5816f = new C1158b();

    /* renamed from: k */
    private final AccessibilityManager f5821k;

    /* renamed from: l */
    private final View f5822l;

    /* renamed from: m */
    private C1159c f5823m;

    /* renamed from: g */
    private final Rect f5817g = new Rect();

    /* renamed from: h */
    private final Rect f5818h = new Rect();

    /* renamed from: i */
    private final Rect f5819i = new Rect();

    /* renamed from: j */
    private final int[] f5820j = new int[2];

    /* renamed from: n */
    int f5824n = Integer.MIN_VALUE;

    /* renamed from: o */
    int f5825o = Integer.MIN_VALUE;

    /* renamed from: p */
    private int f5826p = Integer.MIN_VALUE;

    /* renamed from: b.i.b.a$a */
    /* loaded from: classes.dex */
    static class C1157a implements C1160b.AbstractC1161a<C1098c> {
        C1157a() {
        }

        @Override // p006b.p042i.p044b.C1160b.AbstractC1161a
        /* renamed from: b */
        public void mo6165a(C1098c c1098c, Rect rect) {
            c1098c.mo6034m(rect);
        }
    }

    /* renamed from: b.i.b.a$b */
    /* loaded from: classes.dex */
    static class C1158b implements C1160b.AbstractC1162b<C0922h<C1098c>, C1098c> {
        C1158b() {
        }

        @Override // p006b.p042i.p044b.C1160b.AbstractC1162b
        /* renamed from: c */
        public C1098c mo6167a(C0922h<C1098c> c0922h, int i) {
            return c0922h.mo5410n(i);
        }

        @Override // p006b.p042i.p044b.C1160b.AbstractC1162b
        /* renamed from: d */
        public int mo6168b(C0922h<C1098c> c0922h) {
            return c0922h.mo5409m();
        }
    }

    /* renamed from: b.i.b.a$c */
    /* loaded from: classes.dex */
    private class C1159c extends C1103d {
        C1159c() {
        }

        @Override // p006b.p028g.p038l.p039f0.C1103d
        /* renamed from: a */
        public C1098c mo6065a(int i) {
            return C1098c.m6093Q(AbstractC1156a.this.mo6150J(i));
        }

        @Override // p006b.p028g.p038l.p039f0.C1103d
        /* renamed from: c */
        public C1098c mo6067c(int i) {
            int i2 = i == 2 ? AbstractC1156a.this.f5824n : AbstractC1156a.this.f5825o;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo6065a(i2);
        }

        @Override // p006b.p028g.p038l.p039f0.C1103d
        /* renamed from: e */
        public boolean mo6069e(int i, int i2, Bundle bundle) {
            return AbstractC1156a.this.mo6158R(i, i2, bundle);
        }
    }

    public AbstractC1156a(View view) {
        if (view != null) {
            this.f5822l = view;
            this.f5821k = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (C1132w.m6342z(view) != 0) {
                return;
            }
            C1132w.m6341y0(view, 1);
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    /* renamed from: D */
    private static Rect m6416D(View view, int i, Rect rect) {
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
    private boolean m6417G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f5822l.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f5822l;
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
    private static int m6418H(int i) {
        if (i != 19) {
            if (i == 21) {
                return 17;
            }
            return i != 22 ? 130 : 66;
        }
        return 33;
    }

    /* renamed from: I */
    private boolean m6419I(int i, Rect rect) {
        Object m6468d;
        C0922h<C1098c> m6431y = m6431y();
        int i2 = this.f5825o;
        int i3 = Integer.MIN_VALUE;
        C1098c mo5402e = i2 == Integer.MIN_VALUE ? null : m6431y.mo5402e(i2);
        if (i == 1 || i == 2) {
            m6468d = C1160b.m6468d(m6431y, f5816f, f5815e, mo5402e, i, C1132w.m6249B(this.f5822l) == 1, false);
        } else if (i != 17 && i != 33 && i != 66 && i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            Rect rect2 = new Rect();
            int i4 = this.f5825o;
            if (i4 != Integer.MIN_VALUE) {
                m6432z(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m6416D(this.f5822l, i, rect2);
            }
            m6468d = C1160b.m6467c(m6431y, f5816f, f5815e, mo5402e, rect2, i);
        }
        C1098c c1098c = (C1098c) m6468d;
        if (c1098c != null) {
            i3 = m6431y.mo5406i(m6431y.mo5405h(c1098c));
        }
        return mo6159V(i3);
    }

    /* renamed from: S */
    private boolean m6420S(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? mo6152L(i, i2, bundle) : m6424n(i) : m6422U(i) : mo6161o(i) : mo6159V(i);
    }

    /* renamed from: T */
    private boolean m6421T(int i, Bundle bundle) {
        return C1132w.m6297c0(this.f5822l, i, bundle);
    }

    /* renamed from: U */
    private boolean m6422U(int i) {
        int i2;
        if (!this.f5821k.isEnabled() || !this.f5821k.isTouchExplorationEnabled() || (i2 = this.f5824n) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m6424n(i2);
        }
        this.f5824n = i;
        this.f5822l.invalidate();
        mo6160W(i, 32768);
        return true;
    }

    /* renamed from: X */
    private void m6423X(int i) {
        int i2 = this.f5826p;
        if (i2 == i) {
            return;
        }
        this.f5826p = i;
        mo6160W(i, 128);
        mo6160W(i2, LogType.UNEXP);
    }

    /* renamed from: n */
    private boolean m6424n(int i) {
        if (this.f5824n == i) {
            this.f5824n = Integer.MIN_VALUE;
            this.f5822l.invalidate();
            mo6160W(i, BufferedRandomAccessFile.BuffSz_);
            return true;
        }
        return false;
    }

    /* renamed from: p */
    private boolean m6425p() {
        int i = this.f5825o;
        return i != Integer.MIN_VALUE && mo6152L(i, 16, null);
    }

    /* renamed from: q */
    private AccessibilityEvent m6426q(int i, int i2) {
        return i != -1 ? m6427r(i, i2) : m6428s(i2);
    }

    /* renamed from: r */
    private AccessibilityEvent m6427r(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        C1098c mo6150J = mo6150J(i);
        obtain.getText().add(mo6150J.mo6054x());
        obtain.setContentDescription(mo6150J.mo6043r());
        obtain.setScrollable(mo6150J.mo6002K());
        obtain.setPassword(mo6150J.mo6001J());
        obtain.setEnabled(mo6150J.mo5995F());
        obtain.setChecked(mo6150J.mo5991D());
        mo6154N(i, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(mo6150J.mo6040p());
            C1106e.m6190c(obtain, this.f5822l, i);
            obtain.setPackageName(this.f5822l.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    /* renamed from: s */
    private AccessibilityEvent m6428s(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.f5822l.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    /* renamed from: t */
    private C1098c m6429t(int i) {
        C1098c m6091O = C1098c.m6091O();
        m6091O.mo6029i0(true);
        m6091O.mo6032k0(true);
        m6091O.mo6018c0("android.view.View");
        Rect rect = f5814d;
        m6091O.mo6010X(rect);
        m6091O.mo6011Y(rect);
        m6091O.mo6048t0(this.f5822l);
        mo6156P(i, m6091O);
        if (m6091O.mo6054x() == null && m6091O.mo6043r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        m6091O.mo6034m(this.f5818h);
        if (this.f5818h.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int mo6031k = m6091O.mo6031k();
        if ((mo6031k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((mo6031k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        m6091O.mo6044r0(this.f5822l.getContext().getPackageName());
        m6091O.mo5990C0(this.f5822l, i);
        if (this.f5824n == i) {
            m6091O.mo6009V(true);
            m6091O.mo6013a(128);
        } else {
            m6091O.mo6009V(false);
            m6091O.mo6013a(64);
        }
        boolean z = this.f5825o == i;
        if (z) {
            m6091O.mo6013a(2);
        } else if (m6091O.mo5997G()) {
            m6091O.mo6013a(1);
        }
        m6091O.mo6033l0(z);
        this.f5822l.getLocationOnScreen(this.f5820j);
        m6091O.mo6036n(this.f5817g);
        if (this.f5817g.equals(rect)) {
            m6091O.mo6034m(this.f5817g);
            if (m6091O.f5714c != -1) {
                C1098c m6091O2 = C1098c.m6091O();
                for (int i2 = m6091O.f5714c; i2 != -1; i2 = m6091O2.f5714c) {
                    m6091O2.mo6050u0(this.f5822l, -1);
                    m6091O2.mo6010X(f5814d);
                    mo6156P(i2, m6091O2);
                    m6091O2.mo6034m(this.f5818h);
                    Rect rect2 = this.f5817g;
                    Rect rect3 = this.f5818h;
                    rect2.offset(rect3.left, rect3.top);
                }
                m6091O2.mo6007S();
            }
            this.f5817g.offset(this.f5820j[0] - this.f5822l.getScrollX(), this.f5820j[1] - this.f5822l.getScrollY());
        }
        if (this.f5822l.getLocalVisibleRect(this.f5819i)) {
            this.f5819i.offset(this.f5820j[0] - this.f5822l.getScrollX(), this.f5820j[1] - this.f5822l.getScrollY());
            if (this.f5817g.intersect(this.f5819i)) {
                m6091O.mo6011Y(this.f5817g);
                if (m6417G(this.f5817g)) {
                    m6091O.mo5996F0(true);
                }
            }
        }
        return m6091O;
    }

    /* renamed from: u */
    private C1098c m6430u() {
        C1098c m6092P = C1098c.m6092P(this.f5822l);
        C1132w.m6293a0(this.f5822l, m6092P);
        ArrayList arrayList = new ArrayList();
        mo6147C(arrayList);
        if (m6092P.mo6038o() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                m6092P.mo6019d(this.f5822l, ((Integer) arrayList.get(i)).intValue());
            }
            return m6092P;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    /* renamed from: y */
    private C0922h<C1098c> m6431y() {
        ArrayList arrayList = new ArrayList();
        mo6147C(arrayList);
        C0922h<C1098c> c0922h = new C0922h<>();
        for (int i = 0; i < arrayList.size(); i++) {
            c0922h.mo5407j(i, m6429t(i));
        }
        return c0922h;
    }

    /* renamed from: z */
    private void m6432z(int i, Rect rect) {
        mo6150J(i).mo6034m(rect);
    }

    /* renamed from: A */
    public final int mo6145A() {
        return this.f5825o;
    }

    /* renamed from: B */
    protected abstract int mo6146B(float f, float f2);

    /* renamed from: C */
    protected abstract void mo6147C(List<Integer> list);

    /* renamed from: E */
    public final void mo6148E(int i) {
        mo6149F(i, 0);
    }

    /* renamed from: F */
    public final void mo6149F(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5821k.isEnabled() || (parent = this.f5822l.getParent()) == null) {
            return;
        }
        AccessibilityEvent m6426q = m6426q(i, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        C1097b.m6088b(m6426q, i2);
        C1146z.m6396h(parent, this.f5822l, m6426q);
    }

    /* renamed from: J */
    C1098c mo6150J(int i) {
        return i == -1 ? m6430u() : m6429t(i);
    }

    /* renamed from: K */
    public final void mo6151K(boolean z, int i, Rect rect) {
        int i2 = this.f5825o;
        if (i2 != Integer.MIN_VALUE) {
            mo6161o(i2);
        }
        if (z) {
            m6419I(i, rect);
        }
    }

    /* renamed from: L */
    protected abstract boolean mo6152L(int i, int i2, Bundle bundle);

    /* renamed from: M */
    protected void mo6153M(AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: N */
    protected void mo6154N(int i, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: O */
    protected void mo6155O(C1098c c1098c) {
    }

    /* renamed from: P */
    protected abstract void mo6156P(int i, C1098c c1098c);

    /* renamed from: Q */
    protected void mo6157Q(int i, boolean z) {
    }

    /* renamed from: R */
    boolean mo6158R(int i, int i2, Bundle bundle) {
        return i != -1 ? m6420S(i, i2, bundle) : m6421T(i2, bundle);
    }

    /* renamed from: V */
    public final boolean mo6159V(int i) {
        int i2;
        if ((this.f5822l.isFocused() || this.f5822l.requestFocus()) && (i2 = this.f5825o) != i) {
            if (i2 != Integer.MIN_VALUE) {
                mo6161o(i2);
            }
            this.f5825o = i;
            mo6157Q(i, true);
            mo6160W(i, 8);
            return true;
        }
        return false;
    }

    /* renamed from: W */
    public final boolean mo6160W(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5821k.isEnabled() || (parent = this.f5822l.getParent()) == null) {
            return false;
        }
        return C1146z.m6396h(parent, this.f5822l, m6426q(i, i2));
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: b */
    public C1103d mo4554b(View view) {
        if (this.f5823m == null) {
            this.f5823m = new C1159c();
        }
        return this.f5823m;
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: f */
    public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo2822f(view, accessibilityEvent);
        mo6153M(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: g */
    public void mo2823g(View view, C1098c c1098c) {
        super.mo2823g(view, c1098c);
        mo6155O(c1098c);
    }

    /* renamed from: o */
    public final boolean mo6161o(int i) {
        if (this.f5825o != i) {
            return false;
        }
        this.f5825o = Integer.MIN_VALUE;
        mo6157Q(i, false);
        mo6160W(i, 8);
        return true;
    }

    /* renamed from: v */
    public final boolean mo6162v(MotionEvent motionEvent) {
        if (!this.f5821k.isEnabled() || !this.f5821k.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int mo6146B = mo6146B(motionEvent.getX(), motionEvent.getY());
            m6423X(mo6146B);
            return mo6146B != Integer.MIN_VALUE;
        } else if (action != 10 || this.f5826p == Integer.MIN_VALUE) {
            return false;
        } else {
            m6423X(Integer.MIN_VALUE);
            return true;
        }
    }

    /* renamed from: w */
    public final boolean mo6163w(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m6419I(2, null);
                }
                if (!keyEvent.hasModifiers(1)) {
                    return false;
                }
                return m6419I(1, null);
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
                        int m6418H = m6418H(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && m6419I(m6418H, null)) {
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
            m6425p();
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public final int mo6164x() {
        return this.f5824n;
    }
}
