package com.slzhibo.library.ui.view.custom;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.custom.VerticalSeekBar.onSeekSizeChangeListener;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class BluetoothVerticalSeekBar extends ConstraintLayout implements onSeekSizeChangeListener {
    private static final int BLUETOOTH_STATE_CHANGE_TIME = 5000;
    private boolean isChangeTheme = true;
    private int isFirst = null;
    private ScheduledThreadPoolExecutor scheduledExecutorService;
    private VerticalSeekBar seekBar;

    public void onSeekProgress(int i) {
    }

    public BluetoothVerticalSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        ViewGroup.inflate(context, R.layout.fq_ml_include_bluetooth_vertical_seek_bar, this);
        this.seekBar = (VerticalSeekBar) findViewById(R.id.seek_bar);
    }

    public void setListener(onSeekSizeChangeListener onseeksizechangelistener) {
        this.seekBar.addOnSeekSizeChangeListener(onseeksizechangelistener);
        this.seekBar.addOnSeekSizeChangeListener(this);
    }

    public void setSeekBarVisibility(int i) {
        lightTheme();
        starDarkTheme();
        setVisibility(i);
    }

    public void resetSeekBar() {
        this.seekBar.setProgress(0);
        setVisibility(8);
    }

    private void darkTheme() {
        if (this.isChangeTheme) {
            this.isChangeTheme = false;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0f, 0.1f});
            ofFloat.setDuration(800);
            ofFloat.start();
        }
    }

    private void lightTheme() {
        if (getAlpha() != 1.0f && !this.isChangeTheme) {
            this.isChangeTheme = true;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", new float[]{0.1f, 1.0f});
            ofFloat.setDuration(800);
            ofFloat.start();
        }
    }

    public void shutdownTimerTask() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.scheduledExecutorService;
        if (scheduledThreadPoolExecutor != null) {
            scheduledThreadPoolExecutor.getQueue().clear();
        }
    }

    private boolean isShutdown() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.scheduledExecutorService;
        if (scheduledThreadPoolExecutor != null) {
            if (!scheduledThreadPoolExecutor.isShutdown()) {
                return false;
            }
        }
        return true;
    }

    public void onSeekSizeChangeEnd(int i) {
        starDarkTheme();
    }

    public void onSeekSizeChangeStar(int i) {
        lightTheme();
        shutdownTimerTask();
    }

    private void starDarkTheme() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.scheduledExecutorService;
        if (!(scheduledThreadPoolExecutor == null || scheduledThreadPoolExecutor.isShutdown())) {
            this.scheduledExecutorService.shutdownNow();
        }
        this.scheduledExecutorService = new ScheduledThreadPoolExecutor(1);
        this.scheduledExecutorService.schedule(new -$$Lambda$BluetoothVerticalSeekBar$WnMELOpGxEkP6tnK-0D6g90QAps(this), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
    }

    public /* synthetic */ void lambda$starDarkTheme$0$BluetoothVerticalSeekBar() {
        ((Activity) getContext()).runOnUiThread(new -$$Lambda$BluetoothVerticalSeekBar$QPs4pwCxphntarwu4R0ziiLVpcU(this));
    }
}
