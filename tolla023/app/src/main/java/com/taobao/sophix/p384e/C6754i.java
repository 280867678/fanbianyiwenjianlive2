package com.taobao.sophix.p384e;

import android.app.Application;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.sophix.p375b.C6729b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.zip.ZipFile;

/* renamed from: com.taobao.sophix.e.i */
/* loaded from: classes.dex */
public class C6754i {
    /* renamed from: a */
    private static PublicKey m4733a() {
        try {
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(C6729b.f26429b.getPackageManager().getPackageInfo(C6729b.f26429b.getBaseContext().getPackageName(), 64).signatures[0].toByteArray()))).getPublicKey();
        } catch (PackageManager.NameNotFoundException | CertificateException e) {
            Log.e("SecurityUtils", "getPublicKey", e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m4731a(File file, String str) {
        Application application = C6729b.f26429b;
        C6755j.m4720b(application, file.getName() + "-md5", str);
    }

    /* renamed from: a */
    private static void m4729a(JarFile jarFile, JarEntry jarEntry) {
        InputStream inputStream;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            try {
                do {
                } while (inputStream.read(new byte[8192]) > 0);
                C6747c.m4764a(inputStream);
            } catch (Throwable th) {
                th = th;
                C6747c.m4764a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: a */
    public static boolean m4732a(File file) {
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            try {
                jarFile = new JarFile(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            Manifest manifest = jarFile.getManifest();
            if (manifest != null && manifest.getEntries() != null) {
                Enumeration<JarEntry> entries = jarFile.entries();
                while (entries.hasMoreElements()) {
                    JarEntry nextElement = entries.nextElement();
                    if (!nextElement.isDirectory()) {
                        String name = nextElement.getName();
                        if (!name.startsWith("META-INF") && (!name.endsWith(".dex") || name.equals("classes.dex"))) {
                            JarEntry jarEntry = jarFile.getJarEntry(name);
                            if (jarEntry == null) {
                                C6749e.m4744b("SecurityUtils", "verifyPatchLegal", "jarEntry not exist in patch", name);
                                C6747c.m4758a((ZipFile) jarFile);
                                return false;
                            }
                            m4729a(jarFile, jarEntry);
                            Certificate[] certificates = jarEntry.getCertificates();
                            if (certificates == null) {
                                C6749e.m4744b("SecurityUtils", "verifyPatchLegal", "no certs in META-INF", name);
                                C6747c.m4758a((ZipFile) jarFile);
                                return false;
                            } else if (!m4730a(file, certificates)) {
                                C6749e.m4744b("SecurityUtils", "verifyPatchLegal", "certs no match in META-INF", name);
                                C6747c.m4758a((ZipFile) jarFile);
                                return false;
                            }
                        }
                    }
                }
                C6747c.m4758a((ZipFile) jarFile);
                return true;
            }
            C6749e.m4744b("SecurityUtils", "verifyPatchLegal", "no META-INF");
            C6747c.m4758a((ZipFile) jarFile);
            return false;
        } catch (IOException e2) {
            e = e2;
            jarFile2 = jarFile;
            C6749e.m4745b("SecurityUtils", "verifyPatchLegal", e, new Object[0]);
            C6747c.m4758a((ZipFile) jarFile2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            jarFile2 = jarFile;
            C6747c.m4758a((ZipFile) jarFile2);
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m4730a(File file, Certificate[] certificateArr) {
        PublicKey m4733a = m4733a();
        if (certificateArr.length > 0) {
            for (int length = certificateArr.length - 1; length >= 0; length--) {
                try {
                    certificateArr[length].verify(m4733a);
                    return true;
                } catch (Exception e) {
                    C6749e.m4745b("SecurityUtils", file.getAbsolutePath(), e, new Object[0]);
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m4728b(File file) {
        String m4740a = C6751f.m4740a(file);
        Application application = C6729b.f26429b;
        StringBuilder sb = new StringBuilder();
        sb.append(file.getName());
        sb.append("-md5");
        return m4740a != null && TextUtils.equals(m4740a, C6755j.m4723a(application, sb.toString(), (String) null));
    }

    /* renamed from: c */
    public static void m4727c(File file) {
        Application application = C6729b.f26429b;
        C6755j.m4720b(application, file.getName() + "-md5", C6751f.m4740a(file));
    }
}
