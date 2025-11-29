package com.common.use.delayclick;

import java.util.Calendar;

/* loaded from: classes7.dex */
public class OneClick {
    private static final int CLICK_DELAY_TIME = 1500;
    private long lastClickTime = 0;
    private String methodName;

    public OneClick(String str) {
        this.methodName = str;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public boolean check() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.lastClickTime <= 1500) {
            return true;
        }
        this.lastClickTime = timeInMillis;
        return false;
    }
}
