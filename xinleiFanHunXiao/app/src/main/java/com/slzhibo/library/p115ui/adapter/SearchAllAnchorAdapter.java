package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p115ui.view.custom.AnchorGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.SearchAllAnchorAdapter */
/* loaded from: classes10.dex */
public class SearchAllAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    private String keyword = "";

    public SearchAllAnchorAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_nick_name, StringUtils.getHighLightText(this.mContext, StringUtils.formatStrLen(anchorEntity.nickname, 6), this.keyword, C6128R.C6131color.fq_colorPrimary)).setText(C6128R.C6133id.tv_attention, this.mContext.getString(C6128R.string.fq_text_attention_num, AppUtils.formatTenThousandUnit(anchorEntity.followerCount))).setVisible(C6128R.C6133id.iv_live, AppUtils.isLiving(anchorEntity.isLiving));
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_live));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar), anchorEntity.avatar);
        ((AnchorGradeView) baseViewHolder.getView(C6128R.C6133id.anchor_grade_view)).initUserGrade(anchorEntity.expGrade);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gender_sex);
        if (AppUtils.getGenderRes(anchorEntity.sex) != -1) {
            imageView.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        }
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }
}
