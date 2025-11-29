package com.yanzhenjie.recyclerview;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import com.yanzhenjie.recyclerview.ExpandableAdapter.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes5.dex */
public abstract class ExpandableAdapter<VH extends ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: a */
    private static final int f54859a = 1;

    /* renamed from: b */
    private static final int f54860b = 2;

    /* renamed from: c */
    private final SparseBooleanArray f54861c = new SparseBooleanArray();

    /* renamed from: d */
    private final List<Integer> f54862d = new ArrayList();

    /* renamed from: a */
    public abstract int m19040a();

    /* renamed from: a */
    public abstract void m19035a(@AbstractC0208af VH vh, int i);

    /* renamed from: a */
    public abstract void m19034a(@AbstractC0208af VH vh, int i, int i2);

    /* renamed from: b */
    public abstract VH m19029b(@AbstractC0208af ViewGroup viewGroup, int i);

    @Deprecated
    /* renamed from: b */
    public final void m19028b(@AbstractC0208af VH vh, int i) {
    }

    /* renamed from: c */
    public abstract VH m19024c(@AbstractC0208af ViewGroup viewGroup, int i);

    /* renamed from: d */
    public int m19022d(int i, int i2) {
        return 2;
    }

    /* renamed from: g */
    public abstract int m19018g(int i);

    /* renamed from: h */
    public int m19017h(int i) {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    @Deprecated
    public /* synthetic */ void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i) {
        m19028b((ExpandableAdapter<VH>) ((ViewHolder) viewHolder), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i, @AbstractC0208af List list) {
        m19032a((ExpandableAdapter<VH>) ((ViewHolder) viewHolder), i, (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(@AbstractC0208af RecyclerView.ViewHolder viewHolder) {
        m19036a((ExpandableAdapter<VH>) ((ViewHolder) viewHolder));
    }

    /* renamed from: a */
    public final boolean m19039a(int i) {
        return this.f54861c.get(i, false);
    }

    /* renamed from: b */
    public final void m19031b(int i) {
        if (!m19039a(i)) {
            this.f54861c.append(i, true);
            notifyItemRangeInserted(m19013l(i) + 1, m19018g(i));
        }
    }

    /* renamed from: c */
    public final void m19026c(int i) {
        if (m19039a(i)) {
            this.f54861c.append(i, false);
            notifyItemRangeRemoved(m19013l(i) + 1, m19018g(i));
        }
    }

    /* renamed from: d */
    public final void m19023d(int i) {
        notifyItemChanged(m19013l(i));
    }

    /* renamed from: e */
    public final void m19021e(int i) {
        notifyItemInserted(m19013l(i));
    }

    /* renamed from: f */
    public final void m19019f(int i) {
        notifyItemRemoved(m19013l(i));
    }

    /* renamed from: a */
    public final void m19038a(int i, int i2) {
        notifyItemChanged(m19020e(i, i2));
    }

    /* renamed from: b */
    public final void m19030b(int i, int i2) {
        notifyItemInserted(m19020e(i, i2));
    }

    /* renamed from: c */
    public final void m19025c(int i, int i2) {
        notifyItemRemoved(m19020e(i, i2));
    }

    /* renamed from: l */
    private int m19013l(int i) {
        int a = m19040a();
        int i2 = 0;
        for (int i3 = 0; i3 < a; i3++) {
            i2++;
            if (i == i3) {
                return i2 - 1;
            }
            if (m19039a(i3)) {
                i2 += m19018g(i3);
            }
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    /* renamed from: e */
    private int m19020e(int i, int i2) {
        int a = m19040a();
        int i3 = 0;
        for (int i4 = 0; i4 < a; i4++) {
            i3++;
            if (i != i4) {
                if (m19039a(i4)) {
                    i3 += m19018g(i4);
                }
            } else if (i2 < m19018g(i)) {
                return (i3 + (i2 + 1)) - 1;
            } else {
                throw new IllegalStateException("The child position is invalid: " + i2);
            }
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int a = m19040a();
        for (int i = 0; i < a; i++) {
            if (m19039a(i)) {
                a += m19018g(i);
            }
        }
        return a;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int j = m19015j(i);
        if (m19016i(i)) {
            int h = m19017h(j);
            m19012m(h);
            if (!this.f54862d.contains(Integer.valueOf(h))) {
                this.f54862d.add(Integer.valueOf(h));
            }
            return h;
        }
        int d = m19022d(j, m19014k(i));
        m19012m(d);
        return d;
    }

    /* renamed from: m */
    private void m19012m(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(String.format(Locale.US, "The value [%d] is reserved, please replace it with other values.", Integer.valueOf(i)));
        }
    }

    /* renamed from: i */
    public final boolean m19016i(int i) {
        int a = m19040a();
        int i2 = 0;
        for (int i3 = 0; i3 < a; i3++) {
            if (i2 == i) {
                return true;
            }
            i2++;
            if (m19039a(i3)) {
                i2 += m19018g(i3);
            }
        }
        return false;
    }

    /* renamed from: j */
    public final int m19015j(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < m19040a(); i3++) {
            i2++;
            if (m19039a(i3)) {
                i2 += m19018g(i3);
            }
            if (i < i2) {
                return i3;
            }
        }
        throw new IllegalStateException("The adapter position is not a parent type: " + i);
    }

    /* renamed from: k */
    public final int m19014k(int i) {
        int g;
        int a = m19040a();
        int i2 = 0;
        for (int i3 = 0; i3 < a; i3++) {
            i2++;
            if (m19039a(i3) && i < (i2 = i2 + (g = m19018g(i3)))) {
                return g - (i2 - i);
            }
        }
        throw new IllegalStateException("The adapter position is invalid: " + i);
    }

    @AbstractC0208af
    /* renamed from: a */
    public final VH onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return this.f54862d.contains(Integer.valueOf(i)) ? m19029b(viewGroup, i) : m19024c(viewGroup, i);
    }

    /* renamed from: a */
    public final void m19032a(@AbstractC0208af VH vh, int i, @AbstractC0208af List<Object> list) {
        int j = m19015j(i);
        if (m19016i(i)) {
            m19027b(vh, j, list);
        } else {
            m19033a(vh, j, m19014k(i), list);
        }
    }

    /* renamed from: b */
    public void m19027b(@AbstractC0208af VH vh, int i, @AbstractC0208af List<Object> list) {
        m19035a((ExpandableAdapter<VH>) vh, i);
    }

    /* renamed from: a */
    public void m19033a(@AbstractC0208af VH vh, int i, int i2, @AbstractC0208af List<Object> list) {
        m19034a((ExpandableAdapter<VH>) vh, i, i2);
    }

    /* loaded from: classes5.dex */
    public static abstract class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        private ExpandableAdapter f54866a;

        public ViewHolder(@AbstractC0208af View view, ExpandableAdapter expandableAdapter) {
            super(view);
            this.f54866a = expandableAdapter;
        }

        /* renamed from: a */
        public final boolean m19011a() {
            return this.f54866a.m19016i(getAdapterPosition());
        }

        /* renamed from: b */
        public final int m19010b() {
            return this.f54866a.m19015j(getAdapterPosition());
        }

        /* renamed from: c */
        public final int m19009c() {
            if (!m19011a()) {
                return this.f54866a.m19014k(getAdapterPosition());
            }
            throw new IllegalStateException("This item is not a child item.");
        }

        /* renamed from: d */
        public final boolean m19008d() {
            return this.f54866a.m19039a(m19010b());
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@AbstractC0208af RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.yanzhenjie.recyclerview.ExpandableAdapter.1
                @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (ExpandableAdapter.this.m19016i(i)) {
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

    /* renamed from: a */
    public void m19036a(@AbstractC0208af VH vh) {
        if (m19016i(vh.getAdapterPosition())) {
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }
}
