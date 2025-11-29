package com.swift.sandhook.xposedcompat.methodgen;

import android.os.Trace;
import com.swift.sandhook.SandHook;
import com.swift.sandhook.blacklist.HookBlackList;
import com.swift.sandhook.wrapper.HookWrapper;
import com.swift.sandhook.xposedcompat.XposedCompat;
import com.swift.sandhook.xposedcompat.classloaders.ComposeClassLoader;
import com.swift.sandhook.xposedcompat.hookstub.HookMethodEntity;
import com.swift.sandhook.xposedcompat.hookstub.HookStubManager;
import com.swift.sandhook.xposedcompat.utils.DexLog;
import com.swift.sandhook.xposedcompat.utils.FileUtils;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class DynamicBridge {
    public static HookMaker defaultHookMaker;
    public static File dexDir;
    public static final AtomicBoolean dexPathInited;
    public static final Map<Member, HookMethodEntity> entityMap;
    public static final HashMap<Member, Method> hookedInfo;

    static {
        defaultHookMaker = XposedCompat.useNewCallBackup ? new HookerDexMakerNew() : new HookerDexMaker();
        dexPathInited = new AtomicBoolean(false);
        entityMap = new HashMap();
        hookedInfo = new HashMap<>();
    }

    public static boolean checkMember(Member member) {
        if ((member instanceof Method) || (member instanceof Constructor)) {
            return true;
        }
        if (member.getDeclaringClass().isInterface()) {
            DexLog.m8328e("Cannot hook interfaces: " + member.toString());
            return false;
        } else if (Modifier.isAbstract(member.getModifiers())) {
            DexLog.m8328e("Cannot hook abstract methods: " + member.toString());
            return false;
        } else {
            DexLog.m8328e("Only methods and constructors can be hooked: " + member.toString());
            return false;
        }
    }

    public static void clearOatFile() {
        File file = new File(XposedCompat.getCacheDir().getAbsolutePath(), "/sandxposed/oat/");
        if (file.exists()) {
            try {
                FileUtils.delete(file);
                file.mkdirs();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void hookMethod(Member member, XposedBridge.AdditionalHookInfo additionalHookInfo) {
        HookMaker hookMaker;
        synchronized (DynamicBridge.class) {
            if (checkMember(member)) {
                if (hookedInfo.containsKey(member) || entityMap.containsKey(member)) {
                    DexLog.m8324w("already hook method:" + member.toString());
                    return;
                }
                if (dexPathInited.compareAndSet(false, true)) {
                    dexDir = new File(XposedCompat.getCacheDir().getAbsolutePath(), "/sandxposed/");
                    if (!dexDir.exists()) {
                        dexDir.mkdirs();
                    }
                }
                Trace.beginSection("SandHook-Xposed");
                long currentTimeMillis = System.currentTimeMillis();
                String str = null;
                HookMethodEntity hookMethodEntity = (!XposedCompat.useInternalStub || HookBlackList.canNotHookByStub(member) || HookBlackList.canNotHookByBridge(member)) ? null : HookStubManager.getHookMethodEntity(member, additionalHookInfo);
                if (hookMethodEntity != null) {
                    SandHook.hook(new HookWrapper.HookEntity(member, hookMethodEntity.hook, hookMethodEntity.backup, false));
                    entityMap.put(member, hookMethodEntity);
                } else {
                    if (HookBlackList.canNotHookByBridge(member)) {
                        hookMaker = new HookerDexMaker();
                    } else {
                        hookMaker = defaultHookMaker;
                    }
                    ComposeClassLoader composeClassLoader = new ComposeClassLoader(DynamicBridge.class.getClassLoader(), member.getDeclaringClass().getClassLoader());
                    if (dexDir != null) {
                        str = dexDir.getAbsolutePath();
                    }
                    hookMaker.start(member, additionalHookInfo, composeClassLoader, str);
                    hookedInfo.put(member, hookMaker.getCallBackupMethod());
                }
                StringBuilder sb = new StringBuilder();
                sb.append("hook method <");
                sb.append(member.toString());
                sb.append("> cost ");
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append(" ms, by ");
                sb.append(hookMethodEntity != null ? "internal stub" : "dex maker");
                DexLog.m8329d(sb.toString());
                Trace.endSection();
            }
        }
    }
}
