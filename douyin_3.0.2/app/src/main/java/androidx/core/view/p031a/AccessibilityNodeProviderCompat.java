package androidx.core.view.p031a;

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
    public static final int f3957a = -1;

    /* renamed from: b */
    private final Object f3958b;

    @Nullable
    /* renamed from: a */
    public AccessibilityNodeInfoCompat mo34403a(int i) {
        return null;
    }

    @Nullable
    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m34951a(String str, int i) {
        return null;
    }

    /* renamed from: a */
    public boolean mo34402a(int i, int i2, Bundle bundle) {
        return false;
    }

    @Nullable
    /* renamed from: b */
    public AccessibilityNodeInfoCompat mo34401b(int i) {
        return null;
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    @RequiresApi(16)
    /* renamed from: androidx.core.view.a.e$a */
    /* loaded from: classes.dex */
    static class C0478a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final AccessibilityNodeProviderCompat f3959a;

        C0478a(AccessibilityNodeProviderCompat eVar) {
            this.f3959a = eVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat a = this.f3959a.mo34403a(i);
            if (a == null) {
                return null;
            }
            return a.m35099a();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<AccessibilityNodeInfoCompat> a = this.f3959a.m34951a(str, i);
            if (a == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = a.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(a.get(i2).m35099a());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f3959a.mo34402a(i, i2, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    @RequiresApi(19)
    /* renamed from: androidx.core.view.a.e$b */
    /* loaded from: classes.dex */
    static class C0479b extends C0478a {
        C0479b(AccessibilityNodeProviderCompat eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat b = this.f3959a.mo34401b(i);
            if (b == null) {
                return null;
            }
            return b.m35099a();
        }
    }

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3958b = new C0479b(this);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f3958b = new C0478a(this);
        } else {
            this.f3958b = null;
        }
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f3958b = obj;
    }

    /* renamed from: a */
    public Object m34952a() {
        return this.f3958b;
    }
}
