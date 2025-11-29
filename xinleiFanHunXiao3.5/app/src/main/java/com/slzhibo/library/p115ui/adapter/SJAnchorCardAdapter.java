package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.SJAnchorCardInfoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.SJAnchorCardAdapter */
/* loaded from: classes6.dex */
public class SJAnchorCardAdapter extends BaseQuickAdapter<SJAnchorCardInfoEntity, BaseViewHolder> {
    public SJAnchorCardAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NonNull BaseViewHolder baseViewHolder, SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, AppUtils.formatUserNickName(sJAnchorCardInfoEntity.anchorName)).setText(C6134R.C6139id.tv_time, DateUtils.formatSecondToDateFormat(sJAnchorCardInfoEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT_2)).setText(C6134R.C6139id.tv_content, sJAnchorCardInfoEntity.content).setText(C6134R.C6139id.tv_contact_type, StringUtils.formatStrLen(sJAnchorCardInfoEntity.toolName, 7)).addOnClickListener(C6134R.C6139id.tv_action);
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_logo), sJAnchorCardInfoEntity.icon, C6134R.C6138drawable.fq_ic_sj_card_default);
    }
}
