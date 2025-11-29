package com.one.cucumber.p292ui.history;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.HistoryBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.mine.HistoryActivity;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.history.HistoryAdapter */
/* loaded from: classes4.dex */
public class HistoryAdapter extends RecyclerView.Adapter<MyViewHolder> {

    /* renamed from: a */
    ArrayList<HistoryBean> f31794a;

    /* renamed from: b */
    Context f31795b;

    public HistoryAdapter(ArrayList<HistoryBean> arrayList, Context context) {
        this.f31794a = arrayList;
        this.f31795b = context;
    }

    /* renamed from: a */
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.f31795b).inflate(C8607R.C8611layout.card_history, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        String thumbnail = this.f31794a.get(i).getThumbnail();
        myViewHolder.f31798b.setText(this.f31794a.get(i).getMovName());
        C8930b.m41333c(myViewHolder.f31797a, thumbnail);
        myViewHolder.f31799c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.history.HistoryAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HistoryActivity.m38899a(HistoryAdapter.this.f31795b);
            }
        });
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f31794a.size();
    }

    /* renamed from: com.one.cucumber.ui.history.HistoryAdapter$MyViewHolder */
    /* loaded from: classes4.dex */
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f31797a;

        /* renamed from: b */
        TextView f31798b;

        /* renamed from: c */
        View f31799c;

        public MyViewHolder(View view) {
            super(view);
            this.f31799c = view.findViewById(C8607R.C8610id.history_root);
            this.f31797a = (ImageView) view.findViewById(C8607R.C8610id.his_iamage_i);
            this.f31798b = (TextView) view.findViewById(C8607R.C8610id.his_info_title_t);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.history.HistoryAdapter.MyViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                }
            });
        }
    }
}
