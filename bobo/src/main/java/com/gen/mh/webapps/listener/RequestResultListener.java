package com.gen.mh.webapps.listener;

import com.gen.mh.webapps.utils.Request;

public abstract class RequestResultListener implements Request.RequestListener {
    Request.Response response;

    /* access modifiers changed from: protected */
    public abstract void onComplete(Request.Response response2, byte[] bArr);

    @Override // com.gen.mh.webapps.utils.Request.RequestListener
    public void onProgress(long j, long j2) {
    }

    @Override // com.gen.mh.webapps.utils.Request.RequestListener
    public boolean onReceiveResponse(Request.Response response2) {
        this.response = response2;
        return true;
    }

    @Override // com.gen.mh.webapps.utils.Request.RequestListener
    public void onComplete(int i, byte[] bArr) {
        onComplete(this.response, bArr);
    }
}
