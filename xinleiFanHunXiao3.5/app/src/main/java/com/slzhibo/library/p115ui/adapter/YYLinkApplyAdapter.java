package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YYLinkApplyAdapter */
/* loaded from: classes6.dex */
public class YYLinkApplyAdapter extends BaseQuickAdapter<YYLinkApplyEntity, BaseViewHolder> {
    public YYLinkApplyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, YYLinkApplyEntity yYLinkApplyEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_nick_name, StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5)).setText(C6134R.C6139id.tv_num, String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        ((UserGradeView) baseViewHolder.getView(C6134R.C6139id.grade_view)).initUserGrade(yYLinkApplyEntity.expGrade);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_badge);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_guard);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_link_status);
        int i = yYLinkApplyEntity.nobilityType;
        int i2 = 0;
        imageView.setVisibility(AppUtils.isNobilityUser(i) ? 0 : 8);
        imageView.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i));
        if (!AppUtils.isGuardUser(NumberUtils.string2int(yYLinkApplyEntity.guardType))) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        imageView2.setImageResource(AppUtils.isYearGuard(yYLinkApplyEntity.guardType) ? C6134R.C6138drawable.fq_ic_live_msg_year_guard_big : C6134R.C6138drawable.fq_ic_live_msg_mouth_guard_big);
        GlideUtils.loadAvatar(this.mContext, imageView3, yYLinkApplyEntity.userAvatar, C6134R.C6138drawable.fq_ic_placeholder_avatar);
        textView.setTextColor(ContextCompat.getColor(this.mContext, yYLinkApplyEntity.isLinking() ? C6134R.C6137color.fq_text_gray : C6134R.C6137color.fq_text_black));
        textView.setText(yYLinkApplyEntity.isLinking() ? C6134R.string.fq_yy_link_status_linking : C6134R.string.fq_yy_link_status_queue);
    }
}
