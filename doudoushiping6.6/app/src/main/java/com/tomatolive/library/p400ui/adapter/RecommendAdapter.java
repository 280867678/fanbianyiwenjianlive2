package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.RecommendAdapter */
/* loaded from: classes5.dex */
public class RecommendAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public RecommendAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, StringUtils.formatStrLen(anchorEntity.nickname, 6)).setText(C14375R.C14378id.tv_attention, anchorEntity.isAttention() ? C14375R.string.fq_home_btn_attention_yes : C14375R.string.fq_home_btn_attention).setVisible(C14375R.C14378id.iv_live, AppUtils.isLiving(anchorEntity.isLiving)).addOnClickListener(C14375R.C14378id.tv_attention).getView(C14375R.C14378id.tv_attention).setSelected(anchorEntity.isAttention());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), anchorEntity.avatar);
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_live));
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gender_sex);
        if (AppUtils.getGenderRes(anchorEntity.sex) != -1) {
            imageView.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        }
    }
}
