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
import p006b.p028g.C1023b;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p028g.p038l.p039f0.C1129d;

/* renamed from: b.g.l.a */
/* loaded from: classes.dex */
public class C1091a {

    /* renamed from: a */
    private static final View.AccessibilityDelegate f5632a = new View.AccessibilityDelegate();

    /* renamed from: b */
    private final View.AccessibilityDelegate f5633b;

    /* renamed from: c */
    private final View.AccessibilityDelegate f5634c;

    /* renamed from: b.g.l.a$a */
    /* loaded from: classes.dex */
    public static final class C1092a extends View.AccessibilityDelegate {

        /* renamed from: a */
        final C1091a f5635a;

        C1092a(C1091a c1091a) {
            this.f5635a = c1091a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f5635a.mo22888a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C1129d mo22473b = this.f5635a.mo22473b(view);
            if (mo22473b != null) {
                return (AccessibilityNodeProvider) mo22473b.m22704d();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5635a.mo10394f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C1124c m22784H0 = C1124c.m22784H0(accessibilityNodeInfo);
            m22784H0.m22718x0(C1158w.m22606V(view));
            m22784H0.m22740m0(C1158w.m22614Q(view));
            m22784H0.m22728s0(C1158w.m22571p(view));
            this.f5635a.mo9474g(view, m22784H0);
            m22784H0.m22755f(accessibilityNodeInfo.getText(), view);
            List<C1124c.C1125a> m22887c = C1091a.m22887c(view);
            for (int i = 0; i < m22887c.size(); i++) {
                m22784H0.m22763b(m22887c.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5635a.mo9600h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f5635a.mo22884i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f5635a.mo9902j(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f5635a.mo22882l(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f5635a.mo22881m(view, accessibilityEvent);
        }
    }

    public C1091a() {
        this(f5632a);
    }

    public C1091a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f5633b = accessibilityDelegate;
        this.f5634c = new C1092a(this);
    }

    /* renamed from: c */
    static List<C1124c.C1125a> m22887c(View view) {
        List<C1124c.C1125a> list = (List) view.getTag(C1023b.f5418H);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: e */
    private boolean m22885e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] m22733q = C1124c.m22733q(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; m22733q != null && i < m22733q.length; i++) {
                if (clickableSpan.equals(m22733q[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    private boolean m22883k(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C1023b.f5419I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m22885e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: a */
    public boolean mo22888a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5633b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C1129d mo22473b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f5633b.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new C1129d(accessibilityNodeProvider);
    }

    /* renamed from: d */
    public View.AccessibilityDelegate m22886d() {
        return this.f5634c;
    }

    /* renamed from: f */
    public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
        this.f5633b.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public void mo9474g(View view, C1124c c1124c) {
        this.f5633b.onInitializeAccessibilityNodeInfo(view, c1124c.m22786G0());
    }

    /* renamed from: h */
    public void mo9600h(View view, AccessibilityEvent accessibilityEvent) {
        this.f5633b.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: i */
    public boolean mo22884i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5633b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo9902j(View view, int i, Bundle bundle) {
        List<C1124c.C1125a> m22887c = m22887c(view);
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= m22887c.size()) {
                break;
            }
            C1124c.C1125a c1125a = m22887c.get(i2);
            if (c1125a.m22712b() == i) {
                z = c1125a.m22710d(view, bundle);
                break;
            }
            i2++;
        }
        if (!z && Build.VERSION.SDK_INT >= 16) {
            z = this.f5633b.performAccessibilityAction(view, i, bundle);
        }
        return (z || i != C1023b.f5426a) ? z : m22883k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: l */
    public void mo22882l(View view, int i) {
        this.f5633b.sendAccessibilityEvent(view, i);
    }

    /* renamed from: m */
    public void mo22881m(View view, AccessibilityEvent accessibilityEvent) {
        this.f5633b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
