package com.pm.liquidlink.p088b;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.pm.liquidlink.p089c.C2718c;
import com.pm.liquidlink.p089c.C2719d;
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

/* renamed from: com.pm.liquidlink.b.a */
public class C2711a {

    /* renamed from: b */
    private SSLSocketFactory f1788b;

    /* renamed from: c */
    private boolean f1789c;

    private C2711a(boolean z) {
        C2719d.m2095a(C2711a.class);
        this.f1789c = z;
    }

    /* renamed from: a */
    public static C2711a m2072a(boolean z) {
        return new C2711a(z);
    }

    /* renamed from: a */
    private void m2073a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            m2074a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(5000);
    }

    /* renamed from: a */
    private void m2074a(HttpsURLConnection httpsURLConnection) {
        if (this.f1788b == null) {
            C2715e eVar = new C2715e();
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, new TrustManager[]{eVar}, null);
            this.f1788b = instance.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.f1788b);
    }

    /* renamed from: a */
    public C2712b mo39763a(String str, Map map, String str2) {
        C2718c.m2091a("LLink", str);
        return mo39764a(str, map, str2, true);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0092 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v12, resolved type: java.io.BufferedOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x013e A[SYNTHETIC, Splitter:B:57:0x013e] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0146 A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x014b A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0166 A[SYNTHETIC, Splitter:B:76:0x0166] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x016e A[Catch:{ IOException -> 0x016a }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0173 A[Catch:{ IOException -> 0x016a }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x017f A[SYNTHETIC, Splitter:B:89:0x017f] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0187 A[Catch:{ IOException -> 0x0183 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x018c A[Catch:{ IOException -> 0x0183 }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0191  */
    /* renamed from: a */
    public C2712b mo39764a(String str, Map map, String str2, boolean z) {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th;
        HttpURLConnection httpURLConnection2;
        String str3;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection3;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        InputStream inputStream3;
        C2712b bVar = new C2712b();
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        char c = 0;
        C2712b bVar2 = bVar;
        int i = 0;
        boolean z2 = false;
        String str4 = str;
        while (true) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                str4 = str4 + "?" + C2714d.m2090a(map);
                Object[] objArr = new Object[1];
                String str5 = "requestUrl and params:" + str4;
                objArr[c] = str5;
                C2718c.m2091a("LLink", objArr);
                HttpURLConnection httpURLConnection4 = (HttpURLConnection) new URL(str4).openConnection();
                try {
                    m2073a(httpURLConnection4);
                    int length = str2.getBytes(Key.STRING_CHARSET_NAME).length;
                    httpURLConnection4.setFixedLengthStreamingMode(length);
                    BufferedOutputStream bufferedOutputStream3 = str5;
                    if (z) {
                        httpURLConnection4.setRequestProperty("content-type", "text/plain;charset=utf-8");
                        String str6 = "content-length";
                        httpURLConnection4.setRequestProperty(str6, String.valueOf(length));
                        bufferedOutputStream3 = str6;
                    }
                    httpURLConnection4.connect();
                    if (!TextUtils.isEmpty(str2)) {
                        outputStream = httpURLConnection4.getOutputStream();
                        try {
                            bufferedOutputStream3 = new BufferedOutputStream(outputStream);
                            try {
                                bufferedOutputStream3.write(str2.getBytes(Key.STRING_CHARSET_NAME));
                                bufferedOutputStream3.flush();
                                bufferedOutputStream = bufferedOutputStream3;
                            } catch (EOFException unused) {
                                str3 = str4;
                                inputStream2 = null;
                                bufferedOutputStream2 = bufferedOutputStream3;
                                httpURLConnection2 = httpURLConnection4;
                                i++;
                                try {
                                    Thread.sleep(300);
                                } catch (InterruptedException unused2) {
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = inputStream2;
                                    httpURLConnection = httpURLConnection2;
                                    if (bufferedOutputStream2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (httpURLConnection != null) {
                                    }
                                    throw th;
                                }
                                if (bufferedOutputStream2 != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                str4 = str3;
                                c = 0;
                            } catch (Exception e2) {
                                e = e2;
                                inputStream = null;
                                bufferedOutputStream2 = bufferedOutputStream3;
                                httpURLConnection3 = httpURLConnection4;
                                try {
                                    bVar2.mo39768a(EnumC2713c.FAIL);
                                    bVar2.mo39767a(-1);
                                    bVar2.mo39770b(e.toString());
                                    if (bufferedOutputStream2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (httpURLConnection3 != null) {
                                    }
                                    return bVar2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    httpURLConnection = httpURLConnection3;
                                    if (bufferedOutputStream2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (httpURLConnection != null) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                                bufferedOutputStream2 = bufferedOutputStream3;
                                httpURLConnection = httpURLConnection4;
                                if (bufferedOutputStream2 != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (httpURLConnection != null) {
                                }
                                throw th;
                            }
                        } catch (EOFException unused3) {
                            str3 = str4;
                            inputStream2 = null;
                            httpURLConnection2 = httpURLConnection4;
                            i++;
                            Thread.sleep(300);
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (IOException unused4) {
                                    if (httpURLConnection2 != null) {
                                    }
                                    str4 = str3;
                                    c = 0;
                                }
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            str4 = str3;
                            c = 0;
                        } catch (Exception e3) {
                            e = e3;
                            inputStream = null;
                            httpURLConnection3 = httpURLConnection4;
                            bVar2.mo39768a(EnumC2713c.FAIL);
                            bVar2.mo39767a(-1);
                            bVar2.mo39770b(e.toString());
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (IOException unused5) {
                                    if (httpURLConnection3 != null) {
                                    }
                                    return bVar2;
                                }
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                            return bVar2;
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                            httpURLConnection = httpURLConnection4;
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (IOException unused6) {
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
                    } else {
                        outputStream = null;
                        bufferedOutputStream = null;
                    }
                    if (httpURLConnection4.getResponseCode() == 200) {
                        inputStream3 = httpURLConnection4.getInputStream();
                        bVar2 = C2712b.m2078a(C2714d.m2089a(inputStream3));
                    } else {
                        int responseCode = httpURLConnection4.getResponseCode();
                        inputStream3 = httpURLConnection4.getErrorStream();
                        String a = C2714d.m2089a(inputStream3);
                        bVar2.mo39768a(EnumC2713c.FAIL);
                        bVar2.mo39767a(-1);
                        bVar2.mo39770b(responseCode + " : " + a);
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
                    if (httpURLConnection4 != null) {
                        httpURLConnection4.disconnect();
                    }
                    z2 = true;
                } catch (EOFException unused8) {
                    str3 = str4;
                    inputStream2 = null;
                    outputStream = null;
                    httpURLConnection2 = httpURLConnection4;
                    i++;
                    Thread.sleep(300);
                    if (bufferedOutputStream2 != null) {
                    }
                    if (outputStream != null) {
                    }
                    if (inputStream2 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    str4 = str3;
                    c = 0;
                } catch (Exception e4) {
                    e = e4;
                    inputStream = null;
                    outputStream = null;
                    httpURLConnection3 = httpURLConnection4;
                    bVar2.mo39768a(EnumC2713c.FAIL);
                    bVar2.mo39767a(-1);
                    bVar2.mo39770b(e.toString());
                    if (bufferedOutputStream2 != null) {
                    }
                    if (outputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnection3 != null) {
                    }
                    return bVar2;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                    outputStream = null;
                    httpURLConnection = httpURLConnection4;
                    if (bufferedOutputStream2 != null) {
                    }
                    if (outputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (EOFException unused9) {
                str3 = str4;
                inputStream2 = null;
                httpURLConnection2 = null;
                outputStream = null;
                i++;
                Thread.sleep(300);
                if (bufferedOutputStream2 != null) {
                }
                if (outputStream != null) {
                }
                if (inputStream2 != null) {
                }
                if (httpURLConnection2 != null) {
                }
                str4 = str3;
                c = 0;
            } catch (Exception e5) {
                e = e5;
                inputStream = null;
                httpURLConnection3 = null;
                outputStream = null;
                bVar2.mo39768a(EnumC2713c.FAIL);
                bVar2.mo39767a(-1);
                bVar2.mo39770b(e.toString());
                if (bufferedOutputStream2 != null) {
                }
                if (outputStream != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection3 != null) {
                }
                return bVar2;
            } catch (Throwable th7) {
                th = th7;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
                if (bufferedOutputStream2 != null) {
                }
                if (outputStream != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            if (!this.f1789c || i >= 3 || z2) {
                break;
            }
            c = 0;
        }
        return bVar2;
    }

    /* renamed from: a */
    public C2712b mo39765a(String str, Map map, Map map2) {
        C2718c.m2091a("LLink", str);
        C2712b bVar = new C2712b();
        try {
            return mo39764a(str, map, C2714d.m2090a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.mo39768a(EnumC2713c.FAIL);
            bVar.mo39767a(-1);
            bVar.mo39770b(e.toString());
            return bVar;
        }
    }
}
