package com.tencent.smtt.sdk.p128a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.eclipse.jetty.http.HttpMethods;

/* renamed from: com.tencent.smtt.sdk.a.e */
/* loaded from: classes9.dex */
public class C8549e {

    /* renamed from: a */
    private static String f3680a = "EmergencyManager";

    /* renamed from: f */
    private static final Object f3681f = new Object();

    /* renamed from: g */
    private static HandlerThread f3682g;

    /* renamed from: h */
    private static Handler f3683h;

    /* renamed from: b */
    private String f3684b;

    /* renamed from: c */
    private String f3685c;

    /* renamed from: d */
    private String f3686d;

    /* renamed from: e */
    private Handler f3687e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    /* loaded from: classes9.dex */
    public interface AbstractC8552a {
        /* renamed from: a */
        void mo834a(String str);
    }

    public C8549e(Context context, String str, String str2) {
        this(context, str, str2, HttpMethods.POST);
    }

    public C8549e(Context context, String str, String str2, String str3) {
        this.f3684b = str;
        this.f3685c = str2;
        this.f3686d = str3;
        this.f3687e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    private static Handler m861b() {
        Handler handler;
        synchronized (f3681f) {
            if (f3683h == null) {
                f3682g = new HandlerThread("HttpThread");
                f3682g.start();
                f3683h = new Handler(f3682g.getLooper());
            }
            handler = f3683h;
        }
        return handler;
    }

    /* renamed from: a */
    public String m862a(String str) {
        String str2 = f3680a;
        TbsLog.m396e(str2, "Request url: " + this.f3684b + ",params: " + this.f3685c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f3686d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpURLConnection.setRequestProperty("Content-Length", this.f3685c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f3685c.getBytes());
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
                String str3 = f3680a;
                TbsLog.m396e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            String str4 = f3680a;
            TbsLog.m396e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m864a(final AbstractC8552a aVar) {
        m861b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                C8549e eVar = C8549e.this;
                final String a = eVar.m862a(eVar.f3684b);
                if (a != null) {
                    C8549e.this.f3687e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC8552a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.mo834a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C8549e.f3680a;
                TbsLog.m396e(str, "Unexpected result for an empty http response: " + C8549e.this.f3684b);
            }
        });
    }
}
