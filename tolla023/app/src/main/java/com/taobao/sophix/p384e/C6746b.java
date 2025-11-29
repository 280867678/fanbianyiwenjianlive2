package com.taobao.sophix.p384e;

import com.taobao.sophix.p375b.C6729b;
import java.io.File;

/* renamed from: com.taobao.sophix.e.b */
/* loaded from: classes.dex */
public class C6746b {

    /* renamed from: a */
    static boolean f26477a = false;

    static {
        File filesDir = C6729b.f26429b.getFilesDir();
        boolean m4765c = m4765c(filesDir.getParentFile());
        boolean m4766b = m4766b(filesDir.getParentFile());
        boolean exists = new File(filesDir.getParentFile(), "tx_shell").exists();
        boolean exists2 = new File(filesDir, "libijmDataEncryption.so").exists();
        boolean exists3 = new File(filesDir.getParentFile(), ".cache/d3d3Lm5hZ2Fpbi5jb20=").exists();
        boolean exists4 = new File(filesDir.getParent(), ".TestinGuard").exists();
        boolean m4768a = m4768a(filesDir.getParentFile());
        boolean z = f26477a | m4765c | m4766b | exists | exists2 | exists3 | exists4 | m4768a;
        f26477a = z;
        if (z) {
            C6749e.m4744b("EnhanceUtils", "init", "36", Boolean.valueOf(m4765c), "bb", Boolean.valueOf(m4766b), "le", Boolean.valueOf(exists), "ae", Boolean.valueOf(exists2), "nj", Boolean.valueOf(exists3), "yc", Boolean.valueOf(exists4), "yd", Boolean.valueOf(m4768a));
        } else {
            C6749e.m4749a("EnhanceUtils", "init", "plain app");
        }
    }

    /* renamed from: a */
    public static void m4769a() {
        C6749e.m4743c("EnhanceUtils", "setUsingEnhance", "force to treat as enhanced app");
        f26477a = true;
    }

    /* renamed from: a */
    public static boolean m4768a(File file) {
        boolean z;
        try {
            Class.forName("com.netease.nis.wrapper.MyApplication");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        if (!z) {
            z = new File(file, "lib/libnesec.so").exists();
        }
        if (!z) {
            try {
                return new File(C6729b.f26429b.getApplicationInfo().nativeLibraryDir, "libnesec.so").exists();
            } catch (Exception unused2) {
                return z;
            }
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m4767b() {
        return f26477a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m4766b(File file) {
        boolean z;
        boolean z2 = true;
        try {
            Class.forName("com.SecShell.SecShell.ApplicationWrapper");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        if (!z) {
            try {
                Class.forName("com.secneo.apkwrapper.ApplicationWrapper");
            } catch (ClassNotFoundException unused2) {
            }
            if (!z2) {
                z2 = new File(file, "lib/libDexHelper.so").exists();
            }
            if (!z2) {
                z2 = new File(file, "lib/libSecShell.so").exists();
            }
            if (!z2) {
                try {
                    z2 = new File(C6729b.f26429b.getApplicationInfo().nativeLibraryDir, "libDexHelper.so").exists();
                } catch (Exception unused3) {
                }
            }
            if (!z2) {
                return z2;
            }
            try {
                return new File(C6729b.f26429b.getApplicationInfo().nativeLibraryDir, "libSecShell.so").exists();
            } catch (Exception unused4) {
                return z2;
            }
        }
        z2 = z;
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
    }

    /* renamed from: c */
    public static boolean m4765c(File file) {
        boolean exists = new File(file, ".jiagu").exists();
        if (!exists) {
            exists = new File(file, "lib/libjiagu.so").exists();
        }
        if (!exists) {
            try {
                return new File(C6729b.f26429b.getApplicationInfo().nativeLibraryDir, "libjiagu.so").exists();
            } catch (Exception unused) {
                return exists;
            }
        }
        return exists;
    }
}
