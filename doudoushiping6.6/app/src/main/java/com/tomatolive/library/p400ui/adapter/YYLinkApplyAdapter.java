package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.YYLinkApplyAdapter */
/* loaded from: classes5.dex */
public class YYLinkApplyAdapter extends BaseQuickAdapter<YYLinkApplyEntity, BaseViewHolder> {
    public YYLinkApplyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, YYLinkApplyEntity yYLinkApplyEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5)).setText(C14375R.C14378id.tv_num, String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.grade_view)).initUserGrade(yYLinkApplyEntity.expGrade);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_badge);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_guard);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar);
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_link_status);
        int i = yYLinkApplyEntity.nobilityType;
        int i2 = 0;
        imageView.setVisibility(AppUtils.isNobilityUser(i) ? 0 : 8);
        imageView.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i));
        if (!AppUtils.isGuardUser(NumberUtils.string2int(yYLinkApplyEntity.guardType))) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        imageView2.setImageResource(AppUtils.isYearGuard(yYLinkApplyEntity.guardType) ? C14375R.C14377drawable.fq_ic_live_msg_year_guard_big : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard_big);
        GlideUtils.loadAvatar(this.mContext, imageView3, yYLinkApplyEntity.userAvatar, C14375R.C14377drawable.fq_ic_placeholder_avatar);
        textView.setTextColor(ContextCompat.getColor(this.mContext, yYLinkApplyEntity.isLinking() ? C14375R.color.fq_text_gray : C14375R.color.fq_text_black));
        textView.setText(yYLinkApplyEntity.isLinking() ? C14375R.string.fq_yy_link_status_linking : C14375R.string.fq_yy_link_status_queue);
    }
}
