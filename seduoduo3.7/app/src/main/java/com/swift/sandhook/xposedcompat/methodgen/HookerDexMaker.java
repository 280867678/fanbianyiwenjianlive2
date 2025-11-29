package com.swift.sandhook.xposedcompat.methodgen;

import android.text.TextUtils;
import com.android.p331dx.BinaryOp;
import com.android.p331dx.Code;
import com.android.p331dx.Comparison;
import com.android.p331dx.DexMaker;
import com.android.p331dx.FieldId;
import com.android.p331dx.Label;
import com.android.p331dx.Local;
import com.android.p331dx.MethodId;
import com.android.p331dx.TypeId;
import com.swift.sandhook.SandHook;
import com.swift.sandhook.SandHookConfig;
import com.swift.sandhook.SandHookMethodResolver;
import com.swift.sandhook.wrapper.HookWrapper;
import com.swift.sandhook.xposedcompat.XposedCompat;
import com.swift.sandhook.xposedcompat.utils.DexLog;
import com.swift.sandhook.xposedcompat.utils.DexMakerUtils;
import dalvik.system.InMemoryDexClassLoader;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes2.dex */
public class HookerDexMaker implements HookMaker {
    public static final String CLASS_DESC_PREFIX = "L";
    public static final String CLASS_NAME_PREFIX = "SandHooker";
    public static final String FIELD_NAME_BACKUP_METHOD = "backupMethod";
    public static final String FIELD_NAME_HOOK_INFO = "additionalHookInfo";
    public static final String FIELD_NAME_METHOD = "method";
    public static final String METHOD_NAME_BACKUP = "backup";
    public static final String METHOD_NAME_CALL_BACKUP = "callBackup";
    public static final String METHOD_NAME_HOOK = "hook";
    public static final String METHOD_NAME_LOG = "printMethodHookIn";
    public static final String METHOD_NAME_SETUP = "setup";
    public static final String PARAMS_FIELD_NAME_ARGS = "args";
    public static final String PARAMS_FIELD_NAME_METHOD = "method";
    public static final String PARAMS_FIELD_NAME_THIS_OBJECT = "thisObject";
    public Class<?>[] mActualParameterTypes;
    public ClassLoader mAppClassLoader;
    public Method mBackupMethod;
    public FieldId<?, Method> mBackupMethodFieldId;
    public MethodId<?, ?> mBackupMethodId;
    public Method mCallBackupMethod;
    public MethodId<?, ?> mCallBackupMethodId;
    public String mDexDirPath;
    public DexMaker mDexMaker;
    public boolean mHasThrowable;
    public Class<?> mHookClass;
    public XposedBridge.AdditionalHookInfo mHookInfo;
    public FieldId<?, XposedBridge.AdditionalHookInfo> mHookInfoFieldId;
    public Method mHookMethod;
    public MethodId<?, ?> mHookMethodId;
    public TypeId<?> mHookerTypeId;
    public boolean mIsStatic;
    public Member mMember;
    public FieldId<?, Member> mMethodFieldId;
    public TypeId<?>[] mParameterTypeIds;
    public MethodId<?, ?> mPrintLogMethodId;
    public Class<?> mReturnType;
    public TypeId<?> mReturnTypeId;
    public MethodId<?, ?> mSandHookCallOriginMethodId;
    public static final TypeId<Object[]> objArrayTypeId = TypeId.m35046a(Object[].class);
    public static final TypeId<Throwable> throwableTypeId = TypeId.m35046a(Throwable.class);
    public static final TypeId<Member> memberTypeId = TypeId.m35046a(Member.class);
    public static final TypeId<Method> methodTypeId = TypeId.m35046a(Method.class);
    public static final TypeId<XC_MethodHook> callbackTypeId = TypeId.m35046a(XC_MethodHook.class);
    public static final TypeId<XposedBridge.AdditionalHookInfo> hookInfoTypeId = TypeId.m35046a(XposedBridge.AdditionalHookInfo.class);
    public static final TypeId<XposedBridge.CopyOnWriteSortedSet> callbacksTypeId = TypeId.m35046a(XposedBridge.CopyOnWriteSortedSet.class);
    public static final TypeId<XC_MethodHook.MethodHookParam> paramTypeId = TypeId.m35046a(XC_MethodHook.MethodHookParam.class);
    public static final MethodId<XC_MethodHook.MethodHookParam, Void> setResultMethodId = paramTypeId.m35047a(TypeId.f9259i, "setResult", TypeId.f9260j);
    public static final MethodId<XC_MethodHook.MethodHookParam, Void> setThrowableMethodId = paramTypeId.m35047a(TypeId.f9259i, "setThrowable", throwableTypeId);
    public static final MethodId<XC_MethodHook.MethodHookParam, Object> getResultMethodId = paramTypeId.m35047a(TypeId.f9260j, "getResult", new TypeId[0]);
    public static final MethodId<XC_MethodHook.MethodHookParam, Throwable> getThrowableMethodId = paramTypeId.m35047a(throwableTypeId, "getThrowable", new TypeId[0]);
    public static final MethodId<XC_MethodHook.MethodHookParam, Boolean> hasThrowableMethodId = paramTypeId.m35047a(TypeId.f9251a, "hasThrowable", new TypeId[0]);
    public static final String CALLBACK_METHOD_NAME_AFTER = "callAfterHookedMethod";
    public static final MethodId<XC_MethodHook, Void> callAfterCallbackMethodId = callbackTypeId.m35047a(TypeId.f9259i, CALLBACK_METHOD_NAME_AFTER, paramTypeId);
    public static final String CALLBACK_METHOD_NAME_BEFORE = "callBeforeHookedMethod";
    public static final MethodId<XC_MethodHook, Void> callBeforeCallbackMethodId = callbackTypeId.m35047a(TypeId.f9259i, CALLBACK_METHOD_NAME_BEFORE, paramTypeId);
    public static final FieldId<XC_MethodHook.MethodHookParam, Boolean> returnEarlyFieldId = paramTypeId.m35048a(TypeId.f9251a, "returnEarly");
    public static final TypeId<XposedBridge> xposedBridgeTypeId = TypeId.m35046a(XposedBridge.class);
    public static final MethodId<XposedBridge, Void> logThrowableMethodId = xposedBridgeTypeId.m35047a(TypeId.f9259i, "log", throwableTypeId);

    private Local[] createParameterLocals(Code code) {
        Local[] localArr = new Local[this.mParameterTypeIds.length];
        int i = 0;
        while (true) {
            TypeId<?>[] typeIdArr = this.mParameterTypeIds;
            if (i >= typeIdArr.length) {
                return localArr;
            }
            localArr[i] = code.m35129a(i, typeIdArr[i]);
            i++;
        }
    }

    private HookWrapper.HookEntity doMake(String str, String str2) throws Exception {
        ClassLoader inMemoryDexClassLoader;
        this.mHookerTypeId = TypeId.m35045a("L" + str + ";");
        DexMaker dexMaker = this.mDexMaker;
        TypeId<?> typeId = this.mHookerTypeId;
        dexMaker.m35082a(typeId, str + ".generated", 1, TypeId.f9260j, new TypeId[0]);
        generateFields();
        generateSetupMethod();
        if (XposedCompat.retryWhenCallOriginError) {
            generateBackupAndCallOriginCheckMethod();
        } else {
            generateBackupMethod();
        }
        generateCallBackupMethod();
        generateHookMethod();
        if (!TextUtils.isEmpty(this.mDexDirPath)) {
            try {
                inMemoryDexClassLoader = this.mDexMaker.m35078a(this.mAppClassLoader, new File(this.mDexDirPath), str2);
            } catch (IOException unused) {
                inMemoryDexClassLoader = SandHookConfig.SDK_INT >= 26 ? new InMemoryDexClassLoader(ByteBuffer.wrap(this.mDexMaker.m35086a()), this.mAppClassLoader) : null;
            }
        } else if (SandHookConfig.SDK_INT >= 26) {
            inMemoryDexClassLoader = new InMemoryDexClassLoader(ByteBuffer.wrap(this.mDexMaker.m35086a()), this.mAppClassLoader);
        } else {
            throw new IllegalArgumentException("dexDirPath should not be empty!!!");
        }
        if (inMemoryDexClassLoader == null) {
            return null;
        }
        return loadHookerClass(inMemoryDexClassLoader, str);
    }

    private void generateBackupAndCallOriginCheckMethod() {
        int i;
        this.mBackupMethodId = this.mHookerTypeId.m35047a(this.mReturnTypeId, "backup", this.mParameterTypeIds);
        this.mSandHookCallOriginMethodId = TypeId.m35046a(ErrorCatch.class).m35047a(TypeId.m35046a(Object.class), "callOriginError", memberTypeId, methodTypeId, TypeId.m35046a(Object.class), TypeId.m35046a(Object[].class));
        MethodId a = TypeId.m35046a(DexLog.class).m35047a(TypeId.m35046a(Void.TYPE), "printCallOriginError", methodTypeId);
        Code a2 = this.mDexMaker.m35084a(this.mBackupMethodId, 9);
        Local<?> a3 = a2.m35111a(memberTypeId);
        Local<?> a4 = a2.m35111a(methodTypeId);
        Local<?> a5 = a2.m35111a(TypeId.f9260j);
        Local<?> a6 = a2.m35111a(objArrayTypeId);
        Local<Integer> a7 = a2.m35111a(TypeId.f9256f);
        Local<Integer> a8 = a2.m35111a(TypeId.f9256f);
        Local<?> a9 = a2.m35111a(TypeId.f9260j);
        Label label = new Label();
        Local[] createParameterLocals = createParameterLocals(a2);
        Map<TypeId, Local> createResultLocals = DexMakerUtils.createResultLocals(a2);
        a2.m35110a(throwableTypeId, label);
        a2.m35125a(this.mMethodFieldId, a3);
        a2.m35112a(a, (Local) null, a3);
        a2.m35116a((Local<Local<?>>) a6, (Local<?>) null);
        a2.m35116a((Local<Local<Integer>>) a8, (Local<Integer>) 0);
        a2.m35125a(this.mBackupMethodFieldId, a4);
        int length = this.mParameterTypeIds.length;
        if (this.mIsStatic) {
            a2.m35116a((Local<Local<?>>) a5, (Local<?>) null);
            i = 0;
        } else {
            a2.m35092c(a5, createParameterLocals[0]);
            i = 1;
        }
        a2.m35116a((Local<Local<Integer>>) a7, (Local<Integer>) Integer.valueOf(length - i));
        a2.m35090d(a6, a7);
        for (int i2 = i; i2 < length; i2++) {
            DexMakerUtils.autoBoxIfNecessary(a2, a9, createParameterLocals[i2]);
            a2.m35116a((Local<Local<Integer>>) a8, (Local<Integer>) Integer.valueOf(i2 - i));
            a2.m35098b(a6, a8, a9);
        }
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a2.m35112a(this.mSandHookCallOriginMethodId, (Local) null, a3, a4, a5, a6);
            a2.m35091d();
        } else {
            a2.m35112a(this.mSandHookCallOriginMethodId, a9, a3, a4, a5, a6);
            Local local = createResultLocals.get(DexMakerUtils.getObjTypeIdIfPrimitive(this.mReturnTypeId));
            a2.m35099b(local, a9);
            Local local2 = createResultLocals.get(this.mReturnTypeId);
            DexMakerUtils.autoUnboxIfNecessary(a2, local2, local, createResultLocals, true);
            a2.m35100b(local2);
        }
        a2.m35094c(label);
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a2.m35091d();
        } else {
            a2.m35100b(createResultLocals.get(this.mReturnTypeId));
        }
    }

    private void generateBackupMethod() {
        this.mBackupMethodId = this.mHookerTypeId.m35047a(this.mReturnTypeId, "backup", this.mParameterTypeIds);
        Code a = this.mDexMaker.m35084a(this.mBackupMethodId, 9);
        Local<?> a2 = a.m35111a(memberTypeId);
        Map<TypeId, Local> createResultLocals = DexMakerUtils.createResultLocals(a);
        MethodId a3 = TypeId.m35046a(DexLog.class).m35047a(TypeId.m35046a(Void.TYPE), "printCallOriginError", memberTypeId);
        Label label = new Label();
        a.m35110a(throwableTypeId, label);
        a.m35125a(this.mMethodFieldId, a2);
        a.m35112a(a3, (Local) null, a2);
        a.m35094c(label);
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a.m35091d();
        } else {
            a.m35100b(createResultLocals.get(this.mReturnTypeId));
        }
    }

    private void generateCallBackupMethod() {
        this.mCallBackupMethodId = this.mHookerTypeId.m35047a(this.mReturnTypeId, METHOD_NAME_CALL_BACKUP, this.mParameterTypeIds);
        Code a = this.mDexMaker.m35084a(this.mCallBackupMethodId, 9);
        Local<?> a2 = a.m35111a(memberTypeId);
        Local<?> a3 = a.m35111a(methodTypeId);
        Local[] createParameterLocals = createParameterLocals(a);
        Map<TypeId, Local> createResultLocals = DexMakerUtils.createResultLocals(a);
        a.m35125a(this.mMethodFieldId, a2);
        a.m35125a(this.mBackupMethodFieldId, a3);
        a.m35112a(TypeId.m35046a(SandHook.class).m35047a(TypeId.m35046a(Void.TYPE), "ensureBackupMethod", memberTypeId, methodTypeId), (Local) null, a2, a3);
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a.m35112a(this.mBackupMethodId, (Local) null, createParameterLocals);
            a.m35091d();
            return;
        }
        Local local = createResultLocals.get(this.mReturnTypeId);
        a.m35112a(this.mBackupMethodId, local, createParameterLocals);
        a.m35100b(local);
    }

    private void generateFields() {
        this.mHookInfoFieldId = this.mHookerTypeId.m35048a(hookInfoTypeId, "additionalHookInfo");
        this.mMethodFieldId = this.mHookerTypeId.m35048a(memberTypeId, "method");
        this.mBackupMethodFieldId = this.mHookerTypeId.m35048a(methodTypeId, "backupMethod");
        this.mDexMaker.m35085a(this.mHookInfoFieldId, 8, (Object) null);
        this.mDexMaker.m35085a(this.mMethodFieldId, 8, (Object) null);
        this.mDexMaker.m35085a(this.mBackupMethodFieldId, 8, (Object) null);
    }

    private void generateHookMethod() {
        Local[] localArr;
        int i;
        boolean z;
        int i2;
        Map<TypeId, Local> map;
        this.mHookMethodId = this.mHookerTypeId.m35047a(this.mReturnTypeId, "hook", this.mParameterTypeIds);
        this.mPrintLogMethodId = TypeId.m35046a(DexLog.class).m35047a(TypeId.m35046a(Void.TYPE), METHOD_NAME_LOG, TypeId.m35046a(Member.class));
        Code a = this.mDexMaker.m35084a(this.mHookMethodId, 9);
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        Label label5 = new Label();
        Label label6 = new Label();
        Label label7 = new Label();
        Label label8 = new Label();
        Label label9 = new Label();
        Label label10 = new Label();
        Label label11 = new Label();
        Label label12 = new Label();
        Label label13 = new Label();
        Local<?> a2 = a.m35111a(TypeId.f9251a);
        Local a3 = a.m35111a(hookInfoTypeId);
        Local a4 = a.m35111a(callbacksTypeId);
        Local<?> a5 = a.m35111a(objArrayTypeId);
        Local<Integer> a6 = a.m35111a(TypeId.f9256f);
        Local<?> a7 = a.m35111a(TypeId.f9260j);
        Local<?> a8 = a.m35111a(callbackTypeId);
        Local a9 = a.m35111a(TypeId.f9260j);
        Local a10 = a.m35111a(TypeId.f9256f);
        Local<?> a11 = a.m35111a(TypeId.f9260j);
        Local<?> a12 = a.m35111a(throwableTypeId);
        Local<?> a13 = a.m35111a(paramTypeId);
        Local<?> a14 = a.m35111a(memberTypeId);
        Local a15 = a.m35111a(TypeId.f9260j);
        Local a16 = a.m35111a(objArrayTypeId);
        Local<?> a17 = a.m35111a(TypeId.f9251a);
        Local<Integer> a18 = a.m35111a(TypeId.f9256f);
        Local a19 = a.m35111a(TypeId.f9256f);
        Local<Integer> a20 = a.m35111a(TypeId.f9256f);
        Local<?> a21 = a.m35111a(TypeId.f9260j);
        Local<?> a22 = a.m35111a(throwableTypeId);
        Local a23 = a.m35111a(TypeId.f9251a);
        Local[] createParameterLocals = createParameterLocals(a);
        Map<TypeId, Local> createResultLocals = DexMakerUtils.createResultLocals(a);
        a.m35116a((Local<Local>) a16, (Local) null);
        a.m35116a((Local<Local>) a19, (Local) 0);
        a.m35116a((Local<Local>) a10, (Local) 1);
        a.m35116a((Local<Local<Integer>>) a6, (Local<Integer>) 0);
        a.m35116a((Local<Local<?>>) a11, (Local<?>) null);
        a.m35125a(this.mMethodFieldId, a14);
        a.m35112a(this.mPrintLogMethodId, (Local) null, a14);
        a.m35125a(xposedBridgeTypeId.m35048a(TypeId.f9251a, "disableHooks"), a2);
        a.m35127a(Comparison.NE, label, a2);
        a.m35125a(this.mHookInfoFieldId, a3);
        a.m35124a(hookInfoTypeId.m35048a(callbacksTypeId, "callbacks"), a4, a3);
        int i3 = 0;
        a.m35097b(callbacksTypeId.m35047a(objArrayTypeId, "getSnapshot", new TypeId[0]), a5, a4, new Local[0]);
        a.m35120a(a6, (Local) a5);
        a.m35127a(Comparison.EQ, label, a6);
        int length = this.mParameterTypeIds.length;
        if (this.mIsStatic) {
            a.m35116a((Local<Local>) a15, (Local) null);
        } else {
            a.m35092c(a15, createParameterLocals[0]);
            i3 = 1;
        }
        a.m35116a((Local<Local<Integer>>) a18, (Local<Integer>) Integer.valueOf(length - i3));
        a.m35090d(a16, a18);
        for (int i4 = i3; i4 < length; i4++) {
            DexMakerUtils.autoBoxIfNecessary(a, a9, createParameterLocals[i4]);
            a.m35116a((Local<Local>) a19, (Local) Integer.valueOf(i4 - i3));
            a.m35098b(a16, a19, a9);
        }
        a.m35118a(a13, paramTypeId.m35044a(new TypeId[0]), new Local[0]);
        a.m35102b(paramTypeId.m35048a(memberTypeId, "method"), a13, a14);
        a.m35102b(paramTypeId.m35048a(TypeId.f9260j, PARAMS_FIELD_NAME_THIS_OBJECT), a13, a15);
        a.m35102b(paramTypeId.m35048a(objArrayTypeId, PARAMS_FIELD_NAME_ARGS), a13, a16);
        a.m35116a((Local<Local<Integer>>) a20, (Local<Integer>) 0);
        a.m35094c(label6);
        a.m35110a(throwableTypeId, label3);
        a.m35119a(a7, a5, a20);
        a.m35099b(a8, a7);
        a.m35097b(callBeforeCallbackMethodId, null, a8, a13);
        a.m35101b(label4);
        a.m35096b(throwableTypeId);
        a.m35094c(label3);
        a.m35121a(a12);
        a.m35112a(logThrowableMethodId, (Local) null, a12);
        a.m35097b(setResultMethodId, null, a13, a11);
        a.m35116a((Local<Local<?>>) a17, (Local<?>) false);
        a.m35102b(returnEarlyFieldId, a13, a17);
        a.m35101b(label2);
        a.m35094c(label4);
        a.m35124a(returnEarlyFieldId, a17, a13);
        a.m35127a(Comparison.EQ, label2, a17);
        a.m35128a(BinaryOp.ADD, a20, a20, a10);
        a.m35101b(label5);
        a.m35094c(label2);
        a.m35128a(BinaryOp.ADD, a20, a20, a10);
        a.m35126a(Comparison.LT, label6, a20, a6);
        a.m35094c(label5);
        a.m35124a(returnEarlyFieldId, a17, a13);
        a.m35127a(Comparison.NE, label9, a17);
        a.m35110a(throwableTypeId, label8);
        int i5 = !this.mIsStatic ? 1 : 0;
        for (int i6 = i5; i6 < createParameterLocals.length; i6++) {
            a.m35116a((Local<Local>) a19, (Local) Integer.valueOf(i6 - i5));
            a.m35119a(a9, a16, a19);
            i5 = i5;
            a19 = a19;
            DexMakerUtils.autoUnboxIfNecessary(a, createParameterLocals[i6], a9, createResultLocals, true);
        }
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            z = false;
            a.m35112a(this.mBackupMethodId, (Local) null, createParameterLocals);
            i2 = 0;
            a.m35097b(setResultMethodId, null, a13, a11);
            localArr = createParameterLocals;
            i = 1;
        } else {
            i2 = 0;
            z = false;
            Local local = createResultLocals.get(this.mReturnTypeId);
            a.m35112a(this.mBackupMethodId, local, createParameterLocals);
            DexMakerUtils.autoBoxIfNecessary(a, a9, local);
            localArr = createParameterLocals;
            i = 1;
            a.m35097b(setResultMethodId, null, a13, a9);
        }
        a.m35101b(label9);
        a.m35096b(throwableTypeId);
        a.m35094c(label8);
        a.m35121a(a12);
        MethodId<XC_MethodHook.MethodHookParam, Void> methodId = setThrowableMethodId;
        Local<?>[] localArr2 = new Local[i];
        localArr2[i2] = a12;
        a.m35097b(methodId, z, a13, localArr2);
        a.m35094c(label9);
        a.m35128a(BinaryOp.SUBTRACT, a20, a20, a10);
        a.m35094c(label7);
        a.m35097b(getResultMethodId, a21, a13, new Local[i2]);
        a.m35097b(getThrowableMethodId, a22, a13, new Local[i2]);
        a.m35110a(throwableTypeId, label10);
        a.m35119a(a7, a5, a20);
        a.m35099b(a8, a7);
        MethodId<XC_MethodHook, Void> methodId2 = callAfterCallbackMethodId;
        Local<?>[] localArr3 = new Local[1];
        localArr3[i2] = a13;
        a.m35097b(methodId2, null, a8, localArr3);
        a.m35101b(label11);
        a.m35096b(throwableTypeId);
        a.m35094c(label10);
        a.m35121a(a12);
        a.m35112a(logThrowableMethodId, (Local) null, a12);
        a.m35127a(Comparison.EQ, label12, a22);
        a.m35097b(setThrowableMethodId, null, a13, a22);
        a.m35101b(label11);
        a.m35094c(label12);
        a.m35097b(setResultMethodId, null, a13, a21);
        a.m35094c(label11);
        a.m35128a(BinaryOp.SUBTRACT, a20, a20, a10);
        a.m35127a(Comparison.GE, label7, a20);
        a.m35097b(hasThrowableMethodId, a23, a13, new Local[0]);
        a.m35127a(Comparison.NE, label13, a23);
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a.m35091d();
            map = createResultLocals;
        } else {
            a.m35097b(getResultMethodId, a9, a13, new Local[0]);
            map = createResultLocals;
            Local local2 = map.get(DexMakerUtils.getObjTypeIdIfPrimitive(this.mReturnTypeId));
            a.m35099b(local2, a9);
            Local local3 = map.get(this.mReturnTypeId);
            DexMakerUtils.autoUnboxIfNecessary(a, local3, local2, map, true);
            a.m35100b(local3);
        }
        a.m35094c(label13);
        a.m35097b(getThrowableMethodId, a12, a13, new Local[0]);
        a.m35093c((Local<? extends Throwable>) a12);
        a.m35094c(label);
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a.m35112a(this.mBackupMethodId, (Local) null, localArr);
            a.m35091d();
            return;
        }
        Local local4 = map.get(this.mReturnTypeId);
        a.m35112a(this.mBackupMethodId, local4, localArr);
        a.m35100b(local4);
    }

    private void generateSetupMethod() {
        Code a = this.mDexMaker.m35084a((MethodId<?, ?>) this.mHookerTypeId.m35047a(TypeId.f9259i, METHOD_NAME_SETUP, memberTypeId, methodTypeId, hookInfoTypeId), 9);
        Local a2 = a.m35129a(0, memberTypeId);
        Local a3 = a.m35129a(1, methodTypeId);
        Local a4 = a.m35129a(2, hookInfoTypeId);
        a.m35103b(this.mMethodFieldId, a2);
        a.m35103b(this.mBackupMethodFieldId, a3);
        a.m35103b(this.mHookInfoFieldId, a4);
        a.m35091d();
    }

    private String getClassName(Member member) {
        return "SandHooker_" + DexMakerUtils.MD5(member.toString());
    }

    public static TypeId<?>[] getParameterTypeIds(Class<?>[] clsArr, boolean z) {
        int i;
        int length = clsArr.length;
        if (!z) {
            length++;
        }
        TypeId<?>[] typeIdArr = new TypeId[length];
        if (!z) {
            typeIdArr[0] = TypeId.f9260j;
            i = 1;
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            typeIdArr[i2 + i] = TypeId.m35046a(clsArr[i2]);
        }
        return typeIdArr;
    }

    public static Class<?>[] getParameterTypes(Class<?>[] clsArr, boolean z) {
        if (z) {
            return clsArr;
        }
        Class<?>[] clsArr2 = new Class[clsArr.length + 1];
        clsArr2[0] = Object.class;
        System.arraycopy(clsArr, 0, clsArr2, 1, clsArr.length);
        return clsArr2;
    }

    private HookWrapper.HookEntity loadHookerClass(ClassLoader classLoader, String str) throws Exception {
        this.mHookClass = classLoader.loadClass(str);
        this.mHookMethod = this.mHookClass.getMethod("hook", this.mActualParameterTypes);
        this.mBackupMethod = this.mHookClass.getMethod("backup", this.mActualParameterTypes);
        this.mCallBackupMethod = this.mHookClass.getMethod(METHOD_NAME_CALL_BACKUP, this.mActualParameterTypes);
        SandHook.resolveStaticMethod(this.mCallBackupMethod);
        SandHookMethodResolver.resolveMethod(this.mCallBackupMethod, this.mBackupMethod);
        SandHook.compileMethod(this.mCallBackupMethod);
        this.mHookClass.getMethod(METHOD_NAME_SETUP, Member.class, Method.class, XposedBridge.AdditionalHookInfo.class).invoke(null, this.mMember, this.mBackupMethod, this.mHookInfo);
        return new HookWrapper.HookEntity(this.mMember, this.mHookMethod, this.mBackupMethod);
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public Method getBackupMethod() {
        return this.mBackupMethod;
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public Method getCallBackupMethod() {
        return this.mCallBackupMethod;
    }

    public Class getHookClass() {
        return this.mHookClass;
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public Method getHookMethod() {
        return this.mHookMethod;
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public void start(Member member, XposedBridge.AdditionalHookInfo additionalHookInfo, ClassLoader classLoader, String str) throws Exception {
        boolean z = true;
        if (member instanceof Method) {
            Method method = (Method) member;
            this.mIsStatic = Modifier.isStatic(method.getModifiers());
            this.mReturnType = method.getReturnType();
            if (this.mReturnType.equals(Void.class) || this.mReturnType.equals(Void.TYPE) || this.mReturnType.isPrimitive()) {
                this.mReturnTypeId = TypeId.m35046a(this.mReturnType);
            } else {
                this.mReturnType = Object.class;
                this.mReturnTypeId = TypeId.f9260j;
            }
            this.mParameterTypeIds = getParameterTypeIds(method.getParameterTypes(), this.mIsStatic);
            this.mActualParameterTypes = getParameterTypes(method.getParameterTypes(), this.mIsStatic);
            if (method.getExceptionTypes().length <= 0) {
                z = false;
            }
            this.mHasThrowable = z;
        } else if (member instanceof Constructor) {
            Constructor constructor = (Constructor) member;
            this.mIsStatic = false;
            this.mReturnType = Void.TYPE;
            this.mReturnTypeId = TypeId.f9259i;
            this.mParameterTypeIds = getParameterTypeIds(constructor.getParameterTypes(), this.mIsStatic);
            this.mActualParameterTypes = getParameterTypes(constructor.getParameterTypes(), this.mIsStatic);
            if (constructor.getExceptionTypes().length <= 0) {
                z = false;
            }
            this.mHasThrowable = z;
        } else if (member.getDeclaringClass().isInterface()) {
            throw new IllegalArgumentException("Cannot hook interfaces: " + member.toString());
        } else if (Modifier.isAbstract(member.getModifiers())) {
            throw new IllegalArgumentException("Cannot hook abstract methods: " + member.toString());
        } else {
            throw new IllegalArgumentException("Only methods and constructors can be hooked: " + member.toString());
        }
        this.mMember = member;
        this.mHookInfo = additionalHookInfo;
        this.mDexDirPath = str;
        if (classLoader == null || classLoader.getClass().getName().equals("java.lang.BootClassLoader")) {
            this.mAppClassLoader = HookerDexMaker.class.getClassLoader();
        } else {
            this.mAppClassLoader = classLoader;
        }
        this.mDexMaker = new DexMaker();
        String className = getClassName(this.mMember);
        String str2 = className + ".jar";
        HookWrapper.HookEntity hookEntity = null;
        try {
            ClassLoader b = this.mDexMaker.m35077b(this.mAppClassLoader, new File(this.mDexDirPath), str2);
            if (b != null) {
                hookEntity = loadHookerClass(b, className);
            }
        } catch (Throwable unused) {
        }
        if (hookEntity == null) {
            hookEntity = doMake(className, str2);
        }
        SandHook.hook(hookEntity);
    }
}
