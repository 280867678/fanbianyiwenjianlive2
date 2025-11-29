package com.duoduo.util;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.format.DateFormat;
import android.widget.Toast;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: AppUtils.java */
/* loaded from: classes.dex */
public class c {

    /* compiled from: AppUtils.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f4788a;

        /* renamed from: b  reason: collision with root package name */
        public long f4789b;

        /* renamed from: c  reason: collision with root package name */
        public long f4790c;

        /* renamed from: ًٌٌٌٌَُِّّّٖٕٖٕٟٕٟٟٗٙٞٛٓٗٗٚٛٞٚٝٚٓٗٙٔٗٞٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3899(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-778293292);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍُُُِّْٜٕٟٖٕٖٖٕٝٛٙٗٚٝٗٔٓ٘ٞ٘ٞٔٛٝٙٗٞ٘ٔ٘  reason: not valid java name and contains not printable characters */
        private static String m3900(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13391));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23997));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28692));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private static long a(int i2) {
        return (i2 * 3066.0f) - 2197.0f;
    }

    public static boolean a(Context context, String str) {
        PackageInfo packageInfo;
        if (k0.e(str)) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static void b(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(m3898("郯㈔䝿ﾍ郡㈓䝿\uffd1郧㈔䝯ﾚ郠㈎䜵ﾞ郭㈎䝲ﾐ郠㉔䝖ﾾ郇㈴").intern());
            intent.addCategory(m3898("郯㈔䝿ﾍ郡㈓䝿\uffd1郧㈔䝯ﾚ郠㈎䜵ﾜ郯㈎䝾ﾘ郡㈈䝢\uffd1郂㈻䝎ﾱ郍㈲䝞ﾭ").intern());
            intent.setPackage(str);
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            if (queryIntentActivities.size() > 0) {
                ResolveInfo resolveInfo = queryIntentActivities.get(0);
                intent.setComponent(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
                context.startActivity(intent);
            } else {
                Toast.makeText(context, m3898("\uf2f0籷ᔫ곺쒃㉀").intern() + str, 0).show();
            }
        } catch (Exception e2) {
            Toast.makeText(context, m3898("쒡惒᠙ꇇ邴").intern() + e2.getMessage(), 0).show();
        }
    }

    public static void c(Context context, String str) {
        try {
            Intent intent = new Intent(m3898("郯㈔䝿ﾍ郡㈓䝿\uffd1郧㈔䝯ﾚ郠㈎䜵ﾞ郭㈎䝲ﾐ郠㉔䝍ﾶ郋㈭").intern());
            intent.setData(Uri.parse(m3898("郣㈛䝩ﾔ郫㈎䜡\uffd0邡㈞䝾ﾋ郯㈓䝷ﾌ邱㈓䝿ￂ").intern() + str));
            context.startActivity(intent);
        } catch (Exception unused) {
            n0.d(k0.b(m3897(-826363839)));
        }
    }

    public static a d() {
        return a(Environment.getExternalStorageState().equals(m3898("郣㈕䝮ﾑ郺\u321f䝿").intern()) ? Environment.getExternalStorageDirectory().getPath() : "");
    }

    /* renamed from: ًٌٍٍٍَُُُُُِّّّْْٖٜٖٕٜ٘ٞٔٙ٘ٔٝٝٗٞٓٞٞٓٚٙٝ٘  reason: not valid java name and contains not printable characters */
    private static int m3897(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2043547057;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍََََُُُُِِّْْٟٜٜٖٟٛٓٓٚٓٗٓ٘ٞٝٙٚٚٗٓ  reason: not valid java name and contains not printable characters */
    private static String m3898(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37006));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12922));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18203));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(Context context) {
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(m3898("郯㈙䝯ﾖ郸㈓䝯ﾆ").intern())).getRunningAppProcesses();
        if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static String c(long j2) {
        String str;
        String str2;
        int i2 = (int) (j2 / 60);
        String intern = m3898("邾").intern();
        if (i2 < 10) {
            str = intern + i2;
        } else {
            str = "" + i2;
        }
        int i3 = (int) (j2 % 60);
        if (i3 < 10) {
            str2 = intern + i3;
        } else {
            str2 = "" + i3;
        }
        return str + m3898("邴").intern() + str2;
    }

    public static String d(long j2) {
        return d(((int) j2) / 1000);
    }

    public static String d(int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i2 / 60;
        String intern = m3898("邾").intern();
        stringBuffer.append(i3 < 10 ? intern : "");
        stringBuffer.append(i3);
        stringBuffer.append(m3898("邴").intern());
        int i4 = i2 % 60;
        if (i4 >= 10) {
            intern = "";
        }
        stringBuffer.append(intern);
        stringBuffer.append(i4);
        return stringBuffer.toString();
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String a(String str, long j2) {
        Date date = new Date(j2);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(m3898("郏㈉䝲ﾞ邡㈩䝳ﾞ郠㈝䝳ﾞ郧").intern()));
        return simpleDateFormat.format(date);
    }

    public static boolean c() {
        return Environment.getExternalStorageState().equals(m3898("郣㈕䝮ﾑ郺\u321f䝿").intern());
    }

    public static String a(long j2) {
        return DateFormat.format(m3898("郷㈃䝢ﾆ那㈷䝖ￒ郪㈞䜻ﾔ郥㉀䝶ﾒ邴㈉䝨").intern(), j2).toString();
    }

    public static int a() {
        long j2;
        long j3;
        if (Environment.getExternalStorageState().equals(m3898("郣㈕䝮ﾑ郺\u321f䝿").intern())) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                if (Build.VERSION.SDK_INT >= 18) {
                    j2 = statFs.getBlockSizeLong();
                    statFs.getBlockCountLong();
                    j3 = statFs.getAvailableBlocksLong();
                } else {
                    j2 = statFs.getBlockSize();
                    statFs.getBlockCount();
                    j3 = statFs.getAvailableBlocks();
                }
                return (int) (((j3 * j2) / 1024) / 1024);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static boolean b(Context context) {
        String a2 = a(context);
        return !k0.e(a2) && a2.equals(context.getPackageName());
    }

    public static String c(int i2) {
        if (i2 <= 10000) {
            return String.valueOf(i2);
        }
        Locale locale = Locale.getDefault();
        double d2 = i2;
        Double.isNaN(d2);
        return String.format(locale, m3898("邫㉔䜩ﾙ\ude89").intern(), Double.valueOf((d2 * 1.0d) / 10000.0d));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static String b() {
        StorageManager storageManager = (StorageManager) App.d().getSystemService(m3898("都㈎䝴ﾍ郯㈝䝾").intern());
        if (storageManager == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(m3898("郯㈔䝿ﾍ郡㈓䝿\uffd1郡㈉䜵ﾌ郺㈕䝩ﾞ郩\u321f䜵ﾬ郺㈕䝩ﾞ郩\u321f䝍ﾐ郢㈏䝶ﾚ").intern());
            Method method = storageManager.getClass().getMethod(m3898("郩\u321f䝯ﾩ郡㈖䝮ﾒ郫㈶䝲ﾌ郺").intern(), new Class[0]);
            Method method2 = cls.getMethod(m3898("郩\u321f䝯ﾯ郯㈎䝳").intern(), new Class[0]);
            Method method3 = cls.getMethod(m3898("郧㈉䝉ﾚ郣㈕䝭ﾞ郬㈖䝾").intern(), new Class[0]);
            Object invoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(invoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(invoke, i2);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
        }
        return null;
    }

    public static a a(String str) {
        long j2;
        long j3;
        long j4;
        a aVar = new a();
        try {
            StatFs statFs = new StatFs(str);
            if (Build.VERSION.SDK_INT >= 18) {
                j4 = statFs.getBlockSizeLong();
                j3 = statFs.getBlockCountLong();
                j2 = statFs.getAvailableBlocksLong();
            } else {
                j4 = statFs.getBlockSize();
                j3 = statFs.getBlockCount();
                j2 = statFs.getAvailableBlocks();
            }
            aVar.f4789b = j2 * j4;
            aVar.f4788a = j3 * j4;
            aVar.f4790c = aVar.f4788a - aVar.f4789b;
        } catch (Exception unused) {
        }
        return aVar;
    }

    public static String b(int i2) {
        return i2 >= 0 ? b(a(i2)) : "";
    }

    public static String b(long j2) {
        double d2;
        Double.isNaN(j2);
        return String.format(m3898("邫㉔䜪ﾙ").intern(), Double.valueOf(d2 / 1048576.0d)) + m3898("郃").intern();
    }

    public static String a(long j2, int i2) {
        double d2;
        Double.isNaN(i2 * j2);
        return String.format(m3898("邫㉔䜩ﾙ").intern(), Double.valueOf(d2 / 1.048576E8d)) + m3898("郃㉚䜴\uffdf").intern() + b(j2);
    }
}
