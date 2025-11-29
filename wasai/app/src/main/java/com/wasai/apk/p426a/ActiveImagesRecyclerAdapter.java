package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.p416ut.device.AidConstants;
import com.wasai.apk.R;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* renamed from: com.wasai.apk.a.c */
/* loaded from: classes2.dex */
public class ActiveImagesRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19788a;

    /* renamed from: b */
    private List<ActiveFileBean> f19789b = new ArrayList();

    /* renamed from: c */
    private AbstractC4718b f19790c;

    /* compiled from: ActiveImagesRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4718b {
        /* renamed from: a */
        void mo4800a(int i, ActiveFileBean activeFileBean);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActiveImagesRecyclerAdapter(Activity activity) {
        this.f19788a = activity;
    }

    /* renamed from: a */
    public void m4896a(List<ActiveFileBean> list) {
        this.f19789b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4717a(LayoutInflater.from(this.f19788a).inflate(R.layout.item_active_image_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final ActiveFileBean activeFileBean = this.f19789b.get(i);
        C4717a aVar = (C4717a) xVar;
        if (activeFileBean != null) {
            int i2 = 0;
            boolean z = activeFileBean.t_gold > 0 && activeFileBean.isConsume == 0;
            ImageView imageView = aVar.f19795b;
            if (!z) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            m4895a(z, activeFileBean.t_file_url, DevicesUtil.m3873a(this.f19788a, 83.0f), DevicesUtil.m3873a(this.f19788a, 83.0f), aVar.f19794a);
            aVar.f19796c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ActiveImagesRecyclerAdapter.this.f19790c != null) {
                        ActiveImagesRecyclerAdapter.this.f19790c.mo4800a(i, activeFileBean);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m4895a(boolean z, String str, int i, int i2, ImageView imageView) {
        if (z) {
            Glide.m11480a(this.f19788a).m11132a(str).m11406a((int) R.drawable.default_back).m11385c(i, i2).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new GlideRoundTransform(6), new CenterCrop(), new BlurTransformation(100, 2)).m11167a(imageView);
        } else {
            Glide.m11480a(this.f19788a).m11132a(str).m11406a((int) R.drawable.default_back).m11385c(i, i2).m11391a(new GlideRoundTransform(6), new CenterCrop()).m11379g().m11167a(imageView);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveFileBean> list = this.f19789b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ActiveImagesRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.c$a */
    /* loaded from: classes2.dex */
    static class C4717a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19794a;

        /* renamed from: b */
        ImageView f19795b;

        /* renamed from: c */
        FrameLayout f19796c;

        C4717a(View view) {
            super(view);
            this.f19794a = (ImageView) view.findViewById(R.id.content_iv);
            this.f19795b = (ImageView) view.findViewById(R.id.lock_iv);
            this.f19796c = (FrameLayout) view.findViewById(R.id.content_fl);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4898a(AbstractC4718b bVar) {
        this.f19790c = bVar;
    }
}
