package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.p055a.C1205e;

public class ConnectionResult {
    private int mErrorCode;

    public ConnectionResult(int i) {
        this(i, null);
    }

    protected ConnectionResult(int i, PendingIntent pendingIntent) {
        this.mErrorCode = i;
    }

    public String toString() {
        C1205e.C1206a a = C1205e.m1600a(this);
        a.mo21806a("statusCode", CommonStatusCodes.getStatusCodeString(this.mErrorCode));
        return a.toString();
    }
}
