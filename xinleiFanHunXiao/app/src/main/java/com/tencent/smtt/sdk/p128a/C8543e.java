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
/* loaded from: classes12.dex */
public class C8543e {

    /* renamed from: a */
    private static String f3682a = "EmergencyManager";

    /* renamed from: f */
    private static final Object f3683f = new Object();

    /* renamed from: g */
    private static HandlerThread f3684g;

    /* renamed from: h */
    private static Handler f3685h;

    /* renamed from: b */
    private String f3686b;

    /* renamed from: c */
    private String f3687c;

    /* renamed from: d */
    private String f3688d;

    /* renamed from: e */
    private Handler f3689e;

    /* renamed from: com.tencent.smtt.sdk.a.e$a */
    /* loaded from: classes12.dex */
    public interface AbstractC8546a {
        /* renamed from: a */
        void mo961a(String str);
    }

    public C8543e(Context context, String str, String str2) {
        this(context, str, str2, HttpMethods.POST);
    }

    public C8543e(Context context, String str, String str2, String str3) {
        this.f3686b = str;
        this.f3687c = str2;
        this.f3688d = str3;
        this.f3689e = new Handler(context.getMainLooper());
    }

    /* renamed from: b */
    private static Handler m988b() {
        Handler handler;
        synchronized (f3683f) {
            if (f3685h == null) {
                f3684g = new HandlerThread("HttpThread");
                f3684g.start();
                f3685h = new Handler(f3684g.getLooper());
            }
            handler = f3685h;
        }
        return handler;
    }

    /* renamed from: a */
    public String m989a(String str) {
        String str2 = f3682a;
        TbsLog.m523e(str2, "Request url: " + this.f3686b + ",params: " + this.f3687c);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.trim()).openConnection();
            httpURLConnection.setRequestMethod(this.f3688d);
            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            httpURLConnection.setRequestProperty("Content-Length", this.f3687c.length() + "");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.getOutputStream().write(this.f3687c.getBytes());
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
                String str3 = f3682a;
                TbsLog.m523e(str3, "Bad http request, code: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            String str4 = f3682a;
            TbsLog.m523e(str4, "Http exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m991a(final AbstractC8546a aVar) {
        m988b().post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                C8543e eVar = C8543e.this;
                final String a = eVar.m989a(eVar.f3686b);
                if (a != null) {
                    C8543e.this.f3689e.post(new Runnable() { // from class: com.tencent.smtt.sdk.a.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC8546a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.mo961a(a);
                            }
                        }
                    });
                    return;
                }
                String str = C8543e.f3682a;
                TbsLog.m523e(str, "Unexpected result for an empty http response: " + C8543e.this.f3686b);
            }
        });
    }
}
