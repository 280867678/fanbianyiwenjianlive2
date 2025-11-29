package androidx.recyclerview.widget;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.Preconditions;
import androidx.recyclerview.widget.MergeAdapter;
import androidx.recyclerview.widget.NestedAdapterWrapper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StableIdStorage;
import androidx.recyclerview.widget.ViewTypeStorage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
public class MergeAdapterController implements NestedAdapterWrapper.AbstractC1051a {

    /* renamed from: a */
    private final MergeAdapter f8041a;

    /* renamed from: b */
    private final ViewTypeStorage f8042b;

    /* renamed from: c */
    private List<WeakReference<RecyclerView>> f8043c = new ArrayList();

    /* renamed from: d */
    private final IdentityHashMap<RecyclerView.AbstractC0959t, NestedAdapterWrapper> f8044d = new IdentityHashMap<>();

    /* renamed from: e */
    private List<NestedAdapterWrapper> f8045e = new ArrayList();

    /* renamed from: f */
    private C1043a f8046f = new C1043a();
    @NonNull

    /* renamed from: g */
    private final MergeAdapter.Config.StableIdMode f8047g;

    /* renamed from: h */
    private final StableIdStorage f8048h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MergeAdapterController(MergeAdapter mergeAdapter, MergeAdapter.Config config) {
        this.f8041a = mergeAdapter;
        if (config.f7423a) {
            this.f8042b = new ViewTypeStorage.C0986a();
        } else {
            this.f8042b = new ViewTypeStorage.C0988b();
        }
        this.f8047g = config.f7424b;
        if (config.f7424b == MergeAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            this.f8048h = new StableIdStorage.C0976b();
        } else if (config.f7424b == MergeAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            this.f8048h = new StableIdStorage.C0974a();
        } else if (config.f7424b == MergeAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            this.f8048h = new StableIdStorage.C0978c();
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
    }

    @Nullable
    /* renamed from: c */
    private NestedAdapterWrapper m36073c(RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter) {
        int d = m36068d(adapter);
        if (d == -1) {
            return null;
        }
        return this.f8045e.get(d);
    }

    /* renamed from: d */
    private int m36068d(RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter) {
        int size = this.f8045e.size();
        for (int i = 0; i < size; i++) {
            if (this.f8045e.get(i).f8083a == adapter) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36086a(RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter) {
        return m36088a(this.f8045e.size(), adapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36088a(int i, RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter) {
        if (i < 0 || i > this.f8045e.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.f8045e.size() + ". Given:" + i);
        }
        if (m36069d()) {
            Preconditions.m39336a(adapter.hasStableIds(), (Object) "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else if (adapter.hasStableIds()) {
            Log.w("MergeAdapter", "Stable ids in the adapter will be ignored as the MergeAdapter is configured not to have stable ids");
        }
        if (m36073c(adapter) != null) {
            return false;
        }
        NestedAdapterWrapper wVar = new NestedAdapterWrapper(adapter, this, this.f8042b, this.f8048h.mo36380a());
        this.f8045e.add(i, wVar);
        for (WeakReference<RecyclerView> weakReference : this.f8043c) {
            RecyclerView recyclerView = weakReference.get();
            if (recyclerView != null) {
                adapter.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (wVar.m36037b() > 0) {
            this.f8041a.notifyItemRangeInserted(m36070c(wVar), wVar.m36037b());
        }
        m36066e();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m36078b(RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter) {
        int d = m36068d(adapter);
        if (d == -1) {
            return false;
        }
        NestedAdapterWrapper wVar = this.f8045e.get(d);
        int c = m36070c(wVar);
        this.f8045e.remove(d);
        this.f8041a.notifyItemRangeRemoved(c, wVar.m36037b());
        for (WeakReference<RecyclerView> weakReference : this.f8043c) {
            RecyclerView recyclerView = weakReference.get();
            if (recyclerView != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }
        wVar.m36041a();
        m36066e();
        return true;
    }

    /* renamed from: c */
    private int m36070c(NestedAdapterWrapper wVar) {
        NestedAdapterWrapper next;
        Iterator<NestedAdapterWrapper> it = this.f8045e.iterator();
        int i = 0;
        while (it.hasNext() && (next = it.next()) != wVar) {
            i += next.m36037b();
        }
        return i;
    }

    /* renamed from: a */
    public long m36089a(int i) {
        C1043a c = m36074c(i);
        long b = c.f8049a.m36036b(c.f8050b);
        m36081a(c);
        return b;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: a */
    public void mo36035a(@NonNull NestedAdapterWrapper wVar) {
        this.f8041a.notifyDataSetChanged();
        m36066e();
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: a */
    public void mo36034a(@NonNull NestedAdapterWrapper wVar, int i, int i2) {
        this.f8041a.notifyItemRangeChanged(i + m36070c(wVar), i2);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: a */
    public void mo36033a(@NonNull NestedAdapterWrapper wVar, int i, int i2, @Nullable Object obj) {
        this.f8041a.notifyItemRangeChanged(i + m36070c(wVar), i2, obj);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: b */
    public void mo36031b(@NonNull NestedAdapterWrapper wVar, int i, int i2) {
        this.f8041a.notifyItemRangeInserted(i + m36070c(wVar), i2);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: c */
    public void mo36030c(@NonNull NestedAdapterWrapper wVar, int i, int i2) {
        this.f8041a.notifyItemRangeRemoved(i + m36070c(wVar), i2);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: d */
    public void mo36029d(@NonNull NestedAdapterWrapper wVar, int i, int i2) {
        int c = m36070c(wVar);
        this.f8041a.notifyItemMoved(i + c, i2 + c);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.AbstractC1051a
    /* renamed from: b */
    public void mo36032b(NestedAdapterWrapper wVar) {
        m36066e();
    }

    /* renamed from: e */
    private void m36066e() {
        RecyclerView.Adapter.StateRestorationPolicy f = m36064f();
        if (f != this.f8041a.getStateRestorationPolicy()) {
            this.f8041a.m36762a(f);
        }
    }

    /* renamed from: f */
    private RecyclerView.Adapter.StateRestorationPolicy m36064f() {
        for (NestedAdapterWrapper wVar : this.f8045e) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = wVar.f8083a.getStateRestorationPolicy();
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT) {
                return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            }
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && wVar.m36037b() == 0) {
                return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    /* renamed from: a */
    public int m36090a() {
        int i = 0;
        for (NestedAdapterWrapper wVar : this.f8045e) {
            i += wVar.m36037b();
        }
        return i;
    }

    /* renamed from: b */
    public int m36079b(int i) {
        C1043a c = m36074c(i);
        int a = c.f8049a.m36040a(c.f8050b);
        m36081a(c);
        return a;
    }

    /* renamed from: a */
    public RecyclerView.AbstractC0959t m36087a(ViewGroup viewGroup, int i) {
        return this.f8042b.mo36344a(i).m36039a(viewGroup, i);
    }

    @NonNull
    /* renamed from: c */
    private C1043a m36074c(int i) {
        C1043a aVar;
        if (this.f8046f.f8051c) {
            aVar = new C1043a();
        } else {
            aVar = this.f8046f;
            aVar.f8051c = true;
        }
        Iterator<NestedAdapterWrapper> it = this.f8045e.iterator();
        int i2 = i;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NestedAdapterWrapper next = it.next();
            if (next.m36037b() > i2) {
                aVar.f8049a = next;
                aVar.f8050b = i2;
                break;
            }
            i2 -= next.m36037b();
        }
        if (aVar.f8049a != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i);
    }

    /* renamed from: a */
    private void m36081a(C1043a aVar) {
        aVar.f8051c = false;
        aVar.f8049a = null;
        aVar.f8050b = -1;
        this.f8046f = aVar;
    }

    /* renamed from: a */
    public void m36083a(RecyclerView.AbstractC0959t tVar, int i) {
        C1043a c = m36074c(i);
        this.f8044d.put(tVar, c.f8049a);
        c.f8049a.m36038a(tVar, c.f8050b);
        m36081a(c);
    }

    /* renamed from: b */
    public boolean m36080b() {
        for (NestedAdapterWrapper wVar : this.f8045e) {
            if (!wVar.f8083a.canRestoreState()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m36084a(RecyclerView.AbstractC0959t tVar) {
        m36063f(tVar).f8083a.onViewAttachedToWindow(tVar);
    }

    /* renamed from: b */
    public void m36077b(RecyclerView.AbstractC0959t tVar) {
        m36063f(tVar).f8083a.onViewDetachedFromWindow(tVar);
    }

    /* renamed from: c */
    public void m36072c(RecyclerView.AbstractC0959t tVar) {
        NestedAdapterWrapper remove = this.f8044d.remove(tVar);
        if (remove != null) {
            remove.f8083a.onViewRecycled(tVar);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + tVar + ", seems like it is not bound by this adapter: " + this);
    }

    /* renamed from: d */
    public boolean m36067d(RecyclerView.AbstractC0959t tVar) {
        NestedAdapterWrapper remove = this.f8044d.remove(tVar);
        if (remove != null) {
            return remove.f8083a.onFailedToRecycleView(tVar);
        }
        throw new IllegalStateException("Cannot find wrapper for " + tVar + ", seems like it is not bound by this adapter: " + this);
    }

    @NonNull
    /* renamed from: f */
    private NestedAdapterWrapper m36063f(RecyclerView.AbstractC0959t tVar) {
        NestedAdapterWrapper wVar = this.f8044d.get(tVar);
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("Cannot find wrapper for " + tVar + ", seems like it is not bound by this adapter: " + this);
    }

    /* renamed from: c */
    private boolean m36071c(RecyclerView recyclerView) {
        for (WeakReference<RecyclerView> weakReference : this.f8043c) {
            if (weakReference.get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m36082a(RecyclerView recyclerView) {
        if (!m36071c(recyclerView)) {
            this.f8043c.add(new WeakReference<>(recyclerView));
            for (NestedAdapterWrapper wVar : this.f8045e) {
                wVar.f8083a.onAttachedToRecyclerView(recyclerView);
            }
        }
    }

    /* renamed from: b */
    public void m36076b(RecyclerView recyclerView) {
        int size = this.f8043c.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference<RecyclerView> weakReference = this.f8043c.get(size);
            if (weakReference.get() == null) {
                this.f8043c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.f8043c.remove(size);
                break;
            }
            size--;
        }
        for (NestedAdapterWrapper wVar : this.f8045e) {
            wVar.f8083a.onDetachedFromRecyclerView(recyclerView);
        }
    }

    /* renamed from: a */
    public int m36085a(RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter, RecyclerView.AbstractC0959t tVar, int i) {
        NestedAdapterWrapper wVar = this.f8044d.get(tVar);
        if (wVar == null) {
            return -1;
        }
        int c = i - m36070c(wVar);
        if (c >= 0 && c < wVar.f8083a.getItemCount()) {
            return wVar.f8083a.findRelativeAdapterPositionIn(adapter, tVar, c);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + c + " which is out of bounds for the adapter with size " + wVar.m36037b() + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + tVar + "adapter:" + adapter);
    }

    @Nullable
    /* renamed from: e */
    public RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> m36065e(RecyclerView.AbstractC0959t tVar) {
        NestedAdapterWrapper wVar = this.f8044d.get(tVar);
        if (wVar == null) {
            return null;
        }
        return wVar.f8083a;
    }

    /* renamed from: c */
    public List<RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>> m36075c() {
        if (this.f8045e.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.f8045e.size());
        for (NestedAdapterWrapper wVar : this.f8045e) {
            arrayList.add(wVar.f8083a);
        }
        return arrayList;
    }

    /* renamed from: d */
    public boolean m36069d() {
        return this.f8047g != MergeAdapter.Config.StableIdMode.NO_STABLE_IDS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MergeAdapterController.java */
    /* renamed from: androidx.recyclerview.widget.u$a */
    /* loaded from: classes.dex */
    public static class C1043a {

        /* renamed from: a */
        NestedAdapterWrapper f8049a;

        /* renamed from: b */
        int f8050b;

        /* renamed from: c */
        boolean f8051c;

        C1043a() {
        }
    }
}
