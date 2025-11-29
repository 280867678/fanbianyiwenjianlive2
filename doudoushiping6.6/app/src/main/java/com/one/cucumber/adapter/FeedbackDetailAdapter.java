package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.FeedDetailBean;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class FeedbackDetailAdapter extends RecyclerView.Adapter<C8696a> {

    /* renamed from: a */
    private ArrayList<FeedDetailBean> f28153a;

    public FeedbackDetailAdapter() {
        this.f28153a = new ArrayList<>();
    }

    public FeedbackDetailAdapter(ArrayList<FeedDetailBean> arrayList) {
        this.f28153a = arrayList;
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8696a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new C8696a(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_myfeedback_detail, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8696a aVar, int i) {
        aVar.f28155b.setText(this.f28153a.get(i).getName());
        aVar.f28156c.setText(this.f28153a.get(i).getTime());
        aVar.f28157d.setText(this.f28153a.get(i).getContent());
        if (TextUtils.isEmpty(this.f28153a.get(i).getPic())) {
            aVar.f28158e.setVisibility(8);
        } else {
            aVar.f28158e.setVisibility(0);
        }
        aVar.f28154a.setImageResource(C8607R.C8609drawable.ic_head_l);
        if (!TextUtils.isEmpty(this.f28153a.get(i).getPic())) {
            aVar.f28158e.setImageResource(C8607R.C8609drawable.ad_bg);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28153a.size();
    }

    /* renamed from: a */
    public void m41876a(ArrayList<FeedDetailBean> arrayList) {
        this.f28153a = arrayList;
    }

    /* renamed from: a */
    public ArrayList<FeedDetailBean> m41879a() {
        return this.f28153a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.FeedbackDetailAdapter$a */
    /* loaded from: classes4.dex */
    public class C8696a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f28154a;

        /* renamed from: b */
        TextView f28155b;

        /* renamed from: c */
        TextView f28156c;

        /* renamed from: d */
        TextView f28157d;

        /* renamed from: e */
        ImageView f28158e;

        public C8696a(View view) {
            super(view);
            this.f28154a = (ImageView) view.findViewById(C8607R.C8610id.iv_head);
            this.f28155b = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f28156c = (TextView) view.findViewById(C8607R.C8610id.tv_time);
            this.f28157d = (TextView) view.findViewById(C8607R.C8610id.tv_content);
            this.f28158e = (ImageView) view.findViewById(C8607R.C8610id.iv_pic);
        }
    }
}
