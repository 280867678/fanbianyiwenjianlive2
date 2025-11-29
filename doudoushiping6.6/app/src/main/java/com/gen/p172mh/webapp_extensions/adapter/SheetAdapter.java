package com.gen.p172mh.webapp_extensions.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.adapter.SheetAdapter */
/* loaded from: classes3.dex */
public class SheetAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    AbstractC5522c f15551a;

    /* renamed from: b */
    public List<String> f15552b = new ArrayList();

    /* renamed from: a */
    public void m52287a(AbstractC5522c cVar) {
        this.f15551a = cVar;
    }

    /* renamed from: a */
    public void m52286a(List<String> list) {
        this.f15552b = list;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5201R.C5205layout.item_web_sdk_sheet, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af ViewHolder viewHolder, int i) {
        viewHolder.f15553a.setText(this.f15552b.get(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f15552b.size();
    }

    /* renamed from: com.gen.mh.webapp_extensions.adapter.SheetAdapter$ViewHolder */
    /* loaded from: classes3.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f15553a;

        public ViewHolder(View view) {
            super(view);
            this.f15553a = (TextView) view.findViewById(C5201R.C5204id.tv_item_sheet);
            this.f15553a.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.adapter.SheetAdapter.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SheetAdapter.this.f15551a != null) {
                        SheetAdapter.this.f15551a.mo51985a(ViewHolder.this.getAdapterPosition(), SheetAdapter.this.f15552b.get(ViewHolder.this.getAdapterPosition()));
                    }
                }
            });
        }
    }
}
