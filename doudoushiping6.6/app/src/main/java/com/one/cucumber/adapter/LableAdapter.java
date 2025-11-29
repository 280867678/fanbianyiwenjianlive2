package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.utils.C10624ag;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class LableAdapter extends RecyclerView.Adapter<C8697a> implements View.OnClickListener {

    /* renamed from: a */
    private static final String f28162a = "LableAdapter";

    /* renamed from: b */
    private ArrayList<LabelSearch> f28163b;

    /* renamed from: c */
    private AbstractC8698b f28164c;

    /* renamed from: com.one.cucumber.adapter.LableAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8698b {
        /* renamed from: a */
        void m41866a(View view, int i);
    }

    public LableAdapter() {
        this.f28163b = new ArrayList<>();
    }

    public LableAdapter(ArrayList<LabelSearch> arrayList) {
        this.f28163b = arrayList;
    }

    /* renamed from: a */
    public void m41867a(ArrayList<LabelSearch> arrayList) {
        this.f28163b = arrayList;
        try {
            arrayList.get(0).setChecked(true);
        } catch (Exception e) {
            e.printStackTrace();
            C10624ag.m36653d(f28162a, "setData: 数据获取错误");
        }
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8697a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.lable_item, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8697a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8697a aVar, int i) {
        boolean z;
        aVar.itemView.setTag(Integer.valueOf(i));
        aVar.f28165a.setText(this.f28163b.get(i).getPname());
        int i2 = 0;
        while (true) {
            if (i2 >= this.f28163b.get(i).getSubclass().size()) {
                z = false;
                break;
            } else if (this.f28163b.get(i).getSubclass().get(i2).isSelected()) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        aVar.f28166b.setBackgroundResource(z ? C8607R.color.color_FED900 : C8607R.color.white);
        if (this.f28163b.get(i).isChecked()) {
            aVar.f28166b.setBackgroundResource(C8607R.color.color_FED900);
            this.f28163b.get(i).setChecked(false);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28163b.size();
    }

    /* renamed from: a */
    public ArrayList<LabelSearch> m41870a() {
        return this.f28163b;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28164c != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            this.f28163b.get(intValue).setChecked(true);
            this.f28164c.m41866a(view, intValue);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.LableAdapter$a */
    /* loaded from: classes4.dex */
    public class C8697a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28165a;

        /* renamed from: b */
        LinearLayout f28166b;

        C8697a(View view) {
            super(view);
            this.f28165a = (TextView) view.findViewById(C8607R.C8610id.tv_lable);
            this.f28166b = (LinearLayout) view.findViewById(C8607R.C8610id.ll_bg);
        }
    }

    public void setOnClickItemListener(AbstractC8698b bVar) {
        this.f28164c = bVar;
    }
}
