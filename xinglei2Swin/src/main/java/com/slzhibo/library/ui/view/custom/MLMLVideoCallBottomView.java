package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.CountDownUtils;
import com.slzhibo.library.utils.CountDownUtils.OnCountDownListener;
import com.slzhibo.library.utils.DateUtils;
import io.reactivex.disposables.Disposable;

public class MLMLVideoCallBottomView extends ConstraintLayout implements android.view.View.OnClickListener {
    private OnClickListener clickListener;
    private OnTimeEndListener onTimeEndListener;
    private TextView userBlueToothTime;
    private Disposable userTimeCountDisposable;

    public interface OnClickListener {
        void clickBluetoothByUser(View view);

        void clickSendGift(View view);

        void clickSwitchCameras(View view);

        void clickTurnTheCameraOffOrOn(View view);

        void clickTurnVoiceOnOrOff(View view);
    }

    public interface OnTimeEndListener {
        void onTimeEnd();
    }

    public MLMLVideoCallBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        ViewGroup.inflate(context, R.layout.fq_ml_include_video_call_bottom, this);
        findViewById(R.id.iv_close_or_open_camera).setOnClickListener(this);
        findViewById(R.id.iv_close_or_open_audio).setOnClickListener(this);
        findViewById(R.id.iv_switch_camera).setOnClickListener(this);
        findViewById(R.id.iv_send_gift).setOnClickListener(this);
        findViewById(R.id.iv_bluetooth).setOnClickListener(this);
        this.userBlueToothTime = (TextView) findViewById(R.id.tv_blue_tooth_time);
    }

    public void setUserBluetoothViewStatus(boolean z) {
        findViewById(R.id.iv_bluetooth).setVisibility(z ? false : true);
    }

    public void setUserBlueToothTime(long j) {
        this.userBlueToothTime.setText(DateUtils.millisecond2TimeMinute(j * 1000));
    }

    public void startUserBlueToothTimeCount(long j) {
        if (j > 0) {
            if (this.userTimeCountDisposable != null) {
                CountDownUtils.stopCountDown(new Disposable[]{this.userTimeCountDisposable});
            }
            this.userTimeCountDisposable = CountDownUtils.startCountDown(j, new OnCountDownListener() {
                public void onStart() {
                    MLMLVideoCallBottomView.this.userBlueToothTime.setVisibility(0);
                }

                public void onTick(Long l) {
                    MLMLVideoCallBottomView.this.userBlueToothTime.setText(DateUtils.secondToMinutesStringByMLEnd(l.longValue()));
                }

                public void onFinish() {
                    if (MLMLVideoCallBottomView.this.onTimeEndListener != null) {
                        MLMLVideoCallBottomView.this.onTimeEndListener.onTimeEnd();
                    }
                    MLMLVideoCallBottomView.this.userBlueToothTime.setVisibility(4);
                }
            });
        }
    }

    public void setOnTimeEndListener(OnTimeEndListener onTimeEndListener) {
        this.onTimeEndListener = onTimeEndListener;
    }

    public void setClickListener(OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public void onClick(View view) {
        if (this.clickListener != null) {
            if (view.getId() == R.id.iv_close_or_open_camera) {
                this.clickListener.clickTurnTheCameraOffOrOn(view);
            } else if (view.getId() == R.id.iv_close_or_open_audio) {
                this.clickListener.clickTurnVoiceOnOrOff(view);
            } else if (view.getId() == R.id.iv_switch_camera) {
                this.clickListener.clickSwitchCameras(view);
            } else if (view.getId() == R.id.iv_send_gift) {
                this.clickListener.clickSendGift(view);
            } else if (view.getId() == R.id.iv_bluetooth) {
                this.clickListener.clickBluetoothByUser(view);
            }
        }
    }

    public void onReleaseBlueToothView() {
        CountDownUtils.stopCountDown(new Disposable[]{this.userTimeCountDisposable});
        this.userBlueToothTime.setVisibility(4);
    }

    public void onRelease() {
        CountDownUtils.stopCountDown(new Disposable[]{this.userTimeCountDisposable});
    }
}
