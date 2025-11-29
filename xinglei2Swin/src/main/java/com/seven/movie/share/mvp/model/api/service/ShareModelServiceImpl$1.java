package com.seven.movie.share.mvp.model.api.service;

import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.share.mvp.model.entity.QQrcode;
import org.jetbrains.annotations.NotNull;

class ShareModelServiceImpl$1 extends ResultHandleSubscriber<QQrcode> {
    final /* synthetic */ ShareModelServiceImpl this$0;
    final /* synthetic */ NetModelCallback val$netModelCallback;

    ShareModelServiceImpl$1(ShareModelServiceImpl shareModelServiceImpl, NetModelCallback netModelCallback) {
        this.this$0 = shareModelServiceImpl;
        this.val$netModelCallback = netModelCallback;
    }

    public void onSuccessHandler(QQrcode qQrcode) throws Exception {
        NetModelCallback netModelCallback = this.val$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(qQrcode);
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        NetModelCallback netModelCallback = this.val$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        ToastUtils.showShort("网络连接错误");
    }
}
