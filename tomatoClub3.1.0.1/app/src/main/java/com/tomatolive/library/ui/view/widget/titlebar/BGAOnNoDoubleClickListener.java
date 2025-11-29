package com.tomatolive.library.ui.view.widget.titlebar;

import android.view.View;

/* loaded from: classes2.dex */
public abstract class BGAOnNoDoubleClickListener implements View.OnClickListener {
    private long mLastClickTime;
    private int mThrottleFirstTime;

    public BGAOnNoDoubleClickListener() {
        this.mThrottleFirstTime = 600;
        this.mLastClickTime = 0L;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastClickTime > this.mThrottleFirstTime) {
            this.mLastClickTime = currentTimeMillis;
            onNoDoubleClick(view);
        }
    }

    public abstract void onNoDoubleClick(View view);

    public BGAOnNoDoubleClickListener(int i) {
        this.mThrottleFirstTime = 600;
        this.mLastClickTime = 0L;
        this.mThrottleFirstTime = i;
    }
}
