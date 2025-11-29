package com.tencent.smtt.sdk.p393a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: com.tencent.smtt.sdk.a.e */
/* loaded from: classes3.dex */
public class C13187e {

    /* renamed from: a */
    private static String f46137a = "EmergencyManager";

    /* renamed from: f */
    private static final Object f46138f = new Object();

    /* renamed from: g */
    private static HandlerThread f46139g;

    /* renamed from: h */
    private static Handler f46140h;

    /* renamed from: b */
    private String f46141b;

    /* renamed from: c */
    private String f46142c;

    /* renamed from: d */
    private String f46143d;

    /* renamed from: e */
    private Handler f46144e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    /* loaded from: classes3.dex */
    public interface AbstractC13190a {
        /* renamed from: a */
        void mo27035a(String str);
    }

    public C13187e(Context context, String str, String str2) {
        this(context, str, str2, "POST");
    }

    public C13187e(Context context, String str, String str2, String str3) {
        this.f46141b = str;
        this.f46142c = str2;
        this.f46143d = str3;
        this.f46144e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    private static Handler m27062b() {
        Handler handler;
        synchronized (f46138f) {
            if (f46140h == null) {
                f46139g = new HandlerThread("HttpThread");
                f46139g.start();
                f46140h = new Handler(f46139g.getLooper());
            }
            handler = f46140h;
        }
        return handler;
    }

    /* renamed from: a */
    public String m27063a(String str) {
        String str2 = f46137a;
        TbsLog.m26597e(str2, "Request url: " + this.f46141b + ",params: " + this.f46142c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f46143d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpURLConnection.setRequestProperty("Content-Length", this.f46142c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f46142c.getBytes());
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
                String str3 = f46137a;
                TbsLog.m26597e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            String str4 = f46137a;
            TbsLog.m26597e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m27065a(final AbstractC13190a aVar) {
        m27062b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                C13187e eVar = C13187e.this;
                final String a = eVar.m27063a(eVar.f46141b);
                if (a != null) {
                    C13187e.this.f46144e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (aVar != null) {
                                aVar.mo27035a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C13187e.f46137a;
                TbsLog.m26597e(str, "Unexpected result for an empty http response: " + C13187e.this.f46141b);
            }
        });
    }
}
