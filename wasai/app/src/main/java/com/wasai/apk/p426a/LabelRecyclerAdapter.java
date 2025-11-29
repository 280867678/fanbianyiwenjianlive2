package com.wasai.apk.p426a;

import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.LabelBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ad */
/* loaded from: classes2.dex */
public class LabelRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19370a;

    /* renamed from: b */
    private List<LabelBean> f19371b = new ArrayList();

    /* renamed from: c */
    private List<LabelBean> f19372c = new ArrayList();

    public LabelRecyclerAdapter(Context context) {
        this.f19370a = context;
    }

    /* renamed from: a */
    public void m5020a(List<LabelBean> list) {
        this.f19371b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4615a(LayoutInflater.from(this.f19370a).inflate(R.layout.item_reward_gold_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final LabelBean labelBean = this.f19371b.get(i);
        C4615a aVar = (C4615a) xVar;
        aVar.f19376a.setText(labelBean.t_label_name);
        if (labelBean.selected) {
            aVar.f19376a.setSelected(true);
            if (this.f19372c.size() < 2) {
                this.f19372c.add(labelBean);
            }
        } else {
            aVar.f19376a.setSelected(false);
        }
        aVar.f19376a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ad.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.isSelected()) {
                    view.setSelected(false);
                    LabelRecyclerAdapter.this.f19372c.remove(labelBean);
                } else if (LabelRecyclerAdapter.this.f19372c.size() < 2) {
                    LabelRecyclerAdapter.this.f19372c.add(labelBean);
                    view.setSelected(true);
                } else {
                    LabelRecyclerAdapter.this.m5023a(i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5023a(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f19371b.size(); i2++) {
            if (this.f19371b.get(i2).selected) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        int intValue = ((Integer) arrayList.get(0)).intValue();
        int intValue2 = ((Integer) arrayList.get(1)).intValue();
        if (i < intValue && i < intValue2) {
            int size = this.f19371b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                LabelBean labelBean = this.f19371b.get(size);
                if (labelBean.selected) {
                    labelBean.selected = false;
                    break;
                }
                size--;
            }
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f19371b.size()) {
                    break;
                }
                LabelBean labelBean2 = this.f19371b.get(i3);
                if (labelBean2.selected) {
                    labelBean2.selected = false;
                    break;
                }
                i3++;
            }
        }
        this.f19371b.get(i).selected = true;
        this.f19372c.clear();
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public List<LabelBean> m5024a() {
        return this.f19372c;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<LabelBean> list = this.f19371b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: LabelRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ad$a */
    /* loaded from: classes2.dex */
    class C4615a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19376a;

        C4615a(View view) {
            super(view);
            this.f19376a = (TextView) view.findViewById(R.id.gold_tv);
        }
    }
}
