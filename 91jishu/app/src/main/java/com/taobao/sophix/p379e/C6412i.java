package com.taobao.sophix.p379e;

import android.app.Application;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.sophix.p370b.C6387b;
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
public class C6412i {
    /* renamed from: a */
    private static PublicKey m4604a() {
        try {
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(C6387b.f25671b.getPackageManager().getPackageInfo(C6387b.f25671b.getBaseContext().getPackageName(), 64).signatures[0].toByteArray()))).getPublicKey();
        } catch (PackageManager.NameNotFoundException | CertificateException e) {
            Log.e("SecurityUtils", "getPublicKey", e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m4602a(File file, String str) {
        Application application = C6387b.f25671b;
        C6413j.m4591b(application, file.getName() + "-md5", str);
    }

    /* renamed from: a */
    private static void m4600a(JarFile jarFile, JarEntry jarEntry) {
        InputStream inputStream;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            try {
                do {
                } while (inputStream.read(new byte[8192]) > 0);
                C6405c.m4635a(inputStream);
            } catch (Throwable th) {
                th = th;
                C6405c.m4635a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: a */
    public static boolean m4603a(File file) {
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
                                C6407e.m4615b("SecurityUtils", "verifyPatchLegal", "jarEntry not exist in patch", name);
                                C6405c.m4629a((ZipFile) jarFile);
                                return false;
                            }
                            m4600a(jarFile, jarEntry);
                            Certificate[] certificates = jarEntry.getCertificates();
                            if (certificates == null) {
                                C6407e.m4615b("SecurityUtils", "verifyPatchLegal", "no certs in META-INF", name);
                                C6405c.m4629a((ZipFile) jarFile);
                                return false;
                            } else if (!m4601a(file, certificates)) {
                                C6407e.m4615b("SecurityUtils", "verifyPatchLegal", "certs no match in META-INF", name);
                                C6405c.m4629a((ZipFile) jarFile);
                                return false;
                            }
                        }
                    }
                }
                C6405c.m4629a((ZipFile) jarFile);
                return true;
            }
            C6407e.m4615b("SecurityUtils", "verifyPatchLegal", "no META-INF");
            C6405c.m4629a((ZipFile) jarFile);
            return false;
        } catch (IOException e2) {
            e = e2;
            jarFile2 = jarFile;
            C6407e.m4616b("SecurityUtils", "verifyPatchLegal", e, new Object[0]);
            C6405c.m4629a((ZipFile) jarFile2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            jarFile2 = jarFile;
            C6405c.m4629a((ZipFile) jarFile2);
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m4601a(File file, Certificate[] certificateArr) {
        PublicKey m4604a = m4604a();
        if (certificateArr.length > 0) {
            for (int length = certificateArr.length - 1; length >= 0; length--) {
                try {
                    certificateArr[length].verify(m4604a);
                    return true;
                } catch (Exception e) {
                    C6407e.m4616b("SecurityUtils", file.getAbsolutePath(), e, new Object[0]);
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m4599b(File file) {
        String m4611a = C6409f.m4611a(file);
        Application application = C6387b.f25671b;
        StringBuilder sb = new StringBuilder();
        sb.append(file.getName());
        sb.append("-md5");
        return m4611a != null && TextUtils.equals(m4611a, C6413j.m4594a(application, sb.toString(), (String) null));
    }

    /* renamed from: c */
    public static void m4598c(File file) {
        Application application = C6387b.f25671b;
        C6413j.m4591b(application, file.getName() + "-md5", C6409f.m4611a(file));
    }
}
