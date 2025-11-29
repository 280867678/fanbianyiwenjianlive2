package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLFriendsAdapter */
/* loaded from: classes6.dex */
public class MLFriendsAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    public MLFriendsAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, StringUtils.formatStrLen(mLAnchorEntity.anchorName, 7)).setText(C6134R.C6139id.tv_desc, mLAnchorEntity.signature).setText(C6134R.C6139id.tv_price, AppUtils.formatDisplayPrice(mLAnchorEntity.videoCallUnitPrice, false)).addOnClickListener(C6134R.C6139id.iv_cover).addOnClickListener(C6134R.C6139id.tv_video_chat);
        AppUtils.initMLStatusView(this.mContext, (TextView) baseViewHolder.getView(C6134R.C6139id.tv_status), mLAnchorEntity.status);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover), mLAnchorEntity.videoCallAvatar, 14, C6134R.C6138drawable.fq_ic_placeholder);
    }
}
