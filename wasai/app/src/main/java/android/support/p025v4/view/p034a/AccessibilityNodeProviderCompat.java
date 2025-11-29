package android.support.p025v4.view.p034a;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: android.support.v4.view.a.d */
/* loaded from: classes.dex */
public class AccessibilityNodeProviderCompat {

    /* renamed from: a */
    private final Object f2418a;

    /* renamed from: a */
    public AccessibilityNodeInfoCompat m23782a(int i) {
        return null;
    }

    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m23780a(String str, int i) {
        return null;
    }

    /* renamed from: a */
    public boolean m23781a(int i, int i2, Bundle bundle) {
        return false;
    }

    /* renamed from: b */
    public AccessibilityNodeInfoCompat m23779b(int i) {
        return null;
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: android.support.v4.view.a.d$a */
    /* loaded from: classes.dex */
    static class C0480a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final AccessibilityNodeProviderCompat f2419a;

        C0480a(AccessibilityNodeProviderCompat dVar) {
            this.f2419a = dVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat a = this.f2419a.m23782a(i);
            if (a == null) {
                return null;
            }
            return a.m23815a();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<AccessibilityNodeInfoCompat> a = this.f2419a.m23780a(str, i);
            if (a == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = a.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(a.get(i2).m23815a());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f2419a.m23781a(i, i2, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: android.support.v4.view.a.d$b */
    /* loaded from: classes.dex */
    static class C0481b extends C0480a {
        C0481b(AccessibilityNodeProviderCompat dVar) {
            super(dVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat b = this.f2419a.m23779b(i);
            if (b == null) {
                return null;
            }
            return b.m23815a();
        }
    }

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2418a = new C0481b(this);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f2418a = new C0480a(this);
        } else {
            this.f2418a = null;
        }
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f2418a = obj;
    }

    /* renamed from: a */
    public Object m23783a() {
        return this.f2418a;
    }
}
