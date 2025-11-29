package com.seven.movie.share.mvp.model.api.service;

import android.graphics.Bitmap;
import android.text.ClipboardManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.share.service.ShareBizService;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.model.entity.QQrcode;

@Route(name = "分享业务服务", path = RouterHub.ShareComponent.BIZ)
/* loaded from: classes3.dex */
public class ShareBizServiceImpl extends HBizService implements ShareBizService {
    private ShareModelServiceImpl mShareModelService = new ShareModelServiceImpl();

    public void queryShareUrl(final BizCallback<String> bizCallback) {
        if (bizCallback != null) {
            this.mShareModelService.queryShareAddr(composeNewIO(), new NetModelCallback<Sharep>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(Sharep sharep) {
                    if (sharep != null) {
                        bizCallback.onSuccess(sharep.getShortAddr());
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    bizCallback.onError(10);
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.share.service.ShareBizService
    public void generateQrcodeImg(final BizCallback<String> bizCallback) {
        if (bizCallback != null) {
            bizCallback.onProgress();
        }
        queryShareUrl(new BizCallback<String>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl.2
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError() {
                BizCallback.CC.$default$onError(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
            }

            public void onSuccess(final String str) {
                final QrcodeCtl qrcodeCtl = new QrcodeCtl(((HBizService) ShareBizServiceImpl.this).mContext, bizCallback);
                ShareBizServiceImpl.this.mShareModelService.loadQrcodeConfig(ShareBizServiceImpl.this.composeNewIO(), new NetModelCallback<QQrcode>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl.2.1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str2, String str3) {
                        NetModelCallback.CC.$default$onFail(this, str2, str3);
                    }

                    public void onSuccess(QQrcode qQrcode) {
                        qrcodeCtl.createShareImg(qQrcode, str);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str2) {
                        qrcodeCtl.fetchCacheQrcode();
                    }
                });
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onError(i);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.share.service.ShareBizService
    public void fetchShareAdr(BizCallback<String> bizCallback) {
        queryShareUrl(bizCallback);
    }

    @Override // com.seven.movie.commonservice.share.service.ShareBizService
    public void fetchShareQrcode(final BizCallback<Bitmap> bizCallback, final int i) {
        queryShareUrl(new BizCallback<String>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl.3
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError() {
                BizCallback.CC.$default$onError(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
            }

            public void onSuccess(String str) {
                Bitmap createQRWhiteBgCode = QRCode.createQRWhiteBgCode(str, i);
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess(createQRWhiteBgCode);
                }
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i2) {
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onError(i2);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.share.service.ShareBizService
    public void copyToClipboard(final BizCallback<Boolean> bizCallback) {
        queryShareUrl(new BizCallback<String>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl.4
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError() {
                BizCallback.CC.$default$onError(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
            }

            public void onSuccess(String str) {
                ((ClipboardManager) ((HBizService) ShareBizServiceImpl.this).mContext.getSystemService("clipboard")).setText(str);
                ToastUtils.showShort("复制成功");
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onError(i);
                }
            }
        });
    }
}
