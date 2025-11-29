package com;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: ۖۖۖۖۖۖۖۢۖۖۢۢۖۖۢۖۖۢۢۖۖۖۢۢۖۢۖۖۢۢ */
/* renamed from: com.an */
/* loaded from: classes6.dex */
public class C3082an {

    /* renamed from: b */
    public static final View.AccessibilityDelegate f9241b = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f9242a = new C2829am(this);

    /* renamed from: a */
    public void m61765a(View view, C7959ji jiVar) {
        f9241b.onInitializeAccessibilityNodeInfo(view, jiVar.f26016a);
    }

    /* renamed from: a */
    public boolean m61767a(View view, int i, Bundle bundle) {
        return f9241b.performAccessibilityAction(view, i, bundle);
    }

    /* renamed from: a */
    public boolean m61766a(View view, AccessibilityEvent accessibilityEvent) {
        return f9241b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: a */
    public boolean m61764a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return f9241b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: b */
    public void m61763b(View view, AccessibilityEvent accessibilityEvent) {
        f9241b.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }
}
