package com.limit.cache.adapter;

import android.widget.ImageView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.VideoHomeBean;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ShortVideoHomeAdapter extends BaseQuickAdapter<VideoHomeBean, BaseViewHolder> {
    public ShortVideoHomeAdapter() {
        super((int) R.layout.item_short_video_home);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoHomeBean videoHomeBean) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(videoHomeBean, "bean");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ClickNum clickNum = videoHomeBean.getClickNum();
        boolean z = false;
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum == null ? 0 : clickNum.getLike()));
        C1427c.f6839a.mo6739c(imageView, videoHomeBean.getVideo_img(), R.drawable.default_image_oval, new C3761i());
        if (videoHomeBean.is_top() == 1) {
            z = true;
        }
        baseViewHolder.setGone(R.id.tvPublish, z);
    }
}
