package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.p115ui.view.widget.marqueen.MarqueeFactory;
import com.slzhibo.library.utils.AppUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.MarqueeLotteryNoticeView */
/* loaded from: classes6.dex */
public class MarqueeLotteryNoticeView extends MarqueeFactory<LinearLayout, LotteryLuckReportEntity> {
    private LayoutInflater inflater;
    private Context mContext;

    public MarqueeLotteryNoticeView(Context context) {
        super(context);
        this.mContext = context;
        this.inflater = LayoutInflater.from(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LinearLayout generateMarqueeItemView(LotteryLuckReportEntity lotteryLuckReportEntity) {
        LinearLayout linearLayout = (LinearLayout) this.inflater.inflate(C6134R.C6141layout.fq_layout_lottery_marqueen_notice_view, (ViewGroup) null);
        ((TextView) linearLayout.findViewById(C6134R.C6139id.tv_notice_tips)).setText(Html.fromHtml(this.mContext.getString(C6134R.string.fq_lottery_notice_tips, AppUtils.formatUserNickName(lotteryLuckReportEntity.userName), String.valueOf(lotteryLuckReportEntity.drawWay), lotteryLuckReportEntity.propName)));
        return linearLayout;
    }
}
