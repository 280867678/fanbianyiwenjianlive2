package com.seven.movie.commonsdk.utils;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.common.use.util.ThrowableUtils;
import com.common.use.util.Utils;
import com.seven.movie.commonsdk.core.RouterHub;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.Thread.UncaughtExceptionHandler;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public final class CrashUtils {
    private static final UncaughtExceptionHandler DEFAULT_UNCAUGHT_EXCEPTION_HANDLER = Thread.getDefaultUncaughtExceptionHandler();
    private static final String FILE_SEP = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})
    private static final Format FORMAT = new SimpleDateFormat("MM-dd-HH");
    private static final UncaughtExceptionHandler UNCAUGHT_EXCEPTION_HANDLER = new UncaughtExceptionHandler() {
        public void uncaughtException(Thread thread, Throwable th) {
            if (th == null) {
                if (CrashUtils.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER != null) {
                    CrashUtils.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER.uncaughtException(thread, null);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
                return;
            }
            String format = CrashUtils.FORMAT.format(new Date(System.currentTimeMillis()));
            StringBuilder stringBuilder = new StringBuilder();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("************* Log Head ****************\nTime Of Crash      : ");
            stringBuilder2.append(format);
            stringBuilder2.append("\nDevice Manufacturer: ");
            stringBuilder2.append(Build.MANUFACTURER);
            stringBuilder2.append("\nDevice Model       : ");
            stringBuilder2.append(Build.MODEL);
            stringBuilder2.append("\nAndroid Version    : ");
            stringBuilder2.append(VERSION.RELEASE);
            stringBuilder2.append("\nAndroid SDK        : ");
            stringBuilder2.append(VERSION.SDK_INT);
            stringBuilder2.append("\nApp VersionName    : ");
            stringBuilder2.append(CrashUtils.versionName);
            stringBuilder2.append("\nApp VersionCode    : ");
            stringBuilder2.append(CrashUtils.versionCode);
            stringBuilder2.append("\n************* Log Head ****************\n\n");
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder.append(ThrowableUtils.getFullStackTrace(th));
            stringBuilder.append("\n\n");
            format = stringBuilder.toString();
            String access$400 = CrashUtils.crashPath();
            String str = "CrashUtils";
            if (CrashUtils.createOrExistsFile(access$400)) {
                CrashUtils.input2File(format, access$400);
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("fullPath ");
                stringBuilder2.append(access$400);
                stringBuilder2.append(" wrote!");
                Log.i(str, stringBuilder2.toString());
            } else {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("create ");
                stringBuilder2.append(access$400);
                stringBuilder2.append(" failed!");
                Log.i(str, stringBuilder2.toString());
            }
            CrashUtils.restartApp();
            if (CrashUtils.sOnCrashListener != null) {
                CrashUtils.sOnCrashListener.onCrash(format, th);
            }
            if (CrashUtils.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER != null) {
                CrashUtils.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER.uncaughtException(thread, th);
            }
        }
    };
    private static String defaultDir;
    private static String dir;
    private static SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd");
    private static OnCrashListener sOnCrashListener;
    private static int versionCode;
    private static String versionName;

    public interface OnCrashListener {
        void onCrash(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = Utils.getApp().getPackageManager().getPackageInfo(Utils.getApp().getPackageName(), 0);
            if (packageInfo != null) {
                versionName = packageInfo.versionName;
                versionCode = packageInfo.versionCode;
            }
        } catch (NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static String crashPath() {
        String hMSTime = getHMSTime(System.currentTimeMillis());
        StringBuilder stringBuilder = new StringBuilder();
        String str = dir;
        if (str == null) {
            str = defaultDir;
        }
        stringBuilder.append(str);
        stringBuilder.append(hMSTime);
        stringBuilder.append("_crash.txt");
        return stringBuilder.toString();
    }

    public static void writeCrashContent(String str) {
        input2File(str, crashPath());
    }

    public static void restartApp() {
        Utils.navigation(RouterHub.APP_MAIN_ACTIVITY);
    }

    private CrashUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init() {
        init("");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init(@NonNull File file) {
        init(file.getAbsolutePath(), null);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init(String str) {
        init(str, null);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init(OnCrashListener onCrashListener) {
        init("", onCrashListener);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init(@NonNull File file, OnCrashListener onCrashListener) {
        init(file.getAbsolutePath(), onCrashListener);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    public static void init(String str, OnCrashListener onCrashListener) {
        String format;
        if (isSpace(str)) {
            dir = null;
        } else {
            StringBuilder stringBuilder;
            format = logfile.format(new Date());
            if (str.endsWith(FILE_SEP)) {
                stringBuilder = new StringBuilder();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                str = FILE_SEP;
            }
            stringBuilder.append(str);
            stringBuilder.append(format);
            stringBuilder.append(FILE_SEP);
            dir = stringBuilder.toString();
        }
        format = "crash";
        if ("mounted".equals(Environment.getExternalStorageState()) == null || Utils.getApp().getExternalCacheDir() == null) {
            str = new StringBuilder();
            str.append(Utils.getApp().getCacheDir());
            str.append(FILE_SEP);
            str.append(format);
            str.append(FILE_SEP);
            defaultDir = str.toString();
        } else {
            str = new StringBuilder();
            str.append(Utils.getApp().getExternalCacheDir());
            str.append(FILE_SEP);
            str.append(format);
            str.append(FILE_SEP);
            defaultDir = str.toString();
        }
        sOnCrashListener = onCrashListener;
        Thread.setDefaultUncaughtExceptionHandler(UNCAUGHT_EXCEPTION_HANDLER);
    }

    private static void input2File(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() {
                public Boolean call() {
                    IOException e;
                    BufferedWriter bufferedWriter;
                    Boolean valueOf;
                    Throwable th;
                    BufferedWriter bufferedWriter2 = null;
                    try {
                        BufferedWriter bufferedWriter3 = new BufferedWriter(new FileWriter(str2, true));
                        try {
                            bufferedWriter3.write(str);
                            Boolean valueOf2 = Boolean.valueOf(true);
                            try {
                                bufferedWriter3.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            return valueOf2;
                        } catch (IOException e3) {
                            bufferedWriter = bufferedWriter3;
                            e2 = e3;
                            bufferedWriter2 = bufferedWriter;
                            try {
                                e2.printStackTrace();
                                valueOf = Boolean.valueOf(false);
                                if (bufferedWriter2 != null) {
                                    try {
                                        bufferedWriter2.close();
                                    } catch (IOException e32) {
                                        e32.printStackTrace();
                                    }
                                }
                                return valueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                if (bufferedWriter2 != null) {
                                    try {
                                        bufferedWriter2.close();
                                    } catch (IOException e322) {
                                        e322.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            bufferedWriter = bufferedWriter3;
                            th = th3;
                            bufferedWriter2 = bufferedWriter;
                            if (bufferedWriter2 != null) {
                                bufferedWriter2.close();
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        valueOf = Boolean.valueOf(false);
                        if (bufferedWriter2 != null) {
                            bufferedWriter2.close();
                        }
                        return valueOf;
                    }
                }
            }).get()).booleanValue() != null) {
                return;
            }
        } catch (String str3) {
            str3.printStackTrace();
        } catch (String str32) {
            str32.printStackTrace();
        }
        str32 = new StringBuilder();
        str32.append("write crash info to ");
        str32.append(str2);
        str32.append(" failed!");
        Log.e("CrashUtils", str32.toString());
    }

    private static boolean createOrExistsFile(String str) {
        File file = new File(str);
        if (file.exists() != null) {
            return file.isFile();
        }
        if (createOrExistsDir(file.getParentFile()) == null) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (String str2) {
            str2.printStackTrace();
            return false;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean createOrExistsDir(java.io.File r1) {
        /*
        if (r1 == 0) goto L_0x0017;
    L_0x0002:
        r0 = r1.exists();
        if (r0 == 0) goto L_0x000f;
    L_0x0008:
        r1 = r1.isDirectory();
        if (r1 == 0) goto L_0x0017;
    L_0x000e:
        goto L_0x0015;
    L_0x000f:
        r1 = r1.mkdirs();
        if (r1 == 0) goto L_0x0017;
    L_0x0015:
        r1 = 1;
        goto L_0x0018;
    L_0x0017:
        r1 = 0;
    L_0x0018:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.CrashUtils.createOrExistsDir(java.io.File):boolean");
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String getHMSTime(long j) {
        return new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(j));
    }
}
