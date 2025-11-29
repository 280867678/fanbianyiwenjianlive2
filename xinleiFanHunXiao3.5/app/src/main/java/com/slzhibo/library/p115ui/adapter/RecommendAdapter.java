package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.RecommendAdapter */
/* loaded from: classes6.dex */
public class RecommendAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public RecommendAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_nick_name, StringUtils.formatStrLen(anchorEntity.nickname, 6)).setText(C6134R.C6139id.tv_attention, anchorEntity.isAttention() ? C6134R.string.fq_home_btn_attention_yes : C6134R.string.fq_home_btn_attention).setVisible(C6134R.C6139id.iv_live, AppUtils.isLiving(anchorEntity.isLiving)).addOnClickListener(C6134R.C6139id.tv_attention).getView(C6134R.C6139id.tv_attention).setSelected(anchorEntity.isAttention());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), anchorEntity.avatar);
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_live));
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_gender_sex);
        if (AppUtils.getGenderRes(anchorEntity.sex) != -1) {
            imageView.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        }
    }
}
