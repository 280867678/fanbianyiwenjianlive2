package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.p018ui.view.custom.LiveAdBannerView;
import com.slzhibo.library.p018ui.view.widget.BannerWebView;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerView */
/* loaded from: classes2.dex */
public class LiveAdBannerView extends LinearLayout {

    /* renamed from: b */
    public Context f6103b;

    /* renamed from: c */
    public BGABanner f6104c;

    /* renamed from: d */
    public ImageView f6105d;

    /* renamed from: e */
    public ImageView f6106e;

    /* renamed from: f */
    public ImageView f6107f;

    /* renamed from: g */
    public RelativeLayout f6108g;

    /* renamed from: h */
    public RelativeLayout f6109h;

    /* renamed from: i */
    public BannerWebView f6110i;

    /* renamed from: j */
    public OnLiveFloatingWindowCallback f6111j;

    public LiveAdBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6103b = context;
        m16391a();
    }

    /* renamed from: a */
    public final void m16391a() {
        LinearLayout.inflate(this.f6103b, R$layout.fq_layout_live_banner_view, this);
        this.f6104c = (BGABanner) findViewById(R$id.banner_top);
        this.f6107f = (ImageView) findViewById(R$id.iv_ad);
        this.f6105d = (ImageView) findViewById(R$id.iv_banner_close);
        this.f6106e = (ImageView) findViewById(R$id.iv_ad_close);
        this.f6108g = (RelativeLayout) findViewById(R$id.rl_ad_bg);
        this.f6109h = (RelativeLayout) findViewById(R$id.rl_banner_bg);
        this.f6110i = (BannerWebView) findViewById(R$id.wv_vertical_ad);
        this.f6106e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerView.this.m16390a(view);
            }
        });
        this.f6105d.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerView.this.m16381b(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m16381b(View view) {
        this.f6109h.setVisibility(8);
    }

    public void setOnAdBannerClickListener(OnLiveFloatingWindowCallback gVar) {
        this.f6111j = gVar;
    }

    /* renamed from: b */
    public void m16380b(String str, String str2, List<BannerEntity> list) {
        if (list == null || list.isEmpty()) {
            this.f6108g.setVisibility(4);
            return;
        }
        List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
        if (imgBannerItem.size() > 0) {
            final BannerEntity bannerEntity = imgBannerItem.get(0);
            this.f6108g.setVisibility(0);
            this.f6106e.setVisibility(bannerEntity.isAllowClose() ? 4 : 0);
            if (bannerEntity.isWebH5View()) {
                this.f6107f.setVisibility(4);
                this.f6110i.setVisibility(0);
                this.f6110i.m14379a(m16384a(bannerEntity.img, str, str2));
            } else {
                this.f6110i.setVisibility(4);
                this.f6107f.setVisibility(0);
                m16386a(bannerEntity.img, this.f6107f);
            }
            RxViewUtils.m1121a().m1120a(this.f6108g, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.n
                @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
                /* renamed from: a */
                public final void mo1118a(Object obj) {
                    LiveAdBannerView.this.m16388a(bannerEntity, obj);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16390a(View view) {
        this.f6108g.setVisibility(8);
    }

    /* renamed from: a */
    public void m16383a(final String str, final String str2, List<BannerEntity> list) {
        if (this.f6104c != null) {
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem == null || imgBannerItem.isEmpty()) {
                this.f6109h.setVisibility(8);
                return;
            }
            this.f6109h.setVisibility(0);
            this.f6105d.setVisibility(m16379b(list) ? 0 : 4);
            this.f6104c.setAdapter(new BGABanner.AbstractC2868b() { // from class: e.t.a.h.f.a.p
                @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner.AbstractC2868b
                /* renamed from: a */
                public final void mo3191a(BGABanner bGABanner, View view, Object obj, int i) {
                    LiveAdBannerView.this.m16385a(str, str2, bGABanner, view, (BannerEntity) obj, i);
                }
            });
            BGABanner bGABanner = this.f6104c;
            boolean z = true;
            if (imgBannerItem.size() <= 1) {
                z = false;
            }
            bGABanner.setAutoPlayAble(z);
            this.f6104c.setDataWithWebView(m16382a(imgBannerItem), imgBannerItem);
            this.f6104c.setDelegate(new BGABanner.AbstractC2870d() { // from class: e.t.a.h.f.a.o
                @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner.AbstractC2870d
                /* renamed from: a */
                public final void mo3192a(BGABanner bGABanner2, View view, Object obj, int i) {
                    LiveAdBannerView.this.m16387a(bGABanner2, view, (BannerEntity) obj, i);
                }
            });
        }
    }

    /* renamed from: b */
    public final boolean m16379b(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public /* synthetic */ void m16385a(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        if (view instanceof ImageView) {
            m16386a(bannerEntity.img, (ImageView) view);
        }
        if (view instanceof BannerWebView) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (!bannerWebView.m14378b()) {
                bannerWebView.m14379a(m16384a(bannerEntity.img, str, str2));
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16387a(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        m16389a(bannerEntity);
    }

    /* renamed from: a */
    public /* synthetic */ void m16388a(BannerEntity bannerEntity, Object obj) {
        m16389a(bannerEntity);
    }

    /* renamed from: a */
    public final List<View> m16382a(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m16389a(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.f6103b, bannerEntity.f4626id, "2");
        OnLiveFloatingWindowCallback gVar = this.f6111j;
        if (gVar != null) {
            gVar.mo4286a(bannerEntity);
        }
    }

    /* renamed from: a */
    public final void m16386a(String str, ImageView imageView) {
        GlideUtils.loadAdBannerImageForRoundView(this.f6103b, imageView, str, R$drawable.fq_shape_default_banner_cover_bg);
    }

    /* renamed from: a */
    public final String m16384a(String str, String str2, String str3) {
        return str + "?appId=" + str2 + "&openId=" + str3;
    }
}
