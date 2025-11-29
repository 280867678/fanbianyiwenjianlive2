package com.tencent.smtt.sdk.p058a;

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

/* renamed from: com.tencent.smtt.sdk.a.e */
/* loaded from: classes2.dex */
public class C3711e {

    /* renamed from: a */
    public static String f11085a = "EmergencyManager";

    /* renamed from: f */
    public static final Object f11086f = new Object();

    /* renamed from: g */
    public static HandlerThread f11087g;

    /* renamed from: h */
    public static Handler f11088h;

    /* renamed from: b */
    public String f11089b;

    /* renamed from: c */
    public String f11090c;

    /* renamed from: d */
    public String f11091d;

    /* renamed from: e */
    public Handler f11092e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3714a {
        /* renamed from: a */
        void mo11774a(String str);
    }

    public C3711e(Context context, String str, String str2) {
        this(context, str, str2, "POST");
    }

    public C3711e(Context context, String str, String str2, String str3) {
        this.f11089b = str;
        this.f11090c = str2;
        this.f11091d = str3;
        this.f11092e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    public static Handler m11801b() {
        Handler handler;
        synchronized (f11086f) {
            if (f11088h == null) {
                f11087g = new HandlerThread("HttpThread");
                f11087g.start();
                f11088h = new Handler(f11087g.getLooper());
            }
            handler = f11088h;
        }
        return handler;
    }

    /* renamed from: a */
    public String m11802a(String str) {
        String str2 = f11085a;
        TbsLog.m11336e(str2, "Request url: " + this.f11089b + ",params: " + this.f11090c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f11091d);
            httpURLConnection.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
            httpURLConnection.setRequestProperty("Content-Length", this.f11090c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f11090c.getBytes());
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
                String str3 = f11085a;
                TbsLog.m11336e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            String str4 = f11085a;
            TbsLog.m11336e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m11804a(final AbstractC3714a aVar) {
        m11801b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                C3711e eVar = C3711e.this;
                final String a = eVar.m11802a(eVar.f11089b);
                if (a != null) {
                    C3711e.this.f11092e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC3714a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.mo11774a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C3711e.f11085a;
                TbsLog.m11336e(str, "Unexpected result for an empty http response: " + C3711e.this.f11089b);
            }
        });
    }
}
