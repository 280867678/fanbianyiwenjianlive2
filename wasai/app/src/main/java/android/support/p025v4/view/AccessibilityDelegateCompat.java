package android.support.p025v4.view;

import android.os.Build;
import android.os.Bundle;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeProviderCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* renamed from: android.support.v4.view.b */
/* loaded from: classes.dex */
public class AccessibilityDelegateCompat {

    /* renamed from: a */
    private static final View.AccessibilityDelegate f2422a = new View.AccessibilityDelegate();

    /* renamed from: b */
    private final View.AccessibilityDelegate f2423b = new C0482a(this);

    /* compiled from: AccessibilityDelegateCompat.java */
    /* renamed from: android.support.v4.view.b$a */
    /* loaded from: classes.dex */
    private static final class C0482a extends View.AccessibilityDelegate {

        /* renamed from: a */
        private final AccessibilityDelegateCompat f2424a;

        C0482a(AccessibilityDelegateCompat bVar) {
            this.f2424a = bVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f2424a.m23758c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2424a.mo3356a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f2424a.mo3357a(view, AccessibilityNodeInfoCompat.m23811a(accessibilityNodeInfo));
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2424a.m23757d(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f2424a.m23760a(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f2424a.m23761a(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f2424a.m23759b(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            AccessibilityNodeProviderCompat a = this.f2424a.m23762a(view);
            if (a != null) {
                return (AccessibilityNodeProvider) a.m23783a();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f2424a.mo3358a(view, i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View.AccessibilityDelegate m23763a() {
        return this.f2423b;
    }

    /* renamed from: a */
    public void m23761a(View view, int i) {
        f2422a.sendAccessibilityEvent(view, i);
    }

    /* renamed from: b */
    public void m23759b(View view, AccessibilityEvent accessibilityEvent) {
        f2422a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    /* renamed from: c */
    public boolean m23758c(View view, AccessibilityEvent accessibilityEvent) {
        return f2422a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void m23757d(View view, AccessibilityEvent accessibilityEvent) {
        f2422a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: a */
    public void mo3356a(View view, AccessibilityEvent accessibilityEvent) {
        f2422a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: a */
    public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
        f2422a.onInitializeAccessibilityNodeInfo(view, cVar.m23815a());
    }

    /* renamed from: a */
    public boolean m23760a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return f2422a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: a */
    public AccessibilityNodeProviderCompat m23762a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = f2422a.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
    }

    /* renamed from: a */
    public boolean mo3358a(View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return f2422a.performAccessibilityAction(view, i, bundle);
        }
        return false;
    }
}
