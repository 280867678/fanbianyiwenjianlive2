package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.PayOptionBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.aj */
/* loaded from: classes2.dex */
public class PayOptionRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19459a;

    /* renamed from: b */
    private List<PayOptionBean> f19460b = new ArrayList();

    /* renamed from: c */
    private AbstractC4640b f19461c;

    /* compiled from: PayOptionRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aj$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4640b {
        /* renamed from: a */
        void mo4742a(PayOptionBean payOptionBean);
    }

    public PayOptionRecyclerAdapter(Activity activity) {
        this.f19459a = activity;
    }

    /* renamed from: a */
    public void m4992a(List<PayOptionBean> list) {
        this.f19460b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4639a(LayoutInflater.from(this.f19459a).inflate(R.layout.item_pay_option_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final PayOptionBean payOptionBean = this.f19460b.get(i);
        C4639a aVar = (C4639a) xVar;
        if (payOptionBean != null) {
            ImageLoadHelper.m4396a(this.f19459a, payOptionBean.payIcon, aVar.f19466b);
            aVar.f19467c.setText(payOptionBean.payName);
            if (payOptionBean.isSelected) {
                aVar.f19468d.setSelected(true);
                AbstractC4640b bVar = this.f19461c;
                if (bVar != null) {
                    bVar.mo4742a(payOptionBean);
                }
            } else {
                aVar.f19468d.setSelected(false);
            }
            aVar.f19465a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.aj.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!payOptionBean.isSelected) {
                        int i2 = 0;
                        while (i2 < PayOptionRecyclerAdapter.this.f19460b.size()) {
                            ((PayOptionBean) PayOptionRecyclerAdapter.this.f19460b.get(i2)).isSelected = i2 == i;
                            i2++;
                        }
                        PayOptionRecyclerAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<PayOptionBean> list = this.f19460b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: PayOptionRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aj$a */
    /* loaded from: classes2.dex */
    class C4639a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        RelativeLayout f19465a;

        /* renamed from: b */
        ImageView f19466b;

        /* renamed from: c */
        TextView f19467c;

        /* renamed from: d */
        ImageView f19468d;

        C4639a(View view) {
            super(view);
            this.f19465a = (RelativeLayout) view.findViewById(R.id.content_rl);
            this.f19466b = (ImageView) view.findViewById(R.id.icon_iv);
            this.f19467c = (TextView) view.findViewById(R.id.name_tv);
            this.f19468d = (ImageView) view.findViewById(R.id.check_iv);
        }
    }

    /* renamed from: a */
    public void m4994a(AbstractC4640b bVar) {
        this.f19461c = bVar;
    }
}
