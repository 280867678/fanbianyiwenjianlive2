package com.gen.mh.webapp_extensions.task;

import android.graphics.BitmapFactory;
import com.gen.mh.webapp_extensions.manager.WACacheManager;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.net.MalformedURLException;
import java.net.URL;

public class CacheTask extends Task {
    String src;

    public CacheTask(String str, String str2) {
        super(str);
        this.src = str2;
    }

    public void startTask() {
        Request request = new Request();
        try {
            request.setUrl(new URL(this.src));
            request.setRequestListener(new RequestListener() {
                public void onFail(int i, String str) {
                }

                public void onProgress(long j, long j2) {
                }

                public boolean onReceiveResponse(Response response) {
                    return true;
                }

                public void onComplete(int i, byte[] bArr) {
                    WACacheManager.getInstance().save(CacheTask.this.key, bArr);
                    i = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    bArr = CacheTask.this.onStateListener;
                    if (bArr != null) {
                        bArr.onComplete(i.getWidth(), i.getHeight());
                    }
                    i.recycle();
                    CacheTask.this.finish();
                }
            });
            request.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        finish();
    }
}
