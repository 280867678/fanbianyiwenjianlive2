package e.t.a.h.f.a;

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
import e.t.a.h.f.k.v.a;

/* compiled from: MarqueeLotteryNoticeView.java */
/* loaded from: classes2.dex */
public class x1 extends a<LinearLayout, LotteryLuckReportEntity> {

    /* renamed from: e  reason: collision with root package name */
    public Context f12782e;

    /* renamed from: f  reason: collision with root package name */
    public LayoutInflater f12783f;

    public x1(Context context) {
        super(context);
        this.f12782e = context;
        this.f12783f = LayoutInflater.from(context);
    }

    public LinearLayout a(LotteryLuckReportEntity lotteryLuckReportEntity) {
        LinearLayout linearLayout = (LinearLayout) this.f12783f.inflate(R$layout.fq_layout_lottery_marqueen_notice_view, (ViewGroup) null);
        ((TextView) linearLayout.findViewById(R$id.tv_notice_tips)).setText(Html.fromHtml(this.f12782e.getString(R$string.fq_lottery_notice_tips, AppUtils.formatUserNickName(lotteryLuckReportEntity.userName), String.valueOf(lotteryLuckReportEntity.drawWay), lotteryLuckReportEntity.propName)));
        return linearLayout;
    }
}
