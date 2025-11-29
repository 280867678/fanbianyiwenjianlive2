package com.seven.movie.commonres.view;

import android.content.Context;
import android.content.IntentFilter;
import android.widget.TextView;
import com.common.use.util.TimerHandler;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.seven.movie.commonres.widget.BatteryView;
import java.text.SimpleDateFormat;
import java.util.Date;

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

    private void setSystemTime() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.tvSystemTime.setText(new SimpleDateFormat("HH:mm").format(new Date(currentTimeMillis)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getBatteryLevel(Context context) {
        context = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = context.getIntExtra("level", -1);
        context.getIntExtra("scale", -1);
        this.mBatteryView.setPower(intExtra);
    }

    public void getSystemInfo() {
        setSystemTime();
        getBatteryLevel(this.mContext);
    }

    public void startTimerGetInfo() {
        this.timerHandler.setExecTimerListener(new ExecTimerListener() {
            public void autoFinish() {
            }

            public void execInterval(int i) {
                VideoPhoneView.this.setSystemTime();
                i = VideoPhoneView.this;
                i.getBatteryLevel(i.mContext);
            }
        });
        this.timerHandler.startTime();
    }

    public void destroyView() {
        this.timerHandler.execFinish();
    }
}
