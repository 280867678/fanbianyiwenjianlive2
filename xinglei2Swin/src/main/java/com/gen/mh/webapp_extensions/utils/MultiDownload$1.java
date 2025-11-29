package com.gen.mh.webapp_extensions.utils;

import android.support.v4.media.session.PlaybackStateCompat;
import com.gen.mh.webapp_extensions.utils.MultiDownload.OnRequestListener;
import com.gen.mh.webapps.modules.ErrorInfoImpl;
import com.gen.mh.webapps.modules.LoadErrorInfo;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.util.List;

class MultiDownload$1 implements RequestListener {
    final /* synthetic */ MultiDownload this$0;

    public void onComplete(int i, byte[] bArr) {
    }

    public void onProgress(long j, long j2) {
    }

    MultiDownload$1(MultiDownload multiDownload) {
        this.this$0 = multiDownload;
    }

    public boolean onReceiveResponse(Response response) {
        try {
            long parseLong = Long.parseLong((String) ((List) response.headers.get("Content-Length")).get(0));
            if (parseLong > 0) {
                this.this$0.total = parseLong;
                this.this$0.blockSize = (int) (parseLong / PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                if (parseLong % PlaybackStateCompat.ACTION_SET_REPEAT_MODE > 0) {
                    response = this.this$0;
                    response.blockSize++;
                }
                if (this.this$0.blockSize != null) {
                    this.this$0.startDownload();
                } else if (this.this$0.onRequestListener != null) {
                    this.this$0.onRequestListener.onFail(LoadErrorInfo.FILE_INFO_FAIL);
                }
            } else if (this.this$0.onRequestListener != null) {
                this.this$0.onRequestListener.onFail(LoadErrorInfo.FILE_INFO_FAIL);
            }
        } catch (Response response2) {
            response2.printStackTrace();
            response2 = this.this$0.onRequestListener;
            if (response2 != null) {
                response2.onFail(LoadErrorInfo.FILE_INFO_FAIL);
            }
        }
        return false;
    }

    public void onFail(int i, String str) {
        OnRequestListener onRequestListener = this.this$0.onRequestListener;
        if (onRequestListener != null && i != 101 && i != 102) {
            onRequestListener.onFail(ErrorInfoImpl.newInstance(i, str));
        }
    }
}
