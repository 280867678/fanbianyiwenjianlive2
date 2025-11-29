package com.gen.mh.webapps.utils;

import com.gen.mh.webapps.listener.UploadListener;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

class UploadUtils$1 implements Callback {
    final /* synthetic */ UploadUtils this$0;
    final /* synthetic */ String val$id;
    final /* synthetic */ UploadListener val$uploadListener;

    UploadUtils$1(UploadUtils uploadUtils, String str, UploadListener uploadListener) {
        this.this$0 = uploadUtils;
        this.val$id = str;
        this.val$uploadListener = uploadListener;
    }

    public void onFailure(Call call, IOException iOException) {
        iOException.printStackTrace();
    }

    public void onResponse(Call call, Response response) throws IOException {
        if (response.isSuccessful() != null) {
            this.this$0.callMap.remove(this.val$id);
        }
        this.val$uploadListener.onResponse(response);
    }
}
