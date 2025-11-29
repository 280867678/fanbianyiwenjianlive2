package com.kwad.sdk.core.diskcache.a;

import com.kwad.sdk.core.diskcache.kwai.a;
import com.kwad.sdk.core.network.n;
import com.kwad.sdk.core.network.p;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import org.eclipse.jetty.http.HttpHeaderValues;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    private static ExecutorService f3212a = com.kwad.sdk.core.threads.b.j();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        public String f3215a;
    }

    public static File a(com.kwad.sdk.core.diskcache.kwai.a aVar, String str) {
        try {
            a.c a2 = aVar.a(str);
            if (a2 == null) {
                return null;
            }
            return a2.a(0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static void a(final com.kwad.sdk.core.diskcache.kwai.a aVar, final String str, final String str2) {
        f3212a.execute(new Runnable() { // from class: com.kwad.sdk.core.diskcache.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                OutputStream outputStream = null;
                try {
                    a.C0308a b2 = aVar.b(str2);
                    if (b2 != null) {
                        outputStream = b2.a(0);
                        if (c.b(str, outputStream, new a())) {
                            b2.a();
                        } else {
                            b2.b();
                        }
                        aVar.d();
                    }
                } catch (IOException unused) {
                } finally {
                    com.kwad.sdk.crash.utils.b.a(outputStream);
                }
            }
        });
    }

    public static boolean a(com.kwad.sdk.core.diskcache.kwai.a aVar, String str, String str2, a aVar2) {
        boolean z = false;
        OutputStream outputStream = null;
        try {
            try {
                a.C0308a b2 = aVar.b(str2);
                if (b2 != null) {
                    outputStream = b2.a(0);
                    if (b(str, outputStream, aVar2)) {
                        b2.a();
                        z = true;
                    } else {
                        b2.b();
                    }
                    aVar.d();
                }
            } catch (IOException e) {
                aVar2.f3215a = e.getMessage();
            }
            return z;
        } finally {
            com.kwad.sdk.crash.utils.b.a(outputStream);
        }
    }

    public static boolean b(String str, OutputStream outputStream, a aVar) {
        HttpURLConnection httpURLConnection;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                p.a(httpURLConnection);
                httpURLConnection.setRequestProperty("Accept-Language", "zh-CN");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(120000);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Connection", HttpHeaderValues.KEEP_ALIVE);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty("User-Agent", n.c());
                httpURLConnection.setRequestProperty("BrowserUa", n.d());
                httpURLConnection.setRequestProperty("SystemUa", n.a());
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    bufferedOutputStream = new BufferedOutputStream(outputStream);
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            bufferedOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            bufferedOutputStream.flush();
            return true;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = bufferedInputStream;
            try {
                aVar.f3215a = th.getMessage();
                com.kwad.sdk.crash.utils.b.a(bufferedOutputStream);
                com.kwad.sdk.crash.utils.b.a(bufferedInputStream);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return false;
            } finally {
                com.kwad.sdk.crash.utils.b.a(bufferedOutputStream);
                com.kwad.sdk.crash.utils.b.a(bufferedInputStream);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        }
    }
}
