package com.tencent.smtt.sdk.p033a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: com.tencent.smtt.sdk.a.e */
/* loaded from: classes4.dex */
public class C2594e {

    /* renamed from: a */
    public static String f1650a = "EmergencyManager";

    /* renamed from: f */
    public static final Object f1651f = new Object();

    /* renamed from: g */
    public static HandlerThread f1652g;

    /* renamed from: h */
    public static Handler f1653h;

    /* renamed from: b */
    public String f1654b;

    /* renamed from: c */
    public String f1655c;

    /* renamed from: d */
    public String f1656d;

    /* renamed from: e */
    public Handler f1657e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    /* loaded from: classes4.dex */
    public interface AbstractC2597a {
        /* renamed from: a */
        void mo665a(String str);
    }

    public C2594e(Context context, String str, String str2) {
        this(context, str, str2, "POST");
    }

    public C2594e(Context context, String str, String str2, String str3) {
        this.f1654b = str;
        this.f1655c = str2;
        this.f1656d = str3;
        this.f1657e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    public static Handler m697b() {
        Handler handler;
        synchronized (f1651f) {
            if (f1653h == null) {
                HandlerThread handlerThread = new HandlerThread("HttpThread");
                f1652g = handlerThread;
                handlerThread.start();
                f1653h = new Handler(f1652g.getLooper());
            }
            handler = f1653h;
        }
        return handler;
    }

    /* renamed from: a */
    public String m698a(String str) {
        String str2 = f1650a;
        TbsLog.m218e(str2, "Request url: " + this.f1654b + ",params: " + this.f1655c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f1656d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpURLConnection.setRequestProperty("Content-Length", this.f1655c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f1655c.getBytes());
            int responseCode = httpURLConnection.getResponseCode();
            if (200 == responseCode) {
                InputStream inputStream = httpURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (-1 == read) {
                        return byteArrayOutputStream.toString("utf-8");
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                    byteArrayOutputStream.flush();
                }
            } else {
                String str3 = f1650a;
                TbsLog.m218e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (Exception e) {
            String str4 = f1650a;
            TbsLog.m218e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m700a(final AbstractC2597a aVar) {
        m697b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                C2594e eVar = C2594e.this;
                final String a = eVar.m698a(eVar.f1654b);
                if (a != null) {
                    C2594e.this.f1657e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC2597a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.mo665a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C2594e.f1650a;
                TbsLog.m218e(str, "Unexpected result for an empty http response: " + C2594e.this.f1654b);
            }
        });
    }
}
