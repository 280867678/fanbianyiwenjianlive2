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
import p006b.p028g.C0997b;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p028g.p038l.p039f0.C1103d;

/* renamed from: b.g.l.a */
/* loaded from: classes.dex */
public class C1065a {

    /* renamed from: a */
    private static final View.AccessibilityDelegate f5641a = new View.AccessibilityDelegate();

    /* renamed from: b */
    private final View.AccessibilityDelegate f5642b;

    /* renamed from: c */
    private final View.AccessibilityDelegate f5643c;

    /* renamed from: b.g.l.a$a */
    /* loaded from: classes.dex */
    public static final class C1066a extends View.AccessibilityDelegate {

        /* renamed from: a */
        final C1065a f5644a;

        C1066a(C1065a c1065a) {
            this.f5644a = c1065a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f5644a.mo2928a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C1103d mo4554b = this.f5644a.mo4554b(view);
            if (mo4554b != null) {
                return (AccessibilityNodeProvider) mo4554b.mo6068d();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5644a.mo2822f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C1098c m6090H0 = C1098c.m6090H0(accessibilityNodeInfo);
            m6090H0.mo6055x0(C1132w.m6287V(view));
            m6090H0.mo6035m0(C1132w.m6279Q(view));
            m6090H0.mo6046s0(C1132w.m6322p(view));
            this.f5644a.mo2823g(view, m6090H0);
            m6090H0.mo6023f(accessibilityNodeInfo.getText(), view);
            List<C1098c.C1099a> m5973c = C1065a.m5973c(view);
            for (int i = 0; i < m5973c.size(); i++) {
                m6090H0.mo6015b(m5973c.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5644a.mo4555h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f5644a.mo2929i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f5644a.mo2824j(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f5644a.mo4556l(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f5644a.mo4557m(view, accessibilityEvent);
        }
    }

    public C1065a() {
        this(f5641a);
    }

    public C1065a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f5642b = accessibilityDelegate;
        this.f5643c = new C1066a(this);
    }

    /* renamed from: c */
    static List<C1098c.C1099a> m5973c(View view) {
        List<C1098c.C1099a> list = (List) view.getTag(C0997b.f5427H);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: e */
    private boolean m5974e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] m6101q = C1098c.m6101q(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; m6101q != null && i < m6101q.length; i++) {
                if (clickableSpan.equals(m6101q[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    private boolean m5975k(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C0997b.f5428I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m5974e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: a */
    public boolean mo2928a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5642b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C1103d mo4554b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f5642b.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new C1103d(accessibilityNodeProvider);
    }

    /* renamed from: d */
    public View.AccessibilityDelegate mo5916d() {
        return this.f5643c;
    }

    /* renamed from: f */
    public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
        this.f5642b.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public void mo2823g(View view, C1098c c1098c) {
        this.f5642b.onInitializeAccessibilityNodeInfo(view, c1098c.mo5998G0());
    }

    /* renamed from: h */
    public void mo4555h(View view, AccessibilityEvent accessibilityEvent) {
        this.f5642b.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: i */
    public boolean mo2929i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5642b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo2824j(View view, int i, Bundle bundle) {
        List<C1098c.C1099a> m5973c = m5973c(view);
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= m5973c.size()) {
                break;
            }
            C1098c.C1099a c1099a = m5973c.get(i2);
            if (c1099a.mo6060b() == i) {
                z = c1099a.mo6062d(view, bundle);
                break;
            }
            i2++;
        }
        if (!z && Build.VERSION.SDK_INT >= 16) {
            z = this.f5642b.performAccessibilityAction(view, i, bundle);
        }
        return (z || i != C0997b.f5435a) ? z : m5975k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: l */
    public void mo4556l(View view, int i) {
        this.f5642b.sendAccessibilityEvent(view, i);
    }

    /* renamed from: m */
    public void mo4557m(View view, AccessibilityEvent accessibilityEvent) {
        this.f5642b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
