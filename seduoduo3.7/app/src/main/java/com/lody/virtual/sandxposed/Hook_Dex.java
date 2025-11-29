package com.lody.virtual.sandxposed;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import android.util.Log;
import dalvik.system.DexFile;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/* loaded from: classes2.dex */
public class Hook_Dex {
    public static String bytesToHexString(byte[] bArr, int i) {
        StringBuffer stringBuffer = new StringBuffer(i);
        for (int i2 = 0; i2 < i; i2++) {
            String hexString = Integer.toHexString(bArr[i2] & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }

    public static boolean dexinlist(List<byte[]> list, byte[] bArr) {
        for (byte[] bArr2 : list) {
            if (bArr2.equals(bArr)) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<String> getClassNameList(ClassLoader classLoader) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Object objectField = getObjectField(getObjectField(classLoader, "pathList"), "dexElements");
            int length = Array.getLength(objectField);
            for (int i = 0; i < length; i++) {
                Enumeration<String> entries = ((DexFile) getObjectField(Array.get(objectField, i), "dexFile")).entries();
                while (entries.hasMoreElements()) {
                    arrayList.add(entries.nextElement());
                }
            }
        } catch (Exception e) {
            Log.e("wocao", e.getMessage());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static Object getObjectField(Object obj, String str) {
        Class<?> cls = obj.getClass();
        while (!cls.getName().equals(Object.class.getName())) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static void hook(Context context) {
        Log.e("wocao", "the package is:" + context.getPackageName());
        final String packageName = context.getPackageName();
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.android.dex.Dex");
            if (loadClass != null) {
                Log.e("wocao", "find the class");
                XposedHelpers.m6079b(loadClass, "getBytes", new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.Hook_Dex.1
                    @Override // de.robv.android.xposed.XC_MethodHook
                    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                        super.afterHookedMethod(methodHookParam);
                        byte[] bArr = (byte[]) methodHookParam.m6120a();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("wocao".getBytes());
                        if (bArr != null && !Hook_Dex.dexinlist(arrayList, bArr)) {
                            Hook_Dex.writeByte(bArr, Environment.getExternalStorageDirectory().getPath() + "/" + packageName + bArr.length + ".dex");
                            arrayList.add(bArr);
                        }
                    }
                });
            } else {
                Log.e("wocao", "not find the class");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void loadClass(Application application) {
        for (String str : getClassNameList(application.getBaseContext().getClassLoader())) {
            ClassLoader classLoader = application.getBaseContext().getClassLoader();
            try {
                if (!str.contains("android")) {
                    classLoader.loadClass(str);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public static void writeByte(byte[] bArr, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
