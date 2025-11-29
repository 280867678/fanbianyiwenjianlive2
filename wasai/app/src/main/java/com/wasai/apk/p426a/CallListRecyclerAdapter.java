package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.bean.CallListBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.h */
/* loaded from: classes2.dex */
public class CallListRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19883a;

    /* renamed from: b */
    private List<CallListBean> f19884b = new ArrayList();

    public CallListRecyclerAdapter(Activity activity) {
        this.f19883a = activity;
    }

    /* renamed from: a */
    public void m4873a(List<CallListBean> list) {
        this.f19884b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4740a(LayoutInflater.from(this.f19883a).inflate(R.layout.item_call_list_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final CallListBean callListBean = this.f19884b.get(i);
        C4740a aVar = (C4740a) xVar;
        if (callListBean != null) {
            if (!TextUtils.isEmpty(callListBean.t_nickName)) {
                aVar.f19888b.setText(callListBean.t_nickName);
            }
            String str = callListBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f19883a, str, aVar.f19887a, DevicesUtil.m3873a(this.f19883a, 50.0f), DevicesUtil.m3873a(this.f19883a, 50.0f));
            } else {
                aVar.f19887a.setImageResource(R.drawable.default_head_img);
            }
            if (!TextUtils.isEmpty(callListBean.t_create_time)) {
                aVar.f19889c.setText(callListBean.t_create_time);
            }
            String str2 = callListBean.callType;
            int i2 = callListBean.t_call_time;
            if (i2 > 0) {
                if (str2.equals("1")) {
                    aVar.f19890d.setImageResource(R.drawable.call_out);
                } else {
                    aVar.f19890d.setImageResource(R.drawable.call_in);
                }
                aVar.f19891e.setText(this.f19883a.getResources().getString(R.string.call_time) + i2 + this.f19883a.getResources().getString(R.string.minute));
                aVar.f19891e.setTextColor(this.f19883a.getResources().getColor(R.color.gray_868686));
            } else {
                if (str2.equals("1")) {
                    aVar.f19890d.setImageResource(R.drawable.call_out_fail);
                } else {
                    aVar.f19890d.setImageResource(R.drawable.call_in_fail);
                }
                aVar.f19891e.setText(this.f19883a.getResources().getString(R.string.not_answer));
                aVar.f19891e.setTextColor(this.f19883a.getResources().getColor(R.color.main));
            }
            aVar.f19887a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.h.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(CallListRecyclerAdapter.this.f19883a, callListBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<CallListBean> list = this.f19884b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: CallListRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.h$a */
    /* loaded from: classes2.dex */
    class C4740a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19887a;

        /* renamed from: b */
        TextView f19888b;

        /* renamed from: c */
        TextView f19889c;

        /* renamed from: d */
        ImageView f19890d;

        /* renamed from: e */
        TextView f19891e;

        C4740a(View view) {
            super(view);
            this.f19887a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19888b = (TextView) view.findViewById(R.id.name_tv);
            this.f19889c = (TextView) view.findViewById(R.id.time_tv);
            this.f19890d = (ImageView) view.findViewById(R.id.des_iv);
            this.f19891e = (TextView) view.findViewById(R.id.des_tv);
        }
    }
}
