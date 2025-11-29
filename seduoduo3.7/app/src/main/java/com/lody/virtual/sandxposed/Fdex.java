package com.lody.virtual.sandxposed;

import android.app.Application;
import android.os.Environment;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class Fdex {
    public Class Dex;
    public Method Dex_getBytes;
    public Method getDex;

    public Fdex() {
        this.getDex = null;
        try {
            this.Dex = Class.forName("com.android.dex.Dex");
            this.Dex_getBytes = this.Dex.getDeclaredMethod("getBytes", new Class[0]);
            this.getDex = Class.forName("java.lang.Class").getDeclaredMethod("getDex", new Class[0]);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
    }

    public void fdex(Application application) {
        if (application != null) {
            final String packageName = application.getPackageName();
            try {
                XposedHelpers.m6079b(application.getBaseContext().getClassLoader().loadClass("java.lang.ClassLoader"), "loadClass", String.class, Boolean.TYPE, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.Fdex.1
                    @Override // de.robv.android.xposed.XC_MethodHook
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                        super.afterHookedMethod(methodHookParam);
                        Class cls = (Class) methodHookParam.m6120a();
                        if (cls != null) {
                            String name = cls.getName();
                            Fdex.this.mLog("class：" + name);
                            Fdex fdex = Fdex.this;
                            byte[] bArr = (byte[]) fdex.Dex_getBytes.invoke(fdex.getDex.invoke(cls, new Object[0]), new Object[0]);
                            if (bArr == null) {
                                Fdex.this.mLog("back null");
                                return;
                            }
                            Fdex.this.mLog("run");
                            ArrayList arrayList = new ArrayList();
                            arrayList.add("wocao".getBytes());
                            if (bArr != null && !Hook_Dex.dexinlist(arrayList, bArr)) {
                                String str = Environment.getExternalStorageDirectory().getPath() + "/fdex/" + packageName + bArr.length + ".dex";
                                Fdex.this.mLog(str);
                                Fdex.this.writeByte(bArr, new File(str).getAbsolutePath());
                                arrayList.add(bArr);
                            }
                        }
                    }
                });
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public void mLog(String str) {
        Log.i("sandxposed222:", str);
    }

    public void writeByte(byte[] bArr, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
