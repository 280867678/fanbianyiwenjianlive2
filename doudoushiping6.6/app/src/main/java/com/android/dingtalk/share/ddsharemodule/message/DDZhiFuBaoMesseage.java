package com.android.dingtalk.share.ddsharemodule.message;

import android.os.Bundle;
import android.util.Log;
import com.android.dingtalk.share.ddsharemodule.ShareConstant;
import com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage;

/* loaded from: classes2.dex */
public class DDZhiFuBaoMesseage implements DDMediaMessage.IMediaObject {
    private static final int MAX_WEBPAGE_URL_LENGTH = 10240;
    private static final String TAG = "DDZhiFuBaoMesseage";
    public String mUrl;

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public int type() {
        return 0;
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString(ShareConstant.EXTRA_ZHIFUBAO_OBJECT_URL, this.mUrl);
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
        this.mUrl = bundle.getString(ShareConstant.EXTRA_ZHIFUBAO_OBJECT_URL);
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str = this.mUrl;
        if (str != null && str.length() != 0 && this.mUrl.length() <= MAX_WEBPAGE_URL_LENGTH) {
            return true;
        }
        Log.e(TAG, "checkArgs fail, url is invalid");
        return false;
    }
}
