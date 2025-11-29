package com.umeng.socialize.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.alipay.share.sdk.openapi.BaseReq;
import com.alipay.share.sdk.openapi.BaseResp;
import com.alipay.share.sdk.openapi.IAPAPIEventHandler;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.handler.AlipayHandler;

/* loaded from: classes5.dex */
public class ShareCallbackActivity extends Activity implements IAPAPIEventHandler {

    /* renamed from: a */
    protected AlipayHandler f51163a = null;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51163a = (AlipayHandler) UMShareAPI.get(this).getHandler(SHARE_MEDIA.ALIPAY);
        this.f51163a.mo22464a(this, PlatformConfig.getPlatform(SHARE_MEDIA.ALIPAY));
        if (getIntent() != null) {
            this.f51163a.m23165g().handleIntent(getIntent(), this);
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f51163a = (AlipayHandler) UMShareAPI.get(this).getHandler(SHARE_MEDIA.ALIPAY);
        this.f51163a.mo22464a(this, PlatformConfig.getPlatform(SHARE_MEDIA.ALIPAY));
        this.f51163a.m23165g().handleIntent(intent, this);
    }

    @Override // com.alipay.share.sdk.openapi.IAPAPIEventHandler
    public void onReq(BaseReq baseReq) {
        AlipayHandler alipayHandler = this.f51163a;
        if (alipayHandler != null) {
            alipayHandler.m23164i().onReq(baseReq);
        }
        finish();
    }

    @Override // com.alipay.share.sdk.openapi.IAPAPIEventHandler
    public void onResp(BaseResp baseResp) {
        AlipayHandler alipayHandler = this.f51163a;
        if (alipayHandler != null) {
            alipayHandler.m23164i().onResp(baseResp);
        }
        finish();
    }
}
