package com.toad.jccustomer.widgets;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.toad.jccustomer.C14030R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class BottomListAdapter extends RecyclerView.Adapter {
    public static final int TYPE_ONE = 0;
    public Context context;
    public OnWidgetsClickListener itemListener;
    public List<Object> list = new ArrayList();
    public LayoutInflater mLayoutInflater;

    /* loaded from: classes5.dex */
    public class FAQViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_item;

        public FAQViewHolder(View view) {
            super(view);
            this.layout_item = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
        }
    }

    /* loaded from: classes5.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    public BottomListAdapter(Context context) {
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public void addList(List<Object> list) {
        this.list.addAll(list);
        notifyDataSetChanged();
    }

    public void cleanList() {
        this.list.clear();
        notifyDataSetChanged();
    }

    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.list;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.list.size();
    }

    public Object getItemObject(int i) {
        List<Object> list = this.list;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.list.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof FAQViewHolder) {
            FAQViewHolder fAQViewHolder = (FAQViewHolder) viewHolder;
            getItem(i);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new FAQViewHolder(this.mLayoutInflater.inflate(C14030R.C14034layout.jccustomer_item_bottom_problemtype, viewGroup, false));
    }

    public void setList(List<Object> list) {
        this.list.clear();
        this.list.addAll(list);
        notifyDataSetChanged();
    }
}
