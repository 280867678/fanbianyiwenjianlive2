package androidx.recyclerview.widget;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.i;
import androidx.recyclerview.widget.MergeAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MergeAdapterController.java */
/* loaded from: classes.dex */
public class u implements w.b {

    /* renamed from: a  reason: collision with root package name */
    private final MergeAdapter f1759a;

    /* renamed from: b  reason: collision with root package name */
    private final k0 f1760b;

    /* renamed from: c  reason: collision with root package name */
    private List<WeakReference<RecyclerView>> f1761c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final IdentityHashMap<RecyclerView.a0, w> f1762d = new IdentityHashMap<>();
    private List<w> e = new ArrayList();
    private a f = new a();
    @NonNull
    private final MergeAdapter.Config.StableIdMode g;
    private final g0 h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MergeAdapterController.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        w f1763a;

        /* renamed from: b  reason: collision with root package name */
        int f1764b;

        /* renamed from: c  reason: collision with root package name */
        boolean f1765c;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(MergeAdapter mergeAdapter, MergeAdapter.Config config) {
        this.f1759a = mergeAdapter;
        if (config.f1537a) {
            this.f1760b = new k0.a();
        } else {
            this.f1760b = new k0.b();
        }
        MergeAdapter.Config.StableIdMode stableIdMode = config.f1538b;
        this.g = stableIdMode;
        if (stableIdMode == MergeAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            this.h = new g0.b();
        } else if (stableIdMode == MergeAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            this.h = new g0.a();
        } else if (stableIdMode == MergeAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            this.h = new g0.c();
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
    }

    @Nullable
    private w c(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int d2 = d(adapter);
        if (d2 == -1) {
            return null;
        }
        return this.e.get(d2);
    }

    private int d(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            if (this.e.get(i).f1781c == adapter) {
                return i;
            }
        }
        return -1;
    }

    private void e() {
        RecyclerView.Adapter.StateRestorationPolicy f = f();
        if (f != this.f1759a.getStateRestorationPolicy()) {
            this.f1759a.a(f);
        }
    }

    private RecyclerView.Adapter.StateRestorationPolicy f() {
        for (w wVar : this.e) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = wVar.f1781c.getStateRestorationPolicy();
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy2 = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == stateRestorationPolicy2) {
                return stateRestorationPolicy2;
            }
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && wVar.b() == 0) {
                return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        return a(this.e.size(), adapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int d2 = d(adapter);
        if (d2 == -1) {
            return false;
        }
        w wVar = this.e.get(d2);
        int c2 = c(wVar);
        this.e.remove(d2);
        this.f1759a.notifyItemRangeRemoved(c2, wVar.b());
        for (WeakReference<RecyclerView> weakReference : this.f1761c) {
            RecyclerView recyclerView = weakReference.get();
            if (recyclerView != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }
        wVar.a();
        e();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i, RecyclerView.Adapter<RecyclerView.a0> adapter) {
        if (i < 0 || i > this.e.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.e.size() + ". Given:" + i);
        }
        if (d()) {
            i.a(adapter.hasStableIds(), (Object) "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else if (adapter.hasStableIds()) {
            Log.w("MergeAdapter", "Stable ids in the adapter will be ignored as the MergeAdapter is configured not to have stable ids");
        }
        if (c(adapter) != null) {
            return false;
        }
        w wVar = new w(adapter, this, this.f1760b, this.h.a());
        this.e.add(i, wVar);
        for (WeakReference<RecyclerView> weakReference : this.f1761c) {
            RecyclerView recyclerView = weakReference.get();
            if (recyclerView != null) {
                adapter.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (wVar.b() > 0) {
            this.f1759a.notifyItemRangeInserted(c(wVar), wVar.b());
        }
        e();
        return true;
    }

    private int c(w wVar) {
        w next;
        Iterator<w> it = this.e.iterator();
        int i = 0;
        while (it.hasNext() && (next = it.next()) != wVar) {
            i += next.b();
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.w.b
    public void d(@NonNull w wVar, int i, int i2) {
        this.f1759a.notifyItemRangeRemoved(i + c(wVar), i2);
    }

    public void e(RecyclerView.a0 a0Var) {
        w remove = this.f1762d.remove(a0Var);
        if (remove != null) {
            remove.f1781c.onViewRecycled(a0Var);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    @Override // androidx.recyclerview.widget.w.b
    public void c(@NonNull w wVar, int i, int i2) {
        int c2 = c(wVar);
        this.f1759a.notifyItemMoved(i + c2, i2 + c2);
    }

    public void d(RecyclerView.a0 a0Var) {
        f(a0Var).f1781c.onViewDetachedFromWindow(a0Var);
    }

    public int c() {
        int i = 0;
        for (w wVar : this.e) {
            i += wVar.b();
        }
        return i;
    }

    public boolean d() {
        return this.g != MergeAdapter.Config.StableIdMode.NO_STABLE_IDS;
    }

    @NonNull
    private w f(RecyclerView.a0 a0Var) {
        w wVar = this.f1762d.get(a0Var);
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    @NonNull
    private a c(int i) {
        a aVar = this.f;
        if (aVar.f1765c) {
            aVar = new a();
        } else {
            aVar.f1765c = true;
        }
        Iterator<w> it = this.e.iterator();
        int i2 = i;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w next = it.next();
            if (next.b() > i2) {
                aVar.f1763a = next;
                aVar.f1764b = i2;
                break;
            }
            i2 -= next.b();
        }
        if (aVar.f1763a != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i);
    }

    @Override // androidx.recyclerview.widget.w.b
    public void b(@NonNull w wVar) {
        this.f1759a.notifyDataSetChanged();
        e();
    }

    @Override // androidx.recyclerview.widget.w.b
    public void b(@NonNull w wVar, int i, int i2) {
        this.f1759a.notifyItemRangeInserted(i + c(wVar), i2);
    }

    public int b(int i) {
        a c2 = c(i);
        int b2 = c2.f1763a.b(c2.f1764b);
        a(c2);
        return b2;
    }

    public boolean b(RecyclerView.a0 a0Var) {
        w remove = this.f1762d.remove(a0Var);
        if (remove != null) {
            return remove.f1781c.onFailedToRecycleView(a0Var);
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    public void c(RecyclerView.a0 a0Var) {
        f(a0Var).f1781c.onViewAttachedToWindow(a0Var);
    }

    private boolean c(RecyclerView recyclerView) {
        for (WeakReference<RecyclerView> weakReference : this.f1761c) {
            if (weakReference.get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    public void b(RecyclerView recyclerView) {
        int size = this.f1761c.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference<RecyclerView> weakReference = this.f1761c.get(size);
            if (weakReference.get() == null) {
                this.f1761c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.f1761c.remove(size);
                break;
            }
            size--;
        }
        for (w wVar : this.e) {
            wVar.f1781c.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public long a(int i) {
        a c2 = c(i);
        long a2 = c2.f1763a.a(c2.f1764b);
        a(c2);
        return a2;
    }

    @Override // androidx.recyclerview.widget.w.b
    public void a(@NonNull w wVar, int i, int i2) {
        this.f1759a.notifyItemRangeChanged(i + c(wVar), i2);
    }

    @Override // androidx.recyclerview.widget.w.b
    public void a(@NonNull w wVar, int i, int i2, @Nullable Object obj) {
        this.f1759a.notifyItemRangeChanged(i + c(wVar), i2, obj);
    }

    @Override // androidx.recyclerview.widget.w.b
    public void a(w wVar) {
        e();
    }

    public List<RecyclerView.Adapter<? extends RecyclerView.a0>> b() {
        if (this.e.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.e.size());
        for (w wVar : this.e) {
            arrayList.add(wVar.f1781c);
        }
        return arrayList;
    }

    public RecyclerView.a0 a(ViewGroup viewGroup, int i) {
        return this.f1760b.a(i).a(viewGroup, i);
    }

    private void a(a aVar) {
        aVar.f1765c = false;
        aVar.f1763a = null;
        aVar.f1764b = -1;
        this.f = aVar;
    }

    public void a(RecyclerView.a0 a0Var, int i) {
        a c2 = c(i);
        this.f1762d.put(a0Var, c2.f1763a);
        c2.f1763a.a(a0Var, c2.f1764b);
        a(c2);
    }

    public boolean a() {
        for (w wVar : this.e) {
            if (!wVar.f1781c.canRestoreState()) {
                return false;
            }
        }
        return true;
    }

    public void a(RecyclerView recyclerView) {
        if (!c(recyclerView)) {
            this.f1761c.add(new WeakReference<>(recyclerView));
            for (w wVar : this.e) {
                wVar.f1781c.onAttachedToRecyclerView(recyclerView);
            }
        }
    }

    public int a(RecyclerView.Adapter<? extends RecyclerView.a0> adapter, RecyclerView.a0 a0Var, int i) {
        w wVar = this.f1762d.get(a0Var);
        if (wVar == null) {
            return -1;
        }
        int c2 = i - c(wVar);
        if (c2 >= 0 && c2 < wVar.f1781c.getItemCount()) {
            return wVar.f1781c.findRelativeAdapterPositionIn(adapter, a0Var, c2);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + c2 + " which is out of bounds for the adapter with size " + wVar.b() + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + a0Var + "adapter:" + adapter);
    }

    @Nullable
    public RecyclerView.Adapter<? extends RecyclerView.a0> a(RecyclerView.a0 a0Var) {
        w wVar = this.f1762d.get(a0Var);
        if (wVar == null) {
            return null;
        }
        return wVar.f1781c;
    }
}
