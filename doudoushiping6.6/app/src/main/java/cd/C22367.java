package cd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22367 {
    /* renamed from: ̗̖ */
    public static List<String> m69615(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            for (ActivityInfo activityInfo : context.getPackageManager().getPackageArchiveInfo(str, 1).activities) {
                arrayList.add(activityInfo.name);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public static List<String> m72664(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: ̖̙ */
    public static Drawable m69617(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            return applicationInfo.loadIcon(packageManager);
        } catch (OutOfMemoryError e) {
            Log.e(CryptoBox.decrypt("F20C81F0B487BB073A32F48C9906B9F5"), e.toString());
            return null;
        }
    }

    /* renamed from: ̖̗̙  reason: not valid java name and contains not printable characters */
    public static Drawable m72663(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                try {
                    return packageInfo.applicationInfo.loadIcon(packageManager);
                } catch (OutOfMemoryError e) {
                    Log.e(CryptoBox.decrypt("F20C81F0B487BB073A32F48C9906B9F5"), e.toString());
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public static String m72667(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                try {
                    return packageInfo.applicationInfo.loadLabel(packageManager).toString();
                } catch (OutOfMemoryError e) {
                    Log.e(CryptoBox.decrypt("F20C81F0B487BB073A32F48C9906B9F5"), e.toString());
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    public static String m72662(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: ̖̗ */
    public static int m69618(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 1).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: ̗ */
    public static int m69616(Context context, File file) {
        return context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1).versionCode;
    }

    /* renamed from: ̖̖̖  reason: not valid java name and contains not printable characters */
    public static int m72661(Context context) {
        return m69618(context, context.getPackageName());
    }

    /* renamed from: ̖̖ */
    public static boolean m69619(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        PackageInfo packageInfo = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return packageInfo != null;
    }

    /* renamed from: ̙̙ */
    public static int m69613(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures[0].hashCode();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: ̙̗ */
    public static String m69614(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return applicationInfo.packageName;
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public static int m72666(Context context, String str) {
        try {
            return context.getPackageManager().getPackageArchiveInfo(str, 64).signatures[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ̙̙̗  reason: not valid java name and contains not printable characters */
    public static String m72668(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            return packageInfo.versionName + CryptoBox.decrypt("D328DDDF60061D3F") + packageInfo.versionCode + CryptoBox.decrypt("A7F185B65733FA1C");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: ̗̗̖̖  reason: not valid java name and contains not printable characters */
    public static boolean m72665(String str) {
        return C22415.m72736(str) && str.length() > 21;
    }
}
