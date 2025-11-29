package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.SendAllBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.wasai.apk.a.aq */
/* loaded from: classes2.dex */
public class SendAllRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19541a;

    /* renamed from: b */
    private List<SendAllBean> f19542b = new ArrayList();

    /* renamed from: c */
    private SendAllBean f19543c;

    public SendAllRecyclerAdapter(BaseActivity baseActivity) {
        this.f19541a = baseActivity;
    }

    /* renamed from: a */
    public void m4967a(List<SendAllBean> list) {
        this.f19542b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4660a(LayoutInflater.from(this.f19541a).inflate(R.layout.item_send_all, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final SendAllBean sendAllBean = this.f19542b.get(i);
        final C4660a aVar = (C4660a) xVar;
        if (sendAllBean != null) {
            aVar.f19549c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.aq.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i2;
                    Iterator it2 = SendAllRecyclerAdapter.this.f19542b.iterator();
                    while (true) {
                        i2 = 0;
                        if (!it2.hasNext()) {
                            break;
                        }
                        ((SendAllBean) it2.next()).isSelected = false;
                    }
                    SendAllRecyclerAdapter.this.notifyDataSetChanged();
                    SendAllBean sendAllBean2 = sendAllBean;
                    sendAllBean2.isSelected = true;
                    SendAllRecyclerAdapter.this.f19543c = sendAllBean2;
                    ImageView imageView = aVar.f19547a;
                    if (!sendAllBean.isSelected) {
                        i2 = 4;
                    }
                    imageView.setVisibility(i2);
                }
            });
            aVar.f19547a.setVisibility(sendAllBean.isSelected ? 0 : 4);
            aVar.f19548b.setText(sendAllBean.content);
        }
    }

    /* renamed from: a */
    public SendAllBean m4970a() {
        return this.f19543c;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SendAllBean> list = this.f19542b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SendAllRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aq$a */
    /* loaded from: classes2.dex */
    static class C4660a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        private ImageView f19547a;

        /* renamed from: b */
        private TextView f19548b;

        /* renamed from: c */
        private View f19549c;

        C4660a(View view) {
            super(view);
            this.f19549c = view;
            this.f19548b = (TextView) view.findViewById(R.id.tv_item_send_all);
            this.f19547a = (ImageView) view.findViewById(R.id.iv_item_send_all_selected);
        }
    }
}
