package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.app.Fragment;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.view.custom.UserNickNameGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.SearchAnchorAdapter */
/* loaded from: classes5.dex */
public class SearchAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    private Fragment fragment;
    private String keyWord = "";

    public SearchAnchorAdapter(Fragment fragment, int i) {
        super(i);
        this.fragment = fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_attention_num, this.mContext.getString(C14375R.string.fq_text_attention_num, AppUtils.formatTenThousandUnit(anchorEntity.followerCount))).setVisible(C14375R.C14378id.iv_live, AppUtils.isLiving(anchorEntity.isLiving)).addOnClickListener(C14375R.C14378id.tv_attention).getView(C14375R.C14378id.tv_attention).setSelected(anchorEntity.isAttention());
        ((UserNickNameGradeView) baseViewHolder.getView(C14375R.C14378id.user_name_grade_view)).initAnchorData(StringUtils.getHighLightText(this.mContext, anchorEntity.nickname, this.keyWord, C14375R.color.fq_colorPrimary), anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
        GlideUtils.loadAvatar(this.fragment, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), anchorEntity.avatar);
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_live));
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }
}
