package com.swift.sandhook;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class SandHookMethodResolver {
    public static Field artMethodField;
    public static boolean canResolvedInJava;
    public static Field dexCacheField;
    public static int dexMethodIndex;
    public static Field dexMethodIndexField;
    public static long entryPointFromCompiledCode;
    public static long entryPointFromInterpreter;
    public static Field fieldEntryPointFromCompiledCode;
    public static Field fieldEntryPointFromInterpreter;
    public static boolean isArtMethod;
    public static long resolvedMethodsAddress;
    public static Field resolvedMethodsField;
    public static Object testArtMethod;
    public static Method testMethod;

    public static void checkSupport() {
        try {
            artMethodField = SandHook.getField(Method.class, "artMethod");
            testArtMethod = artMethodField.get(testMethod);
            if (SandHook.hasJavaArtMethod() && testArtMethod.getClass() == SandHook.artMethodClass) {
                checkSupportForArtMethod();
                isArtMethod = true;
            } else if (testArtMethod instanceof Long) {
                checkSupportForArtMethodId();
                isArtMethod = false;
            } else {
                canResolvedInJava = false;
            }
        } catch (Exception unused) {
        }
    }

    public static void checkSupportForArtMethod() throws Exception {
        try {
            dexMethodIndexField = SandHook.getField(SandHook.artMethodClass, "dexMethodIndex");
        } catch (NoSuchFieldException unused) {
            dexMethodIndexField = SandHook.getField(SandHook.artMethodClass, "methodDexIndex");
        }
        dexCacheField = SandHook.getField(Class.class, "dexCache");
        Object obj = dexCacheField.get(testMethod.getDeclaringClass());
        resolvedMethodsField = SandHook.getField(obj.getClass(), "resolvedMethods");
        if (resolvedMethodsField.get(obj) instanceof Object[]) {
            canResolvedInJava = true;
        }
        try {
            dexMethodIndex = ((Integer) dexMethodIndexField.get(testArtMethod)).intValue();
        } catch (Throwable unused2) {
        }
        try {
            fieldEntryPointFromCompiledCode = SandHook.getField(SandHook.artMethodClass, "entryPointFromQuickCompiledCode");
            if (fieldEntryPointFromCompiledCode.getType() == Integer.TYPE) {
                entryPointFromCompiledCode = fieldEntryPointFromCompiledCode.getInt(testArtMethod);
            } else if (fieldEntryPointFromCompiledCode.getType() == Long.TYPE) {
                entryPointFromCompiledCode = fieldEntryPointFromCompiledCode.getLong(testArtMethod);
            }
            fieldEntryPointFromInterpreter = SandHook.getField(SandHook.artMethodClass, "entryPointFromInterpreter");
            if (fieldEntryPointFromInterpreter.getType() == Integer.TYPE) {
                entryPointFromInterpreter = fieldEntryPointFromInterpreter.getInt(testArtMethod);
            } else if (fieldEntryPointFromCompiledCode.getType() == Long.TYPE) {
                entryPointFromInterpreter = fieldEntryPointFromInterpreter.getLong(testArtMethod);
            }
        } catch (Throwable unused3) {
        }
    }

    public static void checkSupportForArtMethodId() throws Exception {
        dexMethodIndexField = SandHook.getField(Method.class, "dexMethodIndex");
        dexMethodIndex = ((Integer) dexMethodIndexField.get(testMethod)).intValue();
        dexCacheField = SandHook.getField(Class.class, "dexCache");
        Object obj = dexCacheField.get(testMethod.getDeclaringClass());
        resolvedMethodsField = SandHook.getField(obj.getClass(), "resolvedMethods");
        Object obj2 = resolvedMethodsField.get(obj);
        if (obj2 instanceof Long) {
            canResolvedInJava = false;
            resolvedMethodsAddress = ((Long) obj2).longValue();
        } else if (obj2 instanceof long[]) {
            canResolvedInJava = true;
        } else if (obj2 instanceof int[]) {
            canResolvedInJava = true;
        }
    }

    public static void init() {
        testMethod = SandHook.testOffsetMethod1;
        checkSupport();
    }

    public static void resolveInJava(Method method, Method method2) throws Exception {
        Object obj = dexCacheField.get(method.getDeclaringClass());
        if (isArtMethod) {
            Object obj2 = artMethodField.get(method2);
            ((Object[]) resolvedMethodsField.get(obj))[((Integer) dexMethodIndexField.get(obj2)).intValue()] = obj2;
            return;
        }
        int intValue = ((Integer) dexMethodIndexField.get(method2)).intValue();
        Object obj3 = resolvedMethodsField.get(obj);
        if (obj3 instanceof long[]) {
            ((long[]) obj3)[intValue] = ((Long) artMethodField.get(method2)).longValue();
        } else if (obj3 instanceof int[]) {
            ((int[]) obj3)[intValue] = Long.valueOf(((Long) artMethodField.get(method2)).longValue()).intValue();
        } else {
            throw new UnsupportedOperationException("un support");
        }
    }

    public static void resolveInNative(Method method, Method method2) {
        SandHook.ensureMethodCached(method, method2);
    }

    public static void resolveMethod(Method method, Method method2) {
        if (!canResolvedInJava || artMethodField == null) {
            resolveInNative(method, method2);
            return;
        }
        try {
            resolveInJava(method, method2);
        } catch (Exception unused) {
            resolveInNative(method, method2);
        }
    }
}
