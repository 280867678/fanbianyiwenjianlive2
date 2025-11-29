package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.k0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NestedAdapterWrapper.java */
/* loaded from: classes.dex */
public class w {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final k0.c f1779a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final g0.d f1780b;

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView.Adapter<RecyclerView.a0> f1781c;

    /* renamed from: d  reason: collision with root package name */
    final b f1782d;
    int e;
    private RecyclerView.i f = new a();

    /* compiled from: NestedAdapterWrapper.java */
    /* loaded from: classes.dex */
    class a extends RecyclerView.i {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            w wVar = w.this;
            wVar.e = wVar.f1781c.getItemCount();
            w wVar2 = w.this;
            wVar2.f1782d.b(wVar2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int i, int i2) {
            w wVar = w.this;
            wVar.f1782d.a(wVar, i, i2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeInserted(int i, int i2) {
            w wVar = w.this;
            wVar.e += i2;
            wVar.f1782d.b(wVar, i, i2);
            w wVar2 = w.this;
            if (wVar2.e > 0 && wVar2.f1781c.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                w wVar3 = w.this;
                wVar3.f1782d.a(wVar3);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeMoved(int i, int i2, int i3) {
            boolean z = true;
            if (i3 != 1) {
                z = false;
            }
            i.a(z, (Object) "moving more than 1 item is not supported in RecyclerView");
            w wVar = w.this;
            wVar.f1782d.c(wVar, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeRemoved(int i, int i2) {
            w wVar = w.this;
            wVar.e -= i2;
            wVar.f1782d.d(wVar, i, i2);
            w wVar2 = w.this;
            if (wVar2.e < 1 && wVar2.f1781c.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                w wVar3 = w.this;
                wVar3.f1782d.a(wVar3);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onStateRestorationPolicyChanged() {
            w wVar = w.this;
            wVar.f1782d.a(wVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            w wVar = w.this;
            wVar.f1782d.a(wVar, i, i2, obj);
        }
    }

    /* compiled from: NestedAdapterWrapper.java */
    /* loaded from: classes.dex */
    interface b {
        void a(w wVar);

        void a(@NonNull w wVar, int i, int i2);

        void a(@NonNull w wVar, int i, int i2, @Nullable Object obj);

        void b(@NonNull w wVar);

        void b(@NonNull w wVar, int i, int i2);

        void c(@NonNull w wVar, int i, int i2);

        void d(@NonNull w wVar, int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(RecyclerView.Adapter<RecyclerView.a0> adapter, b bVar, k0 k0Var, g0.d dVar) {
        this.f1781c = adapter;
        this.f1782d = bVar;
        this.f1779a = k0Var.a(this);
        this.f1780b = dVar;
        this.e = this.f1781c.getItemCount();
        this.f1781c.registerAdapterDataObserver(this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f1781c.unregisterAdapterDataObserver(this.f);
        this.f1779a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i) {
        return this.f1779a.b(this.f1781c.getItemViewType(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.a0 a(ViewGroup viewGroup, int i) {
        return this.f1781c.onCreateViewHolder(viewGroup, this.f1779a.a(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.a0 a0Var, int i) {
        this.f1781c.bindViewHolder(a0Var, i);
    }

    public long a(int i) {
        return this.f1780b.a(this.f1781c.getItemId(i));
    }
}
