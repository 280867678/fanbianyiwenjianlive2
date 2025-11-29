package com.one.cucumber.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.LabelsBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.search.SearchActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommunityLabelsAdapter extends RecyclerView.Adapter<C8684a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<LabelsBean> f28110a = new ArrayList<>();

    /* renamed from: b */
    private Context f28111b;

    /* renamed from: c */
    private boolean f28112c;

    /* renamed from: d */
    private MyVideoBean f28113d;

    /* renamed from: e */
    private AbstractC8685b f28114e;

    /* renamed from: com.one.cucumber.adapter.CommunityLabelsAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8685b {
        /* renamed from: a */
        void m41899a(LabelsBean labelsBean, int i);
    }

    public CommunityLabelsAdapter(Context context) {
        this.f28111b = context;
    }

    /* renamed from: a */
    public void m41900a(ArrayList<LabelsBean> arrayList) {
        this.f28110a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8684a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_guess_label_textview, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8684a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8684a aVar, @SuppressLint({"RecyclerView"}) int i) {
        final LabelsBean labelsBean = this.f28110a.get(i);
        if (labelsBean != null) {
            aVar.itemView.setTag(Integer.valueOf(i));
            aVar.f28117a.setText(labelsBean.getName());
            aVar.f28117a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityLabelsAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C8967c.m41225a(C8987b.C9017f.C9018a.f29715a);
                    SearchActivity.m38173a(CommunityLabelsAdapter.this.f28111b, labelsBean.getId(), labelsBean.getName());
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28110a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8685b bVar = this.f28114e;
        if (bVar != null) {
            bVar.m41899a(this.f28110a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CommunityLabelsAdapter$a */
    /* loaded from: classes4.dex */
    public class C8684a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f28117a;

        public C8684a(View view) {
            super(view);
            this.f28117a = (TextView) view.findViewById(C8607R.C8610id.tv_label);
        }
    }

    /* renamed from: a */
    public void m41902a(AbstractC8685b bVar) {
        this.f28114e = bVar;
    }
}
