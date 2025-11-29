package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HdDrawEndEntity.WinningNamesEntity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class HdWinningNamesAdapter extends BaseQuickAdapter<WinningNamesEntity, BaseViewHolder> {
    public HdWinningNamesAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, WinningNamesEntity winningNamesEntity) {
        if (winningNamesEntity != null) {
            ((UserGradeView) baseViewHolder.getView(R.id.user_grade_view)).initUserGrade(winningNamesEntity.userGrade);
            baseViewHolder.setText(R.id.tv_nick_name, winningNamesEntity.userName).setTextColor(R.id.tv_nick_name, ContextCompat.getColor(this.mContext, TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId()) != null ? R.color.fq_colorRed : R.color.fq_text_black));
        }
    }
}
