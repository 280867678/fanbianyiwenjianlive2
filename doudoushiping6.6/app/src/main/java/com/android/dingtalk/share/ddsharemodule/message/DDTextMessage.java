package com.android.dingtalk.share.ddsharemodule.message;

import android.os.Bundle;
import android.util.Log;
import com.android.dingtalk.share.ddsharemodule.ShareConstant;
import com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage;

/* loaded from: classes2.dex */
public class DDTextMessage implements DDMediaMessage.IMediaObject {
    private static final String TAG = "DDTextMessage";
    private static final int TEXT_TITLE_MAX_LENGTH = 10240;
    public String mText;

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public int type() {
        return 2;
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString(ShareConstant.EXTRA_TEXT_OBJECT_TEXT, this.mText);
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
        this.mText = bundle.getString(ShareConstant.EXTRA_TEXT_OBJECT_TEXT);
    }

    @Override // com.android.dingtalk.share.ddsharemodule.message.DDMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str = this.mText;
        if (str != null && str.length() != 0 && this.mText.length() <= TEXT_TITLE_MAX_LENGTH) {
            return true;
        }
        Log.e(TAG, "checkArgs fail, text is invalid");
        return false;
    }
}
