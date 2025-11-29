package p006b.p028g.p038l.p039f0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: b.g.l.f0.d */
/* loaded from: classes.dex */
public class C1103d {

    /* renamed from: a */
    private final Object f5760a;

    /* renamed from: b.g.l.f0.d$a */
    /* loaded from: classes.dex */
    static class C1104a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final C1103d f5761a;

        C1104a(C1103d c1103d) {
            this.f5761a = c1103d;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C1098c mo6065a = this.f5761a.mo6065a(i);
            if (mo6065a == null) {
                return null;
            }
            return mo6065a.mo5998G0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<C1098c> mo6066b = this.f5761a.mo6066b(str, i);
            if (mo6066b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = mo6066b.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(mo6066b.get(i2).mo5998G0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f5761a.mo6069e(i, i2, bundle);
        }
    }

    /* renamed from: b.g.l.f0.d$b */
    /* loaded from: classes.dex */
    static class C1105b extends C1104a {
        C1105b(C1103d c1103d) {
            super(c1103d);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            C1098c mo6067c = this.f5761a.mo6067c(i);
            if (mo6067c == null) {
                return null;
            }
            return mo6067c.mo5998G0();
        }
    }

    public C1103d() {
        int i = Build.VERSION.SDK_INT;
        this.f5760a = i >= 19 ? new C1105b(this) : i >= 16 ? new C1104a(this) : null;
    }

    public C1103d(Object obj) {
        this.f5760a = obj;
    }

    /* renamed from: a */
    public C1098c mo6065a(int i) {
        return null;
    }

    /* renamed from: b */
    public List<C1098c> mo6066b(String str, int i) {
        return null;
    }

    /* renamed from: c */
    public C1098c mo6067c(int i) {
        return null;
    }

    /* renamed from: d */
    public Object mo6068d() {
        return this.f5760a;
    }

    /* renamed from: e */
    public boolean mo6069e(int i, int i2, Bundle bundle) {
        return false;
    }
}
