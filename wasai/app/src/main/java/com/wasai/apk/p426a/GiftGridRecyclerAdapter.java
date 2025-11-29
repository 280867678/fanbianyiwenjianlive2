package com.wasai.apk.p426a;

import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.q */
/* loaded from: classes2.dex */
public class GiftGridRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19973a;

    /* renamed from: b */
    private List<GiftBean> f19974b = new ArrayList();

    /* renamed from: c */
    private int f19975c;

    /* renamed from: d */
    private AbstractC4759b f19976d;

    /* compiled from: GiftGridRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.q$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4759b {
        /* renamed from: a */
        void mo4824a(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GiftGridRecyclerAdapter(Context context, int i) {
        this.f19973a = context;
        this.f19975c = i;
    }

    /* renamed from: a */
    public void m4833a(List<GiftBean> list) {
        this.f19974b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4758a(LayoutInflater.from(this.f19973a).inflate(R.layout.item_gift_grid_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final GiftBean giftBean = this.f19974b.get(i);
        C4758a aVar = (C4758a) xVar;
        if (giftBean != null) {
            String str = giftBean.t_gift_still_url;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4395a(this.f19973a, str, aVar.f19981b, DevicesUtil.m3873a(this.f19973a, 46.0f), DevicesUtil.m3873a(this.f19973a, 46.0f));
            }
            if (!TextUtils.isEmpty(giftBean.t_gift_name)) {
                aVar.f19982c.setText(giftBean.t_gift_name);
            }
            int i2 = giftBean.t_gift_gold;
            aVar.f19983d.setText(i2 + this.f19973a.getResources().getString(R.string.gold));
            if (giftBean.isSelected) {
                aVar.f19984e.setVisibility(0);
            } else {
                aVar.f19984e.setVisibility(8);
            }
            aVar.f19980a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.q.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!giftBean.isSelected && GiftGridRecyclerAdapter.this.f19976d != null) {
                        GiftGridRecyclerAdapter.this.f19976d.mo4824a(i, GiftGridRecyclerAdapter.this.f19975c);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<GiftBean> list = this.f19974b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: GiftGridRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.q$a */
    /* loaded from: classes2.dex */
    class C4758a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19980a;

        /* renamed from: b */
        ImageView f19981b;

        /* renamed from: c */
        TextView f19982c;

        /* renamed from: d */
        TextView f19983d;

        /* renamed from: e */
        View f19984e;

        C4758a(View view) {
            super(view);
            this.f19980a = view.findViewById(R.id.content_rl);
            this.f19981b = (ImageView) view.findViewById(R.id.gift_iv);
            this.f19982c = (TextView) view.findViewById(R.id.name_tv);
            this.f19983d = (TextView) view.findViewById(R.id.gold_tv);
            this.f19984e = view.findViewById(R.id.rect_v);
        }
    }

    /* renamed from: a */
    public void m4835a(AbstractC4759b bVar) {
        this.f19976d = bVar;
    }
}
