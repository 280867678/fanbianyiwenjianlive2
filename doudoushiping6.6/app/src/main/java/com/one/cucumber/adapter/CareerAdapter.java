package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CareerBean;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CareerAdapter extends RecyclerView.Adapter<C8639a> implements View.OnClickListener {

    /* renamed from: b */
    private int f27843b;

    /* renamed from: d */
    private int f27845d;

    /* renamed from: e */
    private AbstractC8640b f27846e;

    /* renamed from: c */
    private int f27844c = 0;

    /* renamed from: a */
    private ArrayList<CareerBean> f27842a = new ArrayList<>();

    /* renamed from: com.one.cucumber.adapter.CareerAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8640b {
        /* renamed from: a */
        void mo39089a(String str, int i, int i2);
    }

    public CareerAdapter(int i) {
        this.f27843b = i;
    }

    /* renamed from: a */
    public void m41998a(ArrayList<CareerBean> arrayList) {
        this.f27842a = arrayList;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m42002a(int i, ArrayList<CareerBean> arrayList) {
        this.f27842a = arrayList;
        this.f27845d = i;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8639a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.career_chioce_item, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8639a(inflate);
    }

    /* renamed from: a */
    public void m42003a(int i) {
        this.f27844c = i;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8639a aVar, int i) {
        if (this.f27843b == 1) {
            aVar.f27847a.setText(this.f27842a.get(i).getName());
            if (this.f27844c == i) {
                aVar.f27847a.setTextColor(ContextCompat.getColor(aVar.itemView.getContext(), C8607R.color.dd_title));
                aVar.itemView.setBackgroundColor(aVar.itemView.getResources().getColor(C8607R.color.dd_theme));
            } else {
                aVar.f27847a.setTextColor(ContextCompat.getColor(aVar.itemView.getContext(), C8607R.color.dd_desc));
                aVar.itemView.setBackgroundColor(aVar.itemView.getResources().getColor(C8607R.color.dd_form_bg));
            }
        } else {
            aVar.f27847a.setTextColor(ContextCompat.getColor(aVar.itemView.getContext(), C8607R.color.dd_title));
            aVar.f27847a.setText(this.f27842a.get(this.f27845d).getCareerChildBeans().get(i).getName());
            aVar.itemView.setBackgroundColor(aVar.itemView.getResources().getColor(C8607R.color.layer_background));
            if (this.f27842a.get(this.f27845d).getCareerChildBeans().get(i).isSelect()) {
                aVar.f27848b.setVisibility(0);
            } else {
                aVar.f27848b.setVisibility(8);
            }
        }
        aVar.itemView.setTag(Integer.valueOf(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f27843b == 1) {
            return this.f27842a.size();
        }
        if (this.f27842a.size() == 0) {
            return 0;
        }
        return this.f27842a.get(this.f27845d).getCareerChildBeans().size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8640b bVar = this.f27846e;
        if (bVar == null) {
            return;
        }
        if (this.f27843b == 1) {
            bVar.mo39089a(this.f27842a.get(((Integer) view.getTag()).intValue()).getName(), this.f27845d, ((Integer) view.getTag()).intValue());
        } else {
            bVar.mo39089a(this.f27842a.get(this.f27845d).getCareerChildBeans().get(((Integer) view.getTag()).intValue()).getName(), this.f27845d, ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CareerAdapter$a */
    /* loaded from: classes4.dex */
    public class C8639a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f27847a;

        /* renamed from: b */
        ImageView f27848b;

        public C8639a(View view) {
            super(view);
            this.f27847a = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f27848b = (ImageView) view.findViewById(C8607R.C8610id.iv_check);
        }
    }

    /* renamed from: a */
    public void m41999a(AbstractC8640b bVar) {
        this.f27846e = bVar;
    }
}
