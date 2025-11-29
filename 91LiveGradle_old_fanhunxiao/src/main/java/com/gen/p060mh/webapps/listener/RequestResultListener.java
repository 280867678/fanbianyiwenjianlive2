package com.gen.p060mh.webapps.listener;

import com.gen.p060mh.webapps.utils.Request;

/* renamed from: com.gen.mh.webapps.listener.RequestResultListener */
public abstract class RequestResultListener implements Request.RequestListener {
    Request.Response response;

    /* access modifiers changed from: protected */
    public abstract void onComplete(Request.Response response2, byte[] bArr);

    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
    public void onProgress(long j, long j2) {
    }

    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
    public boolean onReceiveResponse(Request.Response response2) {
        this.response = response2;
        return true;
    }

    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
    public void onComplete(int i, byte[] bArr) {
        onComplete(this.response, bArr);
    }
}
