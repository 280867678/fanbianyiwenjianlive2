package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.widget.TextView;
import com.common.use.util.TimerHandler;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VideoPhoneView {
    private Context mContext;
    private TimerHandler timerHandler = new TimerHandler(Integer.MAX_VALUE, 60000);
    private TextView tvSystemTime;

    public VideoPhoneView(TextView textView, Context context) {
        this.tvSystemTime = textView;
        this.mContext = context;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSystemTime() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.tvSystemTime.setText(new SimpleDateFormat("HH:mm").format(new Date(currentTimeMillis)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startTimerGetInfo() {
        this.timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() {
            /* class com.gen.mh.webapp_extensions.views.VideoPhoneView.AnonymousClass1 */

            public void autoFinish() {
            }

            public void execInterval(int i) {
                VideoPhoneView.this.setSystemTime();
            }
        });
        this.timerHandler.startTime();
    }

    public void destroyView() {
        this.timerHandler.execFinish();
    }
}
