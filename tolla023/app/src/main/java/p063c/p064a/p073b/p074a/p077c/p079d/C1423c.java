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
import p063c.p064a.p073b.p074a.p077c.C1418a;
import p063c.p064a.p073b.p074a.p077c.p078b.C1419a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1434f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.a.b.a.c.d.c */
/* loaded from: classes.dex */
public class C1423c {

    /* renamed from: a */
    public static int f6543a;

    /* renamed from: b */
    private static C1424d f6544b;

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
    public static C1422b m21813a(C1418a c1418a, String str, String str2, byte[] bArr) {
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        int read;
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("sendRequest use adashx, bytes length : ");
        sb.append(bArr == null ? "0" : Integer.valueOf(bArr.length));
        C1433e.m21774a(sb.toString());
        C1422b c1422b = new C1422b();
        try {
            URL url = c1418a.f6528j.booleanValue() ? new URL(str2) : new URL(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                try {
                    if (f6544b == null && !TextUtils.isEmpty(url.getHost())) {
                        f6544b = new C1424d(url.getHost());
                    }
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f6544b);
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
                    String str4 = c1418a.f6523e;
                    if (str4 == null || str4.length() <= 0) {
                        String m21820c = new C1419a(str, "", false).m21820c(C1434f.m21768b(bArr));
                        C1433e.m21774a("signValue:" + m21820c);
                        httpURLConnection.setRequestProperty("x-s", m21820c);
                        str3 = "3";
                    } else {
                        String m21820c2 = new C1419a(str, str4, true).m21820c(C1434f.m21768b(bArr));
                        C1433e.m21774a("signValue:" + m21820c2);
                        httpURLConnection.setRequestProperty("x-s", m21820c2);
                        str3 = "2";
                    }
                    httpURLConnection.setRequestProperty("x-t", str3);
                } catch (Throwable th) {
                    C1433e.m21773b(th.toString());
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
                                C1433e.m21773b(e.toString());
                                c1422b.f6541b = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream4 != null) {
                                    try {
                                        dataOutputStream4.close();
                                    } catch (IOException e2) {
                                        C1433e.m21773b(e2.toString());
                                    }
                                }
                                return c1422b;
                            } catch (Exception e3) {
                                e = e3;
                                dataOutputStream2 = dataOutputStream;
                                C1433e.m21773b(e.toString());
                                c1422b.f6541b = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e4) {
                                        C1433e.m21773b(e4.toString());
                                    }
                                }
                                return c1422b;
                            } catch (Throwable th2) {
                                th = th2;
                                dataOutputStream3 = dataOutputStream;
                                if (dataOutputStream3 != null) {
                                    try {
                                        dataOutputStream3.close();
                                    } catch (IOException e5) {
                                        C1433e.m21773b(e5.toString());
                                    }
                                }
                                throw th;
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e6) {
                                C1433e.m21773b(e6.toString());
                            }
                        }
                        c1422b.f6541b = System.currentTimeMillis() - currentTimeMillis;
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
                            C1433e.m21773b(e8.toString());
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
                            C1433e.m21773b(e.toString());
                            if (dataInputStream2 != null) {
                                dataInputStream2.close();
                                dataInputStream2 = dataInputStream2;
                            }
                            if (byteArrayOutputStream.size() > 0) {
                            }
                            return c1422b;
                        } catch (Throwable th4) {
                            th = th4;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e10) {
                                    C1433e.m21773b(e10.toString());
                                }
                            }
                            throw th;
                        }
                        if (byteArrayOutputStream.size() > 0) {
                            int m21815e = C1421a.m21815e(byteArrayOutputStream.toByteArray());
                            f6543a = m21815e;
                            c1422b.f6540a = m21815e;
                            c1422b.f6542c = C1421a.f6538b;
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
        return c1422b;
    }

    /* renamed from: b */
    public static C1422b m21812b(C1418a c1418a, String str, byte[] bArr) {
        StringBuilder sb;
        String str2;
        String str3 = c1418a.f6522d;
        if (c1418a.f6528j.booleanValue()) {
            sb = new StringBuilder();
            str2 = DefaultWebClient.HTTP_SCHEME;
        } else {
            sb = new StringBuilder();
            str2 = DefaultWebClient.HTTPS_SCHEME;
        }
        sb.append(str2);
        sb.append(str);
        sb.append("/upload");
        return m21813a(c1418a, str3, sb.toString(), bArr);
    }
}
