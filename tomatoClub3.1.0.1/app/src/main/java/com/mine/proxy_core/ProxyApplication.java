package com.mine.proxy_core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ProxyApplication extends Application {
    private String a;
    private String b = ProxyApplication.class.getSimpleName();
    boolean c;
    Application d;

    private void a(List<File> list, File file) throws Exception {
        Log.i(this.b, "loadDex方法");
        Object obj = a.a(getClassLoader(), "pathList").get(getClassLoader());
        Field a = a.a(obj, "dexElements");
        Object[] objArr = (Object[]) a.get(obj);
        Object[] objArr2 = (Object[]) a.a(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, list, file, new ArrayList());
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), objArr.length + objArr2.length);
        System.arraycopy(objArr, 0, objArr3, 0, objArr.length);
        System.arraycopy(objArr2, 0, objArr3, objArr.length, objArr2.length);
        a.set(obj, objArr3);
    }

    private void b() {
        try {
            Bundle bundle = getPackageManager().getApplicationInfo(getPackageName(), 128).metaData;
            if (bundle != null) {
                if (bundle.containsKey("app_name")) {
                    this.a = bundle.getString("app_name");
                    String str = this.b;
                    Log.i(str, "app_name : " + this.a);
                }
                if (bundle.containsKey("app_version")) {
                    bundle.getString("app_version");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        b();
        File file = new File(getApplicationInfo().sourceDir);
        String str = this.b;
        Log.i(str, "apkFile : " + file.getAbsolutePath());
        int i = 0;
        File dir = getDir("proxy", 0);
        File file2 = new File(dir, "app");
        File file3 = new File(file2, "dexDir");
        String str2 = this.b;
        Log.i(str2, "versionDir : " + dir);
        String str3 = this.b;
        Log.i(str3, "appDir : " + file2);
        String str4 = this.b;
        Log.i(str4, "dexDir : " + file3);
        ArrayList arrayList = new ArrayList();
        if (!file3.exists() || file3.list().length == 0) {
            b.a(file, file2);
            File[] listFiles = file2.listFiles();
            int length = listFiles.length;
            while (i < length) {
                File file4 = listFiles[i];
                String name = file4.getName();
                if (name.endsWith(".dex") && !TextUtils.equals(name, "classes.dex")) {
                    try {
                        byte[] a = a.a(a.a(file4), a.a);
                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                        fileOutputStream.write(a);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        arrayList.add(file4);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                i++;
            }
        } else {
            File[] listFiles2 = file3.listFiles();
            int length2 = listFiles2.length;
            while (i < length2) {
                arrayList.add(listFiles2[i]);
                i++;
            }
        }
        String str5 = this.b;
        Log.i(str5, "dexFiles : " + arrayList.toString());
        try {
            a(arrayList, dir);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return !TextUtils.isEmpty(this.a) ? "" : super.getPackageName();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Log.i(this.b, "onCreate方法");
        try {
            a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a() throws Exception {
        if (!this.c && !TextUtils.isEmpty(this.a)) {
            Log.i(this.b, "bindRealApplicatin方法");
            Context baseContext = getBaseContext();
            this.d = (Application) Class.forName(this.a).newInstance();
            Method declaredMethod = Application.class.getDeclaredMethod("attach", Context.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.d, baseContext);
            Class<?> cls = Class.forName("android.app.ContextImpl");
            Field declaredField = cls.getDeclaredField("mOuterContext");
            declaredField.setAccessible(true);
            declaredField.set(baseContext, this.d);
            Field declaredField2 = cls.getDeclaredField("mMainThread");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(baseContext);
            Class<?> cls2 = Class.forName("android.app.ActivityThread");
            Field declaredField3 = cls2.getDeclaredField("mInitialApplication");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, this.d);
            Field declaredField4 = cls2.getDeclaredField("mAllApplications");
            declaredField4.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField4.get(obj);
            arrayList.remove(this);
            arrayList.add(this.d);
            Field declaredField5 = cls.getDeclaredField("mPackageInfo");
            declaredField5.setAccessible(true);
            Object obj2 = declaredField5.get(baseContext);
            Class<?> cls3 = Class.forName("android.app.LoadedApk");
            Field declaredField6 = cls3.getDeclaredField("mApplication");
            declaredField6.setAccessible(true);
            declaredField6.set(obj2, this.d);
            Field declaredField7 = cls3.getDeclaredField("mApplicationInfo");
            declaredField7.setAccessible(true);
            ((ApplicationInfo) declaredField7.get(obj2)).className = this.a;
            this.d.onCreate();
            this.c = true;
        }
    }
}
