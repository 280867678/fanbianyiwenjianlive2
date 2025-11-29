package com.wasai.apk.p426a;

import android.app.Activity;
import android.graphics.Color;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.bean.RewardBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ac */
/* loaded from: classes2.dex */
public class InviteRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19360a;

    /* renamed from: b */
    private List<RewardBean> f19361b = new ArrayList();

    public InviteRecyclerAdapter(Activity activity) {
        this.f19360a = activity;
    }

    /* renamed from: a */
    public void m5025a(List<RewardBean> list) {
        this.f19361b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4613a(LayoutInflater.from(this.f19360a).inflate(R.layout.item_invite_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        final RewardBean rewardBean = this.f19361b.get(i);
        C4613a aVar = (C4613a) xVar;
        if (rewardBean != null) {
            TextView textView = aVar.f19364a;
            textView.setText(String.valueOf(i + 1) + ".");
            switch (i) {
                case 0:
                    str = "#FF9C07";
                    break;
                case 1:
                    str = "#B85D38";
                    break;
                case 2:
                    str = "#7C7C7C";
                    break;
                default:
                    str = "#999999";
                    break;
            }
            aVar.f19364a.setTextColor(Color.parseColor(str));
            String str2 = rewardBean.t_handImg;
            if (!TextUtils.isEmpty(str2)) {
                ImageLoadHelper.m4391b(this.f19360a, str2, aVar.f19365b, DevicesUtil.m3873a(this.f19360a, 50.0f), DevicesUtil.m3873a(this.f19360a, 50.0f));
            } else {
                aVar.f19365b.setImageResource(R.drawable.default_head_img);
            }
            String str3 = rewardBean.t_nickName;
            if (!TextUtils.isEmpty(str3)) {
                aVar.f19366c.setText(str3);
            }
            aVar.f19367d.setText(String.valueOf(rewardBean.totalGold));
            aVar.f19368e.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ac.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i2 = rewardBean.t_id;
                    if (i2 > 0) {
                        ActorUserInfoActivity.start(InviteRecyclerAdapter.this.f19360a, i2);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<RewardBean> list = this.f19361b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: InviteRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ac$a */
    /* loaded from: classes2.dex */
    class C4613a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19364a;

        /* renamed from: b */
        ImageView f19365b;

        /* renamed from: c */
        TextView f19366c;

        /* renamed from: d */
        TextView f19367d;

        /* renamed from: e */
        View f19368e;

        C4613a(View view) {
            super(view);
            this.f19364a = (TextView) view.findViewById(R.id.number_tv);
            this.f19365b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19366c = (TextView) view.findViewById(R.id.name_tv);
            this.f19367d = (TextView) view.findViewById(R.id.gold_tv);
            this.f19368e = view.findViewById(R.id.content_rl);
        }
    }
}
