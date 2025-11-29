package tencent.p180f1;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p489p0.AccessibilityNodeProviderCompat;

/* renamed from: tencent.f1.r */
/* loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* renamed from: d */
    public final RecyclerView f8722d;

    /* renamed from: e */
    public final C1821a f8723e;

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* renamed from: tencent.f1.r$a */
    /* loaded from: classes.dex */
    public static class C1821a extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final RecyclerViewAccessibilityDelegate f8724d;

        /* renamed from: e */
        public Map<View, AccessibilityDelegateCompat> f8725e = new WeakHashMap();

        public C1821a(RecyclerViewAccessibilityDelegate rVar) {
            this.f8724d = rVar;
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo6606a(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                return aVar.mo6606a(view, accessibilityEvent);
            }
            return this.f15228a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: b */
        public AccessibilityNodeProviderCompat mo3217b(View view) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                return aVar.mo3217b(view);
            }
            return super.mo3217b(view);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                aVar.mo3216c(view, accessibilityEvent);
            } else {
                this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            if (this.f8724d.m8773j() || this.f8724d.f8722d.getLayoutManager() == null) {
                this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
                return;
            }
            this.f8724d.f8722d.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, bVar);
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                aVar.mo557d(view, bVar);
            } else {
                this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: e */
        public void mo1820e(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                aVar.mo1820e(view, accessibilityEvent);
            } else {
                this.f15228a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: f */
        public boolean mo6605f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(viewGroup);
            if (aVar != null) {
                return aVar.mo6605f(viewGroup, view, accessibilityEvent);
            }
            return this.f15228a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: g */
        public boolean mo6604g(View view, int i, Bundle bundle) {
            if (this.f8724d.m8773j() || this.f8724d.f8722d.getLayoutManager() == null) {
                return super.mo6604g(view, i, bundle);
            }
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                if (aVar.mo6604g(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo6604g(view, i, bundle)) {
                return true;
            }
            return this.f8724d.f8722d.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: h */
        public void mo6603h(View view, int i) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                aVar.mo6603h(view, i);
            } else {
                this.f15228a.sendAccessibilityEvent(view, i);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: i */
        public void mo6602i(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat aVar = this.f8725e.get(view);
            if (aVar != null) {
                aVar.mo6602i(view, accessibilityEvent);
            } else {
                this.f15228a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        this.f8722d = recyclerView;
        C1821a aVar = this.f8723e;
        if (aVar != null) {
            this.f8723e = aVar;
        } else {
            this.f8723e = new C1821a(this);
        }
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: c */
    public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
        this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !m8773j()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
        if (!m8773j() && this.f8722d.getLayoutManager() != null) {
            this.f8722d.getLayoutManager().onInitializeAccessibilityNodeInfo(bVar);
        }
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: g */
    public boolean mo6604g(View view, int i, Bundle bundle) {
        if (super.mo6604g(view, i, bundle)) {
            return true;
        }
        if (m8773j() || this.f8722d.getLayoutManager() == null) {
            return false;
        }
        return this.f8722d.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    /* renamed from: j */
    public boolean m8773j() {
        return this.f8722d.hasPendingAdapterUpdates();
    }
}
