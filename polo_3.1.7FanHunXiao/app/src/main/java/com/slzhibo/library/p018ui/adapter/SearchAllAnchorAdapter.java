package com.slzhibo.library.p018ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.custom.AnchorGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p304t.p305a.p432i.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.SearchAllAnchorAdapter */
/* loaded from: classes2.dex */
public class SearchAllAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {

    /* renamed from: a */
    public String f5701a = "";

    public SearchAllAnchorAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(R$id.tv_nick_name, C5970b0.m1625a(this.mContext, C5970b0.m1622a(anchorEntity.nickname, 6), this.f5701a, R$color.fq_colorPrimary)).setText(R$id.tv_attention, this.mContext.getString(R$string.fq_text_attention_num, AppUtils.formatTenThousandUnit(anchorEntity.followerCount))).setVisible(R$id.iv_live, AppUtils.isLiving(anchorEntity.isLiving));
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_live));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), anchorEntity.avatar);
        ((AnchorGradeView) baseViewHolder.getView(R$id.anchor_grade_view)).m16615a(anchorEntity.expGrade);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_gender_sex);
        if (AppUtils.getGenderRes(anchorEntity.sex) != -1) {
            imageView.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        }
    }

    /* renamed from: a */
    public void m16899a(String str) {
        this.f5701a = str;
    }
}
