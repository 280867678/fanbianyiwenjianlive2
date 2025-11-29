package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.i;
import java.util.List;

/* compiled from: ListAdapter.java */
/* loaded from: classes.dex */
public abstract class s<T, VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> {

    /* renamed from: a  reason: collision with root package name */
    final d<T> f1756a;

    /* renamed from: b  reason: collision with root package name */
    private final d.b<T> f1757b = new a();

    /* compiled from: ListAdapter.java */
    /* loaded from: classes.dex */
    class a implements d.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(@NonNull List<T> list, @NonNull List<T> list2) {
            s.this.a(list, list2);
        }
    }

    protected s(@NonNull i.f<T> fVar) {
        this.f1756a = new d<>(new b(this), new c.a(fVar).a());
        this.f1756a.a(this.f1757b);
    }

    public void a(@Nullable List<T> list) {
        this.f1756a.a(list);
    }

    public void a(@NonNull List<T> list, @NonNull List<T> list2) {
    }

    @NonNull
    public List<T> d() {
        return this.f1756a.a();
    }

    protected T getItem(int i) {
        return this.f1756a.a().get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f1756a.a().size();
    }

    public void a(@Nullable List<T> list, @Nullable Runnable runnable) {
        this.f1756a.a(list, runnable);
    }

    protected s(@NonNull c<T> cVar) {
        this.f1756a = new d<>(new b(this), cVar);
        this.f1756a.a(this.f1757b);
    }
}
