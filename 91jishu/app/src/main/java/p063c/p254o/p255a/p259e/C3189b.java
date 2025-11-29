package p063c.p254o.p255a.p259e;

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
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p255a.p260f.C3199d;
import p063c.p254o.p255a.p260f.C3205h;
import p063c.p254o.p261b.p262a.p263a.C3207b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.o.a.e.b */
/* loaded from: classes.dex */
public class C3189b {

    /* renamed from: a */
    private static C3193f f13218a = null;

    /* renamed from: b */
    private static C3191d f13219b = null;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0207  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3188a m14868a(String str, String str2, boolean z) {
        DataOutputStream dataOutputStream;
        Throwable th;
        DataInputStream dataInputStream;
        C3188a c3188a = new C3188a();
        if (TextUtils.isEmpty(str)) {
            return c3188a;
        }
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost())) {
                return c3188a;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (f13218a == null) {
                    f13218a = new C3193f(url.getHost());
                }
                if (f13219b == null) {
                    f13219b = new C3191d(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f13218a);
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f13219b);
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        httpURLConnection.setRequestMethod("POST");
                    } catch (ProtocolException e) {
                        C3205h.m14822d("", e, new Object[0]);
                        return c3188a;
                    }
                } else {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                    } catch (ProtocolException e2) {
                        C3205h.m14822d("", e2, new Object[0]);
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
                String packageName = C3178b.m14888b().m14884f().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    try {
                        httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                        sb.append(packageName);
                    } catch (Exception unused) {
                    }
                }
                httpURLConnection.setRequestProperty("x-audid-sdk", "2.5.1");
                sb.append("2.5.1");
                String m14887c = C3178b.m14888b().m14887c();
                httpURLConnection.setRequestProperty("x-audid-timestamp", m14887c);
                C3205h.m14821e("", "timestamp:" + m14887c);
                sb.append(m14887c);
                sb.append(str2);
                httpURLConnection.setRequestProperty("signature", C3207b.m14805f(C3199d.m14835e(sb.toString()).getBytes(), 2));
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
                                C3205h.m14821e("", th);
                                c3188a.f13217e = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        C3205h.m14821e("", e3);
                                    }
                                }
                                return c3188a;
                            } catch (Throwable th3) {
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e4) {
                                        C3205h.m14821e("", e4);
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
                            C3205h.m14821e("", e5);
                        }
                    }
                    try {
                        c3188a.f13213a = httpURLConnection.getResponseCode();
                        c3188a.f13215c = httpURLConnection.getHeaderField("signature");
                    } catch (Exception e6) {
                        C3205h.m14821e("", e6);
                    }
                    try {
                        c3188a.f13214b = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                        C3205h.m14821e("", "repsonse.timestamp:" + c3188a.f13214b);
                        long m14889a = C3178b.m14888b().m14889a();
                        long j = c3188a.f13214b;
                        if (j > 0 && (j > m14889a + 1800000 || j < m14889a - 1800000)) {
                            C3178b.m14888b().m14886d(c3188a.f13214b);
                        }
                    } catch (Exception unused2) {
                    }
                    c3188a.f13217e = System.currentTimeMillis() - currentTimeMillis;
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
                                            C3205h.m14821e("", e8);
                                        }
                                    }
                                }
                                dataInputStream.close();
                            } catch (IOException e9) {
                                e = e9;
                                dataInputStream2 = dataInputStream;
                                C3205h.m14821e("", e);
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
                                                    C3205h.m14821e("", e10);
                                                }
                                            }
                                        }
                                        dataInputStream.close();
                                        if (byteArrayOutputStream.size() > 0) {
                                        }
                                        return c3188a;
                                    } catch (Exception e11) {
                                        e = e11;
                                        dataInputStream2 = dataInputStream;
                                        C3205h.m14821e("", e);
                                        if (dataInputStream2 != null) {
                                            try {
                                                dataInputStream2.close();
                                            } catch (Exception e12) {
                                                C3205h.m14821e("", e12);
                                            }
                                        }
                                        return c3188a;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                }
                            }
                            if (byteArrayOutputStream.size() > 0) {
                                c3188a.f13216d = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e14) {
                                    C3205h.m14821e("", e14);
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
            return c3188a;
        } catch (MalformedURLException e15) {
            C3205h.m14822d("", e15, new Object[0]);
            return c3188a;
        } catch (IOException e16) {
            C3205h.m14822d("", e16, new Object[0]);
            return c3188a;
        } catch (Throwable th7) {
            C3205h.m14822d("", th7, new Object[0]);
            return c3188a;
        }
    }
}
