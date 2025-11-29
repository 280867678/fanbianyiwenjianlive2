package com.pm.liquidlink.b;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.c.d;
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

/* loaded from: classes3.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private SSLSocketFactory f591b;
    private boolean c;

    private a(boolean z) {
        d.a(a.class);
        this.c = z;
    }

    public static a a(boolean z) {
        return new a(z);
    }

    private void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(5000);
    }

    private void a(HttpsURLConnection httpsURLConnection) {
        if (this.f591b == null) {
            e eVar = new e();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{eVar}, null);
            this.f591b = sSLContext.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.f591b);
    }

    public b a(String str, Map map, String str2) {
        c.a("LLink", str);
        return a(str, map, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a2 A[ADDED_TO_REGION, EDGE_INSN: B:111:0x01a2->B:90:0x01a2 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146 A[Catch: IOException -> 0x0142, TryCatch #15 {IOException -> 0x0142, blocks: (B:49:0x013e, B:52:0x0146, B:54:0x014b), top: B:99:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014b A[Catch: IOException -> 0x0142, TRY_LEAVE, TryCatch #15 {IOException -> 0x0142, blocks: (B:49:0x013e, B:52:0x0146, B:54:0x014b), top: B:99:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e A[Catch: IOException -> 0x016a, TryCatch #9 {IOException -> 0x016a, blocks: (B:64:0x0166, B:67:0x016e, B:69:0x0173), top: B:93:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173 A[Catch: IOException -> 0x016a, TRY_LEAVE, TryCatch #9 {IOException -> 0x016a, blocks: (B:64:0x0166, B:67:0x016e, B:69:0x0173), top: B:93:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187 A[Catch: IOException -> 0x0183, TryCatch #13 {IOException -> 0x0183, blocks: (B:75:0x017f, B:78:0x0187, B:80:0x018c), top: B:97:0x017f }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c A[Catch: IOException -> 0x0183, TRY_LEAVE, TryCatch #13 {IOException -> 0x0183, blocks: (B:75:0x017f, B:78:0x0187, B:80:0x018c), top: B:97:0x017f }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b a(String str, Map map, String str2, boolean z) {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Exception e;
        String str3;
        InputStream inputStream2;
        BufferedOutputStream bufferedOutputStream;
        InputStream inputStream3;
        b bVar = new b();
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        char c = 0;
        int i = 0;
        boolean z2 = false;
        String str4 = str;
        while (true) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                str4 = str4 + "?" + d.a(map);
                Object[] objArr = new Object[1];
                objArr[c] = "requestUrl and params:" + str4;
                c.a("LLink", objArr);
                httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                try {
                    a(httpURLConnection);
                    int length = str2.getBytes(Key.STRING_CHARSET_NAME).length;
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    if (z) {
                        httpURLConnection.setRequestProperty("content-type", "text/plain;charset=utf-8");
                        httpURLConnection.setRequestProperty("content-length", String.valueOf(length));
                    }
                    httpURLConnection.connect();
                    if (!TextUtils.isEmpty(str2)) {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(outputStream);
                            try {
                                bufferedOutputStream.write(str2.getBytes(Key.STRING_CHARSET_NAME));
                                bufferedOutputStream.flush();
                            } catch (EOFException unused) {
                                str3 = str4;
                                inputStream2 = null;
                                bufferedOutputStream2 = bufferedOutputStream;
                                i++;
                                try {
                                    Thread.sleep(300L);
                                } catch (InterruptedException unused2) {
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = inputStream2;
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
                                    try {
                                        bufferedOutputStream2.close();
                                    } catch (IOException unused3) {
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        str4 = str3;
                                        if (this.c) {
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
                                str4 = str3;
                                if (this.c) {
                                }
                                return bVar;
                            } catch (Exception e2) {
                                e = e2;
                                inputStream = null;
                                bufferedOutputStream2 = bufferedOutputStream;
                                try {
                                    bVar.a(c.FAIL);
                                    bVar.a(-1);
                                    bVar.b(e.toString());
                                    if (bufferedOutputStream2 != null) {
                                        try {
                                            bufferedOutputStream2.close();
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
                                    if (bufferedOutputStream2 != null) {
                                        try {
                                            bufferedOutputStream2.close();
                                        } catch (IOException unused5) {
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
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
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                                bufferedOutputStream2 = bufferedOutputStream;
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
                        } catch (EOFException unused6) {
                            str3 = str4;
                            inputStream2 = null;
                            i++;
                            Thread.sleep(300L);
                            if (bufferedOutputStream2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            str4 = str3;
                            if (this.c) {
                            }
                            return bVar;
                        } catch (Exception e3) {
                            e = e3;
                            inputStream = null;
                            bVar.a(c.FAIL);
                            bVar.a(-1);
                            bVar.b(e.toString());
                            if (bufferedOutputStream2 != null) {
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
                    } else {
                        outputStream = null;
                        bufferedOutputStream = null;
                    }
                    if (httpURLConnection.getResponseCode() == 200) {
                        inputStream3 = httpURLConnection.getInputStream();
                        bVar = b.a(d.a(inputStream3));
                    } else {
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream3 = httpURLConnection.getErrorStream();
                        String a2 = d.a(inputStream3);
                        bVar.a(c.FAIL);
                        bVar.a(-1);
                        bVar.b(responseCode + " : " + a2);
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
                    str3 = str4;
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
                str3 = str4;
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
            if (this.c || i >= 3 || z2) {
                break;
                break;
            }
            c = 0;
        }
        return bVar;
    }

    public b a(String str, Map map, Map map2) {
        c.a("LLink", str);
        b bVar = new b();
        try {
            return a(str, map, d.a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.a(c.FAIL);
            bVar.a(-1);
            bVar.b(e.toString());
            return bVar;
        }
    }
}
