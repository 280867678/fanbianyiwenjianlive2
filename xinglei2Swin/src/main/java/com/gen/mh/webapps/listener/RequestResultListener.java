package com.gen.mh.webapps.listener;

import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;

public abstract class RequestResultListener implements RequestListener {
    Response response;

    protected abstract void onComplete(Response response, byte[] bArr);

    public void onProgress(long j, long j2) {
    }

    public boolean onReceiveResponse(Response response) {
        this.response = response;
        return true;
    }

    public void onComplete(int i, byte[] bArr) {
        onComplete(this.response, bArr);
    }
}
