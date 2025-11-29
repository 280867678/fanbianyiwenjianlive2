package com.lody.virtual.sandxposed;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import com.swift.sandhook.xposedcompat.utils.FileUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsConfig;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class EnvironmentSetup {
    public static final LinkedList<String> pListCrashBlocker = new LinkedList<>(Arrays.asList(DexLoader.TENCENT_PACKAGE_PREFIX, "com.netease", "com.eg.android.AlipayGphone", "com.taobao", "com.tmall"));

    public static void init(Context context, String str, String str2) {
        initSystemProp(context);
        if (!is_HookCrash(str)) {
            remove360(context, str2);
            remove(context, str2);
            removeUri(context, "");
            initForSpecialApps(context, str);
        }
    }

    public static void initForSpecialApps(Context context, String str) {
        if (is_HookCrash(str)) {
            if (str.startsWith(TbsConfig.APP_WX)) {
                File file = new File(context.getApplicationInfo().dataDir);
                File file2 = new File(file, "tinker");
                File file3 = new File(file, "tinker_temp");
                File file4 = new File(file, "tinker_server");
                try {
                    FileUtils.delete(file2);
                    FileUtils.delete(file3);
                    FileUtils.delete(file4);
                } catch (Exception unused) {
                }
            }
            new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.EnvironmentSetup.4
                @Override // de.robv.android.xposed.XC_MethodHook
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.beforeHookedMethod(methodHookParam);
                    methodHookParam.m6119a((Object) null);
                }
            };
        }
    }

    @SuppressLint({"SdCardPath"})
    public static void initSystemProp(Context context) {
        System.setProperty("vxp", "1");
        String parent = new File(context.getApplicationInfo().dataDir).getParent();
        if (parent == null) {
            parent = "/data/data/us.ljj.vip01/cache/";
        }
        System.setProperty("vxp_user_dir", parent);
        System.setProperty("sandvxp", "1");
    }

    public static boolean is_HookCrash(String str) {
        Iterator<String> it = pListCrashBlocker.iterator();
        while (it.hasNext() && !str.startsWith(it.next())) {
        }
        return false;
    }

    public static void myfindAndHookMethod(String str, Context context, String str2, Object obj, Object obj2) {
        try {
            XposedHelpers.m6086a(str, context.getClassLoader(), str2, obj, obj2, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.EnvironmentSetup.1
                @Override // de.robv.android.xposed.XC_MethodHook
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.afterHookedMethod(methodHookParam);
                }

                @Override // de.robv.android.xposed.XC_MethodHook
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    methodHookParam.m6119a(new Object());
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void remove(Context context, String str) {
        myfindAndHookMethod("mutil.OnlineDialog", context, "show", Activity.class, String.class);
        myfindAndHookMethod("qyma.app.Dialog", context, "ShowDialog", Context.class, Activity.class);
        myfindAndHookMethod("mutil.OnlineDialog", context, "run", Activity.class, String.class);
        myfindAndHookMethod("RatCrack.Dialog", context, "ShowDialog", Context.class, Activity.class);
        myfindAndHookMethod("sufxnb.app.Dialog", context, "ShowDialog", Context.class, Activity.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "show", Activity.class, String.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "run", Activity.class, String.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "show", Context.class, Activity.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "run", Context.class, Activity.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "ShowDialog", Activity.class, String.class);
        myfindAndHookMethod("cn.xk.dialog.dialog.Share", context, "ShowDialog", Context.class, Activity.class);
    }

    public static void remove360(Context context, String str) {
        try {
            XposedHelpers.m6086a("com.stub.StubApp", context.getClassLoader(), "ᵢˋ", Context.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.EnvironmentSetup.2
                @Override // de.robv.android.xposed.XC_MethodHook
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.afterHookedMethod(methodHookParam);
                    Context context2 = (Context) methodHookParam.f35125c[0];
                    context2.getClassLoader();
                    XposedBridge.m6107a("wanshiwuxp:zhongzhi 111com.stub.StubApp");
                    EnvironmentSetup.remove(context2, "");
                    EnvironmentSetup.removeUri(context2, "");
                }
            });
        } catch (Throwable unused) {
        }
        try {
            XposedHelpers.m6086a("com.baidu.protect.StubApplication", context.getClassLoader(), "attachBaseContext", Context.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.EnvironmentSetup.3
                @Override // de.robv.android.xposed.XC_MethodHook
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.afterHookedMethod(methodHookParam);
                    Context context2 = (Context) methodHookParam.f35125c[0];
                    context2.getClassLoader();
                    XposedBridge.m6107a("wanshiwuxp:zhongzhi 111com.stub.StubApp");
                    EnvironmentSetup.remove(context2, "");
                    EnvironmentSetup.removeUri(context2, "");
                }
            });
        } catch (Throwable unused2) {
        }
    }

    public static void removeUri(Context context, String str) {
        try {
            new HttpReplace().removeUri(context);
        } catch (Throwable unused) {
        }
    }
}
