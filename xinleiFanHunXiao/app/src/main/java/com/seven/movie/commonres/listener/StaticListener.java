package com.seven.movie.commonres.listener;

import android.view.View;

/* loaded from: classes10.dex */
public abstract class StaticListener implements View.OnClickListener {
    private static final long MIN_CLICK_INTERVAL = 500;
    private static long lastTimeMillis;
    private long interval;

    public void notCanClick(View view) {
    }

    public abstract void onCanClick(View view);

    public StaticListener(long j) {
        this.interval = MIN_CLICK_INTERVAL;
        this.interval = j;
    }

    public StaticListener() {
        this.interval = MIN_CLICK_INTERVAL;
    }

    protected boolean isTimeEnabled() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastTimeMillis <= this.interval) {
            return false;
        }
        lastTimeMillis = currentTimeMillis;
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isTimeEnabled()) {
            onCanClick(view);
        } else {
            notCanClick(view);
        }
    }
}
