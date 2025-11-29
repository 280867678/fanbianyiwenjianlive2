package com.lody.virtual.sandxposed;

import android.content.Context;
import android.util.Log;
import dalvik.system.DexClassLoader;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* loaded from: classes2.dex */
public class Hook implements InvocationHandler {
    public static volatile String InvokPackage;
    public static volatile String MODEL;
    public DexClassLoader mDexClassLoader;
    public Class<?> mHttpLoggingInterceptor;
    public Class<?> mLoggerClass;
    public Context mOtherContext;
    public XSharedPreferences shared;
    public String INTERCEPTORPATH = "/storage/emulated/0/OkHttpCat/bbb.dex";
    public String OUTRPATH = "/storage/emulated/0/OkHttpCat/Out";
    public volatile ClassLoader mLoader = null;
    public Class<?> OkHttpBuilder = null;
    public Class<?> OkHttpClient = null;
    public String ClassPath = "okhttp3.OkHttpClient$Builder";
    public int flag = 0;
    public int flag1 = 0;
    public int interceptorsFlage = 0;
    public String TARGET_APP = "sandxposed222:";

    /* JADX INFO: Access modifiers changed from: private */
    public void AddInterceptors(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            if (this.interceptorsFlage == 0) {
                mLog(" nadaole interceptors ");
                ((List) XposedHelpers.m6076b(methodHookParam.thisObject, "interceptors")).add(getHttpLoggingInterceptor());
                this.interceptorsFlage = 1;
            }
        } catch (Exception e) {
            mLog("Hook l build chucuole " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void HookOKClient() {
        if (this.OkHttpBuilder == null) {
            this.OkHttpBuilder = XposedHelpers.m6087a("java.net.HttpURLConnection", this.mLoader);
        }
        if (this.OkHttpBuilder != null && this.flag1 == 0) {
            mLog("find Builder class ");
            invoke();
            this.flag1 = 1;
        }
    }

    private Object InitInterceptor(boolean z) throws InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException, ClassNotFoundException {
        Object obj;
        Object obj2;
        mLog("拿到  HttpLoggingInterceptor 和 logger ");
        if (z) {
            obj = Proxy.newProxyInstance(this.mDexClassLoader, new Class[]{this.mLoggerClass}, this);
        } else {
            obj = Proxy.newProxyInstance(this.mLoader, new Class[]{this.mLoggerClass}, this);
        }
        mLog("拿到  动态代理的 class");
        Object newInstance = this.mHttpLoggingInterceptor.getConstructor(this.mLoggerClass).newInstance(obj);
        mLog("拿到  拦截器的实体类  ");
        if (z) {
            obj2 = this.mDexClassLoader.loadClass("okhttp3.logging.HttpLoggingInterceptor$Level").getEnumConstants()[3];
        } else {
            obj2 = this.mLoader.loadClass("okhttp3.logging.HttpLoggingInterceptor$Level").getEnumConstants()[3];
        }
        mLog("拿到  Level 枚举   ");
        XposedHelpers.m6096a(this.mHttpLoggingInterceptor, "setLevel", (Class<?>[]) new Class[]{obj2.getClass()}).invoke(newInstance, obj2);
        mLog("设置成功  ");
        return newInstance;
    }

    private void getAllMethod(Class<?> cls) {
        for (Method method : cls.getMethods()) {
            mLog(method.getName());
        }
    }

    private Object getHttpLoggingInterceptor() {
        try {
            this.mHttpLoggingInterceptor = Class.forName("okhttp3.logging.HttpLoggingInterceptor", true, this.mLoader);
            this.mLoggerClass = Class.forName("okhttp3.logging.HttpLoggingInterceptor$Logger", true, this.mLoader);
            if (this.mHttpLoggingInterceptor == null || this.mLoggerClass == null) {
                return null;
            }
            mLog("拿到了 拦截器 log");
            return InitInterceptor(false);
        } catch (ClassNotFoundException e) {
            mLog("拦截器初始化出现异常  ClassNotFoundException  " + e.getMessage());
            mLog("开始 动态加载 ");
            return initLoggingInterceptor();
        } catch (IllegalAccessException e2) {
            mLog("拦截器初始化出现异常  IllegalAccessException  " + e2.getMessage());
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            mLog("拦截器初始化出现异常  InstantiationException  " + e3.getMessage());
            e3.printStackTrace();
            return null;
        } catch (NoSuchMethodException e4) {
            mLog("拦截器初始化出现异常  NoSuchMethodException  " + e4.getMessage());
            e4.printStackTrace();
            return null;
        } catch (InvocationTargetException e5) {
            mLog("拦截器初始化出现异常  InvocationTargetException  " + e5.getMessage());
            e5.printStackTrace();
            return null;
        }
    }

    private Object initLoggingInterceptor() {
        File dir = this.mOtherContext.getDir("dex", 0);
        mLog("dexOutputDir  dex  666 " + dir.getAbsolutePath());
        this.mDexClassLoader = new DexClassLoader(this.INTERCEPTORPATH, dir.getAbsolutePath(), null, this.mLoader);
        try {
            this.mHttpLoggingInterceptor = this.mDexClassLoader.loadClass("okhttp3.logging.HttpLoggingInterceptor");
            this.mLoggerClass = this.mDexClassLoader.loadClass("okhttp3.logging.HttpLoggingInterceptor$Logger");
            if (!(this.mLoggerClass == null || this.mHttpLoggingInterceptor == null)) {
                mLog("动态 加载 classloader 成功 ");
                return InitInterceptor(true);
            }
        } catch (ClassNotFoundException e) {
            mLog("动态 加载异常  ClassNotFoundException" + e.getMessage());
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            mLog("动态 加载异常  IllegalAccessException" + e2.getMessage());
            e2.printStackTrace();
        } catch (InstantiationException e3) {
            mLog("动态 加载异常  InstantiationException" + e3.getMessage());
            e3.printStackTrace();
        } catch (NoSuchMethodException e4) {
            mLog("动态 加载异常  NoSuchMethodException" + e4.getMessage());
            e4.printStackTrace();
        } catch (InvocationTargetException e5) {
            mLog("动态 加载异常  InvocationTargetException" + e5.getMessage());
            e5.printStackTrace();
        }
        return null;
    }

    private void invoke() {
        mLog("find okhttp  hook  begin");
        if (MODEL.equals("1")) {
            XposedHelpers.m6079b(this.OkHttpBuilder, "build", new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.Hook.1
                @Override // de.robv.android.xposed.XC_MethodHook
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.beforeHookedMethod(methodHookParam);
                    Hook.this.mLog("Hook   build hanshu ");
                    Hook.this.AddInterceptors(methodHookParam);
                }
            });
        } else if (MODEL.equals("2")) {
            XposedHelpers.m6093a(this.OkHttpBuilder, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.Hook.2
                @Override // de.robv.android.xposed.XC_MethodHook
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    super.afterHookedMethod(methodHookParam);
                    Hook.this.mLog("Hook gouzao  ");
                    Hook.this.AddInterceptors(methodHookParam);
                }
            });
        }
    }

    public void HookAttach(Context context) {
        this.mLoader = context.getClassLoader();
        HookOKClient();
    }

    public void mLog(String str) {
        String str2 = this.TARGET_APP;
        Log.i(str2, "xuhu：" + str);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        mLog("XposedInto===" + ((String) objArr[0]));
        return null;
    }
}
