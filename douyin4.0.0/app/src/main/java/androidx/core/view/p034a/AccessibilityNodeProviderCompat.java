package androidx.core.view.p034a;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.core.view.a.e */
/* loaded from: classes.dex */
public class AccessibilityNodeProviderCompat {

    /* renamed from: a */
    public static final int f5340a = -1;

    /* renamed from: b */
    private final Object f5341b;

    @Nullable
    /* renamed from: a */
    public AccessibilityNodeInfoCompat mo38107a(int i) {
        return null;
    }

    @Nullable
    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m38706a(String str, int i) {
        return null;
    }

    /* renamed from: a */
    public boolean mo38106a(int i, int i2, Bundle bundle) {
        return false;
    }

    @Nullable
    /* renamed from: b */
    public AccessibilityNodeInfoCompat mo38105b(int i) {
        return null;
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    @RequiresApi(16)
    /* renamed from: androidx.core.view.a.e$a */
    /* loaded from: classes.dex */
    static class C0602a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final AccessibilityNodeProviderCompat f5342a;

        C0602a(AccessibilityNodeProviderCompat eVar) {
            this.f5342a = eVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat a = this.f5342a.mo38107a(i);
            if (a == null) {
                return null;
            }
            return a.m38858a();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<AccessibilityNodeInfoCompat> a = this.f5342a.m38706a(str, i);
            if (a == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = a.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(a.get(i2).m38858a());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f5342a.mo38106a(i, i2, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    @RequiresApi(19)
    /* renamed from: androidx.core.view.a.e$b */
    /* loaded from: classes.dex */
    static class C0603b extends C0602a {
        C0603b(AccessibilityNodeProviderCompat eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat b = this.f5342a.mo38105b(i);
            if (b == null) {
                return null;
            }
            return b.m38858a();
        }
    }

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5341b = new C0603b(this);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f5341b = new C0602a(this);
        } else {
            this.f5341b = null;
        }
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f5341b = obj;
    }

    /* renamed from: a */
    public Object m38707a() {
        return this.f5341b;
    }
}
