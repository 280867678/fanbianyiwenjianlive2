package com.cxw.hv_fulao2.adapter;

import android.content.Intent;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.bean.Item1;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.p010ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.ooooO000;
import com.youth.banner.Banner;
import com.youth.banner.adapter.BannerImageAdapter;
import com.youth.banner.holder.BannerImageHolder;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class RecItem1Binder extends ooooO000<Item1> {

    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements OnBannerListener<Object> {
        public OooO00o() {
        }

        @Override // com.youth.banner.listener.OnBannerListener
        public final void OnBannerClick(Object obj, int i) {
            if (obj != null) {
                Video video = (Video) obj;
                RecItem1Binder.this.OooO0oo().startActivity(new Intent(RecItem1Binder.this.OooO0oo(), PlayVideoActivity.class).putExtra("VideoId", video.getVideo_id()).putExtra("Title", video.getName()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.Video");
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, final Item1 item1) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(item1, "data");
        Banner banner = (Banner) baseViewHolder.getView(R$id.banner);
        List<Video> videos = item1.getVideos();
        final ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            boolean z = true;
            if (((Video) obj).getType() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        Banner onBannerListener = banner.setAdapter(new BannerImageAdapter<Video>(item1, arrayList) { // from class: com.cxw.hv_fulao2.adapter.RecItem1Binder$convert$1
            {
                super(arrayList);
            }

            /* renamed from: OooO0OO */
            public void onBindView(BannerImageHolder bannerImageHolder, Video video, int i, int i2) {
                C1907tw.OooO0o0(bannerImageHolder, "holder");
                C1907tw.OooO0o0(video, "data");
                RequestManager with = Glide.with(RecItem1Binder.this.OooO0oo());
                with.load("FuLao2https://images.whkthouse.com" + video.getCover()).into(bannerImageHolder.imageView);
            }
        }).setOnBannerListener(new OooO00o());
        C1907tw.OooO0Oo(onBannerListener, "holder.getView<Banner<Vi…          )\n            }");
        onBannerListener.setIndicator(new CircleIndicator(OooO0oo()));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.banner_layout;
    }
}
