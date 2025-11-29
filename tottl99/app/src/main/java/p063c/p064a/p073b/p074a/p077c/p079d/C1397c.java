package p063c.p064a.p073b.p074a.p077c.p079d;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import p063c.p064a.p073b.p074a.p077c.C1392a;
import p063c.p064a.p073b.p074a.p077c.p078b.C1393a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1408f;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.a.b.a.c.d.c */
/* loaded from: classes.dex */
public class C1397c {

    /* renamed from: a */
    public static int f6550a;

    /* renamed from: b */
    private static C1398d f6551b;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0185  */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1396b m7266a(C1392a c1392a, String str, String str2, byte[] bArr) {
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        int read;
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("sendRequest use adashx, bytes length : ");
        sb.append(bArr == null ? "0" : Integer.valueOf(bArr.length));
        C1407e.m7305a(sb.toString());
        C1396b c1396b = new C1396b();
        try {
            URL url = c1392a.f6535j.booleanValue() ? new URL(str2) : new URL(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                try {
                    if (f6551b == null && !TextUtils.isEmpty(url.getHost())) {
                        f6551b = new C1398d(url.getHost());
                    }
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f6551b);
                } catch (IllegalStateException unused) {
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                if (!TextUtils.isEmpty(str)) {
                    httpURLConnection.setRequestProperty("x-k", str);
                }
                try {
                    String str4 = c1392a.f6530e;
                    if (str4 == null || str4.length() <= 0) {
                        String mo6723c = new C1393a(str, "", false).mo6723c(C1408f.m7311b(bArr));
                        C1407e.m7305a("signValue:" + mo6723c);
                        httpURLConnection.setRequestProperty("x-s", mo6723c);
                        str3 = "3";
                    } else {
                        String mo6723c2 = new C1393a(str, str4, true).mo6723c(C1408f.m7311b(bArr));
                        C1407e.m7305a("signValue:" + mo6723c2);
                        httpURLConnection.setRequestProperty("x-s", mo6723c2);
                        str3 = "2";
                    }
                    httpURLConnection.setRequestProperty("x-t", str3);
                } catch (Throwable th) {
                    C1407e.m7306b(th.toString());
                }
                long currentTimeMillis = System.currentTimeMillis();
                DataOutputStream dataOutputStream2 = null;
                r1 = 0;
                r1 = null;
                DataInputStream dataInputStream2 = null;
                DataOutputStream dataOutputStream3 = null;
                DataOutputStream dataOutputStream4 = null;
                try {
                    try {
                        httpURLConnection.connect();
                        if (bArr == null || bArr.length <= 0) {
                            dataOutputStream = null;
                        } else {
                            dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                dataOutputStream.write(bArr);
                                dataOutputStream.flush();
                            } catch (SSLHandshakeException e) {
                                e = e;
                                dataOutputStream4 = dataOutputStream;
                                C1407e.m7306b(e.toString());
                                c1396b.f6548b = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream4 != null) {
                                    try {
                                        dataOutputStream4.close();
                                    } catch (IOException e2) {
                                        C1407e.m7306b(e2.toString());
                                    }
                                }
                                return c1396b;
                            } catch (Exception e3) {
                                e = e3;
                                dataOutputStream2 = dataOutputStream;
                                C1407e.m7306b(e.toString());
                                c1396b.f6548b = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e4) {
                                        C1407e.m7306b(e4.toString());
                                    }
                                }
                                return c1396b;
                            } catch (Throwable th2) {
                                th = th2;
                                dataOutputStream3 = dataOutputStream;
                                if (dataOutputStream3 != null) {
                                    try {
                                        dataOutputStream3.close();
                                    } catch (IOException e5) {
                                        C1407e.m7306b(e5.toString());
                                    }
                                }
                                throw th;
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e6) {
                                C1407e.m7306b(e6.toString());
                            }
                        }
                        c1396b.f6548b = System.currentTimeMillis() - currentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                try {
                                    dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (IOException e7) {
                                e = e7;
                            }
                        } catch (Exception e8) {
                            C1407e.m7306b(e8.toString());
                        }
                        try {
                            byte[] bArr2 = new byte[IjkMediaMeta.FF_PROFILE_H264_INTRA];
                            while (true) {
                                read = dataInputStream.read(bArr2, 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, read);
                            }
                            dataInputStream.close();
                            dataInputStream2 = read;
                        } catch (IOException e9) {
                            e = e9;
                            dataInputStream2 = dataInputStream;
                            C1407e.m7306b(e.toString());
                            if (dataInputStream2 != null) {
                                dataInputStream2.close();
                                dataInputStream2 = dataInputStream2;
                            }
                            if (byteArrayOutputStream.size() > 0) {
                            }
                            return c1396b;
                        } catch (Throwable th4) {
                            th = th4;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e10) {
                                    C1407e.m7306b(e10.toString());
                                }
                            }
                            throw th;
                        }
                        if (byteArrayOutputStream.size() > 0) {
                            int m7264e = C1395a.m7264e(byteArrayOutputStream.toByteArray());
                            f6550a = m7264e;
                            c1396b.f6547a = m7264e;
                            c1396b.f6549c = C1395a.f6545b;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (SSLHandshakeException e11) {
                    e = e11;
                } catch (Exception e12) {
                    e = e12;
                }
            }
        } catch (MalformedURLException | ProtocolException | IOException unused2) {
        }
        return c1396b;
    }

    /* renamed from: b */
    public static C1396b m7267b(C1392a c1392a, String str, byte[] bArr) {
        StringBuilder sb;
        String str2;
        String str3 = c1392a.f6529d;
        if (c1392a.f6535j.booleanValue()) {
            sb = new StringBuilder();
            str2 = DefaultWebClient.HTTP_SCHEME;
        } else {
            sb = new StringBuilder();
            str2 = DefaultWebClient.HTTPS_SCHEME;
        }
        sb.append(str2);
        sb.append(str);
        sb.append("/upload");
        return m7266a(c1392a, str3, sb.toString(), bArr);
    }
}
