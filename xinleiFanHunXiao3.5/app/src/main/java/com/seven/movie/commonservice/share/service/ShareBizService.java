package com.seven.movie.commonservice.share.service;

import android.graphics.Bitmap;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizService;

/* loaded from: classes10.dex */
public interface ShareBizService extends BizService {
    void copyToClipboard(BizCallback<Boolean> bizCallback);

    void fetchShareAdr(BizCallback<String> bizCallback);

    void fetchShareQrcode(BizCallback<Bitmap> bizCallback, int i);

    void generateQrcodeImg(BizCallback<String> bizCallback);
}
