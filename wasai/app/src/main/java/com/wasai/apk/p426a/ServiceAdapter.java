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
import com.wasai.apk.bean.ServiceBean;
import com.wasai.apk.p429d.FloatingMessageManager;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.as */
/* loaded from: classes2.dex */
public class ServiceAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19564a;

    /* renamed from: b */
    private List<ServiceBean> f19565b = new ArrayList();

    public ServiceAdapter(BaseActivity baseActivity) {
        this.f19564a = baseActivity;
    }

    /* renamed from: a */
    public void m4959a(List<ServiceBean> list) {
        this.f19565b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4665a(LayoutInflater.from(this.f19564a).inflate(R.layout.item_service_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final ServiceBean serviceBean = this.f19565b.get(i);
        final C4665a aVar = (C4665a) xVar;
        if (TextUtils.isEmpty(serviceBean.t_handImg) || serviceBean.t_handImg.contains("null")) {
            aVar.f19571c.setImageResource(R.drawable.default_head_img);
        } else {
            ImageLoadHelper.m4390c(this.f19564a, serviceBean.t_handImg, aVar.f19571c);
        }
        aVar.f19570b.setText((TextUtils.isEmpty(serviceBean.nickName) || serviceBean.nickName.contains("null")) ? "哇塞客服" : serviceBean.nickName);
        aVar.f19569a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.as.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int parseInt;
                String valueOf = String.valueOf(serviceBean.t_id);
                if (!TextUtils.isEmpty(valueOf) && TextUtils.isDigitsOnly(valueOf) && (parseInt = Integer.parseInt(valueOf)) > 0) {
                    String str = serviceBean.nickName;
                    if (TextUtils.isEmpty(str) || str.contains("null")) {
                        str = aVar.f19570b.getText().toString();
                    }
                    IMHelper.m4421a(ServiceAdapter.this.f19564a, str, parseInt, true);
                    FloatingMessageManager.m4437a(valueOf);
                }
            }
        });
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        return this.f19565b.size();
    }

    /* compiled from: ServiceAdapter.java */
    /* renamed from: com.wasai.apk.a.as$a */
    /* loaded from: classes2.dex */
    static class C4665a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19569a;

        /* renamed from: b */
        TextView f19570b;

        /* renamed from: c */
        ImageView f19571c;

        public C4665a(View view) {
            super(view);
            this.f19569a = view.findViewById(R.id.content_ll);
            this.f19570b = (TextView) view.findViewById(R.id.title_tv);
            this.f19571c = (ImageView) view.findViewById(R.id.header_iv);
        }
    }
}
