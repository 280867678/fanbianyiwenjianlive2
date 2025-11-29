package com.seven.movie.hotfix.fix;

import android.content.Context;
import android.util.Log;
import com.common.use.util.ArrayUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class FixDexUtils {
    public static void loadDex(Context context) {
        File dir;
        ClassNotFoundException e;
        NoSuchFieldException e2;
        IllegalAccessException e3;
        Exception e4;
        Throwable th;
        StringBuilder sb;
        String str = "dexElements";
        String str2 = "pathList";
        checkCache(context);
        File[] listFiles = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0).listFiles();
        String str3 = dir.getAbsolutePath() + File.separator + "cache_odex";
        FileUtils.createOrExistsDir(str3);
        Log.i("HotFix", "load hotfix dex !");
        for (File file : listFiles) {
            Log.i("HotFix", "hotfix file:" + file.getAbsolutePath());
            if (file.getAbsolutePath().startsWith("classes") || file.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                DexClassLoader dexClassLoader = new DexClassLoader(file.getAbsolutePath(), str3, null, context.getClassLoader());
                PathClassLoader pathClassLoader = (PathClassLoader) context.getClassLoader();
                try {
                    Field declaredField = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField(str2);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(pathClassLoader);
                    Field declaredField2 = obj.getClass().getDeclaredField(str);
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    Field declaredField3 = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField(str2);
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(dexClassLoader);
                    Field declaredField4 = obj3.getClass().getDeclaredField(str);
                    declaredField4.setAccessible(true);
                    Object obj4 = declaredField4.get(obj3);
                    Class<?> componentType = obj2.getClass().getComponentType();
                    int length = Array.getLength(obj2);
                    int length2 = Array.getLength(obj4);
                    str = str;
                    try {
                        sb = new StringBuilder();
                        str2 = str2;
                    } catch (ClassNotFoundException e5) {
                        e = e5;
                        str2 = str2;
                        e.printStackTrace();
                    } catch (IllegalAccessException e6) {
                        e3 = e6;
                        str2 = str2;
                        e3.printStackTrace();
                    } catch (NoSuchFieldException e7) {
                        e2 = e7;
                        str2 = str2;
                        e2.printStackTrace();
                    } catch (Exception e8) {
                        e4 = e8;
                        str2 = str2;
                        e4.printStackTrace();
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = str2;
                        th.printStackTrace();
                    }
                    try {
                        sb.append("systemDexCount = ");
                        sb.append(length);
                        sb.append(" , myDexCount = ");
                        sb.append(length2);
                        Log.i("HotFix", sb.toString());
                        Object newInstance = Array.newInstance(componentType, length + length2);
                        for (int i = 0; i < length2; i++) {
                            Array.set(newInstance, i, Array.get(obj4, i));
                        }
                        for (int i2 = 0; i2 < length; i2++) {
                            Array.set(newInstance, i2 + length2, Array.get(obj2, i2));
                        }
                        declaredField2.set(obj, newInstance);
                    } catch (ClassNotFoundException e9) {
                        e = e9;
                        e.printStackTrace();
                    } catch (IllegalAccessException e10) {
                        e3 = e10;
                        e3.printStackTrace();
                    } catch (NoSuchFieldException e11) {
                        e2 = e11;
                        e2.printStackTrace();
                    } catch (Exception e12) {
                        e4 = e12;
                        e4.printStackTrace();
                    } catch (Throwable th3) {
                        th = th3;
                        th.printStackTrace();
                    }
                } catch (ClassNotFoundException e13) {
                    e = e13;
                    str = str;
                } catch (IllegalAccessException e14) {
                    e3 = e14;
                    str = str;
                } catch (NoSuchFieldException e15) {
                    e2 = e15;
                    str = str;
                } catch (Exception e16) {
                    e4 = e16;
                    str = str;
                } catch (Throwable th4) {
                    th = th4;
                    str = str;
                }
            } else {
                str = str;
                str2 = str2;
            }
        }
    }

    public static List<String> searchPatchFile(Context context) {
        File[] listFiles = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0).listFiles();
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                arrayList.add(file.getName());
            }
        }
        return arrayList;
    }

    public static void checkCache(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (!StringUtils.isEmpty(str)) {
                List<String> searchPatchFile = searchPatchFile(context);
                if (!ArrayUtils.isEmpty(searchPatchFile)) {
                    for (String str2 : searchPatchFile) {
                        if (!str2.startsWith(str)) {
                            File dir = context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
                            FileUtils.delete(dir.getAbsolutePath() + "/" + str2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("hotfix del file");
                            sb.append(str2);
                            Log.i("HotFix", sb.toString());
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void cleanDexCache(Context context) {
        File[] listFiles;
        for (File file : context.getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0).listFiles()) {
            if (file.getAbsolutePath().endsWith(ShareConstants.DEX_SUFFIX)) {
                FileUtils.delete(file);
            }
        }
    }
}
