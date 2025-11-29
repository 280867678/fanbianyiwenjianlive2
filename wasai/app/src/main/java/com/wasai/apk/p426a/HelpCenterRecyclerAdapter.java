package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.HelpCenterBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.v */
/* loaded from: classes2.dex */
public class HelpCenterRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f20017a;

    /* renamed from: b */
    private List<HelpCenterBean> f20018b = new ArrayList();

    public HelpCenterRecyclerAdapter(BaseActivity baseActivity) {
        this.f20017a = baseActivity;
    }

    /* renamed from: a */
    public void m4817a(List<HelpCenterBean> list) {
        this.f20018b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4768a(LayoutInflater.from(this.f20017a).inflate(R.layout.item_help_center_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        HelpCenterBean helpCenterBean = this.f20018b.get(i);
        final C4768a aVar = (C4768a) xVar;
        if (helpCenterBean != null) {
            aVar.f20022b.setText(helpCenterBean.t_title);
            aVar.f20023c.setText(helpCenterBean.t_content);
            aVar.f20024d.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.v.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aVar.f20023c.getVisibility() != 0) {
                        aVar.f20021a.setSelected(true);
                        aVar.f20023c.setVisibility(0);
                        return;
                    }
                    aVar.f20021a.setSelected(false);
                    aVar.f20023c.setVisibility(8);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<HelpCenterBean> list = this.f20018b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: HelpCenterRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.v$a */
    /* loaded from: classes2.dex */
    class C4768a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f20021a;

        /* renamed from: b */
        TextView f20022b;

        /* renamed from: c */
        TextView f20023c;

        /* renamed from: d */
        RelativeLayout f20024d;

        C4768a(View view) {
            super(view);
            this.f20021a = (ImageView) view.findViewById(R.id.arrow_iv);
            this.f20022b = (TextView) view.findViewById(R.id.title_tv);
            this.f20023c = (TextView) view.findViewById(R.id.content_tv);
            this.f20024d = (RelativeLayout) view.findViewById(R.id.title_rl);
        }
    }
}
