package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;

/* renamed from: androidx.recyclerview.widget.y */
/* loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* renamed from: a */
    final RecyclerView f6807a;

    /* renamed from: b */
    final AccessibilityDelegateCompat f6808b = new C0909a(this);

    public RecyclerViewAccessibilityDelegate(@NonNull RecyclerView recyclerView) {
        this.f6807a = recyclerView;
    }

    /* renamed from: a */
    boolean m31957a() {
        return this.f6807a.m33016B();
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (m31957a() || this.f6807a.getLayoutManager() == null) {
            return false;
        }
        return this.f6807a.getLayoutManager().m32803a(i, bundle);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
        super.onInitializeAccessibilityNodeInfo(view, dVar);
        dVar.m35065b((CharSequence) RecyclerView.class.getName());
        if (!m31957a() && this.f6807a.getLayoutManager() != null) {
            this.f6807a.getLayoutManager().m32785a(dVar);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if ((view instanceof RecyclerView) && !m31957a()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().mo32548a(accessibilityEvent);
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public AccessibilityDelegateCompat m31956b() {
        return this.f6808b;
    }

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* renamed from: androidx.recyclerview.widget.y$a */
    /* loaded from: classes.dex */
    public static class C0909a extends AccessibilityDelegateCompat {

        /* renamed from: a */
        final RecyclerViewAccessibilityDelegate f6809a;

        public C0909a(@NonNull RecyclerViewAccessibilityDelegate yVar) {
            this.f6809a = yVar;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            if (!this.f6809a.m31957a() && this.f6809a.f6807a.getLayoutManager() != null) {
                this.f6809a.f6807a.getLayoutManager().m32789a(view, dVar);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (this.f6809a.m31957a() || this.f6809a.f6807a.getLayoutManager() == null) {
                return false;
            }
            return this.f6809a.f6807a.getLayoutManager().m32793a(view, i, bundle);
        }
    }
}
