package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.SearchBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ap */
/* loaded from: classes2.dex */
public class SearchRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19530a;

    /* renamed from: b */
    private List<SearchBean> f19531b = new ArrayList();

    public SearchRecyclerAdapter(BaseActivity baseActivity) {
        this.f19530a = baseActivity;
    }

    /* renamed from: a */
    public void m4971a(List<SearchBean> list) {
        this.f19531b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4658a(LayoutInflater.from(this.f19530a).inflate(R.layout.item_search_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final SearchBean searchBean = this.f19531b.get(i);
        C4658a aVar = (C4658a) xVar;
        if (searchBean != null) {
            String str = searchBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4395a(this.f19530a, str, aVar.f19535b, DevicesUtil.m3873a(this.f19530a, 80.0f), DevicesUtil.m3873a(this.f19530a, 72.0f));
            } else {
                aVar.f19535b.setImageResource(R.drawable.default_head_img);
            }
            String str2 = searchBean.t_nickName;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19537d.setText(str2);
            }
            int i2 = searchBean.t_online;
            if (i2 == 0) {
                aVar.f19536c.setText(this.f19530a.getResources().getString(R.string.free));
                aVar.f19536c.setBackgroundResource(R.drawable.shape_search_state_text_background);
            } else if (i2 == 1) {
                aVar.f19536c.setText(this.f19530a.getResources().getString(R.string.busy));
                aVar.f19536c.setBackgroundResource(R.drawable.shape_search_state_text_background);
            } else if (i2 == 2) {
                aVar.f19536c.setText(this.f19530a.getResources().getString(R.string.offline));
                aVar.f19536c.setBackgroundResource(R.drawable.shape_search_state_gray_text_background);
            }
            aVar.f19538e.setText(this.f19530a.getResources().getString(R.string.chat_number_one) + searchBean.t_idcard);
            aVar.f19534a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ap.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(SearchRecyclerAdapter.this.f19530a, searchBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SearchBean> list = this.f19531b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SearchRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ap$a */
    /* loaded from: classes2.dex */
    class C4658a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19534a;

        /* renamed from: b */
        ImageView f19535b;

        /* renamed from: c */
        TextView f19536c;

        /* renamed from: d */
        TextView f19537d;

        /* renamed from: e */
        TextView f19538e;

        /* renamed from: f */
        ImageView f19539f;

        C4658a(View view) {
            super(view);
            this.f19534a = view.findViewById(R.id.content_ll);
            this.f19535b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19536c = (TextView) view.findViewById(R.id.state_tv);
            this.f19537d = (TextView) view.findViewById(R.id.title_tv);
            this.f19538e = (TextView) view.findViewById(R.id.id_tv);
            this.f19539f = (ImageView) view.findViewById(R.id.verify_iv);
        }
    }
}
