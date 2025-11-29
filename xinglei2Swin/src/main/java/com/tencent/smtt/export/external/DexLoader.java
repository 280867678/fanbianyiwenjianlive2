package com.tencent.smtt.export.external;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import dalvik.system.DexClassLoader;
import dalvik.system.VMStack;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

public class DexLoader {
    private static final String JAVACORE_PACKAGE_PREFIX = "org.chromium";
    private static final String TAF_PACKAGE_PREFIX = "com.taf";
    private static final String TAG = "DexLoader";
    private static final String TBS_FUSION_DEX = "tbs_jars_fusion_dex";
    private static final String TBS_WEBVIEW_DEX = "webview_dex";
    private static final String TENCENT_PACKAGE_PREFIX = "com.tencent";
    static boolean mCanUseDexLoaderProviderService = true;
    private static boolean mMttClassUseCorePrivate;
    private static boolean mUseSpeedyClassLoader;
    private static boolean mUseTbsCorePrivateClassLoader;
    private DexClassLoader mClassLoader;

    private static class TbsCorePrivateClassLoader extends DexClassLoader {
        public TbsCorePrivateClassLoader(String str, String str2, String str3, ClassLoader classLoader) {
            super(str, str2, str3, classLoader);
        }

        protected java.lang.Class<?> loadClass(java.lang.String r1, boolean r2) throws java.lang.ClassNotFoundException {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.export.external.DexLoader.TbsCorePrivateClassLoader.loadClass(java.lang.String, boolean):java.lang.Class<?>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            if (r5 == 0) goto L_0x0068;
            r0 = "org.chromium";
            r0 = r5.startsWith(r0);
            r1 = com.tencent.smtt.export.external.DexLoader.mMttClassUseCorePrivate;
            if (r1 == 0) goto L_0x0024;
            if (r0 != 0) goto L_0x0023;
            r0 = "com.tencent";
            r0 = r5.startsWith(r0);
            if (r0 != 0) goto L_0x0023;
            r0 = "com.taf";
            r0 = r5.startsWith(r0);
            if (r0 == 0) goto L_0x0021;
            goto L_0x0023;
            r0 = 0;
            goto L_0x0024;
            r0 = 1;
            if (r0 != 0) goto L_0x002b;
            r5 = super.loadClass(r5, r6);
            return r5;
            r0 = r4.findLoadedClass(r5);
            if (r0 != 0) goto L_0x0067;
            r1 = "DexLoader";
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r3 = "WebCoreClassLoader - loadClass(";
            r2.append(r3);
            r2.append(r5);
            r3 = ",";
            r2.append(r3);
            r2.append(r6);
            r6 = ")...";
            r2.append(r6);
            r6 = r2.toString();
            android.util.Log.d(r1, r6);
            r6 = r4.findClass(r5);
            r0 = r6;
            goto L_0x005b;
            if (r0 != 0) goto L_0x0067;
            r6 = r4.getParent();
            if (r6 == 0) goto L_0x0067;
            r0 = r6.loadClass(r5);
            return r0;
            r5 = super.loadClass(r5, r6);
            return r5;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.export.external.DexLoader.TbsCorePrivateClassLoader.loadClass(java.lang.String, boolean):java.lang.Class<?>");
        }
    }

    public DexLoader(Context context, String str, String str2) {
        this(context, new String[]{str}, str2);
    }

    public DexLoader(Context context, String[] strArr, String str) {
        this(null, context, strArr, str);
    }

    public DexLoader(Context context, String[] strArr, String str, DexLoader dexLoader) {
        ClassLoader classLoader = dexLoader.getClassLoader();
        for (String createDexClassLoader : strArr) {
            classLoader = createDexClassLoader(createDexClassLoader, str, context.getApplicationInfo().nativeLibraryDir, classLoader, context);
            this.mClassLoader = classLoader;
        }
    }

    public DexLoader(Context context, String[] strArr, String str, String str2) {
        ClassLoader classLoader = context.getClassLoader();
        String str3 = context.getApplicationInfo().nativeLibraryDir;
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(File.pathSeparator);
            stringBuilder.append(str2);
            str3 = stringBuilder.toString();
        }
        ClassLoader classLoader2 = classLoader;
        for (String createDexClassLoader : strArr) {
            classLoader2 = createDexClassLoader(createDexClassLoader, str, str3, classLoader2, context);
            this.mClassLoader = classLoader2;
        }
    }

    public DexLoader(String str, Context context, String[] strArr, String str2) {
        this(str, context, strArr, str2, null);
    }

    public DexLoader(String str, Context context, String[] strArr, String str2, Map<String, Object> map) {
        initTbsSettings(map);
        ClassLoader callingClassLoader = VMStack.getCallingClassLoader();
        if (callingClassLoader == null) {
            callingClassLoader = context.getClassLoader();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Set base classLoader for DexClassLoader: ");
        stringBuilder.append(callingClassLoader);
        Log.d("dexloader", stringBuilder.toString());
        ClassLoader classLoader = callingClassLoader;
        for (String createDexClassLoader : strArr) {
            classLoader = createDexClassLoader(createDexClassLoader, str2, str, classLoader, context);
            this.mClassLoader = classLoader;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private dalvik.system.DexClassLoader createDexClassLoader(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.ClassLoader r20, android.content.Context r21) {
        /*
        r16 = this;
        r1 = r17;
        r2 = r18;
        r3 = r19;
        r4 = r20;
        r5 = r21;
        r0 = "DexLoader";
        r6 = "";
        r7 = android.os.Build.VERSION.SDK_INT;
        r8 = 29;
        if (r7 < r8) goto L_0x01d8;
    L_0x0014:
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r7.append(r1);
        r8 = "_code";
        r7.append(r8);
        r7 = r7.toString();
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r1);
        r9 = "_name";
        r8.append(r9);
        r8 = r8.toString();
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r9.append(r1);
        r10 = "_display";
        r9.append(r10);
        r9 = r9.toString();
        r10 = 0;
        r11 = "tbs_oat_status";
        r11 = r5.getSharedPreferences(r11, r10);
        r12 = new java.io.File;
        r12.<init>(r1);
        r13 = new java.io.File;
        r14 = "tbs";
        r14 = r5.getDir(r14, r10);
        r15 = "core_private";
        r13.<init>(r14, r15);
        r15 = -1;
        r14 = r11.getInt(r7, r15);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r15 = r11.getString(r8, r6);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r10 = r11.getString(r9, r6);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r5 = r21.getPackageName();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r2 = r21.getPackageManager();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r3 = 0;
        r2 = r2.getPackageInfo(r5, r3);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r3 = r2.versionCode;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r2 = r2.versionName;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r5 = android.os.Build.DISPLAY;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.<init>();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = "createDexClassLoader,old VerisonCode=";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r15);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = ";newVersionCode=";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r3);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = "oldVersionName";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r15);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = ";newVersionName+";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r2);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = "oldDisplay";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r10);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = ";newDisplay=";
        r4.append(r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4.append(r5);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = r4.toString();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        android.util.Log.i(r0, r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        if (r3 != r14) goto L_0x00ce;
    L_0x00be:
        r1 = r2.equals(r15);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        if (r1 == 0) goto L_0x00ce;
    L_0x00c4:
        r1 = r5.equals(r10);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        if (r1 != 0) goto L_0x00cb;
    L_0x00ca:
        goto L_0x00ce;
    L_0x00cb:
        r14 = 0;
        goto L_0x01be;
    L_0x00ce:
        r1 = "version updated!,clear oat file";
        android.util.Log.e(r0, r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r14 = new com.tencent.smtt.utils.k;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1.<init>();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4 = r12.getName();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1.append(r4);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r4 = "_loading.lock";
        r1.append(r4);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r1 = r1.toString();	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r14.<init>(r13, r1);	 Catch:{ Exception -> 0x01c6, all -> 0x01c3 }
        r14.b();	 Catch:{ Exception -> 0x01c1 }
        r1 = -1;
        r1 = r11.getInt(r7, r1);	 Catch:{ Exception -> 0x01c1 }
        r4 = r11.getString(r8, r6);	 Catch:{ Exception -> 0x01c1 }
        r6 = r11.getString(r9, r6);	 Catch:{ Exception -> 0x01c1 }
        if (r3 != r1) goto L_0x010b;
    L_0x00ff:
        r1 = r2.equals(r4);	 Catch:{ Exception -> 0x01c1 }
        if (r1 == 0) goto L_0x010b;
    L_0x0105:
        r1 = r5.equals(r6);	 Catch:{ Exception -> 0x01c1 }
        if (r1 != 0) goto L_0x01be;
    L_0x010b:
        r1 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r4 = r12.getParent();	 Catch:{ Exception -> 0x01c1 }
        r6 = "oat";
        r1.<init>(r4, r6);	 Catch:{ Exception -> 0x01c1 }
        r4 = r12.getName();	 Catch:{ Exception -> 0x01c1 }
        r4 = getFileNameNoEx(r4);	 Catch:{ Exception -> 0x01c1 }
        r6 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c1 }
        r10.<init>();	 Catch:{ Exception -> 0x01c1 }
        r13 = r12.getName();	 Catch:{ Exception -> 0x01c1 }
        r10.append(r13);	 Catch:{ Exception -> 0x01c1 }
        r13 = ".prof";
        r10.append(r13);	 Catch:{ Exception -> 0x01c1 }
        r10 = r10.toString();	 Catch:{ Exception -> 0x01c1 }
        r6.<init>(r1, r10);	 Catch:{ Exception -> 0x01c1 }
        r10 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r13 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c1 }
        r13.<init>();	 Catch:{ Exception -> 0x01c1 }
        r12 = r12.getName();	 Catch:{ Exception -> 0x01c1 }
        r13.append(r12);	 Catch:{ Exception -> 0x01c1 }
        r12 = ".cur.prof";
        r13.append(r12);	 Catch:{ Exception -> 0x01c1 }
        r12 = r13.toString();	 Catch:{ Exception -> 0x01c1 }
        r10.<init>(r1, r12);	 Catch:{ Exception -> 0x01c1 }
        r12 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r13 = "arm";
        r12.<init>(r1, r13);	 Catch:{ Exception -> 0x01c1 }
        r1 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r13 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c1 }
        r13.<init>();	 Catch:{ Exception -> 0x01c1 }
        r13.append(r4);	 Catch:{ Exception -> 0x01c1 }
        r15 = ".odex";
        r13.append(r15);	 Catch:{ Exception -> 0x01c1 }
        r13 = r13.toString();	 Catch:{ Exception -> 0x01c1 }
        r1.<init>(r12, r13);	 Catch:{ Exception -> 0x01c1 }
        r13 = new java.io.File;	 Catch:{ Exception -> 0x01c1 }
        r15 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c1 }
        r15.<init>();	 Catch:{ Exception -> 0x01c1 }
        r15.append(r4);	 Catch:{ Exception -> 0x01c1 }
        r4 = ".vdex";
        r15.append(r4);	 Catch:{ Exception -> 0x01c1 }
        r4 = r15.toString();	 Catch:{ Exception -> 0x01c1 }
        r13.<init>(r12, r4);	 Catch:{ Exception -> 0x01c1 }
        delete(r6);	 Catch:{ Exception -> 0x01c1 }
        delete(r10);	 Catch:{ Exception -> 0x01c1 }
        delete(r1);	 Catch:{ Exception -> 0x01c1 }
        delete(r13);	 Catch:{ Exception -> 0x01c1 }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01c1 }
        r4.<init>();	 Catch:{ Exception -> 0x01c1 }
        r12 = "delete file:";
        r4.append(r12);	 Catch:{ Exception -> 0x01c1 }
        r4.append(r6);	 Catch:{ Exception -> 0x01c1 }
        r4.append(r10);	 Catch:{ Exception -> 0x01c1 }
        r4.append(r1);	 Catch:{ Exception -> 0x01c1 }
        r4.append(r13);	 Catch:{ Exception -> 0x01c1 }
        r1 = r4.toString();	 Catch:{ Exception -> 0x01c1 }
        android.util.Log.i(r0, r1);	 Catch:{ Exception -> 0x01c1 }
        r0 = r11.edit();	 Catch:{ Exception -> 0x01c1 }
        r0.putString(r8, r2);	 Catch:{ Exception -> 0x01c1 }
        r0.putInt(r7, r3);	 Catch:{ Exception -> 0x01c1 }
        r0.putString(r9, r5);	 Catch:{ Exception -> 0x01c1 }
        r0.commit();	 Catch:{ Exception -> 0x01c1 }
    L_0x01be:
        if (r14 == 0) goto L_0x01d8;
    L_0x01c0:
        goto L_0x01cd;
    L_0x01c1:
        r0 = move-exception;
        goto L_0x01c8;
    L_0x01c3:
        r0 = move-exception;
        r14 = 0;
        goto L_0x01d2;
    L_0x01c6:
        r0 = move-exception;
        r14 = 0;
    L_0x01c8:
        r0.printStackTrace();	 Catch:{ all -> 0x01d1 }
        if (r14 == 0) goto L_0x01d8;
    L_0x01cd:
        r14.e();
        goto L_0x01d8;
    L_0x01d1:
        r0 = move-exception;
    L_0x01d2:
        if (r14 == 0) goto L_0x01d7;
    L_0x01d4:
        r14.e();
    L_0x01d7:
        throw r0;
    L_0x01d8:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "createDexClassLoader: ";
        r0.append(r1);
        r1 = r17;
        r0.append(r1);
        r0 = r0.toString();
        r2 = "dexloader";
        android.util.Log.d(r2, r0);
        r0 = r16.shouldUseTbsCorePrivateClassLoader(r17);
        if (r0 == 0) goto L_0x0202;
    L_0x01f6:
        r0 = new com.tencent.smtt.export.external.DexLoader$TbsCorePrivateClassLoader;
        r3 = r18;
        r4 = r19;
        r5 = r20;
        r0.<init>(r1, r3, r4, r5);
        goto L_0x024b;
    L_0x0202:
        r3 = r18;
        r4 = r19;
        r5 = r20;
        r0 = android.os.Build.VERSION.SDK_INT;
        r6 = 21;
        if (r0 < r6) goto L_0x0241;
    L_0x020e:
        r6 = 25;
        if (r0 > r6) goto L_0x0241;
    L_0x0212:
        r0 = mUseSpeedyClassLoader;
        if (r0 == 0) goto L_0x0241;
    L_0x0216:
        r0 = "async odex...DexClassLoaderProvider.createDexClassLoader";
        android.util.Log.d(r2, r0);
        r0 = com.tencent.smtt.export.external.DexClassLoaderProvider.createDexClassLoader(r17, r18, r19, r20, r21);	 Catch:{ all -> 0x0220 }
        goto L_0x024b;
    L_0x0220:
        r0 = move-exception;
        r6 = r0;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r7 = "createDexClassLoader exception: ";
        r0.append(r7);
        r0.append(r6);
        r0 = r0.toString();
        android.util.Log.e(r2, r0);
        r0 = "sync odex...new DexClassLoader#2";
        android.util.Log.d(r2, r0);
        r0 = new dalvik.system.DexClassLoader;
        r0.<init>(r1, r3, r4, r5);
        goto L_0x024b;
    L_0x0241:
        r0 = "sync odex...new DexClassLoader";
        android.util.Log.d(r2, r0);
        r0 = new dalvik.system.DexClassLoader;
        r0.<init>(r1, r3, r4, r5);
    L_0x024b:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = "createDexClassLoader result: ";
        r1.append(r3);
        r1.append(r0);
        r1 = r1.toString();
        android.util.Log.d(r2, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.export.external.DexLoader.createDexClassLoader(java.lang.String, java.lang.String, java.lang.String, java.lang.ClassLoader, android.content.Context):dalvik.system.DexClassLoader");
    }

    public static void delete(File file) {
        if (file != null) {
            if (file.exists()) {
                if (file.isFile()) {
                    file.delete();
                    return;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File delete : listFiles) {
                        delete(delete);
                    }
                    file.delete();
                }
            }
        }
    }

    public static String getFileNameNoEx(String str) {
        if (str == null || str.length() <= 0) {
            return str;
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf <= -1 || lastIndexOf >= str.length()) ? str : str.substring(0, lastIndexOf);
    }

    public static void initTbsSettings(Map<String, Object> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initTbsSettings - ");
        stringBuilder.append(map);
        Log.d(TAG, stringBuilder.toString());
        if (map != null) {
            try {
                Object obj = map.get(TbsCoreSettings.TBS_SETTINGS_USE_PRIVATE_CLASSLOADER);
                if (obj instanceof Boolean) {
                    mUseTbsCorePrivateClassLoader = ((Boolean) obj).booleanValue();
                }
                obj = map.get(TbsCoreSettings.TBS_SETTINGS_USE_SPEEDY_CLASSLOADER);
                if (obj instanceof Boolean) {
                    mUseSpeedyClassLoader = ((Boolean) obj).booleanValue();
                }
                obj = map.get(TbsCoreSettings.TBS_SETTINGS_USE_DEXLOADER_SERVICE);
                if (obj instanceof Boolean) {
                    mCanUseDexLoaderProviderService = ((Boolean) obj).booleanValue();
                }
                Object obj2 = map.get(TbsCoreSettings.TBS_SETTINGS_PRAVITE_MTT_CLASSES);
                if (obj2 instanceof Boolean) {
                    mMttClassUseCorePrivate = ((Boolean) obj2).booleanValue();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private boolean shouldUseTbsCorePrivateClassLoader(String str) {
        if (!mUseTbsCorePrivateClassLoader) {
            return false;
        }
        if (!str.contains(TBS_FUSION_DEX)) {
            if (!str.contains(TBS_WEBVIEW_DEX)) {
                return false;
            }
        }
        return true;
    }

    public DexClassLoader getClassLoader() {
        return this.mClassLoader;
    }

    public Object getStaticField(String str, String str2) {
        try {
            Field field = this.mClassLoader.loadClass(str).getField(str2);
            field.setAccessible(true);
            str = field.get(null);
            return str;
        } catch (Throwable th) {
            String simpleName = DexLoader.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("'");
            stringBuilder.append(str);
            stringBuilder.append("' get field '");
            stringBuilder.append(str2);
            stringBuilder.append("' failed");
            Log.e(simpleName, stringBuilder.toString(), th);
            return null;
        }
    }

    public Object invokeMethod(Object obj, String str, String str2, Class<?>[] clsArr, Object... objArr) {
        try {
            Method method = this.mClassLoader.loadClass(str).getMethod(str2, clsArr);
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        } catch (Throwable th) {
            String simpleName = DexLoader.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("'");
            stringBuilder.append(str);
            stringBuilder.append("' invoke method '");
            stringBuilder.append(str2);
            stringBuilder.append("' failed");
            Log.e(simpleName, stringBuilder.toString(), th);
            return null;
        }
    }

    public Object invokeStaticMethod(String str, String str2, Class<?>[] clsArr, Object... objArr) {
        Class cls = DexLoader.class;
        try {
            Method method = this.mClassLoader.loadClass(str).getMethod(str2, clsArr);
            method.setAccessible(true);
            str = method.invoke(null, objArr);
            return str;
        } catch (Throwable th) {
            String str3 = "' failed";
            String str4 = "' invoke static method '";
            String str5 = "'";
            String simpleName;
            if (str2 == null || !str2.equalsIgnoreCase("initTesRuntimeEnvironment")) {
                simpleName = cls.getSimpleName();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str5);
                stringBuilder.append(str);
                stringBuilder.append(str4);
                stringBuilder.append(str2);
                stringBuilder.append(str3);
                Log.i(simpleName, stringBuilder.toString(), th);
                return null;
            }
            simpleName = cls.getSimpleName();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str5);
            stringBuilder2.append(str);
            stringBuilder2.append(str4);
            stringBuilder2.append(str2);
            stringBuilder2.append(str3);
            Log.e(simpleName, stringBuilder2.toString(), th);
            return th;
        }
    }

    public Class<?> loadClass(String str) {
        try {
            str = this.mClassLoader.loadClass(str);
            return str;
        } catch (Throwable th) {
            String simpleName = DexLoader.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadClass '");
            stringBuilder.append(str);
            stringBuilder.append("' failed");
            Log.e(simpleName, stringBuilder.toString(), th);
            return null;
        }
    }

    public Object newInstance(String str) {
        try {
            str = this.mClassLoader.loadClass(str).newInstance();
            return str;
        } catch (Throwable th) {
            String simpleName = DexLoader.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("create ");
            stringBuilder.append(str);
            stringBuilder.append(" instance failed");
            Log.e(simpleName, stringBuilder.toString(), th);
            return null;
        }
    }

    public Object newInstance(String str, Class<?>[] clsArr, Object... objArr) {
        Class cls = DexLoader.class;
        try {
            str = this.mClassLoader.loadClass(str).getConstructor(clsArr).newInstance(objArr);
            return str;
        } catch (Throwable th) {
            String simpleName;
            StringBuilder stringBuilder;
            if ("com.tencent.smtt.webkit.adapter.X5WebViewAdapter".equalsIgnoreCase(str)) {
                simpleName = cls.getSimpleName();
                stringBuilder = new StringBuilder();
                stringBuilder.append("'newInstance ");
                stringBuilder.append(str);
                stringBuilder.append(" failed");
                Log.e(simpleName, stringBuilder.toString(), th);
                return th;
            }
            simpleName = cls.getSimpleName();
            stringBuilder = new StringBuilder();
            stringBuilder.append("create '");
            stringBuilder.append(str);
            stringBuilder.append("' instance failed");
            Log.e(simpleName, stringBuilder.toString(), th);
            return null;
        }
    }

    public void setStaticField(String str, String str2, Object obj) {
        try {
            Field field = this.mClassLoader.loadClass(str).getField(str2);
            field.setAccessible(true);
            field.set(null, obj);
        } catch (Throwable th) {
            String simpleName = DexLoader.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("'");
            stringBuilder.append(str);
            stringBuilder.append("' set field '");
            stringBuilder.append(str2);
            stringBuilder.append("' failed");
            Log.e(simpleName, stringBuilder.toString(), th);
        }
    }
}
