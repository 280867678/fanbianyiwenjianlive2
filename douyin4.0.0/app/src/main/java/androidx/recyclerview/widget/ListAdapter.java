package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC0959t;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class ListAdapter<T, VH extends RecyclerView.AbstractC0959t> extends RecyclerView.Adapter<VH> {

    /* renamed from: a */
    final AsyncListDiffer<T> f8038a;

    /* renamed from: b */
    private final AsyncListDiffer.AbstractC0995a<T> f8039b = new AsyncListDiffer.AbstractC0995a<T>() { // from class: androidx.recyclerview.widget.s.1
        @Override // androidx.recyclerview.widget.AsyncListDiffer.AbstractC0995a
        /* renamed from: a */
        public void mo36091a(@NonNull List<T> list, @NonNull List<T> list2) {
            ListAdapter.this.m36092a(list, list2);
        }
    };

    /* renamed from: a */
    public void m36092a(@NonNull List<T> list, @NonNull List<T> list2) {
    }

    protected ListAdapter(@NonNull DiffUtil.AbstractC1018e<T> eVar) {
        this.f8038a = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), new AsyncDifferConfig.C0991a(eVar).m36335a());
        this.f8038a.m36331a(this.f8039b);
    }

    protected ListAdapter(@NonNull AsyncDifferConfig<T> cVar) {
        this.f8038a = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), cVar);
        this.f8038a.m36331a(this.f8039b);
    }

    /* renamed from: a */
    public void m36094a(@Nullable List<T> list) {
        this.f8038a.m36330a(list);
    }

    /* renamed from: a */
    public void m36093a(@Nullable List<T> list, @Nullable Runnable runnable) {
        this.f8038a.m36328a(list, runnable);
    }

    /* renamed from: a */
    protected T m36095a(int i) {
        return this.f8038a.m36332a().get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f8038a.m36332a().size();
    }

    @NonNull
    /* renamed from: a */
    public List<T> m36096a() {
        return this.f8038a.m36332a();
    }
}
