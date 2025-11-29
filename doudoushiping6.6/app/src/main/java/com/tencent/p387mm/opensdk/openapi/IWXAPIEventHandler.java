package com.tencent.p387mm.opensdk.openapi;

import com.tencent.p387mm.opensdk.modelbase.BaseReq;
import com.tencent.p387mm.opensdk.modelbase.BaseResp;

/* renamed from: com.tencent.mm.opensdk.openapi.IWXAPIEventHandler */
/* loaded from: classes5.dex */
public interface IWXAPIEventHandler {
    void onReq(BaseReq baseReq);

    void onResp(BaseResp baseResp);
}
