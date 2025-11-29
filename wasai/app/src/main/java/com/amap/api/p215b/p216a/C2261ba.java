package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.p215b.p216a.C2249au;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.b.a.ba */
/* loaded from: classes.dex */
public class C2261ba {
    /* renamed from: a */
    private static boolean m13500a(C2236aj ajVar, C2244aq aqVar) {
        try {
            List<C2256ay> a = C2249au.C2251a.m13553a(ajVar, aqVar.f11026b, "used");
            if (a != null && a.size() > 0) {
                if (m13495a(a.get(0).m13523e(), aqVar.f11028d) > 0) {
                    return true;
                }
            }
        } catch (Throwable th) {
            m13494a(th, "dDownLoad", "isUsed");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13503a(Context context, C2244aq aqVar, C2366r rVar) {
        C2236aj ajVar = new C2236aj(context, C2253aw.m13546c());
        if (m13500a(ajVar, aqVar)) {
            return true;
        }
        C2256ay a = C2249au.C2251a.m13554a(ajVar, aqVar.f11025a);
        if (a != null) {
            return m13506a(context, ajVar, a, aqVar, rVar);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m13506a(final Context context, final C2236aj ajVar, C2256ay ayVar, C2244aq aqVar, final C2366r rVar) {
        String str = aqVar.f11026b;
        String str2 = aqVar.f11027c;
        final String str3 = aqVar.f11028d;
        if ("errorstatus".equals(ayVar.m13522f())) {
            m13505a(context, ajVar, rVar);
            return true;
        }
        final String a = C2249au.m13564a(context, aqVar.f11025a);
        if (!new File(a).exists()) {
            return false;
        }
        List b = ajVar.m13606b(C2256ay.m13530a(C2249au.m13563a(context, str, str2), str, str2, str3), C2256ay.class);
        if (b != null && b.size() > 0) {
            return true;
        }
        C2249au.m13563a(context, str, rVar.m13112b());
        try {
            C2258az.m13510b().m13513a().submit(new Runnable() { // from class: com.amap.api.b.a.ba.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C2249au.m13569a(context, ajVar, rVar, a, str3);
                        C2249au.m13567a(context, rVar);
                    } catch (Throwable th) {
                        C2261ba.m13494a(th, "dDownLoad", "processDownloadedFile()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: a */
    private static void m13505a(final Context context, C2236aj ajVar, final C2366r rVar) {
        try {
            if (!new File(C2249au.m13558b(context, rVar.m13116a(), rVar.m13112b())).exists() && !TextUtils.isEmpty(C2249au.m13570a(context, ajVar, rVar))) {
                C2258az.m13510b().m13513a().submit(new Runnable() { // from class: com.amap.api.b.a.ba.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C2249au.m13567a(context, rVar);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    static boolean m13507a(Context context) {
        return C2357m.m13169r(context) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13501a(Context context, boolean z) {
        return z || m13507a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13498a(C2244aq aqVar) {
        return Build.VERSION.SDK_INT >= aqVar.f11030f && Build.VERSION.SDK_INT <= aqVar.f11029e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13497a(C2366r rVar, C2244aq aqVar) {
        return rVar != null && rVar.m13116a().equals(aqVar.f11026b) && rVar.m13112b().equals(aqVar.f11027c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13502a(Context context, C2366r rVar, C2244aq aqVar) {
        if (aqVar.m13582e()) {
            return true;
        }
        return !C2369s.m13079b(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PublicKey m13508a() {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        CertificateFactory instance;
        try {
            instance = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(C2359n.m13155b("MIIDRzCCAi+gAwIBAgIEeuDbsDANBgkqhkiG9w0BAQsFADBTMQswCQYDVQQGEwJjbjELMAkGA1UECBMCYmoxCzAJBgNVBAcTAmJqMQ0wCwYDVQQKEwRvcGVuMQ4wDAYDVQQLEwVnYW9kZTELMAkGA1UEAxMCUWkwIBcNMTYwODAxMDE0ODMwWhgPMjA3MTA1MDUwMTQ4MzBaMFMxCzAJBgNVBAYTAmNuMQswCQYDVQQIEwJiajELMAkGA1UEBxMCYmoxDTALBgNVBAoTBG9wZW4xDjAMBgNVBAsTBWdhb2RlMQswCQYDVQQDEwJRaTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAKpL13mZm4q6AFP5csQE7130Lwq8m+HICy3rBARd9vbw5Cb1wFF96KdhC5P/aASlrPb+6MSyP1nE97p3ygKJWsgxExyvVuOvh1KUqOFuK15oY7JKTk6L4eLCbkBJZV2DLffpW0HGiRpmFG8LJR0sjNOoubSd5R/6XoBwyRglsyVHprjrK2qDRvT3Edgtfvxp4HnUzMsDD3CJRtgsaDw6ECyF7fhYKEz9I6OEEVsPlpbgzRmhSeFDL77/k1mhPve1ZyKGlPcxvSSdLSAlV0hzr5NKlujHll7BbouwDnr6l/0O44AzZ0V/ieft1iBkSLirnlm56uI/8jdh8ANrD1fW4ZUCAwEAAaMhMB8wHQYDVR0OBBYEFBzudtI5UKRvHGDV+VQRzItIj3PqMA0GCSqGSIb3DQEBCwUAA4IBAQBS2EGndgvIBnf7Ce4IhDbm7F5h4L+6TYGmT9acnQbEFY8oUoFblMDgg+cETT44jU/elwbJJVmKhj/WRQl+AdSALBAgDvxq1AcjlGg+c8H3pa2BWlrxNJP9MFLIEI5bA8m5og/Epjut50uemZ9ggoNmJeW0N/a6D8euhYJKOYngUQqDu6cwLj1Ec0ptwrNRbvRXXgzjfJMPE/ii4K/b8JZ+QN2d/bl7QEvKWBSzVueZifV659qAbMh6C9TCVstWWfV53Z3Vyt+duDNU5ed7aWao42Ppw4VHslrJW0V6BXDUhhzgXx28UWY78W7LmYGCtC8PfDId2+k4tPoTNPM6HHP5"));
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            return ((X509Certificate) instance.generateCertificate(byteArrayInputStream)).getPublicKey();
        } catch (Throwable th3) {
            th = th3;
            try {
                m13494a(th, "DyLoader", "init");
                try {
                    m13496a(byteArrayInputStream);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                return null;
            } finally {
                try {
                    m13496a(byteArrayInputStream);
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static int m13495a(String str, String str2) {
        try {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int min = Math.min(split.length, split2.length);
            int i = 0;
            for (int i2 = 0; i2 < min; i2++) {
                i = split[i2].length() - split2[i2].length();
                if (!(i == 0 && (i = split[i2].compareTo(split2[i2])) == 0)) {
                    break;
                }
            }
            return i != 0 ? i : split.length - split2.length;
        } catch (Exception e) {
            C2222ab.m13687a(e, "Utils", "compareVersion");
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13493a(List<C2256ay> list) {
        int i = 0;
        while (i < list.size() - 1) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < list.size(); i3++) {
                C2256ay ayVar = list.get(i);
                C2256ay ayVar2 = list.get(i3);
                if (m13495a(ayVar2.m13523e(), ayVar.m13523e()) > 0) {
                    list.set(i, ayVar2);
                    list.set(i3, ayVar);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m13492b(String str, String str2) {
        String a = C2364p.m13133a(str);
        return a != null && a.equalsIgnoreCase(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13504a(Context context, C2236aj ajVar, String str, C2366r rVar) {
        return m13499a(ajVar, str, C2249au.m13564a(context, str), rVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13499a(C2236aj ajVar, String str, String str2, C2366r rVar) {
        C2256ay a = C2249au.C2251a.m13554a(ajVar, str);
        return a != null && rVar.m13112b().equals(a.m13524d()) && m13492b(str2, a.m13529b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13494a(Throwable th, String str, String str2) {
        C2222ab.m13687a(th, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13496a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
