package com.seven.movie.commonres.listener;

import android.view.View;
import android.view.View.OnClickListener;

public abstract class StaticListener implements OnClickListener {
    private static final long MIN_CLICK_INTERVAL = 500;
    private static long lastTimeMillis;
    private long interval = MIN_CLICK_INTERVAL;

    public void notCanClick(View view) {
    }

    public abstract void onCanClick(View view);

    public StaticListener(long j) {
        this.interval = j;
    }

    protected boolean isTimeEnabled() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastTimeMillis <= this.interval) {
            return false;
        }
        lastTimeMillis = currentTimeMillis;
        return true;
    }

    public void onClick(View view) {
        if (isTimeEnabled()) {
            onCanClick(view);
        } else {
            notCanClick(view);
        }
    }
}
