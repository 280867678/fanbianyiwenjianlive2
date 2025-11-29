package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: com.amap.api.a.a.ie */
/* loaded from: classes.dex */
public final class RSAUtil {

    /* renamed from: a */
    private static PublicKey f10162a;

    /* renamed from: a */
    public static boolean m14564a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return m14565a(new File(str));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m14565a(File file) {
        Throwable th;
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            if (f10162a == null) {
                f10162a = m14567a();
            }
            jarFile = new JarFile(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Enumeration<JarEntry> entries = jarFile.entries();
            if (entries == null) {
                try {
                    jarFile.close();
                } catch (Throwable unused) {
                }
                return false;
            }
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                if (nextElement.getName() != null && nextElement.getName().endsWith("so")) {
                    m14563a(jarFile, nextElement);
                    Certificate[] certificates = nextElement.getCertificates();
                    if (certificates == null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused2) {
                        }
                        return false;
                    } else if (!m14562a(certificates)) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused3) {
                        }
                        return false;
                    }
                }
            }
            try {
                jarFile.close();
                return true;
            } catch (Throwable unused4) {
                return true;
            }
        } catch (Throwable th3) {
            th = th3;
            jarFile2 = jarFile;
            try {
                BasicLogHandler.m14831a(th, "DyLoader", "verify");
                if (jarFile2 != null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused5) {
                    }
                }
                return false;
            } catch (Throwable th4) {
                if (jarFile2 != null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused6) {
                    }
                }
                throw th4;
            }
        }
    }

    /* renamed from: a */
    private static PublicKey m14567a() {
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
                BasicLogHandler.m14831a(th, "SoLoader", "init");
                try {
                    m14566a(byteArrayInputStream);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                return null;
            } finally {
                try {
                    m14566a(byteArrayInputStream);
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private static void m14566a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m14563a(JarFile jarFile, JarEntry jarEntry) throws IOException {
        InputStream inputStream = null;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            do {
            } while (inputStream.read(new byte[8192]) > 0);
        } catch (Throwable th) {
            try {
                BasicLogHandler.m14831a(th, "DyLoader", "loadJa");
            } finally {
                m14566a(inputStream);
            }
        }
    }

    /* renamed from: a */
    private static boolean m14562a(Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(f10162a);
            return true;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "DyLoader", "check");
            return false;
        }
    }
}
