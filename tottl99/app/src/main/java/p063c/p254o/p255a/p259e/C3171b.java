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
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p255a.p260f.C3181d;
import p063c.p254o.p255a.p260f.C3187h;
import p063c.p254o.p261b.p262a.p263a.C3189b;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.o.a.e.b */
/* loaded from: classes.dex */
public class C3171b {

    /* renamed from: a */
    private static C3175f f13212a = null;

    /* renamed from: b */
    private static C3173d f13213b = null;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0207  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3170a m14912a(String str, String str2, boolean z) {
        DataOutputStream dataOutputStream;
        Throwable th;
        DataInputStream dataInputStream;
        C3170a c3170a = new C3170a();
        if (TextUtils.isEmpty(str)) {
            return c3170a;
        }
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost())) {
                return c3170a;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (f13212a == null) {
                    f13212a = new C3175f(url.getHost());
                }
                if (f13213b == null) {
                    f13213b = new C3173d(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f13212a);
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f13213b);
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        httpURLConnection.setRequestMethod("POST");
                    } catch (ProtocolException e) {
                        C3187h.m14958d("", e, new Object[0]);
                        return c3170a;
                    }
                } else {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                    } catch (ProtocolException e2) {
                        C3187h.m14958d("", e2, new Object[0]);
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
                String packageName = C3160b.m14889b().mo10644f().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    try {
                        httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                        sb.append(packageName);
                    } catch (Exception unused) {
                    }
                }
                httpURLConnection.setRequestProperty("x-audid-sdk", "2.5.1");
                sb.append("2.5.1");
                String mo10641c = C3160b.m14889b().mo10641c();
                httpURLConnection.setRequestProperty("x-audid-timestamp", mo10641c);
                C3187h.m14959e("", "timestamp:" + mo10641c);
                sb.append(mo10641c);
                sb.append(str2);
                httpURLConnection.setRequestProperty("signature", C3189b.m14975f(C3181d.m14945e(sb.toString()).getBytes(), 2));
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
                                C3187h.m14959e("", th);
                                c3170a.f13211e = System.currentTimeMillis() - currentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        C3187h.m14959e("", e3);
                                    }
                                }
                                return c3170a;
                            } catch (Throwable th3) {
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e4) {
                                        C3187h.m14959e("", e4);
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
                            C3187h.m14959e("", e5);
                        }
                    }
                    try {
                        c3170a.f13207a = httpURLConnection.getResponseCode();
                        c3170a.f13209c = httpURLConnection.getHeaderField("signature");
                    } catch (Exception e6) {
                        C3187h.m14959e("", e6);
                    }
                    try {
                        c3170a.f13208b = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                        C3187h.m14959e("", "repsonse.timestamp:" + c3170a.f13208b);
                        long mo10640a = C3160b.m14889b().mo10640a();
                        long j = c3170a.f13208b;
                        if (j > 0 && (j > mo10640a + 1800000 || j < mo10640a - 1800000)) {
                            C3160b.m14889b().mo10642d(c3170a.f13208b);
                        }
                    } catch (Exception unused2) {
                    }
                    c3170a.f13211e = System.currentTimeMillis() - currentTimeMillis;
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
                                            C3187h.m14959e("", e8);
                                        }
                                    }
                                }
                                dataInputStream.close();
                            } catch (IOException e9) {
                                e = e9;
                                dataInputStream2 = dataInputStream;
                                C3187h.m14959e("", e);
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
                                                    C3187h.m14959e("", e10);
                                                }
                                            }
                                        }
                                        dataInputStream.close();
                                        if (byteArrayOutputStream.size() > 0) {
                                        }
                                        return c3170a;
                                    } catch (Exception e11) {
                                        e = e11;
                                        dataInputStream2 = dataInputStream;
                                        C3187h.m14959e("", e);
                                        if (dataInputStream2 != null) {
                                            try {
                                                dataInputStream2.close();
                                            } catch (Exception e12) {
                                                C3187h.m14959e("", e12);
                                            }
                                        }
                                        return c3170a;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                }
                            }
                            if (byteArrayOutputStream.size() > 0) {
                                c3170a.f13210d = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e14) {
                                    C3187h.m14959e("", e14);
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
            return c3170a;
        } catch (MalformedURLException e15) {
            C3187h.m14958d("", e15, new Object[0]);
            return c3170a;
        } catch (IOException e16) {
            C3187h.m14958d("", e16, new Object[0]);
            return c3170a;
        } catch (Throwable th7) {
            C3187h.m14958d("", th7, new Object[0]);
            return c3170a;
        }
    }
}
