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
import com.wasai.apk.bean.GiftPackBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.r */
/* loaded from: classes2.dex */
public class GiftPackRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19986a;

    /* renamed from: b */
    private List<GiftPackBean> f19987b = new ArrayList();

    public GiftPackRecyclerAdapter(BaseActivity baseActivity) {
        this.f19986a = baseActivity;
    }

    /* renamed from: a */
    public void m4831a(List<GiftPackBean> list) {
        this.f19987b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4760a(LayoutInflater.from(this.f19986a).inflate(R.layout.item_gift_pack_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        GiftPackBean giftPackBean = this.f19987b.get(i);
        C4760a aVar = (C4760a) xVar;
        if (giftPackBean != null) {
            String str = giftPackBean.t_gift_still_url;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4395a(this.f19986a, str, aVar.f19989b, DevicesUtil.m3873a(this.f19986a, 65.0f), DevicesUtil.m3873a(this.f19986a, 65.0f));
            }
            if (!TextUtils.isEmpty(giftPackBean.t_gift_name)) {
                aVar.f19990c.setText(giftPackBean.t_gift_name);
            }
            int i2 = giftPackBean.totalCount;
            aVar.f19991d.setText(this.f19986a.getResources().getString(R.string.multi) + i2);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<GiftPackBean> list = this.f19987b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: GiftPackRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.r$a */
    /* loaded from: classes2.dex */
    class C4760a extends RecyclerView.AbstractC0681x {

        /* renamed from: b */
        private ImageView f19989b;

        /* renamed from: c */
        private TextView f19990c;

        /* renamed from: d */
        private TextView f19991d;

        C4760a(View view) {
            super(view);
            this.f19989b = (ImageView) view.findViewById(R.id.gift_iv);
            this.f19990c = (TextView) view.findViewById(R.id.name_tv);
            this.f19991d = (TextView) view.findViewById(R.id.number_tv);
        }
    }
}
