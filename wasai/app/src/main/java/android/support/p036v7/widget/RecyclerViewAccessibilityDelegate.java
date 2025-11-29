package android.support.p036v7.widget;

import android.os.Bundle;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: android.support.v7.widget.bb */
/* loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* renamed from: a */
    final RecyclerView f4024a;

    /* renamed from: b */
    final AccessibilityDelegateCompat f4025b = new C0759a(this);

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        this.f4024a = recyclerView;
    }

    /* renamed from: b */
    boolean m22129b() {
        return this.f4024a.hasPendingAdapterUpdates();
    }

    @Override // android.support.p025v4.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public boolean mo3358a(View view, int i, Bundle bundle) {
        if (super.mo3358a(view, i, bundle)) {
            return true;
        }
        if (m22129b() || this.f4024a.getLayoutManager() == null) {
            return false;
        }
        return this.f4024a.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    @Override // android.support.p025v4.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
        super.mo3357a(view, cVar);
        cVar.m23810a((CharSequence) RecyclerView.class.getName());
        if (!m22129b() && this.f4024a.getLayoutManager() != null) {
            this.f4024a.getLayoutManager().onInitializeAccessibilityNodeInfo(cVar);
        }
    }

    @Override // android.support.p025v4.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public void mo3356a(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3356a(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if ((view instanceof RecyclerView) && !m22129b()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    /* renamed from: c */
    public AccessibilityDelegateCompat m22128c() {
        return this.f4025b;
    }

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* renamed from: android.support.v7.widget.bb$a */
    /* loaded from: classes.dex */
    public static class C0759a extends AccessibilityDelegateCompat {

        /* renamed from: a */
        final RecyclerViewAccessibilityDelegate f4026a;

        public C0759a(RecyclerViewAccessibilityDelegate bbVar) {
            this.f4026a = bbVar;
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
            super.mo3357a(view, cVar);
            if (!this.f4026a.m22129b() && this.f4026a.f4024a.getLayoutManager() != null) {
                this.f4026a.f4024a.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, cVar);
            }
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo3358a(View view, int i, Bundle bundle) {
            if (super.mo3358a(view, i, bundle)) {
                return true;
            }
            if (this.f4026a.m22129b() || this.f4026a.f4024a.getLayoutManager() == null) {
                return false;
            }
            return this.f4026a.f4024a.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }
    }
}
