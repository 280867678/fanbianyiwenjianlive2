package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Process;

/* loaded from: classes6.dex */
public final class AbiUtil {

    /* renamed from: a  reason: collision with root package name */
    private static Abi f3694a;

    /* loaded from: classes6.dex */
    public enum Abi {
        UNKNOWN,
        ARMEABI_V7A,
        ARM64_V8A
    }

    public static String a(Context context) {
        return b(context) ? "arm64-v8a" : "armeabi-v7a";
    }

    public static boolean b(Context context) {
        return c(context) == Abi.ARM64_V8A;
    }

    private static Abi c(Context context) {
        Abi abi;
        Abi abi2 = f3694a;
        if (abi2 != null) {
            return abi2;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            if (Build.VERSION.SDK_INT < 23) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        f3694a = ((Boolean) q.a(q.a("dalvik.system.VMRuntime", "getRuntime", new Object[0]), "is64Bit", new Object[0])).booleanValue() ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        try {
                            f3694a = context.getApplicationInfo().nativeLibraryDir.contains("arm64") ? Abi.ARM64_V8A : Abi.UNKNOWN;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            abi = Abi.UNKNOWN;
                        }
                    }
                }
                return f3694a;
            } else if (Process.is64Bit()) {
                abi = Abi.ARM64_V8A;
            }
            f3694a = abi;
            return f3694a;
        }
        abi = Abi.ARMEABI_V7A;
        f3694a = abi;
        return f3694a;
    }
}
