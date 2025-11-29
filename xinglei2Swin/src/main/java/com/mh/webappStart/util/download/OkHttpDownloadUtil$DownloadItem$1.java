package com.mh.webappStart.util.download;

import com.mh.webappStart.util.download.OkHttpDownloadUtil.DownloadItem;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

class OkHttpDownloadUtil$DownloadItem$1 implements Callback {
    final /* synthetic */ DownloadItem this$1;

    OkHttpDownloadUtil$DownloadItem$1(DownloadItem downloadItem) {
        this.this$1 = downloadItem;
    }

    public void onFailure(Call call, IOException iOException) {
        call = this.this$1.downloadListener;
        if (call != null) {
            call.onFailure(iOException);
        }
    }

    public void onResponse(Call call, Response response) throws IOException {
        if (response.isSuccessful() != null) {
            call = this.this$1.downloadListener;
            if (call != null) {
                call.onResponse(response);
            }
            DownloadItem.access$000(this.this$1, response);
            return;
        }
        call = this.this$1.downloadListener;
        if (call != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("请求失败,code = ");
            stringBuilder.append(response.code());
            stringBuilder.append(",errorMsg = ");
            stringBuilder.append(response.message());
            call.onFailure(new Exception(stringBuilder.toString()));
        }
    }
}
