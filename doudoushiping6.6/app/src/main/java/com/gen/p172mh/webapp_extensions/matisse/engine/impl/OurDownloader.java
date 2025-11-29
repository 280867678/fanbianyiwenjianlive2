package com.gen.p172mh.webapp_extensions.matisse.engine.impl;

import android.support.annotation.AbstractC0208af;
import com.gen.p172mh.webapps.listener.RequestResultListener;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.UploadUtils;
import com.squareup.picasso.Downloader;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20160x;
import okhttp3.C20164z;
import okhttp3.Protocol;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.OurDownloader */
/* loaded from: classes4.dex */
class OurDownloader implements Downloader {
    public static final int TIME_OUT = 30;
    C20164z client;
    Request mRequest;
    C19977ad response;

    public void shutdown() {
    }

    public OurDownloader() {
        C20164z.C20166a builder = UploadUtils.getInstance().getBuilder();
        builder.m7522c(true);
        builder.m7531b(30L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7521d(30L, TimeUnit.SECONDS).m7525c();
        this.client = builder.m7525c();
    }

    @AbstractC0208af
    public C19977ad load(@AbstractC0208af C19971ab abVar) throws IOException {
        C20154u c = abVar.m8567c();
        URL a = abVar.m8572a().m7723a();
        this.mRequest = new Request();
        this.mRequest.setUrl(a);
        for (String str : c.m7743b()) {
            this.mRequest.setRequestHeaders(str, c.m7748a(str));
        }
        this.mRequest.setMethod(abVar.m8569b());
        final C19977ad.C19978a a2 = new C19977ad.C19978a().m8518a("OK").m8515a(Protocol.HTTP_1_1).m8510a(c).m8514a(abVar);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mRequest.setRequestListener(new RequestResultListener() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.OurDownloader.1
            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str2) {
                OurDownloader.this.response = a2.m8520a(i).m8518a(str2).m8521a();
                countDownLatch.countDown();
            }

            @Override // com.gen.p172mh.webapps.listener.RequestResultListener
            protected void onComplete(Request.Response response, byte[] bArr) {
                HashMap hashMap = new HashMap();
                for (String str2 : response.headers.keySet()) {
                    hashMap.put(str2, response.headers.get(str2).get(0).toString());
                }
                OurDownloader.this.response = a2.m8520a(response.statusCode).m8512a(AbstractC19979ae.m8500a(C20160x.m7625a((String) hashMap.get("Content-Type")), bArr)).m8521a();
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
