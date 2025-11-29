package p006b.p028g.p038l;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p006b.p028g.C1015b;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p028g.p038l.p039f0.C1121d;

/* renamed from: b.g.l.a */
/* loaded from: classes.dex */
public class C1083a {

    /* renamed from: a */
    private static final View.AccessibilityDelegate f5647a = new View.AccessibilityDelegate();

    /* renamed from: b */
    private final View.AccessibilityDelegate f5648b;

    /* renamed from: c */
    private final View.AccessibilityDelegate f5649c;

    /* renamed from: b.g.l.a$a */
    /* loaded from: classes.dex */
    public static final class C1084a extends View.AccessibilityDelegate {

        /* renamed from: a */
        final C1083a f5650a;

        C1084a(C1083a c1083a) {
            this.f5650a = c1083a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f5650a.mo21843a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C1121d mo21428b = this.f5650a.mo21428b(view);
            if (mo21428b != null) {
                return (AccessibilityNodeProvider) mo21428b.m21659d();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5650a.mo9484f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C1116c m21739H0 = C1116c.m21739H0(accessibilityNodeInfo);
            m21739H0.m21673x0(C1150w.m21561V(view));
            m21739H0.m21695m0(C1150w.m21569Q(view));
            m21739H0.m21683s0(C1150w.m21526p(view));
            this.f5650a.mo8564g(view, m21739H0);
            m21739H0.m21710f(accessibilityNodeInfo.getText(), view);
            List<C1116c.C1117a> m21842c = C1083a.m21842c(view);
            for (int i = 0; i < m21842c.size(); i++) {
                m21739H0.m21718b(m21842c.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5650a.mo8690h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f5650a.mo21839i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f5650a.mo8992j(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f5650a.mo21837l(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f5650a.mo21836m(view, accessibilityEvent);
        }
    }

    public C1083a() {
        this(f5647a);
    }

    public C1083a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f5648b = accessibilityDelegate;
        this.f5649c = new C1084a(this);
    }

    /* renamed from: c */
    static List<C1116c.C1117a> m21842c(View view) {
        List<C1116c.C1117a> list = (List) view.getTag(C1015b.f5433H);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: e */
    private boolean m21840e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] m21688q = C1116c.m21688q(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; m21688q != null && i < m21688q.length; i++) {
                if (clickableSpan.equals(m21688q[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    private boolean m21838k(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C1015b.f5434I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m21840e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: a */
    public boolean mo21843a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5648b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C1121d mo21428b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f5648b.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new C1121d(accessibilityNodeProvider);
    }

    /* renamed from: d */
    public View.AccessibilityDelegate m21841d() {
        return this.f5649c;
    }

    /* renamed from: f */
    public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
        this.f5648b.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public void mo8564g(View view, C1116c c1116c) {
        this.f5648b.onInitializeAccessibilityNodeInfo(view, c1116c.m21741G0());
    }

    /* renamed from: h */
    public void mo8690h(View view, AccessibilityEvent accessibilityEvent) {
        this.f5648b.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: i */
    public boolean mo21839i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5648b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo8992j(View view, int i, Bundle bundle) {
        List<C1116c.C1117a> m21842c = m21842c(view);
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= m21842c.size()) {
                break;
            }
            C1116c.C1117a c1117a = m21842c.get(i2);
            if (c1117a.m21667b() == i) {
                z = c1117a.m21665d(view, bundle);
                break;
            }
            i2++;
        }
        if (!z && Build.VERSION.SDK_INT >= 16) {
            z = this.f5648b.performAccessibilityAction(view, i, bundle);
        }
        return (z || i != C1015b.f5441a) ? z : m21838k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: l */
    public void mo21837l(View view, int i) {
        this.f5648b.sendAccessibilityEvent(view, i);
    }

    /* renamed from: m */
    public void mo21836m(View view, AccessibilityEvent accessibilityEvent) {
        this.f5648b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
