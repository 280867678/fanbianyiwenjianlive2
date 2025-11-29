package a.h.j.w;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f947a;

    /* loaded from: classes.dex */
    public static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        public final c f948a;

        public a(c cVar) {
            this.f948a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            a.h.j.w.b a2 = this.f948a.a(i);
            if (a2 == null) {
                return null;
            }
            return a2.f935a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            this.f948a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f948a.c(i, i2, bundle);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            a.h.j.w.b b2 = this.f948a.b(i);
            if (b2 == null) {
                return null;
            }
            return b2.f935a;
        }
    }

    public c() {
        this.f947a = Build.VERSION.SDK_INT >= 19 ? new b(this) : new a(this);
    }

    public c(Object obj) {
        this.f947a = obj;
    }

    public a.h.j.w.b a(int i) {
        return null;
    }

    public a.h.j.w.b b(int i) {
        return null;
    }

    public boolean c(int i, int i2, Bundle bundle) {
        return false;
    }
}
