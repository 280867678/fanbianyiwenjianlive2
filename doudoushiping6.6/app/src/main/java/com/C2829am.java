package com;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* compiled from: ۖۖۖۢۢۢۢۢۢۢۢۢۢۖۢۖۖۖۢۢۖۢۖۖۢۖۢۢۖۖ */
/* renamed from: com.am */
/* loaded from: classes6.dex */
public final class C2829am extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final C3082an f5865a;

    public C2829am(C3082an anVar) {
        this.f5865a = anVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5865a.m61766a(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        if (this.f5865a != null) {
            AccessibilityNodeProvider accessibilityNodeProvider = C3082an.f9241b.getAccessibilityNodeProvider(view);
            C7733jZ jZVar = accessibilityNodeProvider != null ? new C7733jZ(accessibilityNodeProvider) : null;
            if (jZVar != null) {
                return (AccessibilityNodeProvider) jZVar.f25671a;
            }
            return null;
        }
        throw null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f5865a.m61763b(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5865a.m61765a(view, new C7959ji(accessibilityNodeInfo));
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (this.f5865a != null) {
            C3082an.f9241b.onPopulateAccessibilityEvent(view, accessibilityEvent);
            return;
        }
        throw null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5865a.m61764a(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return this.f5865a.m61767a(view, i, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        if (this.f5865a != null) {
            C3082an.f9241b.sendAccessibilityEvent(view, i);
            return;
        }
        throw null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        if (this.f5865a != null) {
            C3082an.f9241b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            return;
        }
        throw null;
    }
}
