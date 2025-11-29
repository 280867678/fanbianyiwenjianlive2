package com.seven.movie.share.mvp.model.api.service;

import android.graphics.Bitmap;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.share.service.ShareBizService;

@Route(name = "分享业务服务", path = "/share/service/ShareBizServiceImpl")
public class ShareBizServiceImpl extends HBizService implements ShareBizService {
    private ShareModelServiceImpl mShareModelService = new ShareModelServiceImpl();

    public void queryShareUrl(BizCallback<String> bizCallback) {
        if (bizCallback != null) {
            this.mShareModelService.queryShareAddr(composeNewIO(), new ShareBizServiceImpl$1(this, bizCallback));
        }
    }

    public void generateQrcodeImg(BizCallback<String> bizCallback) {
        if (bizCallback != null) {
            bizCallback.onProgress();
        }
        queryShareUrl(new ShareBizServiceImpl$2(this, bizCallback));
    }

    public void fetchShareAdr(BizCallback<String> bizCallback) {
        queryShareUrl(bizCallback);
    }

    public void fetchShareQrcode(BizCallback<Bitmap> bizCallback, int i) {
        queryShareUrl(new ShareBizServiceImpl$3(this, i, bizCallback));
    }

    public void copyToClipboard(BizCallback<Boolean> bizCallback) {
        queryShareUrl(new ShareBizServiceImpl$4(this, bizCallback));
    }
}
