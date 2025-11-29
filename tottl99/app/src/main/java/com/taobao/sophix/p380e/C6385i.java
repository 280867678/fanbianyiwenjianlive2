package com.taobao.sophix.p380e;

import android.app.Application;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.sophix.p371b.C6360b;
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
public class C6385i {
    /* renamed from: a */
    private static PublicKey m27500a() {
        try {
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(C6360b.f23514b.getPackageManager().getPackageInfo(C6360b.f23514b.getBaseContext().getPackageName(), 64).signatures[0].toByteArray()))).getPublicKey();
        } catch (PackageManager.NameNotFoundException | CertificateException e) {
            Log.e("SecurityUtils", "getPublicKey", e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m27501a(File file, String str) {
        Application application = C6360b.f23514b;
        C6386j.m27513b(application, file.getName() + "-md5", str);
    }

    /* renamed from: a */
    private static void m27502a(JarFile jarFile, JarEntry jarEntry) {
        InputStream inputStream;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            try {
                do {
                } while (inputStream.read(new byte[8192]) > 0);
                C6378c.m27470a(inputStream);
            } catch (Throwable th) {
                th = th;
                C6378c.m27470a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: a */
    public static boolean m27503a(File file) {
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
                                C6380e.m27488b("SecurityUtils", "verifyPatchLegal", "jarEntry not exist in patch", name);
                                C6378c.m27475a((ZipFile) jarFile);
                                return false;
                            }
                            m27502a(jarFile, jarEntry);
                            Certificate[] certificates = jarEntry.getCertificates();
                            if (certificates == null) {
                                C6380e.m27488b("SecurityUtils", "verifyPatchLegal", "no certs in META-INF", name);
                                C6378c.m27475a((ZipFile) jarFile);
                                return false;
                            } else if (!m27504a(file, certificates)) {
                                C6380e.m27488b("SecurityUtils", "verifyPatchLegal", "certs no match in META-INF", name);
                                C6378c.m27475a((ZipFile) jarFile);
                                return false;
                            }
                        }
                    }
                }
                C6378c.m27475a((ZipFile) jarFile);
                return true;
            }
            C6380e.m27488b("SecurityUtils", "verifyPatchLegal", "no META-INF");
            C6378c.m27475a((ZipFile) jarFile);
            return false;
        } catch (IOException e2) {
            e = e2;
            jarFile2 = jarFile;
            C6380e.m27487b("SecurityUtils", "verifyPatchLegal", e, new Object[0]);
            C6378c.m27475a((ZipFile) jarFile2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            jarFile2 = jarFile;
            C6378c.m27475a((ZipFile) jarFile2);
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m27504a(File file, Certificate[] certificateArr) {
        PublicKey m27500a = m27500a();
        if (certificateArr.length > 0) {
            for (int length = certificateArr.length - 1; length >= 0; length--) {
                try {
                    certificateArr[length].verify(m27500a);
                    return true;
                } catch (Exception e) {
                    C6380e.m27487b("SecurityUtils", file.getAbsolutePath(), e, new Object[0]);
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m27505b(File file) {
        String m27493a = C6382f.m27493a(file);
        Application application = C6360b.f23514b;
        StringBuilder sb = new StringBuilder();
        sb.append(file.getName());
        sb.append("-md5");
        return m27493a != null && TextUtils.equals(m27493a, C6386j.m27508a(application, sb.toString(), (String) null));
    }

    /* renamed from: c */
    public static void m27506c(File file) {
        Application application = C6360b.f23514b;
        C6386j.m27513b(application, file.getName() + "-md5", C6382f.m27493a(file));
    }
}
