package com.toad.jccustomer.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.bean.ProblemTypesBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class FAQAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public LayoutInflater f48719a;

    /* renamed from: b */
    public List<Object> f48720b = new ArrayList();

    /* renamed from: c */
    public OnWidgetsClickListener f48721c;

    /* renamed from: d */
    public FooterData f48722d;

    /* loaded from: classes5.dex */
    public class FAQViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_item;
        public TextView tv_title;

        public FAQViewHolder(View view) {
            super(view);
            this.tv_title = (TextView) view.findViewById(C14030R.C14033id.tv_title);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
            this.layout_item = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FAQAdapter.FAQViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FAQViewHolder fAQViewHolder = FAQViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = FAQAdapter.this.f48721c;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(fAQViewHolder.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes5.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    public FAQAdapter(Context context, OnWidgetsClickListener onWidgetsClickListener) {
        this.f48721c = onWidgetsClickListener;
        this.f48719a = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f48720b;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f48720b.size();
        if (this.f48722d != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f48720b.size() ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        StringBuilder sb;
        String name;
        if (viewHolder instanceof FAQViewHolder) {
            FAQViewHolder fAQViewHolder = (FAQViewHolder) viewHolder;
            Object obj = this.f48720b.get(i);
            if (obj instanceof ProblemTypesBean) {
                textView = fAQViewHolder.tv_title;
                sb = new StringBuilder();
                sb.append("");
                name = ((ProblemTypesBean) obj).getName();
            } else if (obj instanceof ProblemBean) {
                textView = fAQViewHolder.tv_title;
                sb = new StringBuilder();
                sb.append("");
                name = ((ProblemBean) obj).getName();
            } else {
                return;
            }
            sb.append(name);
            textView.setText(sb.toString());
        } else if (viewHolder instanceof FooterHolder) {
            ((FooterHolder) viewHolder).bindHolder(this.f48722d);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new FAQViewHolder(this.f48719a.inflate(C14030R.C14034layout.jccustomer_item_problemtypes, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f48719a.inflate(C14030R.C14034layout.jccore_ui_layout_footer, viewGroup, false));
    }
}
