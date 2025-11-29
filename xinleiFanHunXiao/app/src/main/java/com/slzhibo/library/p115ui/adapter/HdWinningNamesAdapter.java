package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.HdDrawEndEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HdWinningNamesAdapter */
/* loaded from: classes10.dex */
public class HdWinningNamesAdapter extends BaseQuickAdapter<HdDrawEndEntity.WinningNamesEntity, BaseViewHolder> {
    public HdWinningNamesAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HdDrawEndEntity.WinningNamesEntity winningNamesEntity) {
        if (winningNamesEntity != null) {
            ((UserGradeView) baseViewHolder.getView(C6128R.C6133id.user_grade_view)).initUserGrade(winningNamesEntity.userGrade);
            baseViewHolder.setText(C6128R.C6133id.tv_nick_name, winningNamesEntity.userName).setTextColor(C6128R.C6133id.tv_nick_name, ContextCompat.getColor(this.mContext, TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId()) ? C6128R.C6131color.fq_colorRed : C6128R.C6131color.fq_text_black));
        }
    }
}
