package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.util.Log;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

public class ClassUtils {
    private static final String EXTRACTED_NAME_EXT = ".classes";
    private static final String EXTRACTED_SUFFIX = ".zip";
    private static final String KEY_DEX_NUMBER = "dex.number";
    private static final String PREFS_FILE = "multidex.version";
    private static final String SECONDARY_FOLDER_NAME;
    private static final int VM_WITH_MULTIDEX_VERSION_MAJOR = 2;
    private static final int VM_WITH_MULTIDEX_VERSION_MINOR = 1;

    private static boolean isVMMultidexCapable() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alibaba.android.arouter.utils.ClassUtils.isVMMultidexCapable():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = 0;
        r2 = isYunOS();
        r3 = 1;
        if (r2 == 0) goto L_0x001f;
        r1 = "'YunOS'";
        r2 = "ro.build.version.sdk";
        r2 = java.lang.System.getProperty(r2);
        r2 = java.lang.Integer.valueOf(r2);
        r2 = r2.intValue();
        r4 = 21;
        if (r2 < r4) goto L_0x0052;
        r0 = 1;
        goto L_0x0052;
        r1 = "'Android'";
        r2 = "java.vm.version";
        r2 = java.lang.System.getProperty(r2);
        if (r2 == 0) goto L_0x0052;
        r4 = "(\\d+)\\.(\\d+)(\\.\\d+)?";
        r4 = java.util.regex.Pattern.compile(r4);
        r2 = r4.matcher(r2);
        r4 = r2.matches();
        if (r4 == 0) goto L_0x0052;
        r4 = r2.group(r3);
        r4 = java.lang.Integer.parseInt(r4);
        r5 = 2;
        r2 = r2.group(r5);
        r2 = java.lang.Integer.parseInt(r2);
        if (r4 > r5) goto L_0x001d;
        if (r4 != r5) goto L_0x0052;
        if (r2 < r3) goto L_0x0052;
        goto L_0x001d;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "VM with name ";
        r2.append(r3);
        r2.append(r1);
        if (r0 == 0) goto L_0x0064;
        r1 = " has multidex support";
        goto L_0x0066;
        r1 = " does not have multidex support";
        r2.append(r1);
        r1 = r2.toString();
        r2 = "ARouter::";
        android.util.Log.i(r2, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.utils.ClassUtils.isVMMultidexCapable():boolean");
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("code_cache");
        stringBuilder.append(File.separator);
        stringBuilder.append("secondary-dexes");
        SECONDARY_FOLDER_NAME = stringBuilder.toString();
    }

    private static SharedPreferences getMultiDexPreferences(Context context) {
        return context.getSharedPreferences(PREFS_FILE, VERSION.SDK_INT < 11 ? 0 : 4);
    }

    public static Set<String> getFileNameByPackageName(Context context, final String str) throws NameNotFoundException, IOException, InterruptedException {
        final Set<String> hashSet = new HashSet();
        Context<String> sourcePaths = getSourcePaths(context);
        final CountDownLatch countDownLatch = new CountDownLatch(sourcePaths.size());
        for (final String str2 : sourcePaths) {
            DefaultPoolExecutor.getInstance().execute(new Runnable() {
                public void run() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r4 = this;
                    r0 = 0;
                    r1 = r2;	 Catch:{ all -> 0x004f }
                    r2 = ".zip";	 Catch:{ all -> 0x004f }
                    r1 = r1.endsWith(r2);	 Catch:{ all -> 0x004f }
                    if (r1 == 0) goto L_0x0026;	 Catch:{ all -> 0x004f }
                L_0x000b:
                    r1 = r2;	 Catch:{ all -> 0x004f }
                    r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x004f }
                    r2.<init>();	 Catch:{ all -> 0x004f }
                    r3 = r2;	 Catch:{ all -> 0x004f }
                    r2.append(r3);	 Catch:{ all -> 0x004f }
                    r3 = ".tmp";	 Catch:{ all -> 0x004f }
                    r2.append(r3);	 Catch:{ all -> 0x004f }
                    r2 = r2.toString();	 Catch:{ all -> 0x004f }
                    r3 = 0;	 Catch:{ all -> 0x004f }
                    r0 = dalvik.system.DexFile.loadDex(r1, r2, r3);	 Catch:{ all -> 0x004f }
                    goto L_0x002e;	 Catch:{ all -> 0x004f }
                L_0x0026:
                    r1 = new dalvik.system.DexFile;	 Catch:{ all -> 0x004f }
                    r2 = r2;	 Catch:{ all -> 0x004f }
                    r1.<init>(r2);	 Catch:{ all -> 0x004f }
                    r0 = r1;	 Catch:{ all -> 0x004f }
                L_0x002e:
                    r1 = r0.entries();	 Catch:{ all -> 0x004f }
                L_0x0032:
                    r2 = r1.hasMoreElements();	 Catch:{ all -> 0x004f }
                    if (r2 == 0) goto L_0x004c;	 Catch:{ all -> 0x004f }
                L_0x0038:
                    r2 = r1.nextElement();	 Catch:{ all -> 0x004f }
                    r2 = (java.lang.String) r2;	 Catch:{ all -> 0x004f }
                    r3 = r6;	 Catch:{ all -> 0x004f }
                    r3 = r2.startsWith(r3);	 Catch:{ all -> 0x004f }
                    if (r3 == 0) goto L_0x0032;	 Catch:{ all -> 0x004f }
                L_0x0046:
                    r3 = r0;	 Catch:{ all -> 0x004f }
                    r3.add(r2);	 Catch:{ all -> 0x004f }
                    goto L_0x0032;
                L_0x004c:
                    if (r0 == 0) goto L_0x005c;
                L_0x004e:
                    goto L_0x0059;
                L_0x004f:
                    r1 = move-exception;
                    r2 = "ARouter";	 Catch:{ all -> 0x0062 }
                    r3 = "Scan map file in dex files made error.";	 Catch:{ all -> 0x0062 }
                    android.util.Log.e(r2, r3, r1);	 Catch:{ all -> 0x0062 }
                    if (r0 == 0) goto L_0x005c;
                L_0x0059:
                    r0.close();	 Catch:{ all -> 0x005c }
                L_0x005c:
                    r0 = r1;
                    r0.countDown();
                    return;
                L_0x0062:
                    r1 = move-exception;
                    if (r0 == 0) goto L_0x0068;
                L_0x0065:
                    r0.close();	 Catch:{ all -> 0x0068 }
                L_0x0068:
                    r0 = r1;
                    r0.countDown();
                    goto L_0x006f;
                L_0x006e:
                    throw r1;
                L_0x006f:
                    goto L_0x006e;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.utils.ClassUtils.1.run():void");
                }
            });
        }
        countDownLatch.await();
        context = new StringBuilder();
        context.append("Filter ");
        context.append(hashSet.size());
        context.append(" classes by packageName <");
        context.append(str);
        context.append(">");
        Log.d("ARouter::", context.toString());
        return hashSet;
    }

    public static List<String> getSourcePaths(Context context) throws NameNotFoundException, IOException {
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        File file = new File(applicationInfo.sourceDir);
        List<String> arrayList = new ArrayList();
        arrayList.add(applicationInfo.sourceDir);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getName());
        stringBuilder.append(EXTRACTED_NAME_EXT);
        String stringBuilder2 = stringBuilder.toString();
        if (!isVMMultidexCapable()) {
            context = getMultiDexPreferences(context).getInt(KEY_DEX_NUMBER, 1);
            File file2 = new File(applicationInfo.dataDir, SECONDARY_FOLDER_NAME);
            int i = 2;
            while (i <= context) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(i);
                stringBuilder3.append(EXTRACTED_SUFFIX);
                File file3 = new File(file2, stringBuilder3.toString());
                if (file3.isFile()) {
                    arrayList.add(file3.getAbsolutePath());
                    i++;
                } else {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Missing extracted secondary dex file '");
                    stringBuilder4.append(file3.getPath());
                    stringBuilder4.append("'");
                    throw new IOException(stringBuilder4.toString());
                }
            }
        }
        if (ARouter.debuggable() != null) {
            arrayList.addAll(tryLoadInstantRunDexFile(applicationInfo));
        }
        return arrayList;
    }

    private static List<String> tryLoadInstantRunDexFile(ApplicationInfo applicationInfo) {
        List<String> arrayList = new ArrayList();
        String str = "Found InstantRun support";
        String str2 = "ARouter::";
        if (VERSION.SDK_INT >= 21) {
            String[] strArr = applicationInfo.splitSourceDirs;
            if (strArr != null) {
                arrayList.addAll(Arrays.asList(strArr));
                Log.d(str2, str);
                return arrayList;
            }
        }
        try {
            Class[] clsArr = new Class[1];
            int i = 0;
            clsArr[0] = String.class;
            File file = new File((String) Class.forName("com.android.tools.fd.runtime.Paths").getMethod("getDexFileDirectory", clsArr).invoke(null, new Object[]{applicationInfo.packageName}));
            if (!(file.exists() == null || file.isDirectory() == null)) {
                applicationInfo = file.listFiles();
                int length = applicationInfo.length;
                while (i < length) {
                    File file2 = applicationInfo[i];
                    if (file2 != null && file2.exists() && file2.isFile() && file2.getName().endsWith(ShareConstants.DEX_SUFFIX)) {
                        arrayList.add(file2.getAbsolutePath());
                    }
                    i++;
                }
                Log.d(str2, str);
            }
        } catch (ApplicationInfo applicationInfo2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("InstantRun support error, ");
            stringBuilder.append(applicationInfo2.getMessage());
            Log.e(str2, stringBuilder.toString());
        }
        return arrayList;
    }

    private static boolean isYunOS() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r1 = "ro.yunos.version";	 Catch:{ Exception -> 0x0028 }
        r1 = java.lang.System.getProperty(r1);	 Catch:{ Exception -> 0x0028 }
        r2 = "java.vm.name";	 Catch:{ Exception -> 0x0028 }
        r2 = java.lang.System.getProperty(r2);	 Catch:{ Exception -> 0x0028 }
        if (r2 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x0028 }
    L_0x000f:
        r2 = r2.toLowerCase();	 Catch:{ Exception -> 0x0028 }
        r3 = "lemur";	 Catch:{ Exception -> 0x0028 }
        r2 = r2.contains(r3);	 Catch:{ Exception -> 0x0028 }
        if (r2 != 0) goto L_0x0027;	 Catch:{ Exception -> 0x0028 }
    L_0x001b:
        if (r1 == 0) goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
    L_0x001d:
        r1 = r1.trim();	 Catch:{ Exception -> 0x0028 }
        r1 = r1.length();	 Catch:{ Exception -> 0x0028 }
        if (r1 <= 0) goto L_0x0028;
    L_0x0027:
        r0 = 1;
    L_0x0028:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.utils.ClassUtils.isYunOS():boolean");
    }
}
