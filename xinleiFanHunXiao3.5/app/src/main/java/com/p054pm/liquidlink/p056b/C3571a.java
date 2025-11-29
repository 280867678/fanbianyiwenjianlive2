package com.p054pm.liquidlink.p056b;

import android.text.TextUtils;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.tid.C1035b;
import com.p054pm.liquidlink.p057c.C3578c;
import com.p054pm.liquidlink.p057c.C3579d;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.eclipse.jetty.http.HttpMethods;

/* renamed from: com.pm.liquidlink.b.a */
/* loaded from: classes8.dex */
public class C3571a {

    /* renamed from: a */
    private C3579d f1477a = C3579d.m1260a(C3571a.class);

    /* renamed from: b */
    private SSLSocketFactory f1478b;

    /* renamed from: c */
    private boolean f1479c;

    private C3571a(boolean z) {
        this.f1479c = z;
    }

    /* renamed from: a */
    public static C3571a m1278a(boolean z) {
        return new C3571a(z);
    }

    /* renamed from: a */
    private void m1280a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            m1279a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(HttpMethods.POST);
        httpURLConnection.setConnectTimeout(5000);
    }

    /* renamed from: a */
    private void m1279a(HttpsURLConnection httpsURLConnection) {
        if (this.f1478b == null) {
            C3575e eVar = new C3575e();
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, new TrustManager[]{eVar}, null);
            this.f1478b = instance.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.f1478b);
    }

    /* renamed from: a */
    public C3572b m1283a(String str, Map map, String str2) {
        C3578c.m1264a("LLink", str);
        return m1282a(str, map, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0199 A[ADDED_TO_REGION, EDGE_INSN: B:111:0x0199->B:90:0x0199 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d A[Catch: IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:49:0x0135, B:52:0x013d, B:54:0x0142), top: B:91:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0142 A[Catch: IOException -> 0x0139, TRY_LEAVE, TryCatch #0 {IOException -> 0x0139, blocks: (B:49:0x0135, B:52:0x013d, B:54:0x0142), top: B:91:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165 A[Catch: IOException -> 0x0161, TryCatch #13 {IOException -> 0x0161, blocks: (B:64:0x015d, B:67:0x0165, B:69:0x016a), top: B:99:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016a A[Catch: IOException -> 0x0161, TRY_LEAVE, TryCatch #13 {IOException -> 0x0161, blocks: (B:64:0x015d, B:67:0x0165, B:69:0x016a), top: B:99:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017e A[Catch: IOException -> 0x017a, TryCatch #1 {IOException -> 0x017a, blocks: (B:75:0x0176, B:78:0x017e, B:80:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183 A[Catch: IOException -> 0x017a, TRY_LEAVE, TryCatch #1 {IOException -> 0x017a, blocks: (B:75:0x0176, B:78:0x017e, B:80:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3572b m1282a(String str, Map map, String str2, boolean z) {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Exception e;
        InputStream inputStream2;
        InputStream inputStream3;
        C3572b bVar = new C3572b();
        map.put(C1035b.f599f, String.valueOf(System.currentTimeMillis()));
        char c = 0;
        int i = 0;
        boolean z2 = false;
        String str3 = str;
        while (true) {
            BufferedOutputStream bufferedOutputStream = null;
            try {
                str3 = str3 + "?" + C3574d.m1265a(map);
                Object[] objArr = new Object[1];
                objArr[c] = "requestUrl and params:" + str3;
                C3578c.m1264a("LLink", objArr);
                httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                try {
                    m1280a(httpURLConnection);
                    int length = str2.getBytes("UTF-8").length;
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    if (z) {
                        httpURLConnection.setRequestProperty(AbstractC1022e.f536d, "text/plain;charset=utf-8");
                        httpURLConnection.setRequestProperty("content-length", String.valueOf(length));
                    }
                    httpURLConnection.connect();
                    if (!TextUtils.isEmpty(str2)) {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(outputStream);
                            try {
                                bufferedOutputStream.write(str2.getBytes("UTF-8"));
                                bufferedOutputStream.flush();
                            } catch (EOFException unused) {
                                str3 = str3;
                                inputStream2 = null;
                                i++;
                                try {
                                    Thread.sleep(300L);
                                } catch (InterruptedException unused2) {
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = inputStream2;
                                    if (bufferedOutputStream != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (httpURLConnection != null) {
                                    }
                                    throw th;
                                }
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException unused3) {
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        if (this.f1479c) {
                                            break;
                                        }
                                        c = 0;
                                        return bVar;
                                    }
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (httpURLConnection != null) {
                                }
                                if (this.f1479c) {
                                }
                                return bVar;
                            } catch (Exception e2) {
                                e = e2;
                                inputStream = null;
                                try {
                                    bVar.m1275a(EnumC3573c.FAIL);
                                    bVar.m1276a(-1);
                                    bVar.m1272b(e.toString());
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException unused4) {
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            return bVar;
                                        }
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                    }
                                    return bVar;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException unused5) {
                                            if (httpURLConnection != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                                if (bufferedOutputStream != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (httpURLConnection != null) {
                                }
                                throw th;
                            }
                        } catch (EOFException unused6) {
                            str3 = str3;
                            inputStream2 = null;
                            i++;
                            Thread.sleep(300L);
                            if (bufferedOutputStream != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            if (this.f1479c) {
                            }
                            return bVar;
                        } catch (Exception e3) {
                            e = e3;
                            inputStream = null;
                            bVar.m1275a(EnumC3573c.FAIL);
                            bVar.m1276a(-1);
                            bVar.m1272b(e.toString());
                            if (bufferedOutputStream != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            return bVar;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            if (bufferedOutputStream != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            throw th;
                        }
                    } else {
                        outputStream = null;
                        bufferedOutputStream = null;
                    }
                    if (httpURLConnection.getResponseCode() == 200) {
                        inputStream3 = httpURLConnection.getInputStream();
                        bVar = C3572b.m1274a(C3574d.m1266a(inputStream3));
                    } else {
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream3 = httpURLConnection.getErrorStream();
                        String a = C3574d.m1266a(inputStream3);
                        bVar.m1275a(EnumC3573c.FAIL);
                        bVar.m1276a(-1);
                        bVar.m1272b(responseCode + " : " + a);
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused7) {
                        }
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    z2 = true;
                } catch (EOFException unused8) {
                    str3 = str3;
                    inputStream2 = null;
                    outputStream = null;
                } catch (Exception e4) {
                    e = e4;
                    inputStream = null;
                    outputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = null;
                    outputStream = null;
                }
            } catch (EOFException unused9) {
                inputStream2 = null;
                httpURLConnection = null;
                outputStream = null;
            } catch (Exception e5) {
                e = e5;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
            }
            if (this.f1479c || i >= 3 || z2) {
                break;
                break;
            }
            c = 0;
        }
        return bVar;
    }

    /* renamed from: a */
    public C3572b m1281a(String str, Map map, Map map2) {
        C3578c.m1264a("LLink", str);
        C3572b bVar = new C3572b();
        try {
            return m1282a(str, map, C3574d.m1265a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.m1275a(EnumC3573c.FAIL);
            bVar.m1276a(-1);
            bVar.m1272b(e.toString());
            return bVar;
        }
    }
}
