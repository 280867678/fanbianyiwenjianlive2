package com.swift.sandhook.xposedcompat.hookstub;

import android.util.Log;
import com.swift.sandhook.SandHook;
import com.swift.sandhook.SandHookMethodResolver;
import com.swift.sandhook.utils.ParamWrapper;
import com.swift.sandhook.wrapper.StubMethodsFactory;
import com.swift.sandhook.xposedcompat.XposedCompat;
import com.swift.sandhook.xposedcompat.utils.DexLog;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class HookStubManager {
    public static int ALL_STUB = 0;
    public static final int MAX_64_ARGS = 7;
    public static int MAX_STUB_ARGS;
    public static XposedBridge.AdditionalHookInfo[] additionalHookInfos;
    public static AtomicInteger[] curUseStubIndexes;
    public static boolean hasStubBackup;
    public static HookMethodEntity[] hookMethodEntities;
    public static volatile boolean is64Bit = SandHook.is64Bit();
    public static Member[] originMethods;
    public static int[] stubSizes;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class StubMethodsInfo {
        public int args;
        public Method backup;
        public Method hook;
        public int index;

        public StubMethodsInfo(int i, int i2, Method method, Method method2) {
            this.args = 0;
            this.index = 0;
            this.args = i;
            this.index = i2;
            this.hook = method;
            this.backup = method2;
        }
    }

    static {
        Class cls = is64Bit ? MethodHookerStubs64.class : MethodHookerStubs32.class;
        stubSizes = (int[]) XposedHelpers.m6070d(cls, "stubSizes");
        Boolean bool = (Boolean) XposedHelpers.m6070d(cls, "hasStubBackup");
        hasStubBackup = bool != null && bool.booleanValue() && !XposedCompat.useNewCallBackup;
        int[] iArr = stubSizes;
        if (iArr != null && iArr.length > 0) {
            MAX_STUB_ARGS = iArr.length - 1;
            curUseStubIndexes = new AtomicInteger[MAX_STUB_ARGS + 1];
            for (int i = 0; i < MAX_STUB_ARGS + 1; i++) {
                curUseStubIndexes[i] = new AtomicInteger(0);
                ALL_STUB += stubSizes[i];
            }
            int i2 = ALL_STUB;
            originMethods = new Member[i2];
            hookMethodEntities = new HookMethodEntity[i2];
            additionalHookInfos = new XposedBridge.AdditionalHookInfo[i2];
        }
    }

    public static final long callOrigin(HookMethodEntity hookMethodEntity, Member member, Object obj, Object[] objArr) throws Throwable {
        return hookMethodEntity.getResultAddress(SandHook.callOriginMethod(member, hookMethodEntity.backup, obj, objArr));
    }

    public static String getBackupMethodName(int i) {
        return "stub_backup_" + i;
    }

    public static String getCallOriginClassName(int i, int i2) {
        return "call_origin_" + i + "_" + i2;
    }

    public static Method getCallOriginMethod(int i, int i2) {
        Class cls = is64Bit ? MethodHookerStubs64.class : MethodHookerStubs32.class;
        try {
            return Class.forName((cls.getName() + "$") + getCallOriginClassName(i, i2), true, cls.getClassLoader()).getDeclaredMethod("call", long[].class);
        } catch (Throwable th) {
            Log.e("HookStubManager", "load call origin class error!", th);
            return null;
        }
    }

    public static Class[] getFindMethodParTypes(boolean z, int i) {
        if (i == 0) {
            return null;
        }
        Class[] clsArr = new Class[i];
        int i2 = 0;
        if (z) {
            while (i2 < i) {
                clsArr[i2] = Long.TYPE;
                i2++;
            }
        } else {
            while (i2 < i) {
                clsArr[i2] = Integer.TYPE;
                i2++;
            }
        }
        return clsArr;
    }

    public static HookMethodEntity getHookMethodEntity(Member member, XposedBridge.AdditionalHookInfo additionalHookInfo) {
        Class<?> cls;
        Class<?>[] clsArr;
        if (!support()) {
            return null;
        }
        boolean isStatic = Modifier.isStatic(member.getModifiers());
        if (member instanceof Method) {
            Method method = (Method) member;
            cls = method.getReturnType();
            clsArr = method.getParameterTypes();
        } else if (!(member instanceof Constructor)) {
            return null;
        } else {
            cls = Void.TYPE;
            clsArr = ((Constructor) member).getParameterTypes();
        }
        if (!ParamWrapper.support(cls)) {
            return null;
        }
        int i = !isStatic ? 1 : 0;
        if (clsArr != null) {
            i += clsArr.length;
            if (i > MAX_STUB_ARGS) {
                return null;
            }
            if (is64Bit && i > 7) {
                return null;
            }
            for (Class<?> cls2 : clsArr) {
                if (!ParamWrapper.support(cls2)) {
                    return null;
                }
            }
        } else {
            clsArr = new Class[0];
        }
        synchronized (HookStubManager.class) {
            StubMethodsInfo stubMethodPair = getStubMethodPair(is64Bit, i);
            if (stubMethodPair == null) {
                return null;
            }
            HookMethodEntity hookMethodEntity = new HookMethodEntity(member, stubMethodPair.hook, stubMethodPair.backup);
            hookMethodEntity.retType = cls;
            hookMethodEntity.parType = clsArr;
            if (!hasStubBackup || tryCompileAndResolveCallOriginMethod(hookMethodEntity.backup, stubMethodPair.args, stubMethodPair.index)) {
                int methodId = getMethodId(stubMethodPair.args, stubMethodPair.index);
                originMethods[methodId] = member;
                hookMethodEntities[methodId] = hookMethodEntity;
                additionalHookInfos[methodId] = additionalHookInfo;
                return hookMethodEntity;
            }
            DexLog.m8324w("internal stub <" + hookMethodEntity.hook.getName() + "> call origin compile failure, skip use internal stub");
            return null;
        }
    }

    public static String getHookMethodName(int i) {
        return "stub_hook_" + i;
    }

    public static int getMatchStubArgsCount(int i) {
        while (i <= MAX_STUB_ARGS) {
            if (curUseStubIndexes[i].get() < stubSizes[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int getMethodId(int i, int i2) {
        for (int i3 = 0; i3 < i; i3++) {
            i2 += stubSizes[i3];
        }
        return i2;
    }

    public static synchronized StubMethodsInfo getStubMethodPair(boolean z, int i) {
        synchronized (HookStubManager.class) {
            int matchStubArgsCount = getMatchStubArgsCount(i);
            if (matchStubArgsCount < 0) {
                return null;
            }
            int andIncrement = curUseStubIndexes[matchStubArgsCount].getAndIncrement();
            Class[] findMethodParTypes = getFindMethodParTypes(z, matchStubArgsCount);
            try {
                if (z) {
                    Method declaredMethod = MethodHookerStubs64.class.getDeclaredMethod(getHookMethodName(andIncrement), findMethodParTypes);
                    Method declaredMethod2 = hasStubBackup ? MethodHookerStubs64.class.getDeclaredMethod(getBackupMethodName(andIncrement), findMethodParTypes) : StubMethodsFactory.getStubMethod();
                    if (!(declaredMethod == null || declaredMethod2 == null)) {
                        return new StubMethodsInfo(matchStubArgsCount, andIncrement, declaredMethod, declaredMethod2);
                    }
                    return null;
                }
                Method declaredMethod3 = MethodHookerStubs32.class.getDeclaredMethod(getHookMethodName(andIncrement), findMethodParTypes);
                Method declaredMethod4 = hasStubBackup ? MethodHookerStubs32.class.getDeclaredMethod(getBackupMethodName(andIncrement), findMethodParTypes) : StubMethodsFactory.getStubMethod();
                if (!(declaredMethod3 == null || declaredMethod4 == null)) {
                    return new StubMethodsInfo(matchStubArgsCount, andIncrement, declaredMethod3, declaredMethod4);
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static boolean hasArgs(long... jArr) {
        return jArr != null && jArr.length > 0;
    }

    public static long hookBridge(int i, CallOriginCallBack callOriginCallBack, long... jArr) throws Throwable {
        Object[] objArr;
        Object obj;
        Member member = originMethods[i];
        HookMethodEntity hookMethodEntity = hookMethodEntities[i];
        if (hasArgs(jArr)) {
            obj = hookMethodEntity.getThis(jArr[0]);
            objArr = hookMethodEntity.getArgs(jArr);
        } else {
            obj = null;
            objArr = null;
        }
        if (!XposedBridge.f35140d) {
            DexLog.printMethodHookIn(member);
            Object[] a = additionalHookInfos[i].f35145a.m6103a();
            if (a != null && a.length != 0) {
                XC_MethodHook.MethodHookParam methodHookParam = new XC_MethodHook.MethodHookParam();
                methodHookParam.f35124b = member;
                methodHookParam.thisObject = obj;
                methodHookParam.f35125c = objArr;
                int i2 = 0;
                while (true) {
                    try {
                        ((XC_MethodHook) a[i2]).callBeforeHookedMethod(methodHookParam);
                        if (methodHookParam.f35128f) {
                            i2++;
                            break;
                        }
                    } catch (Throwable unused) {
                        methodHookParam.m6119a((Object) null);
                        methodHookParam.f35128f = false;
                    }
                    i2++;
                    if (i2 >= a.length) {
                        break;
                    }
                }
                if (!methodHookParam.f35128f) {
                    try {
                        if (hasStubBackup) {
                            methodHookParam.m6119a(hookMethodEntity.getResult(callOriginCallBack.call(hookMethodEntity.getArgsAddress(jArr, methodHookParam.f35125c))));
                        } else {
                            methodHookParam.m6119a(SandHook.callOriginMethod(member, hookMethodEntity.backup, obj, methodHookParam.f35125c));
                        }
                    } catch (Throwable th) {
                        XposedBridge.m6106a(th);
                        methodHookParam.m6118a(th);
                    }
                }
                int i3 = i2 - 1;
                do {
                    Object a2 = methodHookParam.m6120a();
                    Throwable b = methodHookParam.m6117b();
                    try {
                        ((XC_MethodHook) a[i3]).callAfterHookedMethod(methodHookParam);
                    } catch (Throwable th2) {
                        XposedBridge.m6106a(th2);
                        if (b == null) {
                            methodHookParam.m6119a(a2);
                        } else {
                            methodHookParam.m6118a(b);
                        }
                    }
                    i3--;
                } while (i3 >= 0);
                if (!methodHookParam.m6116c()) {
                    return hookMethodEntity.getResultAddress(methodHookParam.m6120a());
                }
                throw methodHookParam.m6117b();
            } else if (hasStubBackup) {
                return callOriginCallBack.call(jArr);
            } else {
                return callOrigin(hookMethodEntity, member, obj, objArr);
            }
        } else if (hasStubBackup) {
            return callOriginCallBack.call(jArr);
        } else {
            return callOrigin(hookMethodEntity, member, obj, objArr);
        }
    }

    public static boolean support() {
        return MAX_STUB_ARGS > 0 && SandHook.canGetObject() && SandHook.canGetObjectAddress();
    }

    public static boolean tryCompileAndResolveCallOriginMethod(Method method, int i, int i2) {
        Method callOriginMethod = getCallOriginMethod(i, i2);
        if (callOriginMethod == null) {
            return false;
        }
        SandHookMethodResolver.resolveMethod(callOriginMethod, method);
        return SandHook.compileMethod(callOriginMethod);
    }

    public static Object hookBridge(Member member, Method method, XposedBridge.AdditionalHookInfo additionalHookInfo, Object obj, Object... objArr) throws Throwable {
        if (XposedBridge.f35140d) {
            return SandHook.callOriginMethod(member, method, obj, objArr);
        }
        DexLog.printMethodHookIn(member);
        Object[] a = additionalHookInfo.f35145a.m6103a();
        if (a == null || a.length == 0) {
            return SandHook.callOriginMethod(member, method, obj, objArr);
        }
        XC_MethodHook.MethodHookParam methodHookParam = new XC_MethodHook.MethodHookParam();
        methodHookParam.f35124b = member;
        methodHookParam.thisObject = obj;
        methodHookParam.f35125c = objArr;
        int i = 0;
        while (true) {
            try {
                ((XC_MethodHook) a[i]).callBeforeHookedMethod(methodHookParam);
                if (methodHookParam.f35128f) {
                    i++;
                    break;
                }
            } catch (Throwable unused) {
                methodHookParam.m6119a((Object) null);
                methodHookParam.f35128f = false;
            }
            i++;
            if (i >= a.length) {
                break;
            }
        }
        if (!methodHookParam.f35128f) {
            try {
                methodHookParam.m6119a(SandHook.callOriginMethod(member, method, obj, methodHookParam.f35125c));
            } catch (Throwable th) {
                XposedBridge.m6106a(th);
                methodHookParam.m6118a(th);
            }
        }
        int i2 = i - 1;
        do {
            Object a2 = methodHookParam.m6120a();
            Throwable b = methodHookParam.m6117b();
            try {
                ((XC_MethodHook) a[i2]).callAfterHookedMethod(methodHookParam);
            } catch (Throwable th2) {
                XposedBridge.m6106a(th2);
                if (b == null) {
                    methodHookParam.m6119a(a2);
                } else {
                    methodHookParam.m6118a(b);
                }
            }
            i2--;
        } while (i2 >= 0);
        if (!methodHookParam.m6116c()) {
            return methodHookParam.m6120a();
        }
        throw methodHookParam.m6117b();
    }
}
