package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AccessibilityNodeProviderCompat {

    /* renamed from: a */
    public final Object f3751a;

    /* loaded from: classes.dex */
    static class AccessibilityNodeProviderApi16 extends AccessibilityNodeProvider {

        /* renamed from: a */
        public final AccessibilityNodeProviderCompat f3752a;

        public AccessibilityNodeProviderApi16(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            this.f3752a = accessibilityNodeProviderCompat;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat a = this.f3752a.mo39115a(i);
            if (a == null) {
                return null;
            }
            return a.m39434B();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<AccessibilityNodeInfoCompat> a = this.f3752a.m39338a(str, i);
            if (a == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = a.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(a.get(i2).m39434B());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f3752a.mo39114a(i, i2, bundle);
        }
    }

    /* loaded from: classes.dex */
    static class AccessibilityNodeProviderApi19 extends AccessibilityNodeProviderApi16 {
        public AccessibilityNodeProviderApi19(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            super(accessibilityNodeProviderCompat);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat b = this.f3752a.mo39113b(i);
            if (b == null) {
                return null;
            }
            return b.m39434B();
        }
    }

    /* loaded from: classes.dex */
    static class AccessibilityNodeProviderApi26 extends AccessibilityNodeProviderApi19 {
        public AccessibilityNodeProviderApi26(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            super(accessibilityNodeProviderCompat);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3752a.m39339a(i, AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo), str, bundle);
        }
    }

    public AccessibilityNodeProviderCompat() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f3751a = new AccessibilityNodeProviderApi26(this);
        } else if (i >= 19) {
            this.f3751a = new AccessibilityNodeProviderApi19(this);
        } else if (i >= 16) {
            this.f3751a = new AccessibilityNodeProviderApi16(this);
        } else {
            this.f3751a = null;
        }
    }

    @Nullable
    /* renamed from: a */
    public AccessibilityNodeInfoCompat mo39115a(int i) {
        return null;
    }

    /* renamed from: a */
    public Object m39340a() {
        return this.f3751a;
    }

    @Nullable
    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m39338a(String str, int i) {
        return null;
    }

    /* renamed from: a */
    public void m39339a(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, @NonNull String str, @Nullable Bundle bundle) {
    }

    /* renamed from: a */
    public boolean mo39114a(int i, int i2, Bundle bundle) {
        return false;
    }

    @Nullable
    /* renamed from: b */
    public AccessibilityNodeInfoCompat mo39113b(int i) {
        return null;
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f3751a = obj;
    }
}
