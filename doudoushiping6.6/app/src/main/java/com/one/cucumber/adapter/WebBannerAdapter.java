package com.one.cucumber.adapter;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.example.library.banner.BannerLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10624ag;
import java.util.List;

/* loaded from: classes4.dex */
public class WebBannerAdapter extends RecyclerView.Adapter<C8767a> {

    /* renamed from: a */
    private Context f28495a;

    /* renamed from: b */
    private List<String> f28496b;

    /* renamed from: c */
    private BannerLayout.AbstractC4632a f28497c;

    public WebBannerAdapter(Context context, List<String> list) {
        this.f28495a = context;
        this.f28496b = list;
    }

    public void setOnBannerItemClickListener(BannerLayout.AbstractC4632a aVar) {
        this.f28497c = aVar;
    }

    /* renamed from: a */
    public C8767a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C8767a(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_image, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C8767a aVar, int i) {
        List<String> list = this.f28496b;
        if (list != null && !list.isEmpty()) {
            final int size = i % this.f28496b.size();
            String str = this.f28496b.get(size);
            ImageView imageView = aVar.f28500a;
            C10624ag.m36654d(C8915i.m41417a(1002) + str);
            C8930b.m41336b(imageView, str);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.WebBannerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (WebBannerAdapter.this.f28497c != null) {
                        WebBannerAdapter.this.f28497c.m55323a(size);
                    }
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f28496b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.WebBannerAdapter$a */
    /* loaded from: classes4.dex */
    public class C8767a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f28500a;

        C8767a(View view) {
            super(view);
            this.f28500a = (ImageView) view.findViewById(C8607R.C8610id.image);
        }
    }
}
