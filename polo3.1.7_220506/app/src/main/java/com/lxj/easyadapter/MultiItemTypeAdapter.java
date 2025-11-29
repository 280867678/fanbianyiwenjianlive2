package com.lxj.easyadapter;

import android.content.Context;
import android.support.p001v4.util.SparseArrayCompat;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.easyadapter.ViewHolder;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;
import p067e.p273q.p274a.ItemDelegate;
import p067e.p273q.p274a.ItemDelegateManager;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: MultiItemTypeAdapter.kt */
/* loaded from: classes.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    public final SparseArrayCompat<View> f4020a = new SparseArrayCompat<>();

    /* renamed from: b */
    public final SparseArrayCompat<View> f4021b = new SparseArrayCompat<>();

    /* renamed from: c */
    public ItemDelegateManager<T> f4022c = new ItemDelegateManager<>();

    /* renamed from: d */
    public AbstractC1721b f4023d;

    /* renamed from: e */
    public List<? extends T> f4024e;

    /* compiled from: MultiItemTypeAdapter.kt */
    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$a */
    /* loaded from: classes.dex */
    public static final class C1720a {
        public C1720a() {
        }

        public /* synthetic */ C1720a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$b */
    /* loaded from: classes.dex */
    public interface AbstractC1721b {
        /* renamed from: a */
        void mo18594a(View view, RecyclerView.ViewHolder viewHolder, int i);

        /* renamed from: b */
        boolean mo18669b(View view, RecyclerView.ViewHolder viewHolder, int i);
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$c */
    /* loaded from: classes.dex */
    public static class C1722c implements AbstractC1721b {
        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC1721b
        /* renamed from: b */
        public boolean mo18669b(View view, RecyclerView.ViewHolder viewHolder, int i) {
            Intrinsics.m373b(view, "view");
            Intrinsics.m373b(viewHolder, "holder");
            return false;
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$d */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC1723d implements View.OnClickListener {

        /* renamed from: c */
        public final /* synthetic */ ViewHolder f4026c;

        public View$OnClickListenerC1723d(ViewHolder viewHolder) {
            this.f4026c = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MultiItemTypeAdapter.this.m18673c() != null) {
                int adapterPosition = this.f4026c.getAdapterPosition() - MultiItemTypeAdapter.this.m18676b();
                AbstractC1721b c = MultiItemTypeAdapter.this.m18673c();
                if (c != null) {
                    Intrinsics.m377a((Object) view, "v");
                    c.mo18594a(view, this.f4026c, adapterPosition);
                    return;
                }
                Intrinsics.m379a();
                throw null;
            }
        }
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$e */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC1724e implements View.OnLongClickListener {

        /* renamed from: c */
        public final /* synthetic */ ViewHolder f4028c;

        public View$OnLongClickListenerC1724e(ViewHolder viewHolder) {
            this.f4028c = viewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (MultiItemTypeAdapter.this.m18673c() == null) {
                return false;
            }
            int adapterPosition = this.f4028c.getAdapterPosition() - MultiItemTypeAdapter.this.m18676b();
            AbstractC1721b c = MultiItemTypeAdapter.this.m18673c();
            if (c != null) {
                Intrinsics.m377a((Object) view, "v");
                return c.mo18669b(view, this.f4028c, adapterPosition);
            }
            Intrinsics.m379a();
            throw null;
        }
    }

    static {
        new C1720a(null);
    }

    public MultiItemTypeAdapter(List<? extends T> list) {
        Intrinsics.m373b(list, CacheEntity.DATA);
        this.f4024e = list;
    }

    /* renamed from: a */
    public final void m18679a(ViewHolder viewHolder, View view) {
        Intrinsics.m373b(viewHolder, "holder");
        Intrinsics.m373b(view, "itemView");
    }

    /* renamed from: a */
    public final boolean m18684a(int i) {
        return true;
    }

    /* renamed from: c */
    public final AbstractC1721b m18673c() {
        return this.f4023d;
    }

    /* renamed from: d */
    public final int m18671d() {
        return (getItemCount() - m18676b()) - m18685a();
    }

    /* renamed from: e */
    public final boolean m18670e() {
        return this.f4022c.m4904a() > 0;
    }

    public final List<T> getData() {
        return (List<? extends T>) this.f4024e;
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m18676b() + m18685a() + this.f4024e.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m18672c(i)) {
            return this.f4020a.keyAt(i);
        }
        if (m18675b(i)) {
            return this.f4021b.keyAt((i - m18676b()) - m18671d());
        }
        return !m18670e() ? super.getItemViewType(i) : this.f4022c.m4900a(this.f4024e.get(i - m18676b()), i - m18676b());
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.m373b(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        WrapperUtils.f4033a.m18665a(recyclerView, new MultiItemTypeAdapter$onAttachedToRecyclerView$1(this));
    }

    public final void setMOnItemClickListener(AbstractC1721b bVar) {
        this.f4023d = bVar;
    }

    public final void setOnItemClickListener(AbstractC1721b bVar) {
        Intrinsics.m373b(bVar, "onItemClickListener");
        this.f4023d = bVar;
    }

    /* renamed from: a */
    public final int m18685a() {
        return this.f4021b.size();
    }

    /* renamed from: b */
    public final int m18676b() {
        return this.f4020a.size();
    }

    /* renamed from: c */
    public final boolean m18672c(int i) {
        return i < m18676b();
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.m373b(viewGroup, "parent");
        if (this.f4020a.get(i) != null) {
            ViewHolder.C1725a aVar = ViewHolder.f4030c;
            View view = this.f4020a.get(i);
            if (view != null) {
                return aVar.m18667a(view);
            }
            Intrinsics.m379a();
            throw null;
        } else if (this.f4021b.get(i) != null) {
            ViewHolder.C1725a aVar2 = ViewHolder.f4030c;
            View view2 = this.f4021b.get(i);
            if (view2 != null) {
                return aVar2.m18667a(view2);
            }
            Intrinsics.m379a();
            throw null;
        } else {
            int a = this.f4022c.m4903a(i).mo4907a();
            ViewHolder.C1725a aVar3 = ViewHolder.f4030c;
            Context context = viewGroup.getContext();
            Intrinsics.m377a((Object) context, "parent.context");
            ViewHolder a2 = aVar3.m18668a(context, viewGroup, a);
            m18679a(a2, a2.getConvertView());
            m18683a(viewGroup, a2, i);
            return a2;
        }
    }

    /* renamed from: a */
    public final void m18678a(ViewHolder viewHolder, T t) {
        Intrinsics.m373b(viewHolder, "holder");
        this.f4022c.m4902a(viewHolder, t, viewHolder.getAdapterPosition() - m18676b());
    }

    /* renamed from: b */
    public final boolean m18675b(int i) {
        return i >= m18676b() + m18671d();
    }

    /* renamed from: a */
    public final void m18683a(ViewGroup viewGroup, ViewHolder viewHolder, int i) {
        Intrinsics.m373b(viewGroup, "parent");
        Intrinsics.m373b(viewHolder, "viewHolder");
        if (m18684a(i)) {
            viewHolder.getConvertView().setOnClickListener(new View$OnClickListenerC1723d(viewHolder));
            viewHolder.getConvertView().setOnLongClickListener(new View$OnLongClickListenerC1724e(viewHolder));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Intrinsics.m373b(viewHolder, "holder");
        if (!m18672c(i) && !m18675b(i)) {
            m18678a(viewHolder, (ViewHolder) this.f4024e.get(i - m18676b()));
        }
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(ViewHolder viewHolder) {
        Intrinsics.m373b(viewHolder, "holder");
        super.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if (m18672c(layoutPosition) || m18675b(layoutPosition)) {
            WrapperUtils.f4033a.m18666a(viewHolder);
        }
    }

    /* renamed from: a */
    public final MultiItemTypeAdapter<T> m18677a(ItemDelegate<T> aVar) {
        Intrinsics.m373b(aVar, "itemViewDelegate");
        this.f4022c.m4901a(aVar);
        return this;
    }
}
