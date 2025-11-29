package com.limit.cache.adapter;

import android.widget.ImageView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.VideoHomeBean;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ShortVideoHomeAdapter extends BaseQuickAdapter<VideoHomeBean, BaseViewHolder> {
    public ShortVideoHomeAdapter() {
        super((int) R.layout.item_short_video_home);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoHomeBean videoHomeBean) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(videoHomeBean, "bean");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ClickNum clickNum = videoHomeBean.getClickNum();
        boolean z = false;
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum == null ? 0 : clickNum.getLike()));
        C1445c.f6845a.m20705c(imageView, videoHomeBean.getVideo_img(), R.drawable.default_image_oval, new C3779i());
        if (videoHomeBean.is_top() == 1) {
            z = true;
        }
        baseViewHolder.setGone(R.id.tvPublish, z);
    }
}
