package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.widget.bgabanner.TopBannerUtils;
import com.tomatolive.library.utils.DateUtils;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20361d;

/* renamed from: com.tomatolive.library.ui.view.custom.HdLotteryWindowView */
/* loaded from: classes5.dex */
public class HdLotteryWindowView extends RelativeLayout {
    private long countdownSecond;
    private TopBannerUtils.InteractWindowListener listener;
    private Context mContext;
    private AbstractC17789b mCountdownDisposable;
    private AbstractC17789b timerDisposable;
    private TextView tvLotteryTime;
    private TextView tvLotteryType;

    public HdLotteryWindowView(Context context) {
        this(context, null);
    }

    public HdLotteryWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.countdownSecond = 0L;
        this.mContext = context;
        initView();
    }

    private void initView() {
        inflate(this.mContext, C14375R.C14379layout.fq_layout_hd_window_view, this);
        this.tvLotteryTime = (TextView) findViewById(C14375R.C14378id.tv_lottery_time);
        this.tvLotteryType = (TextView) findViewById(C14375R.C14378id.tv_lottery_type);
    }

    public void initDrawInfo(boolean z, long j) {
        timerDispose();
        setVisibility(0);
        this.countdownSecond = j;
        this.tvLotteryType.setText(z ? C14375R.string.fq_hd_gift_lottery : C14375R.string.fq_hd_gift_password);
        startCountdown();
    }

    public void setOnHdLotteryCallback(TopBannerUtils.InteractWindowListener interactWindowListener) {
        this.listener = interactWindowListener;
    }

    private void startCountdown() {
        if (this.countdownSecond > 0) {
            countdownDispose();
            this.mCountdownDisposable = AbstractC18536j.m16470a(0L, this.countdownSecond + 1, 0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16113h(new AbstractC17773g<AbstractC20361d>() { // from class: com.tomatolive.library.ui.view.custom.HdLotteryWindowView.3
                public void accept(AbstractC20361d dVar) throws Exception {
                }
            }).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.custom.HdLotteryWindowView.2
                public void accept(Long l) throws Exception {
                    HdLotteryWindowView.this.tvLotteryTime.setText(DateUtils.secondToMinutesString(HdLotteryWindowView.this.countdownSecond - l.longValue()));
                }
            }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.custom.HdLotteryWindowView.1
                @Override // io.reactivex.p468c.AbstractC17767a
                public void run() throws Exception {
                }
            }).m16494M();
        }
    }

    private void startTimer() {
        this.timerDisposable = AbstractC18590z.m15326b(30L, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.custom.HdLotteryWindowView.4
            public void accept(Long l) throws Exception {
                if (HdLotteryWindowView.this.timerDisposable != null && HdLotteryWindowView.this.listener != null) {
                    HdLotteryWindowView.this.listener.onDelete(HdLotteryWindowView.this);
                }
            }
        });
    }

    public void onLotteryEnd() {
        countdownDispose();
        this.countdownSecond = 0L;
        this.tvLotteryTime.setText(C14375R.string.fq_hd_gift_lottery_open_tips);
        this.tvLotteryType.setText(C14375R.string.fq_hd_gift_lottery_result);
        startTimer();
    }

    public void onReleaseData() {
        setVisibility(4);
        countdownDispose();
        timerDispose();
        this.countdownSecond = 0L;
        this.tvLotteryTime.setText("");
    }

    public void countdownDispose() {
        AbstractC17789b bVar = this.mCountdownDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.mCountdownDisposable.dispose();
        }
    }

    private void timerDispose() {
        AbstractC17789b bVar = this.timerDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.timerDisposable.dispose();
            this.timerDisposable = null;
        }
    }
}
