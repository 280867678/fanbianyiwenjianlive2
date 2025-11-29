package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ActorEarnDetailListBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.e */
/* loaded from: classes2.dex */
public class ActorEarnDetailRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19869a;

    /* renamed from: b */
    private List<ActorEarnDetailListBean> f19870b = new ArrayList();

    public ActorEarnDetailRecyclerAdapter(BaseActivity baseActivity) {
        this.f19869a = baseActivity;
    }

    /* renamed from: a */
    public void m4879a(List<ActorEarnDetailListBean> list) {
        this.f19870b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4736a(LayoutInflater.from(this.f19869a).inflate(R.layout.item_actor_earn_detail_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        ActorEarnDetailListBean actorEarnDetailListBean = this.f19870b.get(i);
        C4736a aVar = (C4736a) xVar;
        if (actorEarnDetailListBean != null) {
            aVar.f19871a.setText(actorEarnDetailListBean.totalGold + this.f19869a.getResources().getString(R.string.gold));
            String str = actorEarnDetailListBean.t_change_time;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19872b.setText(str);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActorEarnDetailListBean> list = this.f19870b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ActorEarnDetailRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.e$a */
    /* loaded from: classes2.dex */
    class C4736a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19871a;

        /* renamed from: b */
        TextView f19872b;

        C4736a(View view) {
            super(view);
            this.f19871a = (TextView) view.findViewById(R.id.gold_tv);
            this.f19872b = (TextView) view.findViewById(R.id.time_tv);
        }
    }
}
