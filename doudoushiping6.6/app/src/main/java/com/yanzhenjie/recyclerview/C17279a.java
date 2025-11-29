package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.SparseArrayCompat;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.yanzhenjie.recyclerview.a */
/* loaded from: classes5.dex */
public class C17279a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    private static final int f54929a = 100000;

    /* renamed from: b */
    private static final int f54930b = 200000;

    /* renamed from: c */
    private SparseArrayCompat<View> f54931c = new SparseArrayCompat<>();

    /* renamed from: d */
    private SparseArrayCompat<View> f54932d = new SparseArrayCompat<>();

    /* renamed from: e */
    private RecyclerView.Adapter f54933e;

    /* renamed from: f */
    private LayoutInflater f54934f;

    /* renamed from: g */
    private AbstractC17296l f54935g;

    /* renamed from: h */
    private AbstractC17291h f54936h;

    /* renamed from: i */
    private AbstractC17289f f54937i;

    /* renamed from: j */
    private AbstractC17290g f54938j;

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17279a(Context context, RecyclerView.Adapter adapter) {
        this.f54934f = LayoutInflater.from(context);
        this.f54933e = adapter;
    }

    /* renamed from: a */
    public RecyclerView.Adapter m18970a() {
        return this.f54933e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m18965a(AbstractC17296l lVar) {
        this.f54935g = lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnItemMenuClickListener(AbstractC17291h hVar) {
        this.f54936h = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnItemClickListener(AbstractC17289f fVar) {
        this.f54937i = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnItemLongClickListener(AbstractC17290g gVar) {
        this.f54938j = gVar;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m18963b() + m18956d() + m18959c();
    }

    /* renamed from: d */
    private int m18956d() {
        return this.f54933e.getItemCount();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m18962b(i)) {
            return this.f54931c.keyAt(i);
        }
        if (m18958c(i)) {
            return this.f54932d.keyAt((i - m18963b()) - m18956d());
        }
        return this.f54933e.getItemViewType(i - m18963b());
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    @AbstractC0208af
    public RecyclerView.ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View view = this.f54931c.get(i);
        if (view != null) {
            return new C17283a(view);
        }
        View view2 = this.f54932d.get(i);
        if (view2 != null) {
            return new C17283a(view2);
        }
        final RecyclerView.ViewHolder onCreateViewHolder = this.f54933e.onCreateViewHolder(viewGroup, i);
        if (this.f54937i != null) {
            onCreateViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.yanzhenjie.recyclerview.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    C17279a.this.f54937i.mo18929a(view3, onCreateViewHolder.getAdapterPosition());
                }
            });
        }
        if (this.f54938j != null) {
            onCreateViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yanzhenjie.recyclerview.a.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view3) {
                    C17279a.this.f54938j.mo18928a(view3, onCreateViewHolder.getAdapterPosition());
                    return true;
                }
            });
        }
        if (this.f54935g == null) {
            return onCreateViewHolder;
        }
        View inflate = this.f54934f.inflate(C17267R.C17270layout.support_recycler_view_item, viewGroup, false);
        ((ViewGroup) inflate.findViewById(C17267R.C17269id.swipe_content)).addView(onCreateViewHolder.itemView);
        try {
            Field declaredField = m18964a(onCreateViewHolder.getClass()).getDeclaredField("itemView");
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            declaredField.set(onCreateViewHolder, inflate);
        } catch (Exception unused) {
        }
        return onCreateViewHolder;
    }

    /* renamed from: a */
    private Class<?> m18964a(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == null || superclass.equals(Object.class)) ? cls : m18964a(superclass);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i, @AbstractC0208af List<Object> list) {
        if (!m18968a(viewHolder)) {
            View view = viewHolder.itemView;
            int b = i - m18963b();
            if ((view instanceof SwipeMenuLayout) && this.f54935g != null) {
                SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) view;
                C17293j jVar = new C17293j(swipeMenuLayout);
                C17293j jVar2 = new C17293j(swipeMenuLayout);
                this.f54935g.onCreateMenu(jVar, jVar2, b);
                SwipeMenuView swipeMenuView = (SwipeMenuView) swipeMenuLayout.getChildAt(0);
                if (jVar.m18914c()) {
                    swipeMenuView.setOrientation(jVar.m18921a());
                    swipeMenuView.m19000a(viewHolder, jVar, swipeMenuLayout, 1, this.f54936h);
                } else if (swipeMenuView.getChildCount() > 0) {
                    swipeMenuView.removeAllViews();
                }
                SwipeMenuView swipeMenuView2 = (SwipeMenuView) swipeMenuLayout.getChildAt(2);
                if (jVar2.m18914c()) {
                    swipeMenuView2.setOrientation(jVar2.m18921a());
                    swipeMenuView2.m19000a(viewHolder, jVar2, swipeMenuLayout, -1, this.f54936h);
                } else if (swipeMenuView2.getChildCount() > 0) {
                    swipeMenuView2.removeAllViews();
                }
            }
            this.f54933e.onBindViewHolder(viewHolder, b, list);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@AbstractC0208af RecyclerView recyclerView) {
        this.f54933e.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.yanzhenjie.recyclerview.a.3
                @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (C17279a.this.m18969a(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i);
                    }
                    return 1;
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@AbstractC0208af RecyclerView.ViewHolder viewHolder) {
        if (m18968a(viewHolder)) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
                return;
            }
            return;
        }
        this.f54933e.onViewAttachedToWindow(viewHolder);
    }

    /* renamed from: a */
    public boolean m18968a(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C17283a) {
            return true;
        }
        return m18969a(viewHolder.getAdapterPosition());
    }

    /* renamed from: a */
    public boolean m18969a(int i) {
        return m18962b(i) || m18958c(i);
    }

    /* renamed from: b */
    public boolean m18962b(int i) {
        return i >= 0 && i < m18963b();
    }

    /* renamed from: c */
    public boolean m18958c(int i) {
        return i >= m18963b() + m18956d();
    }

    /* renamed from: a */
    public void m18967a(View view) {
        this.f54931c.put(m18963b() + 100000, view);
    }

    /* renamed from: b */
    public void m18961b(View view) {
        m18967a(view);
        notifyItemInserted(m18963b() - 1);
    }

    /* renamed from: c */
    public void m18957c(View view) {
        int indexOfValue = this.f54931c.indexOfValue(view);
        if (indexOfValue != -1) {
            this.f54931c.removeAt(indexOfValue);
            notifyItemRemoved(indexOfValue);
        }
    }

    /* renamed from: d */
    public void m18955d(View view) {
        this.f54932d.put(m18959c() + 200000, view);
    }

    /* renamed from: e */
    public void m18954e(View view) {
        m18955d(view);
        notifyItemInserted(((m18963b() + m18956d()) + m18959c()) - 1);
    }

    /* renamed from: f */
    public void m18953f(View view) {
        int indexOfValue = this.f54932d.indexOfValue(view);
        if (indexOfValue != -1) {
            this.f54932d.removeAt(indexOfValue);
            notifyItemRemoved(m18963b() + m18956d() + indexOfValue);
        }
    }

    /* renamed from: b */
    public int m18963b() {
        return this.f54931c.size();
    }

    /* renamed from: c */
    public int m18959c() {
        return this.f54932d.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yanzhenjie.recyclerview.a$a */
    /* loaded from: classes5.dex */
    public static class C17283a extends RecyclerView.ViewHolder {
        public C17283a(View view) {
            super(view);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (m18969a(i)) {
            return (-i) - 1;
        }
        return this.f54933e.getItemId(i - m18963b());
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onViewRecycled(@AbstractC0208af RecyclerView.ViewHolder viewHolder) {
        if (!m18968a(viewHolder)) {
            this.f54933e.onViewRecycled(viewHolder);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@AbstractC0208af RecyclerView.ViewHolder viewHolder) {
        if (!m18968a(viewHolder)) {
            return this.f54933e.onFailedToRecycleView(viewHolder);
        }
        return false;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@AbstractC0208af RecyclerView.ViewHolder viewHolder) {
        if (!m18968a(viewHolder)) {
            this.f54933e.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(@AbstractC0208af RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(@AbstractC0208af RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@AbstractC0208af RecyclerView recyclerView) {
        this.f54933e.onDetachedFromRecyclerView(recyclerView);
    }
}
