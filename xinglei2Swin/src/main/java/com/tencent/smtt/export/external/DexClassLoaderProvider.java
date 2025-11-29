package com.tencent.smtt.export.external;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.util.Log;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Timer;
import java.util.TimerTask;

public class DexClassLoaderProvider extends DexClassLoader {
    private static final String IS_FIRST_LOAD_DEX_FLAG_FILE = "is_first_load_dex_flag_file";
    private static final String LAST_DEX_NAME = "tbs_jars_fusion_dex.jar";
    private static final long LOAD_DEX_DELAY = 3000;
    private static final String LOGTAG = "dexloader";
    protected static DexClassLoader mClassLoaderOriginal;
    private static Context mContext;
    private static boolean mForceLoadDexFlag;
    private static DexClassLoaderProvider mInstance;
    private static String mRealDexPath;
    protected static Service mService;
    private SpeedyDexClassLoader mClassLoader = null;

    private static class SpeedyDexClassLoader extends BaseDexClassLoader {
        public SpeedyDexClassLoader(String str, File file, String str2, ClassLoader classLoader) {
            super(str, null, str2, classLoader);
        }

        public Package definePackage(String str, String str2, String str3, String str4, String str5, String str6, String str7, URL url) throws IllegalArgumentException {
            return super.definePackage(str, str2, str3, str4, str5, str6, str7, url);
        }

        public Class<?> findClass(String str) throws ClassNotFoundException {
            return super.findClass(str);
        }

        public URL findResource(String str) {
            return super.findResource(str);
        }

        public Enumeration<URL> findResources(String str) {
            return super.findResources(str);
        }

        public synchronized Package getPackage(String str) {
            return super.getPackage(str);
        }

        public Package[] getPackages() {
            return super.getPackages();
        }

        public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            return super.loadClass(str, z);
        }
    }

    private DexClassLoaderProvider(String str, String str2, String str3, ClassLoader classLoader, boolean z) {
        super(str, str2, str3, classLoader);
        str2 = LOGTAG;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SpeedyDexClassLoader: ");
            stringBuilder.append(mRealDexPath);
            Log.e(str2, stringBuilder.toString());
            this.mClassLoader = new SpeedyDexClassLoader(mRealDexPath, null, str3, classLoader);
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("DexClassLoader: ");
        stringBuilder2.append(mRealDexPath);
        Log.e(str2, stringBuilder2.toString());
        this.mClassLoader = null;
    }

    public static DexClassLoader createDexClassLoader(String str, String str2, String str3, ClassLoader classLoader, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("new DexClassLoaderDelegate: ");
        stringBuilder.append(str);
        stringBuilder.append(", context: ");
        stringBuilder.append(context);
        String stringBuilder2 = stringBuilder.toString();
        String str4 = LOGTAG;
        Log.i(str4, stringBuilder2);
        mContext = context.getApplicationContext();
        mRealDexPath = str;
        int lastIndexOf = str.lastIndexOf("/") + 1;
        stringBuilder2 = str.substring(0, lastIndexOf);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("fake_dex.jar");
        String stringBuilder4 = stringBuilder3.toString();
        String substring = str.substring(lastIndexOf);
        if (supportSpeedyClassLoader() && is_first_load_tbs_dex(str2, substring)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("new DexClassLoaderDelegate -- fake: ");
            stringBuilder.append(stringBuilder4);
            Log.d(str4, stringBuilder.toString());
            set_first_load_tbs_dex(str2, substring);
            mInstance = new DexClassLoaderProvider(stringBuilder4, str2, str3, classLoader, true);
            doAsyncDexLoad(substring, str, str2, str3, classLoader);
        } else {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("new DexClassLoaderDelegate -- real: ");
            stringBuilder5.append(str);
            Log.d(str4, stringBuilder5.toString());
            mInstance = new DexClassLoaderProvider(str, str2, str3, classLoader, false);
        }
        return mInstance;
    }

    private static void doAsyncDexLoad(final String str, final String str2, final String str3, final String str4, ClassLoader classLoader) {
        if (shouldUseDexLoaderService()) {
            new Timer().schedule(new TimerTask() {
                public void run() {
                    String str = DexClassLoaderProvider.LOGTAG;
                    try {
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(0, str);
                        arrayList.add(1, str2);
                        arrayList.add(2, str3);
                        arrayList.add(3, str4);
                        Intent intent = new Intent(DexClassLoaderProvider.mContext, DexClassLoaderProviderService.class);
                        intent.putStringArrayListExtra("dex2oat", arrayList);
                        DexClassLoaderProvider.mContext.startService(intent);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("shouldUseDexLoaderService(");
                        stringBuilder.append(str);
                        stringBuilder.append(", ");
                        stringBuilder.append(intent);
                        stringBuilder.append(")");
                        Log.d(str, stringBuilder.toString());
                    } catch (Throwable e) {
                        Log.e(str, "start DexLoaderService exception", e);
                    } catch (Throwable e2) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("after shouldUseDexLoaderService exception: ");
                        stringBuilder2.append(e2);
                        Log.e(str, stringBuilder2.toString());
                    }
                }
            }, LOAD_DEX_DELAY);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Background real dex loading(");
        stringBuilder.append(str);
        stringBuilder.append(")");
        Log.d(LOGTAG, stringBuilder.toString());
        final String str5 = str2;
        final String str6 = str3;
        final String str7 = str4;
        final ClassLoader classLoader2 = classLoader;
        final String str8 = str;
        new Timer().schedule(new TimerTask() {
            public void run() {
                String str = ", ";
                String str2 = DexClassLoaderProvider.LOGTAG;
                StringBuilder stringBuilder;
                try {
                    boolean z;
                    File file;
                    boolean exists;
                    boolean isDirectory;
                    boolean exists2;
                    long currentTimeMillis;
                    DexClassLoader dexClassLoader;
                    StringBuilder stringBuilder2;
                    File file2 = new File(str5.replace(ShareConstants.JAR_SUFFIX, ShareConstants.DEX_SUFFIX));
                    String str3 = "";
                    if (file2.exists()) {
                        if (file2.length() != 0) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str3);
                            stringBuilder.append(file2);
                            stringBuilder.append(" existed!");
                            Log.d(str2, stringBuilder.toString());
                            z = true;
                            file2 = new File(str6);
                            file = new File(str5);
                            exists = file2.exists();
                            isDirectory = file2.isDirectory();
                            exists2 = file.exists();
                            if (exists && isDirectory) {
                                if (!exists2) {
                                    currentTimeMillis = System.currentTimeMillis();
                                    dexClassLoader = new DexClassLoader(str5, str6, str7, classLoader2);
                                    str = String.format("load_dex completed -- cl_cost: %d, existed: %b", new Object[]{Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Boolean.valueOf(z)});
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str3);
                                    stringBuilder.append(str);
                                    Log.d(str2, stringBuilder.toString());
                                    if (DexClassLoaderProvider.mForceLoadDexFlag && DexClassLoaderProvider.LAST_DEX_NAME.equals(str8)) {
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("Stop provider service after loading ");
                                        stringBuilder2.append(str8);
                                        Log.d(str2, stringBuilder2.toString());
                                        if (DexClassLoaderProvider.mService != null) {
                                            Log.d(str2, "##Stop service##... ");
                                            DexClassLoaderProvider.mService.stopSelf();
                                        }
                                    }
                                    return;
                                }
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("dex loading exception(");
                            stringBuilder.append(exists);
                            stringBuilder.append(str);
                            stringBuilder.append(isDirectory);
                            stringBuilder.append(str);
                            stringBuilder.append(exists2);
                            stringBuilder.append(")");
                            Log.d(str2, stringBuilder.toString());
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(file2);
                    stringBuilder.append(" does not existed!");
                    Log.d(str2, stringBuilder.toString());
                    z = false;
                    file2 = new File(str6);
                    file = new File(str5);
                    exists = file2.exists();
                    isDirectory = file2.isDirectory();
                    exists2 = file.exists();
                    if (!exists2) {
                        currentTimeMillis = System.currentTimeMillis();
                        dexClassLoader = new DexClassLoader(str5, str6, str7, classLoader2);
                        str = String.format("load_dex completed -- cl_cost: %d, existed: %b", new Object[]{Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Boolean.valueOf(z)});
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str3);
                        stringBuilder.append(str);
                        Log.d(str2, stringBuilder.toString());
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Stop provider service after loading ");
                        stringBuilder2.append(str8);
                        Log.d(str2, stringBuilder2.toString());
                        if (DexClassLoaderProvider.mService != null) {
                            Log.d(str2, "##Stop service##... ");
                            DexClassLoaderProvider.mService.stopSelf();
                        }
                        return;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("dex loading exception(");
                    stringBuilder.append(exists);
                    stringBuilder.append(str);
                    stringBuilder.append(isDirectory);
                    stringBuilder.append(str);
                    stringBuilder.append(exists2);
                    stringBuilder.append(")");
                    Log.d(str2, stringBuilder.toString());
                } catch (Throwable th) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("@AsyncDexLoad task exception: ");
                    stringBuilder.append(th);
                    Log.e(str2, stringBuilder.toString());
                }
            }
        }, LOAD_DEX_DELAY);
    }

    private static boolean is_first_load_tbs_dex(String str, String str2) {
        if (mForceLoadDexFlag) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("_");
        stringBuilder.append(IS_FIRST_LOAD_DEX_FLAG_FILE);
        return !new File(str, stringBuilder.toString()).exists();
    }

    static void setForceLoadDexFlag(boolean z, Service service) {
        mForceLoadDexFlag = z;
        mService = service;
    }

    private static void set_first_load_tbs_dex(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("_");
        stringBuilder.append(IS_FIRST_LOAD_DEX_FLAG_FILE);
        File file = new File(str, stringBuilder.toString());
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static boolean shouldUseDexLoaderService() {
        return !mForceLoadDexFlag && DexLoader.mCanUseDexLoaderProviderService;
    }

    private static boolean supportSpeedyClassLoader() {
        return VERSION.SDK_INT != 21 || DexLoader.mCanUseDexLoaderProviderService;
    }

    private boolean useSelfClassloader() {
        return this.mClassLoader == null;
    }

    public void clearAssertionStatus() {
        if (useSelfClassloader()) {
            super.clearAssertionStatus();
        } else {
            this.mClassLoader.clearAssertionStatus();
        }
    }

    protected Package definePackage(String str, String str2, String str3, String str4, String str5, String str6, String str7, URL url) throws IllegalArgumentException {
        return useSelfClassloader() ? super.definePackage(str, str2, str3, str4, str5, str6, str7, url) : this.mClassLoader.definePackage(str, str2, str3, str4, str5, str6, str7, url);
    }

    protected Class<?> findClass(String str) throws ClassNotFoundException {
        return useSelfClassloader() ? super.findClass(str) : this.mClassLoader.findClass(str);
    }

    public String findLibrary(String str) {
        return useSelfClassloader() ? super.findLibrary(str) : this.mClassLoader.findLibrary(str);
    }

    protected URL findResource(String str) {
        return useSelfClassloader() ? super.findResource(str) : this.mClassLoader.findResource(str);
    }

    protected Enumeration<URL> findResources(String str) {
        return useSelfClassloader() ? super.findResources(str) : this.mClassLoader.findResources(str);
    }

    protected synchronized Package getPackage(String str) {
        if (useSelfClassloader()) {
            return super.getPackage(str);
        }
        return this.mClassLoader.getPackage(str);
    }

    protected Package[] getPackages() {
        return useSelfClassloader() ? super.getPackages() : this.mClassLoader.getPackages();
    }

    public URL getResource(String str) {
        return useSelfClassloader() ? super.getResource(str) : this.mClassLoader.getResource(str);
    }

    public InputStream getResourceAsStream(String str) {
        return useSelfClassloader() ? getResourceAsStream(str) : this.mClassLoader.getResourceAsStream(str);
    }

    public Enumeration<URL> getResources(String str) throws IOException {
        return useSelfClassloader() ? super.getResources(str) : this.mClassLoader.getResources(str);
    }

    public Class<?> loadClass(String str) throws ClassNotFoundException {
        return useSelfClassloader() ? super.loadClass(str) : this.mClassLoader.loadClass(str);
    }

    protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        return useSelfClassloader() ? super.loadClass(str, z) : this.mClassLoader.loadClass(str, z);
    }

    public void setClassAssertionStatus(String str, boolean z) {
        if (useSelfClassloader()) {
            super.setClassAssertionStatus(str, z);
        } else {
            this.mClassLoader.setClassAssertionStatus(str, z);
        }
    }

    public void setDefaultAssertionStatus(boolean z) {
        if (useSelfClassloader()) {
            super.setDefaultAssertionStatus(z);
        } else {
            this.mClassLoader.setDefaultAssertionStatus(z);
        }
    }

    public void setPackageAssertionStatus(String str, boolean z) {
        if (useSelfClassloader()) {
            super.setPackageAssertionStatus(str, z);
        } else {
            this.mClassLoader.setPackageAssertionStatus(str, z);
        }
    }

    public String toString() {
        return useSelfClassloader() ? super.toString() : this.mClassLoader.toString();
    }
}
