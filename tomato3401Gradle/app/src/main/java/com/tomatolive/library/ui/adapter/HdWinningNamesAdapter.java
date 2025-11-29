package com.tomatolive.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.R$color;
import com.tomatolive.library.R$id;
import com.tomatolive.library.model.HdDrawEndEntity;
import com.tomatolive.library.ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.UserInfoManager;

/* loaded from: classes4.dex */
public class HdWinningNamesAdapter extends BaseQuickAdapter<HdDrawEndEntity.WinningNamesEntity, BaseViewHolder> {
    public HdWinningNamesAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HdDrawEndEntity.WinningNamesEntity winningNamesEntity) {
        if (winningNamesEntity != null) {
            ((UserGradeView) baseViewHolder.getView(R$id.user_grade_view)).initUserGrade(winningNamesEntity.userGrade);
            baseViewHolder.setText(R$id.tv_nick_name, winningNamesEntity.userName).setTextColor(R$id.tv_nick_name, ContextCompat.getColor(this.mContext, TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId()) ? R$color.fq_colorRed : R$color.fq_text_black));
        }
    }
}
