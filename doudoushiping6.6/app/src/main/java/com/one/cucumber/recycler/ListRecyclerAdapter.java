package com.one.cucumber.recycler;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.RecyclerView.ViewHolder;
import android.view.View;
import com.one.cucumber.utils.C10630ak;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class ListRecyclerAdapter<DATA, HOLDER extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<HOLDER> {

    /* renamed from: a */
    private final ArrayList<DATA> f30786a = new ArrayList<>();

    /* renamed from: b */
    private AbstractC9262b f30787b;

    /* renamed from: c */
    private AbstractC9262b f30788c;

    /* renamed from: com.one.cucumber.recycler.ListRecyclerAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC9262b {
        void onItemClick(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter);
    }

    /* renamed from: a */
    protected abstract void mo38040a(@AbstractC0208af HOLDER holder, int i, DATA data);

    public ListRecyclerAdapter(@AbstractC0209ag Collection<DATA> collection) {
        if (collection != null && !collection.isEmpty()) {
            this.f30786a.addAll(collection);
        }
    }

    public ListRecyclerAdapter() {
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@AbstractC0208af HOLDER holder, int i) {
        if (this.f30787b != null) {
            holder.itemView.setOnClickListener(new View$OnClickListenerC9261a(this, i));
        }
        mo38040a((ListRecyclerAdapter<DATA, HOLDER>) holder, i, (int) mo40616b(i));
    }

    /* renamed from: a */
    public void mo40618a(@AbstractC0209ag Collection<DATA> collection) {
        this.f30786a.clear();
        if (collection != null && !collection.isEmpty()) {
            this.f30786a.addAll(collection);
        }
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m40619a(@AbstractC0209ag DATA data) {
        if (data != null) {
            int itemCount = getItemCount();
            this.f30786a.add(data);
            notifyItemInserted(itemCount);
        }
    }

    /* renamed from: b */
    public void m40613b(@AbstractC0209ag Collection<DATA> collection) {
        if (collection != null && !collection.isEmpty()) {
            int itemCount = getItemCount();
            this.f30786a.addAll(collection);
            notifyItemInserted(itemCount);
        }
    }

    /* renamed from: a */
    public void m40623a(int i, @AbstractC0209ag DATA data) {
        if (data != null && i >= 0 && i < this.f30786a.size()) {
            this.f30786a.add(i, data);
            notifyItemInserted(i);
        }
    }

    /* renamed from: b */
    public void m40614b(@AbstractC0209ag DATA data) {
        if (data != null) {
            m40610d(this.f30786a.indexOf(data));
        }
    }

    /* renamed from: d */
    public void m40610d(int i) {
        if (i >= 0 && i < this.f30786a.size()) {
            this.f30786a.remove(i);
            notifyItemRangeRemoved(i, 1);
        }
    }

    /* renamed from: b */
    public DATA mo40616b(int i) {
        return this.f30786a.get(i);
    }

    /* renamed from: b */
    public int m40617b() {
        return this.f30786a.size();
    }

    /* renamed from: c */
    public List<DATA> m40612c() {
        return this.f30786a;
    }

    /* renamed from: d */
    public boolean m40611d() {
        return getItemCount() == 0;
    }

    /* renamed from: e */
    public void m40609e() {
        if (!this.f30786a.isEmpty()) {
            this.f30786a.clear();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40621a(HOLDER holder, int i, int... iArr) {
        if (this.f30788c != null) {
            for (int i2 : iArr) {
                holder.itemView.findViewById(i2).setOnClickListener(new View$OnClickListenerC9261a(i, 1));
            }
        }
    }

    /* renamed from: a */
    protected void m40622a(int i, View... viewArr) {
        if (this.f30788c != null) {
            for (View view : viewArr) {
                view.setOnClickListener(new View$OnClickListenerC9261a(i, 1));
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m40617b();
    }

    public void setOnItemClickListener(AbstractC9262b bVar) {
        this.f30787b = bVar;
    }

    public void setOnChildItemClickListener(AbstractC9262b bVar) {
        this.f30788c = bVar;
    }

    /* renamed from: com.one.cucumber.recycler.ListRecyclerAdapter$a */
    /* loaded from: classes4.dex */
    private class View$OnClickListenerC9261a implements View.OnClickListener {

        /* renamed from: b */
        private final int f30790b;

        /* renamed from: c */
        private final int f30791c;

        View$OnClickListenerC9261a(ListRecyclerAdapter listRecyclerAdapter, int i) {
            this(i, 0);
        }

        View$OnClickListenerC9261a(int i, int i2) {
            this.f30790b = i;
            this.f30791c = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f30791c == 0 && ListRecyclerAdapter.this.f30787b != null) {
                ListRecyclerAdapter.this.f30787b.onItemClick(view, this.f30790b, ListRecyclerAdapter.this);
            } else if (ListRecyclerAdapter.this.f30788c != null) {
                ListRecyclerAdapter.this.f30788c.onItemClick(view, this.f30790b, ListRecyclerAdapter.this);
            }
        }
    }

    /* renamed from: com.one.cucumber.recycler.ListRecyclerAdapter$c */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC9263c implements AbstractC9262b {

        /* renamed from: a */
        private final C10630ak f30792a;

        /* renamed from: a */
        public abstract void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter);

        public AbstractC9263c(long j) {
            this.f30792a = new C10630ak(j);
        }

        public AbstractC9263c() {
            this(500L);
        }

        @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9262b
        public void onItemClick(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
            if (this.f30792a.m36599c()) {
                mo38017a(view, i, listRecyclerAdapter);
            }
        }
    }
}
