package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.Preconditions;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StableIdStorage;
import androidx.recyclerview.widget.ViewTypeStorage;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.w */
/* loaded from: classes.dex */
public class NestedAdapterWrapper {

    /* renamed from: a */
    public final RecyclerView.Adapter<RecyclerView.AbstractC0959t> f8083a;

    /* renamed from: b */
    final AbstractC1051a f8084b;

    /* renamed from: c */
    int f8085c;
    @NonNull

    /* renamed from: d */
    private final ViewTypeStorage.AbstractC0990c f8086d;
    @NonNull

    /* renamed from: e */
    private final StableIdStorage.AbstractC0980d f8087e;

    /* renamed from: f */
    private RecyclerView.AbstractC0934b f8088f = new RecyclerView.AbstractC0934b() { // from class: androidx.recyclerview.widget.w.1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onChanged() {
            NestedAdapterWrapper wVar = NestedAdapterWrapper.this;
            wVar.f8085c = wVar.f8083a.getItemCount();
            NestedAdapterWrapper.this.f8084b.mo36035a(NestedAdapterWrapper.this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeChanged(int i, int i2) {
            NestedAdapterWrapper.this.f8084b.mo36033a(NestedAdapterWrapper.this, i, i2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            NestedAdapterWrapper.this.f8084b.mo36033a(NestedAdapterWrapper.this, i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeInserted(int i, int i2) {
            NestedAdapterWrapper.this.f8085c += i2;
            NestedAdapterWrapper.this.f8084b.mo36031b(NestedAdapterWrapper.this, i, i2);
            if (NestedAdapterWrapper.this.f8085c > 0 && NestedAdapterWrapper.this.f8083a.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                NestedAdapterWrapper.this.f8084b.mo36032b(NestedAdapterWrapper.this);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeRemoved(int i, int i2) {
            NestedAdapterWrapper.this.f8085c -= i2;
            NestedAdapterWrapper.this.f8084b.mo36030c(NestedAdapterWrapper.this, i, i2);
            if (NestedAdapterWrapper.this.f8085c < 1 && NestedAdapterWrapper.this.f8083a.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                NestedAdapterWrapper.this.f8084b.mo36032b(NestedAdapterWrapper.this);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeMoved(int i, int i2, int i3) {
            boolean z = true;
            if (i3 != 1) {
                z = false;
            }
            Preconditions.m39336a(z, (Object) "moving more than 1 item is not supported in RecyclerView");
            NestedAdapterWrapper.this.f8084b.mo36029d(NestedAdapterWrapper.this, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onStateRestorationPolicyChanged() {
            NestedAdapterWrapper.this.f8084b.mo36032b(NestedAdapterWrapper.this);
        }
    };

    /* compiled from: NestedAdapterWrapper.java */
    /* renamed from: androidx.recyclerview.widget.w$a */
    /* loaded from: classes.dex */
    interface AbstractC1051a {
        /* renamed from: a */
        void mo36035a(@NonNull NestedAdapterWrapper wVar);

        /* renamed from: a */
        void mo36034a(@NonNull NestedAdapterWrapper wVar, int i, int i2);

        /* renamed from: a */
        void mo36033a(@NonNull NestedAdapterWrapper wVar, int i, int i2, @Nullable Object obj);

        /* renamed from: b */
        void mo36032b(NestedAdapterWrapper wVar);

        /* renamed from: b */
        void mo36031b(@NonNull NestedAdapterWrapper wVar, int i, int i2);

        /* renamed from: c */
        void mo36030c(@NonNull NestedAdapterWrapper wVar, int i, int i2);

        /* renamed from: d */
        void mo36029d(@NonNull NestedAdapterWrapper wVar, int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NestedAdapterWrapper(RecyclerView.Adapter<RecyclerView.AbstractC0959t> adapter, AbstractC1051a aVar, ViewTypeStorage akVar, StableIdStorage.AbstractC0980d dVar) {
        this.f8083a = adapter;
        this.f8084b = aVar;
        this.f8086d = akVar.mo36343a(this);
        this.f8087e = dVar;
        this.f8085c = this.f8083a.getItemCount();
        this.f8083a.registerAdapterDataObserver(this.f8088f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36041a() {
        this.f8083a.unregisterAdapterDataObserver(this.f8088f);
        this.f8086d.mo36341a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m36037b() {
        return this.f8085c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m36040a(int i) {
        return this.f8086d.mo36340a(this.f8083a.getItemViewType(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RecyclerView.AbstractC0959t m36039a(ViewGroup viewGroup, int i) {
        return this.f8083a.onCreateViewHolder(viewGroup, this.f8086d.mo36339b(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36038a(RecyclerView.AbstractC0959t tVar, int i) {
        this.f8083a.bindViewHolder(tVar, i);
    }

    /* renamed from: b */
    public long m36036b(int i) {
        return this.f8087e.mo36379a(this.f8083a.getItemId(i));
    }
}
