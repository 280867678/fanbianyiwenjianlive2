package p067e.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.utils.AppUtils;
import p067e.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;

/* renamed from: e.t.a.h.f.a.x1 */
/* loaded from: classes2.dex */
public class MarqueeLotteryNoticeView extends MarqueeFactory<LinearLayout, LotteryLuckReportEntity> {

    /* renamed from: e */
    public Context f18582e;

    /* renamed from: f */
    public LayoutInflater f18583f;

    public MarqueeLotteryNoticeView(Context context) {
        super(context);
        this.f18582e = context;
        this.f18583f = LayoutInflater.from(context);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public LinearLayout mo2052a(LotteryLuckReportEntity lotteryLuckReportEntity) {
        LinearLayout linearLayout = (LinearLayout) this.f18583f.inflate(R$layout.fq_layout_lottery_marqueen_notice_view, (ViewGroup) null);
        ((TextView) linearLayout.findViewById(R$id.tv_notice_tips)).setText(Html.fromHtml(this.f18582e.getString(R$string.fq_lottery_notice_tips, AppUtils.formatUserNickName(lotteryLuckReportEntity.userName), String.valueOf(lotteryLuckReportEntity.drawWay), lotteryLuckReportEntity.propName)));
        return linearLayout;
    }
}
