package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLChoiceAnchorAdapter */
/* loaded from: classes10.dex */
public class MLChoiceAnchorAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    public MLChoiceAnchorAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_anchor_name, StringUtils.formatStrLen(mLAnchorEntity.anchorName, 4)).addOnClickListener(C6128R.C6133id.iv_avatar).addOnClickListener(C6128R.C6133id.tv_video_chat);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar), mLAnchorEntity.videoCallAvatar, 14, C6128R.C6132drawable.fq_ic_placeholder_avatar);
    }
}
