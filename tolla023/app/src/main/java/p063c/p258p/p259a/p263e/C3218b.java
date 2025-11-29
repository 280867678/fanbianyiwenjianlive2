package p063c.p258p.p259a.p263e;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p259a.p264f.C3228d;
import p063c.p258p.p259a.p264f.C3234h;
import p063c.p258p.p265b.p266a.p267a.C3236b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.p.a.e.b */
/* loaded from: classes.dex */
public class C3218b {

    /* renamed from: a */
    private static C3222f f13273a = null;

    /* renamed from: b */
    private static C3220d f13274b = null;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0207  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3217a m15855a(String str, String str2, boolean z) {
        DataOutputStream dataOutputStream;
        Throwable th;
        DataInputStream dataInputStream;
        C3217a c3217a = new C3217a();
        if (TextUtils.isEmpty(str)) {
            return c3217a;
        }
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost())) {
                return c3217a;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (f13273a == null) {
                    f13273a = new C3222f(url.getHost());
                }
                if (f13274b == null) {
                    f13274b = new C3220d(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f13273a);
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f13274b);
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        httpURLConnection.setRequestMethod("POST");
                    } catch (ProtocolException e) {
                        C3234h.m15809d("", e, new Object[0]);
                        return c3217a;
                    }
                } else {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                    } catch (ProtocolException e2) {
                        C3234h.m15809d("", e2, new Object[0]);
                    }
                }
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                StringBuilder sb = new StringBuilder();
                httpURLConnection.setRequestProperty("x-audid-appkey", "");
                String packageName = C3207b.m15875b().m15871f().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    try {
                        httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                        sb.append(packageName);
                    } catch (Exception unused) {
                    }
                }
                httpURLConnection.setRequestProperty("x-audid-sdk", "2.5.1");
                sb.append("2.5.1");
                String m15874c = C3207b.m15875b().m15874c();
                httpURLConnection.setRequestProperty("x-audid-timestamp", m15874c);
                C3234h.m15808e("", "timestamp:" + m15874c);
                sb.append(m15874c);
                sb.append(str2);
                httpURLConnection.setRequestProperty("signature", C3236b.m15792f(C3228d.m15822e(sb.toString()).getBytes(), 2));
                long currentTimeMillis = System.currentTimeMillis();
                DataOutputStream dataOutputStream2 = null;
                r6 = null;
                DataInputStream dataInputStream2 = null;
                try {
                    httpURLConnection.connect();
                    if (str2 == null || str2.length() <= 0) {
                        dataOutputStream = null;
                    } else {
                        dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        try {
                            dataOutputStream.writeBytes(str2);
                            dataOutputStream.flush();
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream2 = dataOutputStream;
                            try {
                                C3234h.m15808e("", th);
                                c3217a.f13272e = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        C3234h.m15808e("", e3);
                                    }
                                }
                                return c3217a;
                            } catch (Throwable th3) {
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e4) {
                                        C3234h.m15808e("", e4);
                                    }
                                }
                                throw th3;
                            }
                        }
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e5) {
                            C3234h.m15808e("", e5);
                        }
                    }
                    try {
                        c3217a.f13268a = httpURLConnection.getResponseCode();
                        c3217a.f13270c = httpURLConnection.getHeaderField("signature");
                    } catch (Exception e6) {
                        C3234h.m15808e("", e6);
                    }
                    try {
                        c3217a.f13269b = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                        C3234h.m15808e("", "repsonse.timestamp:" + c3217a.f13269b);
                        long m15876a = C3207b.m15875b().m15876a();
                        long j = c3217a.f13269b;
                        if (j > 0 && (j > m15876a + 1800000 || j < m15876a - 1800000)) {
                            C3207b.m15875b().m15873d(c3217a.f13269b);
                        }
                    } catch (Exception unused2) {
                    }
                    c3217a.f13272e = System.currentTimeMillis() - currentTimeMillis;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                        } catch (IOException e7) {
                            e = e7;
                        }
                        try {
                            try {
                                byte[] bArr = new byte[IjkMediaMeta.FF_PROFILE_H264_INTRA];
                                while (true) {
                                    int read = dataInputStream.read(bArr, 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
                                    if (read != -1) {
                                        byteArrayOutputStream.write(bArr, 0, read);
                                    } else {
                                        try {
                                            break;
                                        } catch (Exception e8) {
                                            C3234h.m15808e("", e8);
                                        }
                                    }
                                }
                                dataInputStream.close();
                            } catch (IOException e9) {
                                e = e9;
                                dataInputStream2 = dataInputStream;
                                C3234h.m15808e("", e);
                                try {
                                    dataInputStream = new DataInputStream(httpURLConnection.getErrorStream());
                                    try {
                                        byte[] bArr2 = new byte[IjkMediaMeta.FF_PROFILE_H264_INTRA];
                                        while (true) {
                                            int read2 = dataInputStream.read(bArr2, 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
                                            if (read2 != -1) {
                                                byteArrayOutputStream.write(bArr2, 0, read2);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e10) {
                                                    C3234h.m15808e("", e10);
                                                }
                                            }
                                        }
                                        dataInputStream.close();
                                        if (byteArrayOutputStream.size() > 0) {
                                        }
                                        return c3217a;
                                    } catch (Exception e11) {
                                        e = e11;
                                        dataInputStream2 = dataInputStream;
                                        C3234h.m15808e("", e);
                                        if (dataInputStream2 != null) {
                                            try {
                                                dataInputStream2.close();
                                            } catch (Exception e12) {
                                                C3234h.m15808e("", e12);
                                            }
                                        }
                                        return c3217a;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                }
                            }
                            if (byteArrayOutputStream.size() > 0) {
                                c3217a.f13271d = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e14) {
                                    C3234h.m15808e("", e14);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (dataInputStream2 != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            return c3217a;
        } catch (MalformedURLException e15) {
            C3234h.m15809d("", e15, new Object[0]);
            return c3217a;
        } catch (IOException e16) {
            C3234h.m15809d("", e16, new Object[0]);
            return c3217a;
        } catch (Throwable th7) {
            C3234h.m15809d("", th7, new Object[0]);
            return c3217a;
        }
    }
}
