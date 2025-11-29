package com.tencent.smtt.sdk.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static String f7008a = "EmergencyManager";

    /* renamed from: f  reason: collision with root package name */
    public static final Object f7009f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static HandlerThread f7010g;

    /* renamed from: h  reason: collision with root package name */
    public static Handler f7011h;

    /* renamed from: b  reason: collision with root package name */
    public String f7012b;

    /* renamed from: c  reason: collision with root package name */
    public String f7013c;

    /* renamed from: d  reason: collision with root package name */
    public String f7014d;

    /* renamed from: e  reason: collision with root package name */
    public Handler f7015e;

    /* loaded from: classes2.dex */
    public interface a {
        void a(String str);
    }

    public e(Context context, String str, String str2) {
        this(context, str, str2, "POST");
    }

    public e(Context context, String str, String str2, String str3) {
        this.f7012b = str;
        this.f7013c = str2;
        this.f7014d = str3;
        this.f7015e = new Handler(context.getMainLooper());
    }

    public static Handler b() {
        Handler handler;
        synchronized (f7009f) {
            if (f7011h == null) {
                f7010g = new HandlerThread("HttpThread");
                f7010g.start();
                f7011h = new Handler(f7010g.getLooper());
            }
            handler = f7011h;
        }
        return handler;
    }

    public String a(String str) {
        String str2 = f7008a;
        TbsLog.e(str2, "Request url: " + this.f7012b + ",params: " + this.f7013c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f7014d);
            httpURLConnection.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
            httpURLConnection.setRequestProperty("Content-Length", this.f7013c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f7013c.getBytes());
            int responseCode = httpURLConnection.getResponseCode();
            if (200 == responseCode) {
                InputStream inputStream = httpURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (-1 == read) {
                        return byteArrayOutputStream.toString(EncryptUtil.CHARSET);
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                    byteArrayOutputStream.flush();
                }
            } else {
                String str3 = f7008a;
                TbsLog.e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e2) {
            String str4 = f7008a;
            TbsLog.e(str4, "Http exception: " + e2.getMessage());
            return null;
        }
    }

    public void a(final a aVar) {
        b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                final String a2 = eVar.a(eVar.f7012b);
                if (a2 != null) {
                    e.this.f7015e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.a(a2);
                            }
                        }
                    });
                    return;
                }
                String str = e.f7008a;
                TbsLog.e(str, "Unexpected result for an empty http response: " + e.this.f7012b);
            }
        });
    }
}
