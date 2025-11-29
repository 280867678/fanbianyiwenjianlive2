package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.p115ui.interfaces.MLCommonCallback;
import com.slzhibo.library.utils.DateUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* renamed from: com.slzhibo.library.ui.view.custom.MLBalanceDeficiencyView */
/* loaded from: classes6.dex */
public class MLBalanceDeficiencyView extends ConstraintLayout implements View.OnClickListener {
    private MLCommonCallback commonCallback;
    private View llBigView;
    private Disposable mClockDisposable;
    private TextView mTvTime;
    private TextView mTvTimeLeft;

    public MLBalanceDeficiencyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        ViewGroup.inflate(context, C6134R.C6141layout.fq_ml_layout_balance_view, this);
        this.mTvTime = (TextView) findViewById(C6134R.C6139id.tv_time);
        this.mTvTimeLeft = (TextView) findViewById(C6134R.C6139id.tv_time_left);
        this.llBigView = findViewById(C6134R.C6139id.ll_big);
        findViewById(C6134R.C6139id.tv_minimize).setOnClickListener(this);
        this.mTvTimeLeft.setOnClickListener(this);
        findViewById(C6134R.C6139id.tv_recharge).setOnClickListener(this);
    }

    public void showBalanceDeficiencyView(long j) {
        showAnimation(this.llBigView);
        turnOnCountdown(j);
    }

    public void revokeBalanceStatusView() {
        clear();
        hiddenAnimation(this.llBigView);
        hiddenAnimation(this.mTvTimeLeft);
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }

    public void turnOnCountdown(final long j) {
        clear();
        this.mClockDisposable = Flowable.intervalRange(0L, j, 0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer<Long>() { // from class: com.slzhibo.library.ui.view.custom.MLBalanceDeficiencyView.1
            public void accept(Long l) throws Exception {
                MLBalanceDeficiencyView.this.setCountDown(DateUtils.secondToMinutesString(j - l.longValue()));
            }
        }).doOnComplete(new Action() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$MLBalanceDeficiencyView$sjh0yWd5F_oN5fxtk4MUYol4iSM
            @Override // io.reactivex.functions.Action
            public final void run() {
                MLBalanceDeficiencyView.this.lambda$turnOnCountdown$0$MLBalanceDeficiencyView();
            }
        }).subscribe();
    }

    public /* synthetic */ void lambda$turnOnCountdown$0$MLBalanceDeficiencyView() throws Exception {
        setCountDown("00:00");
        MLCommonCallback mLCommonCallback = this.commonCallback;
        if (mLCommonCallback != null) {
            mLCommonCallback.onBalanceCountdownEndCallback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDown(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "00:00";
        }
        this.mTvTime.setText(getContext().getString(C6134R.string.fq_ml_remaining_time, str));
        this.mTvTimeLeft.setText(str);
    }

    public void clear() {
        Disposable disposable = this.mClockDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mClockDisposable = null;
        }
    }

    public boolean isClear() {
        Disposable disposable = this.mClockDisposable;
        return disposable == null || disposable.isDisposed();
    }

    private void showAnimation(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        view.startAnimation(translateAnimation);
        view.setVisibility(0);
    }

    private void hiddenAnimation(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        view.startAnimation(translateAnimation);
        view.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MLCommonCallback mLCommonCallback;
        int id = view.getId();
        if (id == C6134R.C6139id.tv_minimize) {
            hiddenAnimation(this.llBigView);
            showAnimation(this.mTvTimeLeft);
        } else if (id == C6134R.C6139id.tv_time_left) {
            showAnimation(this.llBigView);
            hiddenAnimation(this.mTvTimeLeft);
        } else if (id == C6134R.C6139id.tv_recharge && (mLCommonCallback = this.commonCallback) != null) {
            mLCommonCallback.onToRechargeCallback();
        }
    }
}
