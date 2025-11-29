package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC0832u;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class ListAdapter<T, VH extends RecyclerView.AbstractC0832u> extends RecyclerView.AbstractC0805a<VH> {

    /* renamed from: a */
    private final AsyncListDiffer<T> f6764a;

    protected ListAdapter(@NonNull DiffUtil.AbstractC0875c<T> cVar) {
        this.f6764a = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), new AsyncDifferConfig.C0851a(cVar).m32270a());
    }

    protected ListAdapter(@NonNull AsyncDifferConfig<T> cVar) {
        this.f6764a = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), cVar);
    }

    /* renamed from: a */
    public void m32018a(@Nullable List<T> list) {
        this.f6764a.m32266a(list);
    }

    /* renamed from: a */
    protected T m32019a(int i) {
        return this.f6764a.m32267a().get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return this.f6764a.m32267a().size();
    }
}
