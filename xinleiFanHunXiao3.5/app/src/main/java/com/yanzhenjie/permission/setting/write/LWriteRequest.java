package com.yanzhenjie.permission.setting.write;

import com.yanzhenjie.permission.source.Source;

/* loaded from: classes10.dex */
public class LWriteRequest extends BaseRequest {
    public LWriteRequest(Source source) {
        super(source);
    }

    @Override // com.yanzhenjie.permission.setting.write.WriteRequest
    public void start() {
        callbackSucceed();
    }
}
