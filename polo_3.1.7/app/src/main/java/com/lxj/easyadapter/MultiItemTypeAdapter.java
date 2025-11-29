package com.lxj.easyadapter;

import android.content.Context;
import android.support.v4.util.SparseArrayCompat;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.easyadapter.ViewHolder;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

/* compiled from: MultiItemTypeAdapter.kt */
/* loaded from: classes.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArrayCompat<View> f2820a = new SparseArrayCompat<>();

    /* renamed from: b  reason: collision with root package name */
    public final SparseArrayCompat<View> f2821b = new SparseArrayCompat<>();

    /* renamed from: c  reason: collision with root package name */
    public e.q.a.b<T> f2822c = new e.q.a.b<>();

    /* renamed from: d  reason: collision with root package name */
    public b f2823d;

    /* renamed from: e  reason: collision with root package name */
    public List<? extends T> f2824e;

    /* compiled from: MultiItemTypeAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(g.i.b.b bVar) {
            this();
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* loaded from: classes.dex */
    public interface b {
        void a(View view, RecyclerView.ViewHolder viewHolder, int i2);

        boolean b(View view, RecyclerView.ViewHolder viewHolder, int i2);
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* loaded from: classes.dex */
    public static class c implements b {
        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.b
        public boolean b(View view, RecyclerView.ViewHolder viewHolder, int i2) {
            g.i.b.d.b(view, "view");
            g.i.b.d.b(viewHolder, "holder");
            return false;
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* loaded from: classes.dex */
    public static final class d implements View.OnClickListener {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ViewHolder f2826c;

        public d(ViewHolder viewHolder) {
            this.f2826c = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MultiItemTypeAdapter.this.c() != null) {
                int adapterPosition = this.f2826c.getAdapterPosition() - MultiItemTypeAdapter.this.b();
                b c2 = MultiItemTypeAdapter.this.c();
                if (c2 != null) {
                    g.i.b.d.a((Object) view, "v");
                    c2.a(view, this.f2826c, adapterPosition);
                    return;
                }
                g.i.b.d.a();
                throw null;
            }
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* loaded from: classes.dex */
    public static final class e implements View.OnLongClickListener {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ViewHolder f2828c;

        public e(ViewHolder viewHolder) {
            this.f2828c = viewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (MultiItemTypeAdapter.this.c() == null) {
                return false;
            }
            int adapterPosition = this.f2828c.getAdapterPosition() - MultiItemTypeAdapter.this.b();
            b c2 = MultiItemTypeAdapter.this.c();
            if (c2 != null) {
                g.i.b.d.a((Object) view, "v");
                return c2.b(view, this.f2828c, adapterPosition);
            }
            g.i.b.d.a();
            throw null;
        }
    }

    static {
        new a(null);
    }

    public MultiItemTypeAdapter(List<? extends T> list) {
        g.i.b.d.b(list, CacheEntity.DATA);
        this.f2824e = list;
    }

    public final void a(ViewHolder viewHolder, View view) {
        g.i.b.d.b(viewHolder, "holder");
        g.i.b.d.b(view, "itemView");
    }

    public final boolean a(int i2) {
        return true;
    }

    public final b c() {
        return this.f2823d;
    }

    public final int d() {
        return (getItemCount() - b()) - a();
    }

    public final boolean e() {
        return this.f2822c.a() > 0;
    }

    public final List<T> getData() {
        return (List<? extends T>) this.f2824e;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return b() + a() + this.f2824e.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (c(i2)) {
            return this.f2820a.keyAt(i2);
        }
        if (b(i2)) {
            return this.f2821b.keyAt((i2 - b()) - d());
        }
        return !e() ? super.getItemViewType(i2) : this.f2822c.a(this.f2824e.get(i2 - b()), i2 - b());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        g.i.b.d.b(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        WrapperUtils.f2832a.a(recyclerView, new MultiItemTypeAdapter$onAttachedToRecyclerView$1(this));
    }

    public final void setMOnItemClickListener(b bVar) {
        this.f2823d = bVar;
    }

    public final void setOnItemClickListener(b bVar) {
        g.i.b.d.b(bVar, "onItemClickListener");
        this.f2823d = bVar;
    }

    public final int a() {
        return this.f2821b.size();
    }

    public final int b() {
        return this.f2820a.size();
    }

    public final boolean c(int i2) {
        return i2 < b();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        g.i.b.d.b(viewGroup, "parent");
        if (this.f2820a.get(i2) != null) {
            ViewHolder.a aVar = ViewHolder.f2829c;
            View view = this.f2820a.get(i2);
            if (view != null) {
                return aVar.a(view);
            }
            g.i.b.d.a();
            throw null;
        } else if (this.f2821b.get(i2) != null) {
            ViewHolder.a aVar2 = ViewHolder.f2829c;
            View view2 = this.f2821b.get(i2);
            if (view2 != null) {
                return aVar2.a(view2);
            }
            g.i.b.d.a();
            throw null;
        } else {
            int a2 = this.f2822c.a(i2).a();
            ViewHolder.a aVar3 = ViewHolder.f2829c;
            Context context = viewGroup.getContext();
            g.i.b.d.a((Object) context, "parent.context");
            ViewHolder a3 = aVar3.a(context, viewGroup, a2);
            a(a3, a3.getConvertView());
            a(viewGroup, a3, i2);
            return a3;
        }
    }

    public final void a(ViewHolder viewHolder, T t) {
        g.i.b.d.b(viewHolder, "holder");
        this.f2822c.a(viewHolder, t, viewHolder.getAdapterPosition() - b());
    }

    public final boolean b(int i2) {
        return i2 >= b() + d();
    }

    public final void a(ViewGroup viewGroup, ViewHolder viewHolder, int i2) {
        g.i.b.d.b(viewGroup, "parent");
        g.i.b.d.b(viewHolder, "viewHolder");
        if (a(i2)) {
            viewHolder.getConvertView().setOnClickListener(new d(viewHolder));
            viewHolder.getConvertView().setOnLongClickListener(new e(viewHolder));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        g.i.b.d.b(viewHolder, "holder");
        if (!c(i2) && !b(i2)) {
            a(viewHolder, (ViewHolder) this.f2824e.get(i2 - b()));
        }
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(ViewHolder viewHolder) {
        g.i.b.d.b(viewHolder, "holder");
        super.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if (c(layoutPosition) || b(layoutPosition)) {
            WrapperUtils.f2832a.a(viewHolder);
        }
    }

    public final MultiItemTypeAdapter<T> a(e.q.a.a<T> aVar) {
        g.i.b.d.b(aVar, "itemViewDelegate");
        this.f2822c.a(aVar);
        return this;
    }
}
