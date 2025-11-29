package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* renamed from: d */
    public final RecyclerView f5434d;

    /* renamed from: e */
    public final ItemDelegate f5435e;

    /* loaded from: classes.dex */
    public static class ItemDelegate extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final RecyclerViewAccessibilityDelegate f5436d;

        /* renamed from: e */
        public Map<View, AccessibilityDelegateCompat> f5437e = new WeakHashMap();

        public ItemDelegate(@NonNull RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
            this.f5436d = recyclerViewAccessibilityDelegate;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f5436d.m37190c() || this.f5436d.f5434d.getLayoutManager() == null) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
                return;
            }
            this.f5436d.f5434d.getLayoutManager().m37369a(view, accessibilityNodeInfoCompat);
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo19505a(view, accessibilityNodeInfoCompat);
            } else {
                super.mo19505a(view, accessibilityNodeInfoCompat);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: b */
        public void mo20675b(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo20675b(view, accessibilityEvent);
            } else {
                super.mo20675b(view, accessibilityEvent);
            }
        }

        /* renamed from: c */
        public AccessibilityDelegateCompat m37186c(View view) {
            return this.f5437e.remove(view);
        }

        /* renamed from: d */
        public void m37185d(View view) {
            AccessibilityDelegateCompat b = ViewCompat.m39626b(view);
            if (b != null && b != this) {
                this.f5437e.put(view, b);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo19676c(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo19676c(view, accessibilityEvent);
            } else {
                super.mo19676c(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo37184d(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo37184d(view, accessibilityEvent);
            } else {
                super.mo37184d(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo19877a(View view, int i, Bundle bundle) {
            if (this.f5436d.m37190c() || this.f5436d.f5434d.getLayoutManager() == null) {
                return super.mo19877a(view, i, bundle);
            }
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                if (accessibilityDelegateCompat.mo19877a(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo19877a(view, i, bundle)) {
                return true;
            }
            return this.f5436d.f5434d.getLayoutManager().m37373a(view, i, bundle);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo37188a(@NonNull View view, int i) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo37188a(view, i);
            } else {
                super.mo37188a(view, i);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo37187a(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                return accessibilityDelegateCompat.mo37187a(view, accessibilityEvent);
            }
            return super.mo37187a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo36773a(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(viewGroup);
            if (accessibilityDelegateCompat != null) {
                return accessibilityDelegateCompat.mo36773a(viewGroup, view, accessibilityEvent);
            }
            return super.mo36773a(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        @Nullable
        /* renamed from: a */
        public AccessibilityNodeProviderCompat mo37189a(@NonNull View view) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.f5437e.get(view);
            if (accessibilityDelegateCompat != null) {
                return accessibilityDelegateCompat.mo37189a(view);
            }
            return super.mo37189a(view);
        }
    }

    public RecyclerViewAccessibilityDelegate(@NonNull RecyclerView recyclerView) {
        this.f5434d = recyclerView;
        AccessibilityDelegateCompat b = m37191b();
        if (b == null || !(b instanceof ItemDelegate)) {
            this.f5435e = new ItemDelegate(this);
        } else {
            this.f5435e = (ItemDelegate) b;
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public boolean mo19877a(View view, int i, Bundle bundle) {
        if (super.mo19877a(view, i, bundle)) {
            return true;
        }
        if (m37190c() || this.f5434d.getLayoutManager() == null) {
            return false;
        }
        return this.f5434d.getLayoutManager().m37383a(i, bundle);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: b */
    public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
        super.mo20675b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !m37190c()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().mo37116a(accessibilityEvent);
            }
        }
    }

    /* renamed from: c */
    public boolean m37190c() {
        return this.f5434d.m37470p();
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo19505a(view, accessibilityNodeInfoCompat);
        if (!m37190c() && this.f5434d.getLayoutManager() != null) {
            this.f5434d.getLayoutManager().m37365a(accessibilityNodeInfoCompat);
        }
    }

    @NonNull
    /* renamed from: b */
    public AccessibilityDelegateCompat m37191b() {
        return this.f5435e;
    }
}
