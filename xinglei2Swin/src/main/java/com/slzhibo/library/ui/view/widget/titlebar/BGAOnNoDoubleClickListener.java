package com.slzhibo.library.ui.view.widget.titlebar;

import android.view.View;
import android.view.View.OnClickListener;

public abstract class BGAOnNoDoubleClickListener implements OnClickListener {
    private long mLastClickTime = 0;
    private int mThrottleFirstTime = 600;

    public abstract void onNoDoubleClick(View view);

    public BGAOnNoDoubleClickListener(int i) {
        this.mThrottleFirstTime = i;
    }

    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastClickTime > ((long) this.mThrottleFirstTime)) {
            this.mLastClickTime = currentTimeMillis;
            onNoDoubleClick(view);
        }
    }
}
