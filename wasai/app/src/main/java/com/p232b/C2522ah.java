package com.p232b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.p232b.C2510aa;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* compiled from: Utils.java */
/* renamed from: com.b.ah */
/* loaded from: classes.dex */
public final class C2522ah {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PublicKey m12540a() {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        CertificateFactory instance;
        try {
            instance = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(C2643di.m11789b("MIIDRzCCAi+gAwIBAgIEeuDbsDANBgkqhkiG9w0BAQsFADBTMQswCQYDVQQGEwJjbjELMAkGA1UECBMCYmoxCzAJBgNVBAcTAmJqMQ0wCwYDVQQKEwRvcGVuMQ4wDAYDVQQLEwVnYW9kZTELMAkGA1UEAxMCUWkwIBcNMTYwODAxMDE0ODMwWhgPMjA3MTA1MDUwMTQ4MzBaMFMxCzAJBgNVBAYTAmNuMQswCQYDVQQIEwJiajELMAkGA1UEBxMCYmoxDTALBgNVBAoTBG9wZW4xDjAMBgNVBAsTBWdhb2RlMQswCQYDVQQDEwJRaTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAKpL13mZm4q6AFP5csQE7130Lwq8m+HICy3rBARd9vbw5Cb1wFF96KdhC5P/aASlrPb+6MSyP1nE97p3ygKJWsgxExyvVuOvh1KUqOFuK15oY7JKTk6L4eLCbkBJZV2DLffpW0HGiRpmFG8LJR0sjNOoubSd5R/6XoBwyRglsyVHprjrK2qDRvT3Edgtfvxp4HnUzMsDD3CJRtgsaDw6ECyF7fhYKEz9I6OEEVsPlpbgzRmhSeFDL77/k1mhPve1ZyKGlPcxvSSdLSAlV0hzr5NKlujHll7BbouwDnr6l/0O44AzZ0V/ieft1iBkSLirnlm56uI/8jdh8ANrD1fW4ZUCAwEAAaMhMB8wHQYDVR0OBBYEFBzudtI5UKRvHGDV+VQRzItIj3PqMA0GCSqGSIb3DQEBCwUAA4IBAQBS2EGndgvIBnf7Ce4IhDbm7F5h4L+6TYGmT9acnQbEFY8oUoFblMDgg+cETT44jU/elwbJJVmKhj/WRQl+AdSALBAgDvxq1AcjlGg+c8H3pa2BWlrxNJP9MFLIEI5bA8m5og/Epjut50uemZ9ggoNmJeW0N/a6D8euhYJKOYngUQqDu6cwLj1Ec0ptwrNRbvRXXgzjfJMPE/ii4K/b8JZ+QN2d/bl7QEvKWBSzVueZifV659qAbMh6C9TCVstWWfV53Z3Vyt+duDNU5ed7aWao42Ppw4VHslrJW0V6BXDUhhzgXx28UWY78W7LmYGCtC8PfDId2+k4tPoTNPM6HHP5"));
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            return ((X509Certificate) instance.generateCertificate(byteArrayInputStream)).getPublicKey();
        } catch (Throwable th3) {
            th = th3;
            try {
                C2660h.m11693a(th, "DyLoader", "init");
                try {
                    m12532a(byteArrayInputStream);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                return null;
            } finally {
                try {
                    m12532a(byteArrayInputStream);
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12532a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12530a(List<C2517af> list) {
        int i = 0;
        while (i < list.size() - 1) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < list.size(); i3++) {
                C2517af afVar = list.get(i);
                C2517af afVar2 = list.get(i3);
                if (m12529b(afVar2.m12555e(), afVar.m12555e()) > 0) {
                    list.set(i, afVar2);
                    list.set(i3, afVar);
                }
            }
            i = i2;
        }
    }

    /* renamed from: a */
    private static boolean m12539a(final Context context, final C2674p pVar, C2517af afVar, C2683w wVar, final C2651dn dnVar) {
        String str = wVar.f13343b;
        String str2 = wVar.f13344c;
        final String str3 = wVar.f13345d;
        if ("errorstatus".equals(afVar.m12554f())) {
            try {
                if (!new File(C2510aa.m12581b(context, dnVar.m11754a(), dnVar.m11750b())).exists() && !TextUtils.isEmpty(C2510aa.m12591a(context, pVar, dnVar))) {
                    C2519ag.m12542b().m12545a().submit(new Runnable() { // from class: com.b.ah.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C2510aa.m12592a(context, dnVar);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
            return true;
        }
        final String a = C2510aa.m12587a(context, wVar.f13342a);
        if (!new File(a).exists()) {
            return false;
        }
        List b = pVar.m11624b(C2517af.m12562a(C2510aa.m12586a(context, str, str2), str, str2, str3), C2517af.class);
        if (b != null && b.size() > 0) {
            return true;
        }
        C2510aa.m12586a(context, str, dnVar.m11750b());
        try {
            C2519ag.m12542b().m12545a().submit(new Runnable() { // from class: com.b.ah.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C2510aa.m12590a(context, pVar, dnVar, a, str3);
                        C2510aa.m12592a(context, dnVar);
                    } catch (Throwable th) {
                        C2660h.m11693a(th, "dDownLoad", "processDownloadedFile()");
                    }
                }
            });
        } catch (Throwable unused2) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12538a(Context context, C2683w wVar, C2651dn dnVar) {
        C2674p pVar = new C2674p(context, C2514ad.m12570b());
        if (m12535a(pVar, wVar)) {
            return true;
        }
        C2517af a = C2510aa.C2512a.m12578a(pVar, wVar.f13342a);
        if (a != null) {
            return m12539a(context, pVar, a, wVar, dnVar);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12537a(Context context, boolean z) {
        if (!z) {
            if (!(C2641dh.m11803r(context) == 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12536a(C2651dn dnVar, C2683w wVar) {
        return dnVar != null && dnVar.m11754a().equals(wVar.f13343b) && dnVar.m11750b().equals(wVar.f13344c);
    }

    /* renamed from: a */
    private static boolean m12535a(C2674p pVar, C2683w wVar) {
        try {
            List<C2517af> a = C2510aa.C2512a.m12577a(pVar, wVar.f13343b, "used");
            if (a != null && a.size() > 0) {
                if (m12529b(a.get(0).m12555e(), wVar.f13345d) > 0) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "isUsed");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12534a(C2674p pVar, String str, String str2, C2651dn dnVar) {
        C2517af a = C2510aa.C2512a.m12578a(pVar, str);
        return a != null && dnVar.m11750b().equals(a.m12556d()) && m12531a(str2, a.m12561b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12533a(C2683w wVar) {
        return Build.VERSION.SDK_INT >= wVar.f13347f && Build.VERSION.SDK_INT <= wVar.f13346e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12531a(String str, String str2) {
        String a = C2647dk.m11771a(str);
        return a != null && a.equalsIgnoreCase(str2);
    }

    /* renamed from: b */
    private static int m12529b(String str, String str2) {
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
            C2660h.m11693a(e, "Utils", "compareVersion");
            return -1;
        }
    }
}
