package a.r.c;

import a.h.j.w.b;
import a.h.j.w.c;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class w extends a.h.j.a {

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f1356d;

    /* renamed from: e  reason: collision with root package name */
    public final a f1357e;

    /* loaded from: classes.dex */
    public static class a extends a.h.j.a {

        /* renamed from: d  reason: collision with root package name */
        public final w f1358d;

        /* renamed from: e  reason: collision with root package name */
        public Map<View, a.h.j.a> f1359e = new WeakHashMap();

        public a(w wVar) {
            this.f1358d = wVar;
        }

        @Override // a.h.j.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            a.h.j.a aVar = this.f1359e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : this.f892a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // a.h.j.a
        public c b(View view) {
            a.h.j.a aVar = this.f1359e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // a.h.j.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            a.h.j.a aVar = this.f1359e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // a.h.j.a
        public void d(View view, b bVar) {
            if (!this.f1358d.j() && this.f1358d.f1356d.getLayoutManager() != null) {
                this.f1358d.f1356d.getLayoutManager().k0(view, bVar);
                a.h.j.a aVar = this.f1359e.get(view);
                if (aVar != null) {
                    aVar.d(view, bVar);
                    return;
                }
            }
            this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
        }

        @Override // a.h.j.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            a.h.j.a aVar = this.f1359e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                this.f892a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // a.h.j.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            a.h.j.a aVar = this.f1359e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : this.f892a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // a.h.j.a
        public boolean g(View view, int i, Bundle bundle) {
            if (this.f1358d.j() || this.f1358d.f1356d.getLayoutManager() == null) {
                return super.g(view, i, bundle);
            }
            a.h.j.a aVar = this.f1359e.get(view);
            if (aVar != null) {
                if (aVar.g(view, i, bundle)) {
                    return true;
                }
            } else if (super.g(view, i, bundle)) {
                return true;
            }
            RecyclerView.l layoutManager = this.f1358d.f1356d.getLayoutManager();
            RecyclerView.r rVar = layoutManager.f1846b.f1827c;
            return layoutManager.C0();
        }

        @Override // a.h.j.a
        public void h(View view, int i) {
            a.h.j.a aVar = this.f1359e.get(view);
            if (aVar != null) {
                aVar.h(view, i);
            } else {
                this.f892a.sendAccessibilityEvent(view, i);
            }
        }

        @Override // a.h.j.a
        public void i(View view, AccessibilityEvent accessibilityEvent) {
            a.h.j.a aVar = this.f1359e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                this.f892a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public w(RecyclerView recyclerView) {
        this.f1356d = recyclerView;
        a aVar = this.f1357e;
        this.f1357e = aVar == null ? new a(this) : aVar;
    }

    @Override // a.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !j()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().i0(accessibilityEvent);
            }
        }
    }

    @Override // a.h.j.a
    public void d(View view, b bVar) {
        this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
        if (!j() && this.f1356d.getLayoutManager() != null) {
            RecyclerView.l layoutManager = this.f1356d.getLayoutManager();
            RecyclerView recyclerView = layoutManager.f1846b;
            RecyclerView.r rVar = recyclerView.f1827c;
            RecyclerView.w wVar = recyclerView.f0;
            if (recyclerView.canScrollVertically(-1) || layoutManager.f1846b.canScrollHorizontally(-1)) {
                bVar.f935a.addAction(8192);
                bVar.f935a.setScrollable(true);
            }
            if (layoutManager.f1846b.canScrollVertically(1) || layoutManager.f1846b.canScrollHorizontally(1)) {
                bVar.f935a.addAction(4096);
                bVar.f935a.setScrollable(true);
            }
            bVar.n(b.C0017b.a(layoutManager.S(rVar, wVar), layoutManager.A(rVar, wVar), layoutManager.W(), layoutManager.T()));
        }
    }

    @Override // a.h.j.a
    public boolean g(View view, int i, Bundle bundle) {
        if (super.g(view, i, bundle)) {
            return true;
        }
        if (j() || this.f1356d.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.l layoutManager = this.f1356d.getLayoutManager();
        RecyclerView.r rVar = layoutManager.f1846b.f1827c;
        return layoutManager.B0(i);
    }

    public boolean j() {
        return this.f1356d.M();
    }
}
