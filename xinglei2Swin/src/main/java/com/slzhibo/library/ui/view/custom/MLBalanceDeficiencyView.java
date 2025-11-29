package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.utils.DateUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

public class MLBalanceDeficiencyView extends ConstraintLayout implements OnClickListener {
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
        ViewGroup.inflate(context, R.layout.fq_ml_layout_balance_view, this);
        this.mTvTime = (TextView) findViewById(R.id.tv_time);
        this.mTvTimeLeft = (TextView) findViewById(R.id.tv_time_left);
        this.llBigView = findViewById(R.id.ll_big);
        findViewById(R.id.tv_minimize).setOnClickListener(this);
        this.mTvTimeLeft.setOnClickListener(this);
        findViewById(R.id.tv_recharge).setOnClickListener(this);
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
        this.mClockDisposable = Flowable.intervalRange(0, j, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                MLBalanceDeficiencyView.this.setCountDown(DateUtils.secondToMinutesString(j - l.longValue()));
            }
        }).doOnComplete(new -$$Lambda$MLBalanceDeficiencyView$sjh0yWd5F_oN5fxtk4MUYol4iSM()).subscribe();
    }

    public /* synthetic */ void lambda$turnOnCountdown$0$MLBalanceDeficiencyView() throws Exception {
        setCountDown("00:00");
        MLCommonCallback mLCommonCallback = this.commonCallback;
        if (mLCommonCallback != null) {
            mLCommonCallback.onBalanceCountdownEndCallback();
        }
    }

    private void setCountDown(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "00:00";
        }
        this.mTvTime.setText(getContext().getString(R.string.fq_ml_remaining_time, new Object[]{str}));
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
        if (disposable != null) {
            if (!disposable.isDisposed()) {
                return false;
            }
        }
        return true;
    }

    private void showAnimation(View view) {
        Animation translateAnimation = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500);
        view.startAnimation(translateAnimation);
        view.setVisibility(0);
    }

    private void hiddenAnimation(View view) {
        Animation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500);
        view.startAnimation(translateAnimation);
        view.setVisibility(8);
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.tv_minimize) {
            hiddenAnimation(this.llBigView);
            showAnimation(this.mTvTimeLeft);
        } else if (view == R.id.tv_time_left) {
            showAnimation(this.llBigView);
            hiddenAnimation(this.mTvTimeLeft);
        } else if (view == R.id.tv_recharge) {
            view = this.commonCallback;
            if (view != null) {
                view.onToRechargeCallback();
            }
        }
    }
}
