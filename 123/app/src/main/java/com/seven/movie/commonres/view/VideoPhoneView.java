package com.seven.movie.commonres.view;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.widget.TextView;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonres.widget.BatteryView;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes10.dex */
public class VideoPhoneView {
    private BatteryView mBatteryView;
    private Context mContext;
    private TimerHandler timerHandler = new TimerHandler(Integer.MAX_VALUE, 60000);
    private TextView tvSystemTime;

    public VideoPhoneView(BatteryView batteryView, TextView textView, Context context) {
        this.mBatteryView = batteryView;
        this.tvSystemTime = textView;
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSystemTime() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.tvSystemTime.setText(new SimpleDateFormat("HH:mm").format(new Date(currentTimeMillis)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getBatteryLevel(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver.getIntExtra("level", -1);
        registerReceiver.getIntExtra("scale", -1);
        this.mBatteryView.setPower(intExtra);
    }

    public void getSystemInfo() {
        setSystemTime();
        getBatteryLevel(this.mContext);
    }

    public void startTimerGetInfo() {
        this.timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.commonres.view.VideoPhoneView.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                VideoPhoneView.this.setSystemTime();
                VideoPhoneView videoPhoneView = VideoPhoneView.this;
                videoPhoneView.getBatteryLevel(videoPhoneView.mContext);
            }
        });
        this.timerHandler.startTime();
    }

    public void destroyView() {
        this.timerHandler.execFinish();
    }
}
