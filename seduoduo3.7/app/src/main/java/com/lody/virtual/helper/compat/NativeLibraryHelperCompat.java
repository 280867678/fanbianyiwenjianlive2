package com.lody.virtual.helper.compat;

import android.annotation.TargetApi;
import android.os.Build;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import java.io.File;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import mirror.com.android.internal.content.NativeLibraryHelper;
import mirror.dalvik.system.VMRuntime;

/* loaded from: classes2.dex */
public class NativeLibraryHelperCompat {
    public static String TAG = "NativeLibraryHelperCompat";

    public static int copyNativeBinaries(File file, File file2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return copyNativeBinariesAfterL(file, file2);
        }
        return copyNativeBinariesBeforeL(file, file2);
    }

    @TargetApi(21)
    public static int copyNativeBinariesAfterL(File file, File file2) {
        int intValue;
        int intValue2;
        try {
            Object call = NativeLibraryHelper.Handle.create.call(file);
            if (call == null) {
                return -1;
            }
            String str = null;
            Set<String> aBIsFromApk = getABIsFromApk(file.getAbsolutePath());
            if (aBIsFromApk != null && !aBIsFromApk.isEmpty()) {
                if (!VMRuntime.is64Bit.call(VMRuntime.getRuntime.call(new Object[0]), new Object[0]).booleanValue() || !isVM64(aBIsFromApk)) {
                    if (Build.SUPPORTED_32_BIT_ABIS.length > 0 && (intValue = NativeLibraryHelper.findSupportedAbi.call(call, Build.SUPPORTED_32_BIT_ABIS).intValue()) >= 0) {
                        str = Build.SUPPORTED_32_BIT_ABIS[intValue];
                    }
                } else if (Build.SUPPORTED_64_BIT_ABIS.length > 0 && (intValue2 = NativeLibraryHelper.findSupportedAbi.call(call, Build.SUPPORTED_64_BIT_ABIS).intValue()) >= 0) {
                    str = Build.SUPPORTED_64_BIT_ABIS[intValue2];
                }
                if (str == null) {
                    Iterator<String> it = aBIsFromApk.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        str = it.next();
                        if (str.equals("armeabi-v7a")) {
                            str = "armeabi-v7a";
                            break;
                        }
                    }
                }
                if (str != null) {
                    return NativeLibraryHelper.copyNativeBinaries.call(call, file2, str).intValue();
                }
                VLog.m8613e(TAG, "Not match any abi [%s].", file.getPath());
                return -1;
            }
            return 0;
        } catch (Throwable th) {
            VLog.m8614d(TAG, "copyNativeBinaries with error : %s", th.getLocalizedMessage());
            th.printStackTrace();
            return -1;
        }
    }

    public static int copyNativeBinariesBeforeL(File file, File file2) {
        try {
            return ((Integer) Reflect.m8620on(NativeLibraryHelper.TYPE).call("copyNativeBinariesIfNeededLI", file, file2).get()).intValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static Set<String> getABIsFromApk(String str) {
        try {
            Enumeration<? extends ZipEntry> entries = new ZipFile(str).entries();
            HashSet hashSet = new HashSet();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (!name.contains("../") && name.startsWith("lib/") && !nextElement.isDirectory() && name.endsWith(".so")) {
                    hashSet.add(name.substring(name.indexOf("/") + 1, name.lastIndexOf("/")));
                }
            }
            return hashSet;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean is64(String str) {
        Set<String> aBIsFromApk = getABIsFromApk(new File(str).getAbsolutePath());
        if (aBIsFromApk == null || aBIsFromApk.isEmpty()) {
            return false;
        }
        return isVM64(aBIsFromApk);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    @android.annotation.TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isVM64(java.util.Set<java.lang.String> r4) {
        /*
            java.lang.String[] r0 = android.os.Build.SUPPORTED_64_BIT_ABIS
            int r0 = r0.length
            r1 = 0
            if (r0 != 0) goto L7
            return r1
        L7:
            r0 = 1
            if (r4 == 0) goto L3b
            boolean r2 = r4.isEmpty()
            if (r2 == 0) goto L11
            goto L3b
        L11:
            java.util.Iterator r4 = r4.iterator()
        L15:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r4.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "arm64-v8a"
            boolean r3 = r3.endsWith(r2)
            if (r3 != 0) goto L39
            java.lang.String r3 = "x86_64"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L39
            java.lang.String r3 = "mips64"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L15
        L39:
            return r0
        L3a:
            return r1
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.helper.compat.NativeLibraryHelperCompat.isVM64(java.util.Set):boolean");
    }
}
