package com.junge.algorithmAide.hook;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.os.Process;
import android.util.Log;
import b.c.a.a.o;
import b.c.a.a.p;
import b.c.a.g.c;
import b.c.a.g.d;
import b.c.a.g.e;
import b.c.a.g.f;
import b.c.a.g.g;
import b.c.a.g.h;
import b.c.a.g.i;
import b.c.a.g.j;
import b.c.a.g.k;
import b.c.a.g.l;
import b.c.a.g.m;
import b.c.a.g.q;
import b.c.a.g.r;
import b.c.a.g.s;
import b.c.a.g.t;
import b.c.a.g.u;
import b.c.a.g.v;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.security.Key;
import java.security.MessageDigest;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public class MainHook implements IXposedHookLoadPackage {

    /* loaded from: classes.dex */
    public class a extends XC_MethodHook {
        public a(MainHook mainHook) {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            methodHookParam.setResult(Boolean.TRUE);
        }
    }

    /* loaded from: classes.dex */
    public class b extends XC_MethodHook {
        public b(MainHook mainHook) {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) methodHookParam.getResult();
            for (int i = 0; i < stackTraceElementArr.length; i++) {
                String className = stackTraceElementArr[i].getClassName();
                if (className.contains(".xposed") || className.contains("Xposed")) {
                    XposedHelpers.setObjectField(stackTraceElementArr[i], "declaringClass", className.replace(".xposed", ".JungeSpoxed").replace("Xposed", "JungeSpoxed"));
                }
            }
            methodHookParam.setResult(stackTraceElementArr);
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        String str = loadPackageParam.packageName;
        try {
            loadPackageParam.classLoader.loadClass("com.junge.algorithmAide.hook.Tools");
            XposedHelpers.findAndHookMethod("com.junge.algorithmAide.hook.Tools", loadPackageParam.classLoader, "isModuleActive", new Object[]{new a(this)});
        } catch (Exception unused) {
        }
        try {
            if (f.a("config", str, false)) {
                XposedBridge.log("开始Hook");
                XposedBridge.hookAllMethods(Throwable.class, "getStackTrace", new b(this));
                t tVar = new t(loadPackageParam);
                boolean a2 = f.a(str, "digestSwitch", false);
                boolean a3 = f.a(str, "cipherSwitch", false);
                boolean a4 = f.a(str, "macSwitch", false);
                boolean a5 = f.a(str, "fileSwitch", false);
                if (a2) {
                    s sVar = new s();
                    XposedHelpers.findAndHookMethod(MessageDigest.class, "update", new Object[]{byte[].class, new q(sVar, 2048L)});
                    XposedBridge.hookAllMethods(MessageDigest.class, "digest", new r(sVar, 2048L));
                }
                if (a4) {
                    k kVar = new k();
                    XposedHelpers.findAndHookMethod(Mac.class, "init", new Object[]{Key.class, new g(kVar)});
                    XposedHelpers.findAndHookMethod(Mac.class, "init", new Object[]{Key.class, AlgorithmParameterSpec.class, new h(kVar)});
                    XposedHelpers.findAndHookMethod(Mac.class, "doFinal", new Object[]{new i(kVar)});
                    XposedBridge.hookAllMethods(Mac.class, "update", new j(kVar));
                }
                if (a3) {
                    e eVar = new e();
                    Class cls = Integer.TYPE;
                    XposedHelpers.findAndHookMethod(Cipher.class, "init", new Object[]{cls, Key.class, new b.c.a.g.a(eVar)});
                    XposedHelpers.findAndHookMethod(Cipher.class, "init", new Object[]{cls, Key.class, AlgorithmParameterSpec.class, new b.c.a.g.b(eVar)});
                    XposedBridge.hookAllMethods(Cipher.class, "doFinal", new c(eVar));
                    XposedBridge.hookAllMethods(Cipher.class, "update", new d(eVar));
                }
                if (a5) {
                    XposedBridge.hookAllConstructors(File.class, new l(File.class.getName(), "文件访问", "", true));
                }
                XposedHelpers.findAndHookMethod(ClassLoader.class, "loadClass", new Object[]{String.class, Boolean.TYPE, new u(tVar)});
                if (f.a(str, "logSwitch", false)) {
                    XposedBridge.hookAllMethods(Log.class, "i", new l("android.util.Log", "Log.i", "0"));
                    XposedBridge.hookAllMethods(Log.class, "d", new l("android.util.Log", "Log.d", "0"));
                    XposedBridge.hookAllMethods(Log.class, "w", new l("android.util.Log", "Log.w", "0"));
                    XposedBridge.hookAllMethods(Log.class, "e", new l("android.util.Log", "Log.e", "0"));
                }
                if (f.a(str, "exitSwitch", false)) {
                    XposedBridge.hookAllMethods(System.class, "exit", new l("System", "结束程序-exit", "", false, true));
                    XposedBridge.hookAllMethods(Process.class, "killProcess", new l("android.os.Process", "结束程序-killProcess", "", false, true));
                    XposedBridge.hookAllMethods(Process.class, "killProcessQuiet", new l("android.os.Process", "结束程序-killProcessQuiet", "", false, true));
                    XposedBridge.hookAllMethods(Process.class, "killProcessGroup", new l("android.os.Process", "结束程序-killProcessGroup", "", false, true));
                    XposedBridge.hookAllMethods(Runtime.class, "exit", new l("Runtime", "结束程序-exit", "", false, true));
                    XposedBridge.hookAllMethods(ActivityManager.class, "killBackgroundProcesses", new l("android.app.ActivityManager", "结束程序-killBackgroundProcesses", "", false, true));
                    XposedBridge.hookAllMethods(Activity.class, "finish", new v(tVar));
                }
                if (f.a(str, "dialogSwitch", false)) {
                    XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new o(new p())});
                }
                if (f.a(str, "justTrustMePlushSwitch", false)) {
                    new m().handleLoadPackage(loadPackageParam);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
