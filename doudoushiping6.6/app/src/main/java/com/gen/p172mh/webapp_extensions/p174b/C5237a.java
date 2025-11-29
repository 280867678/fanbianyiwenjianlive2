package com.gen.p172mh.webapp_extensions.p174b;

import com.gen.p172mh.webapps.listener.IServerWorker;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.Utils;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* renamed from: com.gen.mh.webapp_extensions.b.a */
/* loaded from: classes3.dex */
public class C5237a implements IServerWorker {

    /* renamed from: a */
    String f15557a;

    /* renamed from: b */
    String f15558b = "";

    /* renamed from: c */
    IWebFragmentController f15559c;

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public void destroyWorker() {
    }

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public /* synthetic */ void start(File file) {
        IServerWorker.CC.$default$start(this, file);
    }

    public C5237a(IWebFragmentController iWebFragmentController) {
        this.f15559c = iWebFragmentController;
    }

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public void setProxyPath(String str) {
        this.f15557a = str;
    }

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public void setServerType(String str) {
        this.f15558b = str;
    }

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public NanoHTTPD.Response startProxy(String str, NanoHTTPD.AbstractC17475k kVar, Map map) {
        byte[] a = m52285a((String) ((List) kVar.getParameters().get("url")).get(0));
        return NanoHTTPD.m18209a(NanoHTTPD.Response.Status.OK, map.get("mimeType") == null ? DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG : map.get("mimeType").toString(), new ByteArrayInputStream(a), a.length);
    }

    /* renamed from: a */
    private byte[] m52285a(final String str) {
        URL url;
        final Hashtable hashtable = new Hashtable();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Request request = new Request();
        try {
            url = new URL(str);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            url = null;
        }
        request.setUrl(url);
        request.setMethod("GET");
        request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.b.a.1
            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onProgress(long j, long j2) {
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public boolean onReceiveResponse(Request.Response response) {
                return true;
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str2) {
                hashtable.put("data", new byte[0]);
                countDownLatch.countDown();
                Logger.m51443e("load " + str + " fail" + str2);
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onComplete(int i, byte[] bArr) {
                if (C5237a.this.f15558b.equals("IMAGE_DECODER")) {
                    Utils.decodeImage(bArr);
                }
                hashtable.put("data", bArr);
                countDownLatch.countDown();
            }
        });
        request.start();
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        return (byte[]) hashtable.get("data");
    }

    @Override // com.gen.p172mh.webapps.listener.IServerWorker
    public boolean checkHandle(String str, Map map) {
        String[] split = str.split("/");
        String[] split2 = this.f15557a.split("/");
        if (split2.length != split.length) {
            return false;
        }
        for (int i = 0; i < split2.length; i++) {
            String str2 = split2[i];
            String str3 = split[i];
            if (str2.length() > 0 && str2.charAt(0) == ':') {
                map.put(str2.substring(1), str3);
            } else if (!str2.equals(str3)) {
                return false;
            }
        }
        return true;
    }
}
