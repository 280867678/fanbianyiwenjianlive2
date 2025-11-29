package tencent.p489p0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import java.util.Objects;

/* renamed from: tencent.p0.c */
/* loaded from: classes.dex */
public class AccessibilityNodeProviderCompat {

    /* renamed from: a */
    public final Object f16874a;

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: tencent.p0.c$a */
    /* loaded from: classes.dex */
    public static class C4260a extends AccessibilityNodeProvider {

        /* renamed from: a */
        public final AccessibilityNodeProviderCompat f16875a;

        public C4260a(AccessibilityNodeProviderCompat cVar) {
            this.f16875a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat a = this.f16875a.mo3197a(i);
            if (a == null) {
                return null;
            }
            return a.f16854a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            Objects.requireNonNull(this.f16875a);
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f16875a.mo3195c(i, i2, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: tencent.p0.c$b */
    /* loaded from: classes.dex */
    public static class C4261b extends C4260a {
        public C4261b(AccessibilityNodeProviderCompat cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat b = this.f16875a.mo3196b(i);
            if (b == null) {
                return null;
            }
            return b.f16854a;
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: tencent.p0.c$c */
    /* loaded from: classes.dex */
    public static class C4262c extends C4261b {
        public C4262c(AccessibilityNodeProviderCompat cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            Objects.requireNonNull(this.f16875a);
        }
    }

    public AccessibilityNodeProviderCompat() {
        this.f16874a = new C4262c(this);
    }

    /* renamed from: a */
    public AccessibilityNodeInfoCompat mo3197a(int i) {
        return null;
    }

    /* renamed from: b */
    public AccessibilityNodeInfoCompat mo3196b(int i) {
        return null;
    }

    /* renamed from: c */
    public boolean mo3195c(int i, int i2, Bundle bundle) {
        return false;
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f16874a = obj;
    }
}
