package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VipFunAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    private ArrayList<Integer> f28490a = new ArrayList<>();

    /* renamed from: b */
    private ArrayList<Integer> f28491b = new ArrayList<>();

    public VipFunAdapter() {
        this.f28490a.add(Integer.valueOf(C8607R.string.vip1_max_view));
        this.f28490a.add(Integer.valueOf(C8607R.string.vip2_max_download));
        this.f28490a.add(Integer.valueOf(C8607R.string.vip3_max_comment));
        this.f28490a.add(Integer.valueOf(C8607R.string.vip4_no_ad));
        this.f28490a.add(Integer.valueOf(C8607R.string.vip6_skip_head));
        this.f28490a.add(Integer.valueOf(C8607R.string.vip7_honourable));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_view));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_download));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_comment));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_ad));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_skip));
        this.f28491b.add(Integer.valueOf(C8607R.C8609drawable.vip_crown1));
    }

    @AbstractC0208af
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_fun_vip, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af ViewHolder viewHolder, int i) {
        viewHolder.f28493b.setImageResource(this.f28491b.get(i).intValue());
        viewHolder.f28494c.setText(this.f28490a.get(i).intValue());
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28490a.size();
    }

    /* loaded from: classes4.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f28492a;

        /* renamed from: b */
        public ImageView f28493b;

        /* renamed from: c */
        public TextView f28494c;

        public ViewHolder(View view) {
            super(view);
            this.f28492a = view;
            this.f28493b = (ImageView) view.findViewById(C8607R.C8610id.iv_icon);
            this.f28494c = (TextView) view.findViewById(C8607R.C8610id.tv_name);
        }
    }
}
