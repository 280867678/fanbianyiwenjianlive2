package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import com.coloros.ocs.base.a.e;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;

/* loaded from: classes2.dex */
public class ConnectionResult {
    private int mErrorCode;

    public ConnectionResult(int i) {
        this(i, null);
    }

    protected ConnectionResult(int i, PendingIntent pendingIntent) {
        this.mErrorCode = i;
    }

    public String toString() {
        e.a a2 = e.a(this);
        a2.a("statusCode", CommonStatusCodes.getStatusCodeString(this.mErrorCode));
        return a2.toString();
    }
}
