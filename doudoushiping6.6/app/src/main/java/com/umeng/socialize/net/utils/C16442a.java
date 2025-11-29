package com.umeng.socialize.net.utils;

import android.os.Bundle;
import com.alipay.sdk.p086g.C2773a;
import com.umeng.socialize.utils.C16502a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import master.flame.danmaku.danmaku.model.AbstractC19894d;

/* renamed from: com.umeng.socialize.net.utils.a */
/* loaded from: classes5.dex */
public class C16442a {

    /* renamed from: a */
    private static final String f51463a = "SocializeNetUtils";

    /* renamed from: a */
    public static boolean m22816a(String str) {
        return str.replaceAll("[一-龥]*[a-z]*[A-Z]*\\d*-*_*\\s*", "").length() != 0;
    }

    /* renamed from: b */
    public static boolean m22815b(String str) {
        return str.equals("5126ff896c738f2bfa000438") && !C16502a.m22597b().equals("com.umeng.soexample");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
        if (r0 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bb, code lost:
        if (r0 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c5, code lost:
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d2, code lost:
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m22814c(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.net.utils.C16442a.m22814c(java.lang.String):byte[]");
    }

    /* renamed from: d */
    public static boolean m22813d(String str) {
        return str.startsWith("http://") || str.startsWith("https://");
    }

    /* renamed from: e */
    public static Bundle m22812e(String str) {
        try {
            URL url = new URL(str);
            Bundle g = m22810g(url.getQuery());
            g.putAll(m22810g(url.getRef()));
            return g;
        } catch (MalformedURLException unused) {
            return new Bundle();
        }
    }

    /* renamed from: f */
    public static Bundle m22811f(String str) {
        try {
            return m22810g(new URI(str).getQuery());
        } catch (Exception unused) {
            return new Bundle();
        }
    }

    /* renamed from: g */
    public static Bundle m22810g(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            for (String str2 : str.split(C2773a.f5664b)) {
                String[] split = str2.split("=");
                try {
                    bundle.putString(URLDecoder.decode(split[0], "UTF-8"), URLDecoder.decode(split[1], "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return bundle;
    }

    /* renamed from: h */
    public static String m22809h(String str) {
        try {
            URLConnection openConnection = new URL(str).openConnection();
            if (openConnection == null) {
                return "";
            }
            openConnection.connect();
            InputStream inputStream = openConnection.getInputStream();
            if (inputStream == null) {
                return "";
            }
            return m22817a(inputStream);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m22817a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine + AbstractC19894d.f60851a);
                    } catch (Throwable th) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    inputStream.close();
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        inputStream.close();
        return sb.toString();
    }
}
