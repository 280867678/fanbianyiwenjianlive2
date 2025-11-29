package com.seven.movie.hotfix.fix;

import android.content.Context;
import android.util.Log;
import com.common.use.util.ArrayUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class FixDexUtils {
    public static void loadDex(Context context) {
        String str;
        String str2;
        ClassNotFoundException e;
        NoSuchFieldException e2;
        IllegalAccessException e3;
        Exception e4;
        Throwable th;
        String str3 = "dexElements";
        String str4 = "pathList";
        String str5 = "dalvik.system.BaseDexClassLoader";
        checkCache(context);
        File dir = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
        File[] listFiles = dir.listFiles();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(dir.getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("cache_odex");
        String stringBuilder2 = stringBuilder.toString();
        FileUtils.createOrExistsDir(stringBuilder2);
        String str6 = "HotFix";
        Log.i(str6, "load hotfix dex !");
        int length = listFiles.length;
        int i = 0;
        while (i < length) {
            dir = listFiles[i];
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("hotfix file:");
            stringBuilder3.append(dir.getAbsolutePath());
            Log.i(str6, stringBuilder3.toString());
            if (!dir.getAbsolutePath().startsWith("classes")) {
                if (!dir.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                    str = str3;
                    str2 = str4;
                    i++;
                    str3 = str;
                    str4 = str2;
                }
            }
            DexClassLoader dexClassLoader = new DexClassLoader(dir.getAbsolutePath(), stringBuilder2, null, context.getClassLoader());
            PathClassLoader pathClassLoader = (PathClassLoader) context.getClassLoader();
            try {
                StringBuilder stringBuilder4;
                Field declaredField = Class.forName(str5).getDeclaredField(str4);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(pathClassLoader);
                declaredField = obj.getClass().getDeclaredField(str3);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                Field declaredField2 = Class.forName(str5).getDeclaredField(str4);
                declaredField2.setAccessible(true);
                Object obj3 = declaredField2.get(dexClassLoader);
                declaredField2 = obj3.getClass().getDeclaredField(str3);
                declaredField2.setAccessible(true);
                obj3 = declaredField2.get(obj3);
                Class componentType = obj2.getClass().getComponentType();
                int length2 = Array.getLength(obj2);
                int length3 = Array.getLength(obj3);
                str = str3;
                try {
                    stringBuilder4 = new StringBuilder();
                    str2 = str4;
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    str2 = str4;
                    e.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (NoSuchFieldException e6) {
                    e2 = e6;
                    str2 = str4;
                    e2.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (IllegalAccessException e7) {
                    e3 = e7;
                    str2 = str4;
                    e3.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (Exception e8) {
                    e4 = e8;
                    str2 = str4;
                    e4.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (Throwable th2) {
                    th = th2;
                    str2 = str4;
                    th.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                }
                try {
                    int i2;
                    stringBuilder4.append("systemDexCount = ");
                    stringBuilder4.append(length2);
                    stringBuilder4.append(" , myDexCount = ");
                    stringBuilder4.append(length3);
                    Log.i(str6, stringBuilder4.toString());
                    Object newInstance = Array.newInstance(componentType, length2 + length3);
                    for (i2 = 0; i2 < length3; i2++) {
                        Array.set(newInstance, i2, Array.get(obj3, i2));
                    }
                    for (i2 = 0; i2 < length2; i2++) {
                        Array.set(newInstance, i2 + length3, Array.get(obj2, i2));
                    }
                    declaredField.set(obj, newInstance);
                } catch (ClassNotFoundException e9) {
                    e = e9;
                    e.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (NoSuchFieldException e10) {
                    e2 = e10;
                    e2.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (IllegalAccessException e11) {
                    e3 = e11;
                    e3.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (Exception e12) {
                    e4 = e12;
                    e4.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                    i++;
                    str3 = str;
                    str4 = str2;
                }
            } catch (ClassNotFoundException e13) {
                e = e13;
                str = str3;
                str2 = str4;
                e.printStackTrace();
                i++;
                str3 = str;
                str4 = str2;
            } catch (NoSuchFieldException e14) {
                e2 = e14;
                str = str3;
                str2 = str4;
                e2.printStackTrace();
                i++;
                str3 = str;
                str4 = str2;
            } catch (IllegalAccessException e15) {
                e3 = e15;
                str = str3;
                str2 = str4;
                e3.printStackTrace();
                i++;
                str3 = str;
                str4 = str2;
            } catch (Exception e16) {
                e4 = e16;
                str = str3;
                str2 = str4;
                e4.printStackTrace();
                i++;
                str3 = str;
                str4 = str2;
            } catch (Throwable th4) {
                th = th4;
                str = str3;
                str2 = str4;
                th.printStackTrace();
                i++;
                str3 = str;
                str4 = str2;
            }
            i++;
            str3 = str;
            str4 = str2;
        }
    }

    public static List<String> searchPatchFile(Context context) {
        int i = 0;
        context = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0).listFiles();
        List<String> arrayList = new ArrayList();
        int length = context.length;
        while (i < length) {
            File file = context[i];
            if (file.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                arrayList.add(file.getName());
            }
            i++;
        }
        return arrayList;
    }

    public static void checkCache(Context context) {
        try {
            Object obj = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (!StringUtils.isEmpty(obj)) {
                List<String> searchPatchFile = searchPatchFile(context);
                if (!ArrayUtils.isEmpty(searchPatchFile)) {
                    for (String str : searchPatchFile) {
                        if (!str.startsWith(obj)) {
                            File dir = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(dir.getAbsolutePath());
                            stringBuilder.append("/");
                            stringBuilder.append(str);
                            FileUtils.delete(stringBuilder.toString());
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("hotfix del file");
                            stringBuilder.append(str);
                            Log.i("HotFix", stringBuilder.toString());
                        }
                    }
                }
            }
        } catch (Context context2) {
            context2.printStackTrace();
        }
    }

    public static void cleanDexCache(Context context) {
        int i = 0;
        context = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0).listFiles();
        int length = context.length;
        while (i < length) {
            File file = context[i];
            if (file.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                FileUtils.delete(file);
            }
            i++;
        }
    }
}
