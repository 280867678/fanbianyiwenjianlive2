package com.swift.sandhook.xposedcompat.methodgen;

import android.util.Log;
import com.swift.sandhook.HookLog;
import com.swift.sandhook.SandHook;
import com.swift.sandhook.xposedcompat.XposedCompat;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class ErrorCatch {
    public static Object callOriginError(Member member, Method method, Object obj, Object[] objArr) throws Throwable {
        if (!XposedCompat.retryWhenCallOriginError) {
            return null;
        }
        Log.w(HookLog.TAG, "method <" + member.toString() + "> use invoke to call origin!");
        return SandHook.callOriginMethod(member, method, obj, objArr);
    }
}
