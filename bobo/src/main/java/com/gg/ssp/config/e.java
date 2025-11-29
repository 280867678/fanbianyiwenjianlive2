package com.gg.ssp.config;

import android.text.TextUtils;
import com.gg.ssp.SspGG;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspVideoPreload;
import com.gg.ssp.net.x.a.a.a;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SspControl */
class e extends a<SspVideoPreload> {
    final /* synthetic */ String a;
    final /* synthetic */ boolean b;
    final /* synthetic */ String c;
    final /* synthetic */ d d;

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onError(Throwable th, boolean z) {
    }

    e(d dVar, String str, boolean z, String str2) {
        this.d = dVar;
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public SspVideoPreload doBackground() {
        List<SspEntity.BidsBean> bids;
        SspEntity.BidsBean bidsBean;
        SspEntity.BidsBean.NativeBean nativeX;
        SspVideoPreload sspVideoPreload;
        SspEntity sspEntity;
        List<SspEntity.BidsBean> bids2;
        SspEntity.BidsBean bidsBean2;
        SspEntity.BidsBean.NativeBean nativeX2;
        SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a2;
        try {
            SspVideoPreload sspVideoPreload2 = this.d.c(this.a, this.b);
            if (sspVideoPreload2 != null) {
                if (d.b(sspVideoPreload2.getSaveTime(), SspGG.getSspConfiguration().preloadVideoCacheValidity)) {
                    this.d.a(this.a, this.b);
                } else {
                    String data = sspVideoPreload2.getData();
                    if (!(TextUtils.isEmpty(data) || (sspEntity = d.b(new JSONObject(data))) == null || (bids2 = sspEntity.getBids()) == null || bids2.size() <= 0 || (bidsBean2 = bids2.get(0)) == null || (nativeX2 = bidsBean2.getNativeX()) == null || (a2 = d.a(nativeX2.getAssets())) == null)) {
                        File file = new File(this.d.c(a2.getUrl()));
                        if (file.exists() && file.length() == a2.getSize()) {
                            return null;
                        }
                        sspVideoPreload2.setVideoUrl(a2.getUrl());
                        return sspVideoPreload2;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            SspEntity a3 = com.gg.ssp.net.e.a(this.c, this.b);
            if (!(a3 == null || !a3.isSuccess() || (bids = a3.getBids()) == null || bids.size() <= 0 || (bidsBean = a3.getBids().get(0)) == null)) {
                String styleid = bidsBean.getStyleid();
                if (("2".equals(styleid) || "12".equals(styleid) || "13".equals(styleid) || "14".equals(styleid) || ConstantUtils.DEFAULT_CHARACTER_LIMIT.equals(styleid)) && (nativeX = bidsBean.getNativeX()) != null) {
                    String str = d.b(a3);
                    SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a4 = d.a(nativeX.getAssets());
                    if (a4 != null) {
                        String url = a4.getUrl();
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(url) && (sspVideoPreload = this.d.a(str, this.b, this.d.c(url), this.a)) != null) {
                            sspVideoPreload.setVideoUrl(url);
                            return sspVideoPreload;
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void onSuccess(SspVideoPreload sspVideoPreload) {
        if (sspVideoPreload != null) {
            String videoUrl = sspVideoPreload.getVideoUrl();
            if (!TextUtils.isEmpty(videoUrl)) {
                com.gg.ssp.net.a.a().a(null, videoUrl, "", sspVideoPreload.getSavePath(), null);
            }
        }
    }
}
