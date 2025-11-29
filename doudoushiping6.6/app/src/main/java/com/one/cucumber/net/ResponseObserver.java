package com.one.cucumber.net;

import android.os.Message;

/* loaded from: classes3.dex */
public interface ResponseObserver {
    boolean handleRequestCancel(Message message);

    void handleResponse(Message message);

    boolean handleResponseError(Message message);

    boolean handleTokenTimeOut(Message message);
}
