package com.limit.cache.adapter;

import android.widget.ImageView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.VideoHomeBean;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ShortVideoHomeAdapter extends BaseQuickAdapter<VideoHomeBean, BaseViewHolder> {
    public ShortVideoHomeAdapter() {
        super((int) R.layout.item_short_video_home);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoHomeBean videoHomeBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(videoHomeBean, "bean");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ClickNum clickNum = videoHomeBean.getClickNum();
        boolean z = false;
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum == null ? 0 : clickNum.getLike()));
        C1457d.f6844a.m21748c(imageView, videoHomeBean.getVideo_img(), R.drawable.default_image_oval, new C3852i());
        if (videoHomeBean.is_top() == 1) {
            z = true;
        }
        baseViewHolder.setGone(R.id.tvPublish, z);
    }
}
