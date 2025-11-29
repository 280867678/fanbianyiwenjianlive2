package com.tencent.p409mm.opensdk.openapi;

import com.tencent.p409mm.opensdk.modelbase.BaseReq;
import com.tencent.p409mm.opensdk.modelbase.BaseResp;

/* renamed from: com.tencent.mm.opensdk.openapi.IWXAPIEventHandler */
/* loaded from: classes.dex */
public interface IWXAPIEventHandler {
    void onReq(BaseReq baseReq);

    void onResp(BaseResp baseResp);
}
