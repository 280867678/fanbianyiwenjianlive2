package com.gen.mh.webapp_extensions.utils;

import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.io.FileOutputStream;
import java.util.Iterator;

class MultiDownload$2 implements RequestListener {
    final /* synthetic */ MultiDownload this$0;
    final /* synthetic */ String val$filepath;
    final /* synthetic */ MultiDownload$MultiRequest val$request;

    public boolean onReceiveResponse(Response response) {
        return true;
    }

    MultiDownload$2(MultiDownload multiDownload, MultiDownload$MultiRequest multiDownload$MultiRequest, String str) {
        this.this$0 = multiDownload;
        this.val$request = multiDownload$MultiRequest;
        this.val$filepath = str;
    }

    public void onFail(int i, String str) {
        synchronized (this.this$0) {
            this.this$0.downloads.remove(this.val$request);
            MultiDownload multiDownload = this.this$0;
            int i2 = 1;
            multiDownload.errorCount++;
            if (this.this$0.errorCount <= 5) {
                Request multiDownload$MultiRequest = new MultiDownload$MultiRequest(this.this$0);
                multiDownload$MultiRequest.setUrl(this.val$request.getUrl());
                multiDownload$MultiRequest.setMethod(this.val$request.getMethod());
                multiDownload$MultiRequest.setRequestHeaders("Range", this.val$request.getRequestHeader("Range"));
                multiDownload$MultiRequest.setRequireLength(this.val$request.getRequireLength());
                multiDownload$MultiRequest.setRequestListener(this.val$request.getRequestListener());
                this.this$0.queued.add(multiDownload$MultiRequest);
                i2 = 0;
            } else {
                this.this$0.queued.clear();
                Iterator it = this.this$0.downloads.iterator();
                while (it.hasNext()) {
                    ((MultiDownload$MultiRequest) it.next()).cancel();
                }
                this.this$0.downloads.clear();
            }
        }
        if (i2 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("request failed code:");
            stringBuilder.append(i);
            stringBuilder.append(" msg:");
            stringBuilder.append(str);
            Logger.i(stringBuilder.toString());
            this.this$0.requestFailed();
            return;
        }
        this.this$0.checkQueue();
    }

    public void onComplete(int i, byte[] bArr) {
        if (((long) bArr.length) == this.val$request.getRequireLength()) {
            synchronized (this.this$0) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.val$filepath);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.this$0.downloads.remove(this.val$request);
                MultiDownload multiDownload = this.this$0;
                multiDownload.completeSize += (long) bArr.length;
            }
            this.this$0.checkQueue();
            return;
        }
        onFail(500, "长度不对");
    }

    public void onProgress(long j, long j2) {
        this.val$request.setLoaded(j);
        this.this$0.update = true;
    }
}
