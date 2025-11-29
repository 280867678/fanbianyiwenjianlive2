package com.taobao.sophix.p380e;

import com.taobao.sophix.p371b.C6360b;
import java.io.File;

/* renamed from: com.taobao.sophix.e.b */
/* loaded from: classes.dex */
public class C6377b {

    /* renamed from: a */
    static boolean f23562a = false;

    static {
        File filesDir = C6360b.f23514b.getFilesDir();
        boolean m27468c = m27468c(filesDir.getParentFile());
        boolean m27467b = m27467b(filesDir.getParentFile());
        boolean exists = new File(filesDir.getParentFile(), "tx_shell").exists();
        boolean exists2 = new File(filesDir, "libijmDataEncryption.so").exists();
        boolean exists3 = new File(filesDir.getParentFile(), ".cache/d3d3Lm5hZ2Fpbi5jb20=").exists();
        boolean exists4 = new File(filesDir.getParent(), ".TestinGuard").exists();
        boolean m27465a = m27465a(filesDir.getParentFile());
        boolean z = f23562a | m27468c | m27467b | exists | exists2 | exists3 | exists4 | m27465a;
        f23562a = z;
        if (z) {
            C6380e.m27488b("EnhanceUtils", "init", "36", Boolean.valueOf(m27468c), "bb", Boolean.valueOf(m27467b), "le", Boolean.valueOf(exists), "ae", Boolean.valueOf(exists2), "nj", Boolean.valueOf(exists3), "yc", Boolean.valueOf(exists4), "yd", Boolean.valueOf(m27465a));
        } else {
            C6380e.m27481a("EnhanceUtils", "init", "plain app");
        }
    }

    /* renamed from: a */
    public static void m27464a() {
        C6380e.m27490c("EnhanceUtils", "setUsingEnhance", "force to treat as enhanced app");
        f23562a = true;
    }

    /* renamed from: a */
    public static boolean m27465a(File file) {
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
                return new File(C6360b.f23514b.getApplicationInfo().nativeLibraryDir, "libnesec.so").exists();
            } catch (Exception unused2) {
                return z;
            }
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m27466b() {
        return f23562a;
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
    public static boolean m27467b(File file) {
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
                    z2 = new File(C6360b.f23514b.getApplicationInfo().nativeLibraryDir, "libDexHelper.so").exists();
                } catch (Exception unused3) {
                }
            }
            if (!z2) {
                return z2;
            }
            try {
                return new File(C6360b.f23514b.getApplicationInfo().nativeLibraryDir, "libSecShell.so").exists();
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
    public static boolean m27468c(File file) {
        boolean exists = new File(file, ".jiagu").exists();
        if (!exists) {
            exists = new File(file, "lib/libjiagu.so").exists();
        }
        if (!exists) {
            try {
                return new File(C6360b.f23514b.getApplicationInfo().nativeLibraryDir, "libjiagu.so").exists();
            } catch (Exception unused) {
                return exists;
            }
        }
        return exists;
    }
}
