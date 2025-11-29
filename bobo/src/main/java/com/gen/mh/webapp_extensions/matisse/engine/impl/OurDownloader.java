package com.gen.mh.webapp_extensions.matisse.engine.impl;

import android.support.annotation.NonNull;
import com.gen.mh.webapps.listener.RequestResultListener;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.UploadUtils;
import com.squareup.picasso.Downloader;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

class OurDownloader implements Downloader {
    public static final int TIME_OUT = 30;
    OkHttpClient client;
    Request mRequest;
    Response response;

    @Override // com.squareup.picasso.Downloader
    public void shutdown() {
    }

    public OurDownloader() {
        OkHttpClient.Builder builder = UploadUtils.getInstance().getBuilder();
        builder.retryOnConnectionFailure(true);
        builder.connectTimeout(30, TimeUnit.SECONDS).readTimeout(30, TimeUnit.SECONDS).writeTimeout(30, TimeUnit.SECONDS).build();
        this.client = builder.build();
    }

    @Override // com.squareup.picasso.Downloader
    @NonNull
    public Response load(@NonNull okhttp3.Request request) throws IOException {
        Headers headers = request.headers();
        URL url = request.url().url();
        this.mRequest = new Request();
        this.mRequest.setUrl(url);
        for (String str : headers.names()) {
            this.mRequest.setRequestHeaders(str, headers.get(str));
        }
        this.mRequest.setMethod(request.method());
        final Response.Builder request2 = new Response.Builder().message("OK").protocol(Protocol.HTTP_1_1).headers(headers).request(request);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mRequest.setRequestListener(new RequestResultListener() {
            /* class com.gen.mh.webapp_extensions.matisse.engine.impl.OurDownloader.AnonymousClass1 */

            @Override // com.gen.mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str) {
                OurDownloader.this.response = request2.code(i).message(str).build();
                countDownLatch.countDown();
            }

            /* access modifiers changed from: protected */
            @Override // com.gen.mh.webapps.listener.RequestResultListener
            public void onComplete(Request.Response response, byte[] bArr) {
                HashMap hashMap = new HashMap();
                for (String str : response.headers.keySet()) {
                    hashMap.put(str, response.headers.get(str).get(0).toString());
                }
                OurDownloader.this.response = request2.code(response.statusCode).body(ResponseBody.create(MediaType.get((String) hashMap.get("Content-Type")), bArr)).build();
                countDownLatch.countDown();
            }
        });
        this.mRequest.start();
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this.response;
    }
}
