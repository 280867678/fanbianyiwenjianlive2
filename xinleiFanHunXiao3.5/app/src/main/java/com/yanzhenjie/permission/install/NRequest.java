package com.yanzhenjie.permission.install;

import com.yanzhenjie.permission.source.Source;

/* loaded from: classes10.dex */
class NRequest extends BaseRequest {
    /* JADX INFO: Access modifiers changed from: package-private */
    public NRequest(Source source) {
        super(source);
    }

    @Override // com.yanzhenjie.permission.install.InstallRequest
    public void start() {
        callbackSucceed();
        install();
    }
}
