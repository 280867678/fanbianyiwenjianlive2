package com.fm.openinstall.c;

import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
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
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class a {
    private SSLSocketFactory a;

    public a() {
        c8.a(a.class);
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
        if (this.a == null) {
            this.a = d.a();
        }
        httpsURLConnection.setSSLSocketFactory(this.a);
    }

    public b a(String str, Map map, String str2) {
        return a(str, map, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012c A[Catch: IOException -> 0x0128, TryCatch #10 {IOException -> 0x0128, blocks: (B:53:0x0124, B:56:0x012c, B:58:0x0131), top: B:88:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131 A[Catch: IOException -> 0x0128, TRY_LEAVE, TryCatch #10 {IOException -> 0x0128, blocks: (B:53:0x0124, B:56:0x012c, B:58:0x0131), top: B:88:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0145 A[Catch: IOException -> 0x0141, TryCatch #13 {IOException -> 0x0141, blocks: (B:63:0x013d, B:66:0x0145, B:68:0x014a), top: B:92:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a A[Catch: IOException -> 0x0141, TRY_LEAVE, TryCatch #13 {IOException -> 0x0141, blocks: (B:63:0x013d, B:66:0x0145, B:68:0x014a), top: B:92:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165 A[Catch: IOException -> 0x0161, TryCatch #12 {IOException -> 0x0161, blocks: (B:75:0x015d, B:78:0x0165, B:80:0x016a), top: B:90:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016a A[Catch: IOException -> 0x0161, TRY_LEAVE, TryCatch #12 {IOException -> 0x0161, blocks: (B:75:0x015d, B:78:0x0165, B:80:0x016a), top: B:90:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        int i = 0;
        String str4 = str;
        boolean z2 = false;
        while (i < 3 && !z2) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                str4 = str4 + HttpUtils.URL_AND_PARA_SEPARATOR + d.a(map);
                httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                try {
                    a(httpURLConnection);
                    int length = str2.getBytes("UTF-8").length;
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
                                bufferedOutputStream.write(str2.getBytes("UTF-8"));
                                bufferedOutputStream.flush();
                            } catch (EOFException unused) {
                                str3 = str4;
                                inputStream2 = null;
                                bufferedOutputStream2 = bufferedOutputStream;
                                i++;
                                if (bufferedOutputStream2 != null) {
                                    try {
                                        bufferedOutputStream2.close();
                                    } catch (IOException unused2) {
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        str4 = str3;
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
                            } catch (Exception e2) {
                                e = e2;
                                inputStream = null;
                                bufferedOutputStream2 = bufferedOutputStream;
                                try {
                                    bVar.a(c.FAIL);
                                    bVar.a(-1);
                                    bVar.a(e.toString());
                                    if (bufferedOutputStream2 != null) {
                                        try {
                                            bufferedOutputStream2.close();
                                        } catch (IOException unused3) {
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
                                } catch (Throwable th) {
                                    th = th;
                                    if (bufferedOutputStream2 != null) {
                                        try {
                                            bufferedOutputStream2.close();
                                        } catch (IOException unused4) {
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
                            } catch (Throwable th2) {
                                th = th2;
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
                        } catch (EOFException unused5) {
                            str3 = str4;
                            inputStream2 = null;
                            i++;
                            if (bufferedOutputStream2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            str4 = str3;
                        } catch (Exception e3) {
                            e = e3;
                            inputStream = null;
                            bVar.a(c.FAIL);
                            bVar.a(-1);
                            bVar.a(e.toString());
                            if (bufferedOutputStream2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            return bVar;
                        } catch (Throwable th3) {
                            th = th3;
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
                        bVar = b.d(d.a(inputStream3));
                    } else {
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream3 = httpURLConnection.getErrorStream();
                        String a = d.a(inputStream3);
                        bVar.a(c.FAIL);
                        bVar.a(-1);
                        bVar.a(responseCode + " : " + a);
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused6) {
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
                } catch (EOFException unused7) {
                    str3 = str4;
                    inputStream2 = null;
                    outputStream = null;
                } catch (Exception e4) {
                    e = e4;
                    inputStream = null;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    outputStream = null;
                }
            } catch (EOFException unused8) {
                str3 = str4;
                inputStream2 = null;
                httpURLConnection = null;
                outputStream = null;
            } catch (Exception e5) {
                e = e5;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
            }
        }
        return bVar;
    }

    public b a(String str, Map map, Map map2) {
        b bVar = new b();
        try {
            return a(str, map, d.a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.a(c.FAIL);
            bVar.a(-1);
            bVar.a(e.toString());
            return bVar;
        }
    }
}
