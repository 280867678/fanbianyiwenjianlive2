package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Search;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SearchAdapter extends RecyclerView.Adapter<C8712a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<Search> f28244a;

    /* renamed from: b */
    private AbstractC8713b f28245b;

    /* renamed from: com.one.cucumber.adapter.SearchAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8713b {
        /* renamed from: a */
        void mo38100a(Search search, int i);
    }

    public SearchAdapter(ArrayList<Search> arrayList) {
        this.f28244a = arrayList;
    }

    public SearchAdapter() {
        this.f28244a = new ArrayList<>();
    }

    /* renamed from: a */
    public void m41797a(ArrayList<Search> arrayList) {
        this.f28244a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8712a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_search, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8712a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8712a aVar, int i) {
        aVar.f28246a.setText(this.f28244a.get(i).getSrchWord());
        aVar.itemView.setTag(Integer.valueOf(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f28244a.size() >= 8) {
            return 8;
        }
        return this.f28244a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8713b bVar = this.f28245b;
        if (bVar != null) {
            bVar.mo38100a(this.f28244a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.SearchAdapter$a */
    /* loaded from: classes4.dex */
    public class C8712a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28246a;

        public C8712a(View view) {
            super(view);
            this.f28246a = (TextView) view.findViewById(C8607R.C8610id.tv_label);
        }
    }

    /* renamed from: a */
    public void m41798a(AbstractC8713b bVar) {
        this.f28245b = bVar;
    }
}
