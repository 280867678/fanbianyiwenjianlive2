package p006b.p028g.p038l.p039f0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: b.g.l.f0.d */
/* loaded from: classes.dex */
public class C1121d {

    /* renamed from: a */
    private final Object f5766a;

    /* renamed from: b.g.l.f0.d$a */
    /* loaded from: classes.dex */
    static class C1122a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final C1121d f5767a;

        C1122a(C1121d c1121d) {
            this.f5767a = c1121d;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C1116c mo21411a = this.f5767a.mo21411a(i);
            if (mo21411a == null) {
                return null;
            }
            return mo21411a.m21741G0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<C1116c> m21660b = this.f5767a.m21660b(str, i);
            if (m21660b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = m21660b.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(m21660b.get(i2).m21741G0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f5767a.mo21409e(i, i2, bundle);
        }
    }

    /* renamed from: b.g.l.f0.d$b */
    /* loaded from: classes.dex */
    static class C1123b extends C1122a {
        C1123b(C1121d c1121d) {
            super(c1121d);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            C1116c mo21410c = this.f5767a.mo21410c(i);
            if (mo21410c == null) {
                return null;
            }
            return mo21410c.m21741G0();
        }
    }

    public C1121d() {
        int i = Build.VERSION.SDK_INT;
        this.f5766a = i >= 19 ? new C1123b(this) : i >= 16 ? new C1122a(this) : null;
    }

    public C1121d(Object obj) {
        this.f5766a = obj;
    }

    /* renamed from: a */
    public C1116c mo21411a(int i) {
        return null;
    }

    /* renamed from: b */
    public List<C1116c> m21660b(String str, int i) {
        return null;
    }

    /* renamed from: c */
    public C1116c mo21410c(int i) {
        return null;
    }

    /* renamed from: d */
    public Object m21659d() {
        return this.f5766a;
    }

    /* renamed from: e */
    public boolean mo21409e(int i, int i2, Bundle bundle) {
        return false;
    }
}
