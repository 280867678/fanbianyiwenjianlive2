package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.IllegalDataBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.bd */
/* loaded from: classes2.dex */
public class ViolationRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19758a;

    /* renamed from: b */
    private List<IllegalDataBean> f19759b = new ArrayList();

    public ViolationRecyclerAdapter(Activity activity) {
        this.f19758a = activity;
    }

    /* renamed from: a */
    public void m4907a(List<IllegalDataBean> list) {
        this.f19759b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4710a(LayoutInflater.from(this.f19758a).inflate(R.layout.violation_item, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        C4710a aVar = (C4710a) xVar;
        if (i > 0) {
            IllegalDataBean illegalDataBean = this.f19759b.get(i - 1);
            TextView textView = aVar.f19760a;
            textView.setText(illegalDataBean.t_idcard + "");
            aVar.f19761b.setText(illegalDataBean.t_nickName);
            aVar.f19762c.setText(illegalDataBean.t_context);
            aVar.f19763d.setText(illegalDataBean.t_time);
            aVar.f19760a.setTextColor(-16777216);
            aVar.f19761b.setTextColor(-16777216);
            aVar.f19762c.setTextColor(-16777216);
            aVar.f19763d.setTextColor(-16777216);
            return;
        }
        aVar.f19760a.setText("ID");
        aVar.f19761b.setText("昵称");
        aVar.f19762c.setText("封号原因");
        aVar.f19763d.setText("时长");
        aVar.f19760a.setTextColor(-8618884);
        aVar.f19761b.setTextColor(-8618884);
        aVar.f19762c.setTextColor(-8618884);
        aVar.f19763d.setTextColor(-8618884);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<IllegalDataBean> list = this.f19759b;
        if (list != null) {
            return 1 + list.size();
        }
        return 1;
    }

    /* compiled from: ViolationRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.bd$a */
    /* loaded from: classes2.dex */
    class C4710a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19760a;

        /* renamed from: b */
        TextView f19761b;

        /* renamed from: c */
        TextView f19762c;

        /* renamed from: d */
        TextView f19763d;

        C4710a(View view) {
            super(view);
            this.f19760a = (TextView) view.findViewById(R.id.uset_id);
            this.f19761b = (TextView) view.findViewById(R.id.uset_nick);
            this.f19762c = (TextView) view.findViewById(R.id.uset_yy);
            this.f19763d = (TextView) view.findViewById(R.id.uset_time);
        }
    }
}
