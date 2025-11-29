package p006b.p028g.p038l.p039f0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: b.g.l.f0.d */
/* loaded from: classes.dex */
public class C1129d {

    /* renamed from: a */
    private final Object f5751a;

    /* renamed from: b.g.l.f0.d$a */
    /* loaded from: classes.dex */
    static class C1130a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final C1129d f5752a;

        C1130a(C1129d c1129d) {
            this.f5752a = c1129d;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C1124c mo22456a = this.f5752a.mo22456a(i);
            if (mo22456a == null) {
                return null;
            }
            return mo22456a.m22786G0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<C1124c> m22705b = this.f5752a.m22705b(str, i);
            if (m22705b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = m22705b.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(m22705b.get(i2).m22786G0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f5752a.mo22454e(i, i2, bundle);
        }
    }

    /* renamed from: b.g.l.f0.d$b */
    /* loaded from: classes.dex */
    static class C1131b extends C1130a {
        C1131b(C1129d c1129d) {
            super(c1129d);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            C1124c mo22455c = this.f5752a.mo22455c(i);
            if (mo22455c == null) {
                return null;
            }
            return mo22455c.m22786G0();
        }
    }

    public C1129d() {
        int i = Build.VERSION.SDK_INT;
        this.f5751a = i >= 19 ? new C1131b(this) : i >= 16 ? new C1130a(this) : null;
    }

    public C1129d(Object obj) {
        this.f5751a = obj;
    }

    /* renamed from: a */
    public C1124c mo22456a(int i) {
        return null;
    }

    /* renamed from: b */
    public List<C1124c> m22705b(String str, int i) {
        return null;
    }

    /* renamed from: c */
    public C1124c mo22455c(int i) {
        return null;
    }

    /* renamed from: d */
    public Object m22704d() {
        return this.f5751a;
    }

    /* renamed from: e */
    public boolean mo22454e(int i, int i2, Bundle bundle) {
        return false;
    }
}
