package com.umeng.socialize.handler;

import android.content.Context;
import com.alipay.share.sdk.openapi.APAPIFactory;
import com.alipay.share.sdk.openapi.BaseReq;
import com.alipay.share.sdk.openapi.BaseResp;
import com.alipay.share.sdk.openapi.IAPAPIEventHandler;
import com.alipay.share.sdk.openapi.IAPApi;
import com.alipay.share.sdk.openapi.SendMessageToZFB;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.media.C16376a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;

/* loaded from: classes5.dex */
public class AlipayHandler extends UMSSOHandler {

    /* renamed from: a */
    protected String f51024a = "6.7.1";

    /* renamed from: b */
    private IAPApi f51025b;

    /* renamed from: c */
    private PlatformConfig.APPIDPlatform f51026c;

    /* renamed from: d */
    private UMShareListener f51027d;

    /* renamed from: e */
    private C16376a f51028e;

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        C16504c.m22575c("alipay version:" + this.f51024a);
        this.f51026c = (PlatformConfig.APPIDPlatform) platform;
        this.f51025b = APAPIFactory.createZFBApi(context.getApplicationContext(), this.f51026c.appId, false);
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(ShareContent shareContent, final UMShareListener uMShareListener) {
        if (!mo22444c()) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.handler.AlipayHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener uMShareListener2 = uMShareListener;
                    SHARE_MEDIA share_media = SHARE_MEDIA.ALIPAY;
                    uMShareListener2.onError(share_media, new Throwable(UmengErrorCode.NotInstall + AlipayHandler.this.f51026c.getName().toString()));
                }
            });
            return false;
        } else if (!mo23126h()) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.handler.AlipayHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener uMShareListener2 = uMShareListener;
                    SHARE_MEDIA share_media = SHARE_MEDIA.ALIPAY;
                    uMShareListener2.onError(share_media, new Throwable(UmengErrorCode.ShareFailed + C16508g.f51785r));
                }
            });
            return false;
        } else {
            this.f51027d = uMShareListener;
            this.f51028e = new C16376a(shareContent);
            SendMessageToZFB.Req req = new SendMessageToZFB.Req();
            req.message = this.f51028e.m23088a();
            req.transaction = m23167a(this.f51028e.m23049l());
            if (!m23169a(req)) {
                C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.handler.AlipayHandler.3
                    @Override // java.lang.Runnable
                    public void run() {
                        UMShareListener uMShareListener2 = uMShareListener;
                        SHARE_MEDIA share_media = SHARE_MEDIA.ALIPAY;
                        uMShareListener2.onError(share_media, new Throwable(UmengErrorCode.UnKnowCode.getMessage() + C16508g.f51786s));
                    }
                });
            }
            return false;
        }
    }

    /* renamed from: a */
    public boolean m23169a(SendMessageToZFB.Req req) {
        IAPApi iAPApi = this.f51025b;
        return iAPApi != null && iAPApi.sendReq(req);
    }

    /* renamed from: g */
    public IAPApi m23165g() {
        return this.f51025b;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public boolean mo22444c() {
        IAPApi iAPApi = this.f51025b;
        return iAPApi != null && iAPApi.isZFBAppInstalled();
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: h */
    public boolean mo23126h() {
        IAPApi iAPApi = this.f51025b;
        return iAPApi != null && iAPApi.isZFBSupportAPI();
    }

    /* renamed from: a */
    private String m23167a(String str) {
        if (str == null) {
            return String.valueOf(System.currentTimeMillis());
        }
        return str + System.currentTimeMillis();
    }

    /* loaded from: classes5.dex */
    public class eventHandler implements IAPAPIEventHandler {
        @Override // com.alipay.share.sdk.openapi.IAPAPIEventHandler
        public void onReq(BaseReq baseReq) {
        }

        public eventHandler() {
        }

        @Override // com.alipay.share.sdk.openapi.IAPAPIEventHandler
        public void onResp(BaseResp baseResp) {
            if (AlipayHandler.this.f51027d != null) {
                int i = baseResp.errCode;
                if (i == -4) {
                    UMShareListener uMShareListener = AlipayHandler.this.f51027d;
                    SHARE_MEDIA share_media = SHARE_MEDIA.ALIPAY;
                    uMShareListener.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.f51784q));
                } else if (i == -3) {
                    UMShareListener uMShareListener2 = AlipayHandler.this.f51027d;
                    SHARE_MEDIA share_media2 = SHARE_MEDIA.ALIPAY;
                    uMShareListener2.onError(share_media2, new Throwable(UmengErrorCode.ShareFailed.getMessage() + baseResp.errStr));
                } else if (i == -2) {
                    AlipayHandler.this.f51027d.onCancel(SHARE_MEDIA.ALIPAY);
                } else if (i != 0) {
                    UMShareListener uMShareListener3 = AlipayHandler.this.f51027d;
                    SHARE_MEDIA share_media3 = SHARE_MEDIA.ALIPAY;
                    uMShareListener3.onError(share_media3, new Throwable(UmengErrorCode.ShareFailed.getMessage() + baseResp.errStr));
                } else {
                    AlipayHandler.this.f51027d.onResult(SHARE_MEDIA.ALIPAY);
                }
            }
        }
    }

    /* renamed from: i */
    public IAPAPIEventHandler m23164i() {
        return new eventHandler();
    }
}
