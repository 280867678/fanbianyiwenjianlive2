package com.slzhibo.library.p095ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p095ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.utils.DateUtils;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import p114io.reactivex.Flowable;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Action;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView */
public class HdLotteryWindowView extends RelativeLayout {
    private long countdownSecond;
    private TopBannerUtils.InteractWindowListener listener;
    private Context mContext;
    private Disposable mCountdownDisposable;
    private Disposable timerDisposable;
    private TextView tvLotteryTime;
    private TextView tvLotteryType;

    public HdLotteryWindowView(Context context) {
        this(context, null);
    }

    public HdLotteryWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.countdownSecond = 0;
        this.mContext = context;
        initView();
    }

    private void initView() {
        RelativeLayout.inflate(this.mContext, R$layout.fq_layout_hd_window_view, this);
        this.tvLotteryTime = (TextView) findViewById(R$id.tv_lottery_time);
        this.tvLotteryType = (TextView) findViewById(R$id.tv_lottery_type);
    }

    public void initDrawInfo(boolean z, long j) {
        timerDispose();
        setVisibility(0);
        this.countdownSecond = j;
        this.tvLotteryType.setText(z ? R$string.fq_hd_gift_lottery : R$string.fq_hd_gift_password);
        startCountdown();
    }

    public void setOnHdLotteryCallback(TopBannerUtils.InteractWindowListener interactWindowListener) {
        this.listener = interactWindowListener;
    }

    private void startCountdown() {
        if (this.countdownSecond > 0) {
            countdownDispose();
            this.mCountdownDisposable = Flowable.intervalRange(0, this.countdownSecond + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>(this) {
                /* class com.slzhibo.library.p095ui.view.custom.HdLotteryWindowView.C35203 */

                public void accept(Subscription subscription) throws Exception {
                }
            }).doOnNext(new Consumer<Long>() {
                /* class com.slzhibo.library.p095ui.view.custom.HdLotteryWindowView.C35192 */

                public void accept(Long l) throws Exception {
                    HdLotteryWindowView.this.tvLotteryTime.setText(DateUtils.secondToMinutesString(HdLotteryWindowView.this.countdownSecond - l.longValue()));
                }
            }).doOnComplete(new Action(this) {
                /* class com.slzhibo.library.p095ui.view.custom.HdLotteryWindowView.C35181 */

                @Override // p114io.reactivex.functions.Action
                public void run() throws Exception {
                }
            }).subscribe();
        }
    }

    private void startTimer() {
        this.timerDisposable = Observable.timer(30, TimeUnit.SECONDS).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            /* class com.slzhibo.library.p095ui.view.custom.HdLotteryWindowView.C35214 */

            public void accept(Long l) throws Exception {
                if (HdLotteryWindowView.this.timerDisposable != null && HdLotteryWindowView.this.listener != null) {
                    HdLotteryWindowView.this.listener.onDelete(HdLotteryWindowView.this);
                }
            }
        });
    }

    public void onLotteryEnd() {
        countdownDispose();
        this.countdownSecond = 0;
        this.tvLotteryTime.setText(R$string.fq_hd_gift_lottery_open_tips);
        this.tvLotteryType.setText(R$string.fq_hd_gift_lottery_result);
        startTimer();
    }

    public void onReleaseData() {
        setVisibility(4);
        countdownDispose();
        timerDispose();
        this.countdownSecond = 0;
        this.tvLotteryTime.setText("");
    }

    public void countdownDispose() {
        Disposable disposable = this.mCountdownDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mCountdownDisposable.dispose();
        }
    }

    private void timerDispose() {
        Disposable disposable = this.timerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.timerDisposable.dispose();
            this.timerDisposable = null;
        }
    }
}
