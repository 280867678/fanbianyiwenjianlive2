package com.tencent.smtt.sdk.a;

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

public class e {
    private static String a = "EmergencyManager";
    private static final Object f = new Object();
    private static HandlerThread g;
    private static Handler h;
    private String b;
    private String c;
    private String d;
    private Handler e;

    public interface a {
        void a(String str);
    }

    public e(Context context, String str, String str2) {
        this(context, str, str2, HttpMethods.POST);
    }

    public e(Context context, String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = new Handler(context.getMainLooper());
    }

    private static Handler b() {
        Handler handler;
        synchronized (f) {
            if (h == null) {
                g = new HandlerThread("HttpThread");
                g.start();
                h = new Handler(g.getLooper());
            }
            handler = h;
        }
        return handler;
    }

    public String a(String str) {
        String str2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request url: ");
        stringBuilder.append(this.b);
        stringBuilder.append(",params: ");
        stringBuilder.append(this.c);
        TbsLog.e(str2, stringBuilder.toString());
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.c.length());
            stringBuilder.append("");
            httpURLConnection.setRequestProperty("Content-Length", stringBuilder.toString());
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.c.getBytes());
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
                str = a;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Bad http request, code: ");
                stringBuilder.append(responseCode);
                TbsLog.e(str, stringBuilder.toString());
                return null;
            }
        } catch (IOException e) {
            str2 = a;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Http exception: ");
            stringBuilder.append(e.getMessage());
            TbsLog.e(str2, stringBuilder.toString());
        }
    }

    public void a(final a aVar) {
        b().post(new Runnable(this) {
            final /* synthetic */ e b;

            public void run() {
                e eVar = this.b;
                final String a = eVar.a(eVar.b);
                if (a != null) {
                    this.b.e.post(new Runnable(this) {
                        final /* synthetic */ AnonymousClass1 b;

                        public void run() {
                            a aVar = aVar;
                            if (aVar != null) {
                                aVar.a(a);
                            }
                        }
                    });
                    return;
                }
                a = e.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected result for an empty http response: ");
                stringBuilder.append(this.b.b);
                TbsLog.e(a, stringBuilder.toString());
            }
        });
    }
}
