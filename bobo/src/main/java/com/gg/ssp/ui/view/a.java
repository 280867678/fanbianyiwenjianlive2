package com.gg.ssp.ui.view;

import android.view.View;
import java.util.Calendar;

/* compiled from: SspDoubleClickListener */
public abstract class a implements View.OnClickListener {
    private static int MIN_CLICK_DELAY_TIME = 500;
    private long lastClickTime = 0;

    /* access modifiers changed from: protected */
    public abstract void onNoDoubleClick(View view);

    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.lastClickTime > ((long) MIN_CLICK_DELAY_TIME)) {
            this.lastClickTime = timeInMillis;
            onNoDoubleClick(view);
        }
    }
}
