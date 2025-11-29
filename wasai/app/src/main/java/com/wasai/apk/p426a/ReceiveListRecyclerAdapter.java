package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ReceiveListBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.an */
/* loaded from: classes2.dex */
public class ReceiveListRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19513a;

    /* renamed from: b */
    private List<ReceiveListBean> f19514b = new ArrayList();

    public ReceiveListRecyclerAdapter(BaseActivity baseActivity) {
        this.f19513a = baseActivity;
    }

    /* renamed from: a */
    public void m4979a(List<ReceiveListBean> list) {
        this.f19514b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4653a(LayoutInflater.from(this.f19513a).inflate(R.layout.item_receive_gift_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        ReceiveListBean receiveListBean = this.f19514b.get(i);
        C4653a aVar = (C4653a) xVar;
        if (receiveListBean != null) {
            String str = receiveListBean.t_nickName;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19516b.setText(str);
            }
            String str2 = receiveListBean.t_create_time;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19517c.setText(str2);
            }
            String str3 = receiveListBean.t_handImg;
            if (!TextUtils.isEmpty(str3)) {
                ImageLoadHelper.m4391b(this.f19513a, str3, aVar.f19515a, DevicesUtil.m3873a(this.f19513a, 50.0f), DevicesUtil.m3873a(this.f19513a, 50.0f));
            } else {
                aVar.f19515a.setImageResource(R.drawable.default_head_img);
            }
            String str4 = receiveListBean.t_gift_still_url;
            int i2 = receiveListBean.t_consume_type;
            int i3 = receiveListBean.t_amount;
            if (i2 == 7) {
                aVar.f19518d.setImageResource(R.drawable.image_red_pack);
                if (i3 > 0) {
                    aVar.f19519e.setText(String.valueOf(i3));
                    aVar.f19519e.setVisibility(0);
                    return;
                }
                aVar.f19519e.setVisibility(8);
            } else if (i2 == 9) {
                aVar.f19519e.setVisibility(8);
                if (!TextUtils.isEmpty(str4)) {
                    ImageLoadHelper.m4395a(this.f19513a, str4, aVar.f19518d, DevicesUtil.m3873a(this.f19513a, 44.0f), DevicesUtil.m3873a(this.f19513a, 38.0f));
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ReceiveListBean> list = this.f19514b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ReceiveListRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.an$a */
    /* loaded from: classes2.dex */
    class C4653a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19515a;

        /* renamed from: b */
        TextView f19516b;

        /* renamed from: c */
        TextView f19517c;

        /* renamed from: d */
        ImageView f19518d;

        /* renamed from: e */
        TextView f19519e;

        C4653a(View view) {
            super(view);
            this.f19515a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19516b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19517c = (TextView) view.findViewById(R.id.time_tv);
            this.f19518d = (ImageView) view.findViewById(R.id.gift_iv);
            this.f19519e = (TextView) view.findViewById(R.id.amount_tv);
        }
    }
}
