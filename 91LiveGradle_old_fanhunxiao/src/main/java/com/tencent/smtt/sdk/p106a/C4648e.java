package com.tencent.smtt.sdk.p106a;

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

/* renamed from: com.tencent.smtt.sdk.a.e */
public class C4648e {

    /* renamed from: a */
    private static String f2430a = "EmergencyManager";

    /* renamed from: f */
    private static final Object f2431f = new Object();

    /* renamed from: g */
    private static HandlerThread f2432g;

    /* renamed from: h */
    private static Handler f2433h;

    /* renamed from: b */
    private String f2434b;

    /* renamed from: c */
    private String f2435c;

    /* renamed from: d */
    private String f2436d;

    /* renamed from: e */
    private Handler f2437e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    public interface AbstractC4651a {
        /* renamed from: a */
        void mo52286a(String str);
    }

    public C4648e(Context context, String str, String str2) {
        this(context, str, str2, "POST");
    }

    public C4648e(Context context, String str, String str2, String str3) {
        this.f2434b = str;
        this.f2435c = str2;
        this.f2436d = str3;
        this.f2437e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    private static Handler m2501b() {
        Handler handler;
        synchronized (f2431f) {
            if (f2433h == null) {
                f2432g = new HandlerThread("HttpThread");
                f2432g.start();
                f2433h = new Handler(f2432g.getLooper());
            }
            handler = f2433h;
        }
        return handler;
    }

    /* renamed from: a */
    public String mo52282a(String str) {
        String str2 = f2430a;
        TbsLog.m2973e(str2, "Request url: " + this.f2434b + ",params: " + this.f2435c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f2436d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpURLConnection.setRequestProperty("Content-Length", this.f2435c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f2435c.getBytes());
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
                String str3 = f2430a;
                TbsLog.m2973e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            String str4 = f2430a;
            TbsLog.m2973e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void mo52283a(final AbstractC4651a aVar) {
        m2501b().post(new Runnable() {
            /* class com.tencent.smtt.sdk.p106a.C4648e.RunnableC46491 */

            public void run() {
                C4648e eVar = C4648e.this;
                final String a = eVar.mo52282a(eVar.f2434b);
                if (a != null) {
                    C4648e.this.f2437e.post(new Runnable() {
                        /* class com.tencent.smtt.sdk.p106a.C4648e.RunnableC46491.RunnableC46501 */

                        public void run() {
                            AbstractC4651a aVar = aVar;
                            if (aVar != null) {
                                aVar.mo52286a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C4648e.f2430a;
                TbsLog.m2973e(str, "Unexpected result for an empty http response: " + C4648e.this.f2434b);
            }
        });
    }
}
