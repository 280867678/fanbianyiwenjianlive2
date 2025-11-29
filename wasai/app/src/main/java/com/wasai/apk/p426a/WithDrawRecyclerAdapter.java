package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.ChargeListBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.bf */
/* loaded from: classes2.dex */
public class WithDrawRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19773a;

    /* renamed from: b */
    private List<ChargeListBean> f19774b = new ArrayList();

    /* renamed from: c */
    private ChargeListBean f19775c;

    /* renamed from: d */
    private AbstractC4714b f19776d;

    /* compiled from: WithDrawRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.bf$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4714b {
        /* renamed from: a */
        void mo4549a(ChargeListBean chargeListBean);
    }

    public WithDrawRecyclerAdapter(Activity activity) {
        this.f19773a = activity;
    }

    /* renamed from: a */
    public void m4902a(List<ChargeListBean> list) {
        this.f19775c = null;
        this.f19774b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4713a(LayoutInflater.from(this.f19773a).inflate(R.layout.item_with_draw_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        ChargeListBean chargeListBean = this.f19774b.get(i);
        C4713a aVar = (C4713a) xVar;
        if (chargeListBean != null) {
            aVar.f19780b.setText(chargeListBean.t_gold + this.f19773a.getResources().getString(R.string.gold));
            aVar.f19781c.setText(chargeListBean.t_money + this.f19773a.getResources().getString(R.string.rmb));
            if (chargeListBean.isSelected) {
                aVar.f19779a.setSelected(true);
                aVar.f19781c.setSelected(true);
                aVar.f19780b.setSelected(true);
                this.f19775c = chargeListBean;
                AbstractC4714b bVar = this.f19776d;
                if (bVar != null) {
                    bVar.mo4549a(chargeListBean);
                }
            } else {
                aVar.f19779a.setSelected(false);
                aVar.f19781c.setSelected(false);
                aVar.f19780b.setSelected(false);
            }
            aVar.f19779a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bf.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    for (int i2 = 0; i2 < WithDrawRecyclerAdapter.this.f19774b.size(); i2++) {
                        if (i2 == i) {
                            ChargeListBean chargeListBean2 = (ChargeListBean) WithDrawRecyclerAdapter.this.f19774b.get(i2);
                            chargeListBean2.isSelected = true;
                            if (WithDrawRecyclerAdapter.this.f19776d != null) {
                                WithDrawRecyclerAdapter.this.f19776d.mo4549a(chargeListBean2);
                            }
                        } else {
                            ((ChargeListBean) WithDrawRecyclerAdapter.this.f19774b.get(i2)).isSelected = false;
                        }
                    }
                    WithDrawRecyclerAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ChargeListBean> list = this.f19774b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: WithDrawRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.bf$a */
    /* loaded from: classes2.dex */
    class C4713a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19779a;

        /* renamed from: b */
        TextView f19780b;

        /* renamed from: c */
        TextView f19781c;

        C4713a(View view) {
            super(view);
            this.f19779a = view.findViewById(R.id.content_ll);
            this.f19780b = (TextView) view.findViewById(R.id.gold_tv);
            this.f19781c = (TextView) view.findViewById(R.id.money_tv);
        }
    }

    /* renamed from: a */
    public ChargeListBean m4905a() {
        return this.f19775c;
    }

    /* renamed from: a */
    public void m4904a(AbstractC4714b bVar) {
        this.f19776d = bVar;
    }
}
