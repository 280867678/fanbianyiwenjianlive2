package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.LabelSearch;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class LableChildAdapter extends RecyclerView.Adapter<C8699a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<LabelSearch> f28168a;

    /* renamed from: b */
    private int f28169b;

    /* renamed from: c */
    private AbstractC8700b f28170c;

    /* renamed from: com.one.cucumber.adapter.LableChildAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8700b {
        /* renamed from: a */
        void m41861a(View view, int i);
    }

    public LableChildAdapter(ArrayList<LabelSearch> arrayList) {
        this.f28169b = 0;
        this.f28168a = arrayList;
    }

    public LableChildAdapter() {
        this.f28169b = 0;
        this.f28168a = new ArrayList<>();
    }

    /* renamed from: a */
    public void m41865a(int i) {
        this.f28169b = i;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m41862a(ArrayList<LabelSearch> arrayList) {
        this.f28168a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8699a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.lable_child_item, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8699a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8699a aVar, int i) {
        aVar.itemView.setTag(Integer.valueOf(i));
        aVar.f28172b.setText(this.f28168a.get(this.f28169b).getSubclass().get(i).getName());
        aVar.f28171a.setVisibility(this.f28168a.get(this.f28169b).getSubclass().get(i).isSelected() ? 0 : 4);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f28168a.size() == 0) {
            return 0;
        }
        return this.f28168a.get(this.f28169b).getSubclass().size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28170c != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (this.f28168a.size() != 0) {
                this.f28168a.get(this.f28169b).getSubclass().get(intValue).setSelected(!this.f28168a.get(this.f28169b).getSubclass().get(intValue).isSelected());
                this.f28170c.m41861a(view, ((Integer) view.getTag()).intValue());
                notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.LableChildAdapter$a */
    /* loaded from: classes4.dex */
    public class C8699a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f28171a;

        /* renamed from: b */
        TextView f28172b;

        C8699a(View view) {
            super(view);
            this.f28171a = (ImageView) view.findViewById(C8607R.C8610id.iv_check);
            this.f28172b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
        }
    }

    public void setOnItemClickListener(AbstractC8700b bVar) {
        this.f28170c = bVar;
    }
}
