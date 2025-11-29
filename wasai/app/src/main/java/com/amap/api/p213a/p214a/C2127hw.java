package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DexFileManager;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.a.a.hw */
/* loaded from: classes.dex */
public class C2127hw {
    /* renamed from: a */
    private static boolean m14622a(DBOperation heVar, DexDownloadItem hmVar) {
        try {
            List<DynamicPlugin> a = DexFileManager.C2122a.m14676a(heVar, hmVar.f10070b, "used");
            if (a != null && a.size() > 0) {
                if (m14618a(a.get(0).m14646e(), hmVar.f10072d) > 0) {
                    return true;
                }
            }
        } catch (Throwable th) {
            m14617a(th, "dDownLoad", "isUsed");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14625a(Context context, DexDownloadItem hmVar, SDKInfo glVar) {
        DBOperation heVar = new DBOperation(context, DynamicFileDBCreator.m14673a());
        if (m14622a(heVar, hmVar)) {
            return true;
        }
        DynamicPlugin a = DexFileManager.C2122a.m14677a(heVar, hmVar.f10069a);
        if (a != null) {
            return m14627a(context, heVar, a, hmVar, glVar);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m14627a(final Context context, final DBOperation heVar, DynamicPlugin huVar, DexDownloadItem hmVar, final SDKInfo glVar) {
        String str = hmVar.f10070b;
        String str2 = hmVar.f10071c;
        final String str3 = hmVar.f10072d;
        if ("errorstatus".equals(huVar.m14645f())) {
            m14628a(context, heVar, glVar);
            return true;
        }
        final String a = DexFileManager.m14687a(context, hmVar.f10069a);
        if (!new File(a).exists()) {
            return false;
        }
        List b = heVar.m14731b(DynamicPlugin.m14653a(DexFileManager.m14686a(context, str, str2), str, str2, str3), DynamicPlugin.class);
        if (b != null && b.size() > 0) {
            return true;
        }
        DexFileManager.m14686a(context, str, glVar.m14909b());
        try {
            LoaderFactory.m14633b().m14636a().submit(new Runnable() { // from class: com.amap.api.a.a.hw.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DexFileManager.m14691a(context, heVar, glVar, a, str3);
                        DexFileManager.m14693a(context, glVar);
                    } catch (Throwable th) {
                        C2127hw.m14617a(th, "dDownLoad", "processDownloadedFile()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: a */
    private static void m14628a(final Context context, DBOperation heVar, final SDKInfo glVar) {
        try {
            if (!new File(DexFileManager.m14681b(context, glVar.m14913a(), glVar.m14909b())).exists() && !TextUtils.isEmpty(DexFileManager.m14692a(context, heVar, glVar))) {
                LoaderFactory.m14633b().m14636a().submit(new Runnable() { // from class: com.amap.api.a.a.hw.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            DexFileManager.m14693a(context, glVar);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    static boolean m14630a(Context context) {
        return DeviceInfo.m14985r(context) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14624a(Context context, boolean z) {
        return z || m14630a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14620a(DexDownloadItem hmVar) {
        return Build.VERSION.SDK_INT >= hmVar.f10074f && Build.VERSION.SDK_INT <= hmVar.f10073e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14623a(SDKInfo glVar, DexDownloadItem hmVar) {
        return glVar != null && glVar.m14913a().equals(hmVar.f10070b) && glVar.m14909b().equals(hmVar.f10071c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14629a(Context context, SDKInfo glVar, DexDownloadItem hmVar) {
        if (hmVar.m14705e()) {
            return true;
        }
        return !C2109gm.m14876b(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PublicKey m14631a() {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        CertificateFactory instance;
        try {
            instance = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(Encrypt.m14971b("MIIDRzCCAi+gAwIBAgIEeuDbsDANBgkqhkiG9w0BAQsFADBTMQswCQYDVQQGEwJjbjELMAkGA1UECBMCYmoxCzAJBgNVBAcTAmJqMQ0wCwYDVQQKEwRvcGVuMQ4wDAYDVQQLEwVnYW9kZTELMAkGA1UEAxMCUWkwIBcNMTYwODAxMDE0ODMwWhgPMjA3MTA1MDUwMTQ4MzBaMFMxCzAJBgNVBAYTAmNuMQswCQYDVQQIEwJiajELMAkGA1UEBxMCYmoxDTALBgNVBAoTBG9wZW4xDjAMBgNVBAsTBWdhb2RlMQswCQYDVQQDEwJRaTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAKpL13mZm4q6AFP5csQE7130Lwq8m+HICy3rBARd9vbw5Cb1wFF96KdhC5P/aASlrPb+6MSyP1nE97p3ygKJWsgxExyvVuOvh1KUqOFuK15oY7JKTk6L4eLCbkBJZV2DLffpW0HGiRpmFG8LJR0sjNOoubSd5R/6XoBwyRglsyVHprjrK2qDRvT3Edgtfvxp4HnUzMsDD3CJRtgsaDw6ECyF7fhYKEz9I6OEEVsPlpbgzRmhSeFDL77/k1mhPve1ZyKGlPcxvSSdLSAlV0hzr5NKlujHll7BbouwDnr6l/0O44AzZ0V/ieft1iBkSLirnlm56uI/8jdh8ANrD1fW4ZUCAwEAAaMhMB8wHQYDVR0OBBYEFBzudtI5UKRvHGDV+VQRzItIj3PqMA0GCSqGSIb3DQEBCwUAA4IBAQBS2EGndgvIBnf7Ce4IhDbm7F5h4L+6TYGmT9acnQbEFY8oUoFblMDgg+cETT44jU/elwbJJVmKhj/WRQl+AdSALBAgDvxq1AcjlGg+c8H3pa2BWlrxNJP9MFLIEI5bA8m5og/Epjut50uemZ9ggoNmJeW0N/a6D8euhYJKOYngUQqDu6cwLj1Ec0ptwrNRbvRXXgzjfJMPE/ii4K/b8JZ+QN2d/bl7QEvKWBSzVueZifV659qAbMh6C9TCVstWWfV53Z3Vyt+duDNU5ed7aWao42Ppw4VHslrJW0V6BXDUhhzgXx28UWY78W7LmYGCtC8PfDId2+k4tPoTNPM6HHP5"));
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            return ((X509Certificate) instance.generateCertificate(byteArrayInputStream)).getPublicKey();
        } catch (Throwable th3) {
            th = th3;
            try {
                m14617a(th, "DyLoader", "init");
                try {
                    m14619a(byteArrayInputStream);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                return null;
            } finally {
                try {
                    m14619a(byteArrayInputStream);
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static int m14618a(String str, String str2) {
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
            BasicLogHandler.m14831a(e, "Utils", "compareVersion");
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14616a(List<DynamicPlugin> list) {
        int i = 0;
        while (i < list.size() - 1) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < list.size(); i3++) {
                DynamicPlugin huVar = list.get(i);
                DynamicPlugin huVar2 = list.get(i3);
                if (m14618a(huVar2.m14646e(), huVar.m14646e()) > 0) {
                    list.set(i, huVar2);
                    list.set(i3, huVar);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m14615b(String str, String str2) {
        String a = MD5.m14934a(str);
        return a != null && a.equalsIgnoreCase(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14626a(Context context, DBOperation heVar, String str, SDKInfo glVar) {
        return m14621a(heVar, str, DexFileManager.m14687a(context, str), glVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14621a(DBOperation heVar, String str, String str2, SDKInfo glVar) {
        DynamicPlugin a = DexFileManager.C2122a.m14677a(heVar, str);
        return a != null && glVar.m14909b().equals(a.m14647d()) && m14615b(str2, a.m14652b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14617a(Throwable th, String str, String str2) {
        BasicLogHandler.m14831a(th, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14619a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
