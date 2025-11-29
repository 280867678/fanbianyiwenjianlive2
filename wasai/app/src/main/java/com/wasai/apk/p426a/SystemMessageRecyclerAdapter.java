package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.SystemMessageBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.av */
/* loaded from: classes2.dex */
public class SystemMessageRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19586a;

    /* renamed from: b */
    private List<SystemMessageBean> f19587b = new ArrayList();

    public SystemMessageRecyclerAdapter(Activity activity) {
        this.f19586a = activity;
    }

    /* renamed from: a */
    public void m4953a(List<SystemMessageBean> list) {
        this.f19587b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4670a(LayoutInflater.from(this.f19586a).inflate(R.layout.item_system_message_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        SystemMessageBean systemMessageBean = this.f19587b.get(i);
        C4670a aVar = (C4670a) xVar;
        if (systemMessageBean != null) {
            String str = systemMessageBean.t_create_time;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19588a.setText(str);
            }
            String str2 = systemMessageBean.t_message_content;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19590c.setText(str2);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SystemMessageBean> list = this.f19587b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SystemMessageRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.av$a */
    /* loaded from: classes2.dex */
    class C4670a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19588a;

        /* renamed from: b */
        TextView f19589b;

        /* renamed from: c */
        TextView f19590c;

        C4670a(View view) {
            super(view);
            this.f19588a = (TextView) view.findViewById(R.id.time_tv);
            this.f19589b = (TextView) view.findViewById(R.id.title_tv);
            this.f19590c = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
