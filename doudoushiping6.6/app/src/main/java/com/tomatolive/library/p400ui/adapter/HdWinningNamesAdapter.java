package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.HdDrawEndEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.UserInfoManager;

/* renamed from: com.tomatolive.library.ui.adapter.HdWinningNamesAdapter */
/* loaded from: classes5.dex */
public class HdWinningNamesAdapter extends BaseQuickAdapter<HdDrawEndEntity.WinningNamesEntity, BaseViewHolder> {
    public HdWinningNamesAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HdDrawEndEntity.WinningNamesEntity winningNamesEntity) {
        if (winningNamesEntity != null) {
            ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.user_grade_view)).initUserGrade(winningNamesEntity.userGrade);
            baseViewHolder.setText(C14375R.C14378id.tv_nick_name, winningNamesEntity.userName).setTextColor(C14375R.C14378id.tv_nick_name, ContextCompat.getColor(this.mContext, TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId()) ? C14375R.color.fq_colorRed : C14375R.color.fq_text_black));
        }
    }
}
