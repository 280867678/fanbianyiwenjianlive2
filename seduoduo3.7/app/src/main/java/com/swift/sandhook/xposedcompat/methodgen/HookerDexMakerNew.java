package com.swift.sandhook.xposedcompat.methodgen;

import android.text.TextUtils;
import com.android.p331dx.Code;
import com.android.p331dx.DexMaker;
import com.android.p331dx.FieldId;
import com.android.p331dx.Local;
import com.android.p331dx.MethodId;
import com.android.p331dx.TypeId;
import com.swift.sandhook.SandHook;
import com.swift.sandhook.SandHookConfig;
import com.swift.sandhook.wrapper.HookWrapper;
import com.swift.sandhook.xposedcompat.hookstub.HookStubManager;
import com.swift.sandhook.xposedcompat.utils.DexMakerUtils;
import dalvik.system.InMemoryDexClassLoader;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes2.dex */
public class HookerDexMakerNew implements HookMaker {
    public static final String CLASS_DESC_PREFIX = "L";
    public static final String CLASS_NAME_PREFIX = "SandHookerNew";
    public static final String FIELD_NAME_BACKUP_METHOD = "backupMethod";
    public static final String FIELD_NAME_HOOK_INFO = "additionalHookInfo";
    public static final String FIELD_NAME_METHOD = "method";
    public static final String METHOD_NAME_BACKUP = "backup";
    public static final String METHOD_NAME_HOOK = "hook";
    public Class<?>[] mActualParameterTypes;
    public ClassLoader mAppClassLoader;
    public Method mBackupMethod;
    public FieldId<?, Method> mBackupMethodFieldId;
    public MethodId<?, ?> mBackupMethodId;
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
    public Class<?> mReturnType;
    public TypeId<?> mReturnTypeId;
    public MethodId<?, ?> mSandHookBridgeMethodId;
    public static final TypeId<Object[]> objArrayTypeId = TypeId.m35046a(Object[].class);
    public static final TypeId<Member> memberTypeId = TypeId.m35046a(Member.class);
    public static final TypeId<Method> methodTypeId = TypeId.m35046a(Method.class);
    public static final TypeId<XposedBridge.AdditionalHookInfo> hookInfoTypeId = TypeId.m35046a(XposedBridge.AdditionalHookInfo.class);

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
        generateHookMethod();
        generateBackupMethod();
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

    private void generateBackupMethod() {
        this.mBackupMethodId = this.mHookerTypeId.m35047a(TypeId.f9259i, "backup", new TypeId[0]);
        this.mDexMaker.m35084a(this.mBackupMethodId, 9).m35091d();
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
        int i;
        this.mHookMethodId = this.mHookerTypeId.m35047a(this.mReturnTypeId, "hook", this.mParameterTypeIds);
        this.mSandHookBridgeMethodId = TypeId.m35046a(HookStubManager.class).m35047a(TypeId.m35046a(Object.class), "hookBridge", memberTypeId, methodTypeId, hookInfoTypeId, TypeId.m35046a(Object.class), TypeId.m35046a(Object[].class));
        Code a = this.mDexMaker.m35084a(this.mHookMethodId, 9);
        Local<?> a2 = a.m35111a(memberTypeId);
        Local<?> a3 = a.m35111a(methodTypeId);
        Local<?> a4 = a.m35111a(hookInfoTypeId);
        Local<?> a5 = a.m35111a(TypeId.f9260j);
        Local<?> a6 = a.m35111a(objArrayTypeId);
        Local<Integer> a7 = a.m35111a(TypeId.f9256f);
        Local<Integer> a8 = a.m35111a(TypeId.f9256f);
        Local<?> a9 = a.m35111a(TypeId.f9260j);
        Local[] createParameterLocals = createParameterLocals(a);
        Map<TypeId, Local> createResultLocals = DexMakerUtils.createResultLocals(a);
        a.m35116a((Local<Local<?>>) a6, (Local<?>) null);
        a.m35116a((Local<Local<Integer>>) a8, (Local<Integer>) 0);
        a.m35125a(this.mMethodFieldId, a2);
        a.m35125a(this.mBackupMethodFieldId, a3);
        a.m35125a(this.mHookInfoFieldId, a4);
        int length = this.mParameterTypeIds.length;
        if (this.mIsStatic) {
            a.m35116a((Local<Local<?>>) a5, (Local<?>) null);
            i = 0;
        } else {
            a.m35092c(a5, createParameterLocals[0]);
            i = 1;
        }
        a.m35116a((Local<Local<Integer>>) a7, (Local<Integer>) Integer.valueOf(length - i));
        a.m35090d(a6, a7);
        for (int i2 = i; i2 < length; i2++) {
            DexMakerUtils.autoBoxIfNecessary(a, a9, createParameterLocals[i2]);
            a.m35116a((Local<Local<Integer>>) a8, (Local<Integer>) Integer.valueOf(i2 - i));
            a.m35098b(a6, a8, a9);
        }
        if (this.mReturnTypeId.equals(TypeId.f9259i)) {
            a.m35112a(this.mSandHookBridgeMethodId, (Local) null, a2, a3, a4, a5, a6);
            a.m35091d();
            return;
        }
        a.m35112a(this.mSandHookBridgeMethodId, a9, a2, a3, a4, a5, a6);
        Local local = createResultLocals.get(DexMakerUtils.getObjTypeIdIfPrimitive(this.mReturnTypeId));
        a.m35099b(local, a9);
        Local local2 = createResultLocals.get(this.mReturnTypeId);
        DexMakerUtils.autoUnboxIfNecessary(a, local2, local, createResultLocals, true);
        a.m35100b(local2);
    }

    private String getClassName(Member member) {
        return "SandHookerNew_" + DexMakerUtils.MD5(member.toString());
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
        this.mBackupMethod = this.mHookClass.getMethod("backup", new Class[0]);
        setup(this.mHookClass);
        return new HookWrapper.HookEntity(this.mMember, this.mHookMethod, this.mBackupMethod, false);
    }

    private void setup(Class cls) {
        XposedHelpers.m6097a((Class<?>) cls, "method", (Object) this.mMember);
        XposedHelpers.m6097a((Class<?>) cls, "backupMethod", (Object) this.mBackupMethod);
        XposedHelpers.m6097a((Class<?>) cls, "additionalHookInfo", (Object) this.mHookInfo);
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public Method getBackupMethod() {
        return this.mBackupMethod;
    }

    @Override // com.swift.sandhook.xposedcompat.methodgen.HookMaker
    public Method getCallBackupMethod() {
        return this.mBackupMethod;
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
            this.mAppClassLoader = HookerDexMakerNew.class.getClassLoader();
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
