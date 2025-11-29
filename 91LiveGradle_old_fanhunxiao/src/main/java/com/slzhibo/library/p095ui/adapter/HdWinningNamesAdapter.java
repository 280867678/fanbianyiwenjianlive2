package com.slzhibo.library.p095ui.adapter;

import android.support.p002v4.content.ContextCompat;
import android.text.TextUtils;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.HdDrawEndEntity;
import com.slzhibo.library.p095ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HdWinningNamesAdapter */
public class HdWinningNamesAdapter extends BaseQuickAdapter<HdDrawEndEntity.WinningNamesEntity, BaseViewHolder> {
    public HdWinningNamesAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HdDrawEndEntity.WinningNamesEntity winningNamesEntity) {
        if (winningNamesEntity != null) {
            ((UserGradeView) baseViewHolder.getView(R$id.user_grade_view)).initUserGrade(winningNamesEntity.userGrade);
            baseViewHolder.setText(R$id.tv_nick_name, winningNamesEntity.userName).setTextColor(R$id.tv_nick_name, ContextCompat.getColor(this.mContext, TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId()) ? R$color.fq_colorRed : R$color.fq_text_black));
        }
    }
}
