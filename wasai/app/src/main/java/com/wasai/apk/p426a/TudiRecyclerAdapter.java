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
import com.wasai.apk.bean.TudiBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ax */
/* loaded from: classes2.dex */
public class TudiRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19601a;

    /* renamed from: b */
    private List<TudiBean> f19602b = new ArrayList();

    public TudiRecyclerAdapter(Activity activity) {
        this.f19601a = activity;
    }

    /* renamed from: a */
    public void m4948a(List<TudiBean> list) {
        this.f19602b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4675a(LayoutInflater.from(this.f19601a).inflate(R.layout.item_tudi_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final TudiBean tudiBean = this.f19602b.get(i);
        C4675a aVar = (C4675a) xVar;
        if (tudiBean != null) {
            String str = tudiBean.t_nickName;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19606b.setText(str);
            }
            String str2 = tudiBean.t_create_time;
            if (!TextUtils.isEmpty(str2)) {
                TextView textView = aVar.f19607c;
                textView.setText(str2 + "注册");
            } else {
                aVar.f19607c.setText((CharSequence) null);
            }
            String str3 = tudiBean.t_handImg;
            if (!TextUtils.isEmpty(str3)) {
                ImageLoadHelper.m4391b(this.f19601a, str3, aVar.f19605a, DevicesUtil.m3873a(this.f19601a, 40.0f), DevicesUtil.m3873a(this.f19601a, 40.0f));
            } else {
                aVar.f19605a.setImageResource(R.drawable.default_head_img);
            }
            aVar.f19612h.setText(this.f19601a.getString(R.string.earn_gold_des) + tudiBean.spreadMoney);
            aVar.f19610f.setText(this.f19601a.getString(R.string.total_charge) + tudiBean.totalStorageGold);
            aVar.f19611g.setText(this.f19601a.getString(R.string.left_money) + tudiBean.balance);
            int i2 = tudiBean.t_role;
            int i3 = tudiBean.t_sex;
            if (i3 == 0) {
                if (i2 == 1) {
                    aVar.f19613i.setTextColor(this.f19601a.getResources().getColor(R.color.black_333333));
                    aVar.f19613i.setText("已通过认证");
                } else {
                    aVar.f19613i.setText("未通过认证");
                    aVar.f19613i.setTextColor(this.f19601a.getResources().getColor(R.color.red_fe0000));
                }
            } else if (i3 == 1) {
                if (Float.valueOf(tudiBean.totalStorageGold).floatValue() > 0.0f) {
                    aVar.f19613i.setTextColor(this.f19601a.getResources().getColor(R.color.black_333333));
                    aVar.f19613i.setText("已充值");
                } else {
                    aVar.f19613i.setText("未充值");
                    aVar.f19613i.setTextColor(this.f19601a.getResources().getColor(R.color.red_fe0000));
                }
            }
            aVar.f19609e.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ax.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i4 = tudiBean.f22059ID;
                    if (i4 > 0) {
                        ActorUserInfoActivity.start(TudiRecyclerAdapter.this.f19601a, i4);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<TudiBean> list = this.f19602b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: TudiRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ax$a */
    /* loaded from: classes2.dex */
    class C4675a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19605a;

        /* renamed from: b */
        TextView f19606b;

        /* renamed from: c */
        TextView f19607c;

        /* renamed from: d */
        ImageView f19608d;

        /* renamed from: e */
        View f19609e;

        /* renamed from: f */
        TextView f19610f;

        /* renamed from: g */
        TextView f19611g;

        /* renamed from: h */
        TextView f19612h;

        /* renamed from: i */
        TextView f19613i;

        C4675a(View view) {
            super(view);
            this.f19605a = (ImageView) view.findViewById(R.id.header_iv);
            this.f19606b = (TextView) view.findViewById(R.id.name_tv);
            this.f19607c = (TextView) view.findViewById(R.id.time_tv);
            this.f19608d = (ImageView) view.findViewById(R.id.have_verify_iv);
            this.f19609e = view.findViewById(R.id.content_ll);
            this.f19610f = (TextView) view.findViewById(R.id.total_tv);
            this.f19611g = (TextView) view.findViewById(R.id.left_tv);
            this.f19612h = (TextView) view.findViewById(R.id.contribute_tv);
            this.f19613i = (TextView) view.findViewById(R.id.tv_show);
        }
    }
}
