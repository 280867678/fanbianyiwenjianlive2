package com.ss.android.downloadlib.f;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.b$h.d;
import d.g.a.a.a;
import d.k.a.a.a.a.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ToolUtils.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static Object[] f5740a = new Object[0];

    /* renamed from: b  reason: collision with root package name */
    private static Object[] f5741b = new Object[73];

    /* renamed from: c  reason: collision with root package name */
    static final char[] f5742c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: d  reason: collision with root package name */
    private static String f5743d = null;

    public static String a(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            MessageDigest instance = MessageDigest.getInstance(m4858("ꂐ蓄餒").intern());
            if (instance == null) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[a.DEFAULT_SOCKET_BUFFER_SIZE];
                while (true) {
                    int read = fileInputStream.read(bArr, 0, bArr.length);
                    if (read <= 0) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                }
                String a2 = a(instance.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return a2;
            } catch (Exception unused) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static boolean c(Context context, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return false;
            }
            String str2 = packageArchiveInfo.packageName;
            int i2 = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i2 <= packageInfo.versionCode;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static Intent d(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        String intern = m4858("ꂼ蓮饃ﾍꂲ蓩饃\uffd1ꂴ蓮饓ﾚꂳ蓴餉ﾜꂼ蓴饂ﾘꂲ蓲饞\uffd1ꂑ蓁饲ﾱꂞ蓈饢ﾭ").intern();
        if (!launchIntentForPackage.hasCategory(intern)) {
            launchIntentForPackage.addCategory(intern);
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static void e(Context context, String str) throws b.g.c {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new b.g.c(4);
        }
        Intent intent = new Intent(m4858("ꂼ蓮饃ﾍꂲ蓩饃\uffd1ꂴ蓮饓ﾚꂳ蓴餉ﾞꂾ蓴饎ﾐꂳ蒮饱ﾶꂘ蓗").intern(), Uri.parse(m4858("ꂰ蓡饕ﾔꂸ蓴餝\uffd0ꃲ蓤饂ﾋꂼ蓩饋ﾌꃢ蓩饃ￂ").intern() + str));
        if (a(context, intent)) {
            String d2 = f.d();
            if (b(context, d2)) {
                intent.setPackage(d2);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            throw new b.g.c(3, 0, str);
        }
        throw new b.g.c(4, 1, str);
    }

    @Deprecated
    public static void f(Context context, String str) throws b.g.c {
        if (context == null) {
            throw new b.g.c(0);
        } else if (b(context, str)) {
            Intent d2 = d(context, str);
            if (d2 == null) {
                throw new b.g.c(0);
            }
            d2.putExtra(m4858("ꂎ蓔饦ﾭꂉ蓟饨ﾱꂑ蓙饸ﾹꂒ蓒饸ﾾꂓ蓄饵ﾰꂔ蓄").intern(), true);
            try {
                context.startActivity(d2);
                throw new b.g.c(2, 0, str);
            } catch (Exception unused) {
                throw new b.g.c(0);
            }
        } else {
            throw new b.g.c(0);
        }
    }

    public static boolean g(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent(m4858("ꂼ蓮饃ﾍꂲ蓩饃\uffd1ꂴ蓮饓ﾚꂳ蓴餉ﾞꂾ蓴饎ﾐꂳ蒮饱ﾶꂘ蓗").intern());
            intent.setData(parse);
            intent.addFlags(268435456);
            intent.putExtra(m4858("ꂲ蓰饂ﾑꂂ蓵饕ﾓ").intern(), str);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public static String h(Context context, String str) {
        PackageInfo packageArchiveInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return "";
            }
            return packageArchiveInfo.packageName;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: ًًًًٌٌٍَََُُُُِِِِّّّٖٕٟٖٕٜٜٔٛٚٗٞٔٛٔٗٙٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4858(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41181));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33920));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39207));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََََُّّّّّّّْْْْْٜٜٜٖٜ٘ٞٞٔٗٛٚٓٗٚٞ٘ٓٛٝ  reason: not valid java name and contains not printable characters */
    private static int m4859(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1695559417);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean b(Context context, String str) {
        if (context == null) {
            context = b.r.a();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = b.r.a();
        }
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES);
        return queryIntentActivities != null && queryIntentActivities.size() > 0;
    }

    public static void c(Context context, String str, String str2) throws b.g.c {
        if (context != null) {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent(m4858("ꂼ蓮饃ﾍꂲ蓩饃\uffd1ꂴ蓮饓ﾚꂳ蓴餉ﾞꂾ蓴饎ﾐꂳ蒮饱ﾶꂘ蓗").intern());
            intent.setData(parse);
            intent.addFlags(268435456);
            if (b(context, intent)) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 26 || i2 >= 29) {
                    intent.putExtra(m4858("ꂲ蓰饂ﾑꂂ蓵饕ﾓ").intern(), str);
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                } else {
                    TTDelegateActivity.a(str);
                }
                throw new b.g.c(1, 0, str2);
            }
            throw new b.g.c(0);
        }
        throw new b.g.c(0);
    }

    @Deprecated
    public static void b(Context context, String str, String str2) throws b.g.c {
        if (context != null) {
            if (TextUtils.isEmpty(str)) {
                f(context, str2);
            } else {
                c(context, str, str2);
            }
            throw new b.g.c(0);
        }
        throw new b.g.c(0);
    }

    public static String a(byte[] bArr) {
        if (bArr != null) {
            return a(bArr, 0, bArr.length);
        }
        throw new NullPointerException(m4858("ꂿ蓹饓ﾚꂮ蒠饎ﾌꃽ蓮饒ﾓꂱ").intern());
    }

    public static String a(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new NullPointerException(m4858("ꂿ蓹饓ﾚꂮ蒠饎ﾌꃽ蓮饒ﾓꂱ").intern());
        } else if (i2 < 0 || i2 + i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i4 = i3 * 2;
            char[] cArr = new char[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = bArr[i6 + i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                int i8 = i5 + 1;
                char[] cArr2 = f5742c;
                cArr[i5] = cArr2[i7 >> 4];
                i5 = i8 + 1;
                cArr[i8] = cArr2[i7 & 15];
            }
            return new String(cArr, 0, i4);
        }
    }

    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new File(str).exists();
        }
        return false;
    }

    public static long a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        try {
            return Long.valueOf(jSONObject.optString(str)).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES);
            if (queryIntentActivities != null) {
                return !queryIntentActivities.isEmpty();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Drawable a(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (!(context == null || TextUtils.isEmpty(str) || (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) == null)) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static d a(String str, int i2, String str2) {
        d dVar = new d();
        if (TextUtils.isEmpty(str)) {
            return dVar;
        }
        try {
            PackageInfo packageInfo = b.r.a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                dVar.a(d.f5610b);
                j g2 = b.r.g();
                if (g2 != null && g2.a() && !a(packageInfo.versionCode, i2, packageInfo.versionName, str2)) {
                    dVar.a(d.f5611c);
                }
            }
        } catch (Exception unused) {
        }
        return dVar;
    }

    private static boolean a(int i2, int i3, String str, String str2) {
        if (i3 != 0 || !TextUtils.isEmpty(str2)) {
            return (i3 > 0 && i2 >= i3) || a(str, str2) >= 0;
        }
        return true;
    }

    public static boolean a(d.k.a.b.b.c.a aVar) {
        if (aVar == null) {
            return false;
        }
        return a(aVar.d(), aVar.i(), aVar.j()).a();
    }

    public static boolean a(d.k.a.a.a.c.d dVar) {
        if (dVar == null) {
            return false;
        }
        return a(dVar.p(), dVar.l(), dVar.m()).a();
    }

    public static boolean a(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !packageArchiveInfo.packageName.equals(str2)) {
                return false;
            }
            int i2 = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i2 == packageInfo.versionCode;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void a(Context context, String str, d.k.a.a.a.c.d dVar) throws b.g.c {
        if (context != null) {
            if (TextUtils.isEmpty(str)) {
                a(context, dVar);
            } else {
                c(context, str, dVar.p());
            }
            throw new b.g.c(0);
        }
        throw new b.g.c(0);
    }

    public static void a(Context context, d.k.a.a.a.c.d dVar) throws b.g.c {
        if (context == null) {
            throw new b.g.c(0);
        } else if (a(dVar)) {
            Intent d2 = d(context, dVar.p());
            if (d2 == null) {
                throw new b.g.c(0);
            }
            d2.putExtra(m4858("ꂎ蓔饦ﾭꂉ蓟饨ﾱꂑ蓙饸ﾹꂒ蓒饸ﾾꂓ蓄饵ﾰꂔ蓄").intern(), true);
            try {
                context.startActivity(d2);
                throw new b.g.c(2, 0, dVar.p());
            } catch (Exception unused) {
                throw new b.g.c(0);
            }
        } else {
            throw new b.g.c(0);
        }
    }

    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, String str) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
        Mac instance = Mac.getInstance(str);
        instance.init(secretKeySpec);
        return instance.doFinal(bArr);
    }

    public static String a(String str, int i2) {
        return i2 == 0 ? "" : (TextUtils.isEmpty(str) || str.length() <= i2) ? str : str.substring(0, i2);
    }

    public static boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        int a2 = aVar.a();
        String message = aVar.getMessage();
        if (a2 != 1006) {
            return (a2 == 1023 || a2 == 1039 || a2 == 1040) && !TextUtils.isEmpty(message) && message.contains(m4858("ꂘ蓎饨ﾬꂍ蓃餇ￗꂓ蓯餇ﾌꂭ蓡饄ﾚꃽ蓬饂ﾙꂩ蒠饈ﾑꃽ蓤饂ﾉꂴ蓣饂ￖ").intern());
        }
        return true;
    }

    public static int a(String str, String str2) {
        String intern = m4858("ꂁ蒮").intern();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.equals(str2)) {
                    return 0;
                }
                String[] split = str.split(intern);
                String[] split2 = str2.split(intern);
                int min = Math.min(split.length, split2.length);
                int i2 = 0;
                int i3 = 0;
                while (i2 < min) {
                    i3 = Integer.parseInt(split[i2]) - Integer.parseInt(split2[i2]);
                    if (i3 != 0) {
                        break;
                    }
                    i2++;
                }
                if (i3 != 0) {
                    return i3 > 0 ? 1 : -1;
                }
                for (int i4 = i2; i4 < split.length; i4++) {
                    if (Integer.parseInt(split[i4]) > 0) {
                        return 1;
                    }
                }
                while (i2 < split2.length) {
                    if (Integer.parseInt(split2[i2]) > 0) {
                        return -1;
                    }
                    i2++;
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return -2;
    }

    public static void a(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            activity.finish();
        }
    }

    public static boolean a() {
        String[] split;
        String str = Build.MODEL;
        String optString = b.r.h().optString(m4858("ꂳ蓥饂ﾛꂂ蓣饋ﾚꂼ蓲饸ﾋꂼ蓳饌ﾠꂯ蓥饔ﾚꂩ蓟饋ﾖꂮ蓴").intern(), "");
        if (TextUtils.isEmpty(optString) || (split = optString.split(m4858("ꃱ").intern())) == null) {
            return true;
        }
        for (String str2 : split) {
            if (!(TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.equalsIgnoreCase(str2))) {
                return false;
            }
        }
        return true;
    }
}
