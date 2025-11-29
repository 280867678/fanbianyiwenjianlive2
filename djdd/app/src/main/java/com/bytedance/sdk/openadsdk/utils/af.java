package com.bytedance.sdk.openadsdk.utils;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;
import d.b.a.q.p.z.b;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ToolUtils.java */
/* loaded from: classes.dex */
public class af {

    /* renamed from: a  reason: collision with root package name */
    private static String f3479a;

    /* renamed from: b  reason: collision with root package name */
    private static String f3480b;

    /* renamed from: c  reason: collision with root package name */
    private static String f3481c;

    public static String a(int i2) {
        switch (i2) {
            case 1:
                return m2418("췃\ue301\ue724ﾚ췂\ue309\ue722ﾠ췇\ue308\ue719ﾓ췇\ue302\ue722ﾖ췈\ue30b\ue736ﾞ췁\ue309").intern();
            case 2:
                return m2418("췄\ue30d\ue728ﾑ췃\ue31e\ue719ﾞ췂\ue333\ue72aﾞ췈\ue308\ue72fﾑ췁\ue31c\ue727ﾘ췃").intern();
            case 3:
                return m2418("췏\ue302\ue732ﾚ췔\ue30d\ue725ﾋ췏\ue303\ue728ﾠ췊\ue30d\ue728ﾛ췏\ue302\ue721ﾏ췇\ue30b\ue723").intern();
            case 4:
                return m2418("췕\ue31c\ue72aﾞ췕\ue304\ue719ﾞ췂\ue333\ue72aﾞ췈\ue308\ue72fﾑ췁\ue31c\ue727ﾘ췃").intern();
            case 5:
                return m2418("췀\ue319\ue72aﾓ췕\ue30f\ue734ﾚ췃\ue302\ue719ﾖ췈\ue318\ue723ﾍ췕\ue318\ue72fﾋ췏\ue30d\ue72aﾠ췇\ue308").intern();
            case 6:
                return m2418("췂\ue31e\ue727ﾈ췹\ue30d\ue722ﾠ췊\ue30d\ue728ﾛ췏\ue302\ue721ﾏ췇\ue30b\ue723").intern();
            case 7:
                return m2418("췔\ue309\ue731ﾞ췔\ue308\ue723ﾛ췹\ue31a\ue72fﾛ췃\ue303\ue719ﾓ췇\ue302\ue722ﾖ췈\ue30b\ue736ﾞ췁\ue309").intern();
            default:
                return null;
        }
    }

    public static boolean a(Context context, String str) {
        Intent b2;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (!c(context, str) || (b2 = b(context, str)) == null) {
                    return false;
                }
                b2.putExtra(m2418("췵\ue338\ue707ﾭ췲\ue333\ue709ﾱ췪\ue335\ue719ﾹ췩\ue33e\ue719ﾾ취\ue328\ue714ﾰ췯\ue328").intern(), true);
                b.a(context, b2, null);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static Intent b(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        String intern = m2418("췇\ue302\ue722ﾍ췉\ue305\ue722\uffd1췏\ue302\ue732ﾚ췈\ue318\ue768ﾜ췇\ue318\ue723ﾘ췉\ue31e\ue73f\uffd1췪\ue32d\ue713ﾱ췥\ue324\ue703ﾭ").intern();
        if (!launchIntentForPackage.hasCategory(intern)) {
            launchIntentForPackage.addCategory(intern);
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static String b(int i2) {
        return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 4) ? m2418("췕\ue31c\ue72aﾞ췕\ue304\ue719ﾞ췂").intern() : i2 != 7 ? i2 != 8 ? i2 != 9 ? m2418("췃\ue301\ue724ﾚ췂\ue309\ue722ﾠ췇\ue308").intern() : m2418("췂\ue31e\ue727ﾈ췹\ue30d\ue722").intern() : m2418("췀\ue319\ue72aﾓ췕\ue30f\ue734ﾚ췃\ue302\ue719ﾖ췈\ue318\ue723ﾍ췕\ue318\ue72fﾋ췏\ue30d\ue72aﾠ췇\ue308").intern() : m2418("췔\ue309\ue731ﾞ췔\ue308\ue723ﾛ췹\ue31a\ue72fﾛ췃\ue303").intern() : m2418("췏\ue302\ue732ﾚ췔\ue30d\ue725ﾋ췏\ue303\ue728").intern() : m2418("췄\ue30d\ue728ﾑ췃\ue31e\ue719ﾞ췂").intern();
    }

    public static boolean c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean d(Context context, String str) {
        return h.b() != null && !h.b().a();
    }

    public static boolean e(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent(m2418("췇\ue302\ue722ﾍ췉\ue305\ue722\uffd1췏\ue302\ue732ﾚ췈\ue318\ue768ﾞ췅\ue318\ue72fﾐ췈\ue342\ue702ﾶ췧\ue320").intern(), Uri.parse(m2418("췒\ue309\ue72aￅ").intern() + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                b.a(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String f(k kVar) {
        return e(kVar) ? m2418("췂\ue309\ue723ﾏ췊\ue305\ue728ﾔ췹\ue30a\ue727ﾖ췊").intern() : m2418("췏\ue302\ue735ﾋ췇\ue300\ue72aﾚ췂").intern();
    }

    public static double g(String str) {
        JSONObject b2 = b(str);
        if (b2 != null) {
            return b2.optDouble(m2418("췖\ue30d\ue725ﾔ췹\ue318\ue72fﾒ췃").intern(), 0.0d);
        }
        return 0.0d;
    }

    public static String h(String str) {
        JSONObject b2 = b(str);
        return b2 != null ? b2.optString(m2418("췔\ue309\ue737ﾠ췏\ue308").intern(), "") : "";
    }

    public static byte[] i(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            try {
                gZIPOutputStream.write(str.getBytes());
                try {
                    gZIPOutputStream.close();
                } catch (Exception e2) {
                    s.b(e2.toString());
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e3) {
                s.b(e3.toString());
                try {
                    gZIPOutputStream.close();
                } catch (Exception e4) {
                    s.b(e4.toString());
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Exception e5) {
                s.b(e5.toString());
            }
            throw th;
        }
    }

    public static boolean j(String str) {
        try {
            return Pattern.compile(m2418("췽구\ue76b恚췻").intern()).matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return l(str) || m(str);
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches(m2418("춎\ue337\ue777ￒ춟\ue331\ue73aﾤ춗\ue341\ue77fﾢ췺\ue308\ue73aￎ췺\ue308\ue73dￍ췛\ue310\ue774ﾤ춖\ue341\ue772ﾢ췺\ue308\ue73aￍ춓\ue337\ue776ￒ춓\ue331\ue76fￗ췺\ue342\ue76eﾣ췂\ue310\ue71dￎ춋\ue355\ue71bﾣ췂\ue310\ue777ﾣ췂\ue317\ue774ﾂ췚\ue35e\ue71dￏ춋\ue358\ue71bﾣ췂\ue310\ue774ￊ췽\ue35c\ue76bￊ췻\ue345\ue76fﾄ축\ue311").intern(), str);
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return n(str) || o(str);
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches(m2418("췸\ue344\ue779ￅ췽\ue35c\ue76bￆ췇\ue341\ue720ﾾ춋\ue32a\ue71bﾄ춗\ue340\ue772ﾂ출\ue345\ue73d\uffc8췛\ue337\ue776ￒ춟\ue30d\ue76bﾙ췧\ue341\ue700ﾢ췝\ue35d\ue76aￋ췛\ue348").intern(), str);
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches(m2418("췸\ue344\ue76e\uffc0출\ue337\ue776ￒ춟\ue32d\ue76bﾹ췇\ue341\ue720ﾢ췝\ue35d\ue76aￋ췛\ue344\ue779ￅ출\ue337\ue776ￒ춟\ue32d\ue76bﾹ췇\ue341\ue720ﾢ췝\ue35d\ue76aￋ췛\ue345\ue76cￖ춙\ue345\ue77cￅ춎\ue344\ue779ￅ췽\ue35c\ue76bￆ췧\ue341\ue700ﾞ춋\ue30a\ue71bﾄ춗\ue340\ue772ﾂ춎\ue353\ue77cￅ췽\ue35c\ue76bￆ췧\ue341\ue700ﾞ춋\ue30a\ue71bﾄ춗\ue340\ue772ﾂ춏\ue346\ue76f\uffc0춏\ue348").intern(), str);
    }

    /* renamed from: ًًًًًٌٌٍَََََُُِِّّٜٕٖٜٖٖٓٗ٘ٚٙٝ٘ٛٞٗٙٓ٘ٗٔ  reason: not valid java name and contains not printable characters */
    private static int m2417(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 450672991;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍٍٍُِِِّّّّْٕٕٜٖٜٜٚٛٓٗٚ٘ٛٗٝٗ٘٘٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static String m2418(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52646));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58220));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59206));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean d(k kVar) {
        return kVar != null && c(kVar.J()) == 8;
    }

    public static int f(String str) {
        JSONObject b2 = b(str);
        if (b2 != null) {
            return b2.optInt(m2418("췓\ue318").intern(), 0);
        }
        return 0;
    }

    public static int d(String str) {
        JSONObject b2 = b(str);
        if (b2 != null) {
            return b2.optInt(m2418("췔\ue305\ue732").intern(), 0);
        }
        return 0;
    }

    public static String g(k kVar) {
        if (kVar == null || kVar.H() == null || TextUtils.isEmpty(kVar.H().b())) {
            return null;
        }
        return kVar.H().b();
    }

    public static boolean c(k kVar) {
        return kVar != null && c(kVar.J()) == 7;
    }

    public static synchronized String f() {
        String str;
        synchronized (af.class) {
            if (TextUtils.isEmpty(f3481c) && n.a() != null) {
                PackageInfo packageInfo = n.a().getPackageManager().getPackageInfo(d(), 0);
                f3480b = String.valueOf(packageInfo.versionCode);
                f3481c = packageInfo.versionName;
            }
            str = f3481c;
        }
        return str;
    }

    public static int c(String str) {
        JSONObject b2 = b(str);
        if (b2 != null) {
            return b2.optInt(m2418("췇\ue308\ue719ﾌ췊\ue303\ue732ﾠ췒\ue315\ue736ﾚ").intern(), 0);
        }
        return 0;
    }

    public static synchronized String d() {
        String str;
        synchronized (af.class) {
            if (TextUtils.isEmpty(f3479a) && n.a() != null) {
                f3479a = n.a().getPackageName();
            }
            str = f3479a;
        }
        return str;
    }

    public static boolean a(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities;
        return (intent == null || (queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, b.STANDARD_BUFFER_SIZE_BYTES)) == null || queryIntentActivities.size() <= 0) ? false : true;
    }

    public static JSONObject b(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static String c() {
        try {
            byte[] bArr = new byte[8];
            new SecureRandom().nextBytes(bArr);
            return j.a(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean e(k kVar) {
        return (kVar == null || kVar.I() == null || TextUtils.isEmpty(kVar.I().a())) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals(m2418("췄\ue30d\ue728ﾑ췃\ue31e\ue719ﾞ췂").intern())) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1364000502:
                if (str.equals(m2418("췔\ue309\ue731ﾞ췔\ue308\ue723ﾛ췹\ue31a\ue72fﾛ췃\ue303").intern())) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -764631662:
                if (str.equals(m2418("췀\ue319\ue72aﾓ췕\ue30f\ue734ﾚ췃\ue302\ue719ﾖ췈\ue318\ue723ﾍ췕\ue318\ue72fﾋ췏\ue30d\ue72aﾠ췇\ue308").intern())) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -712491894:
                if (str.equals(m2418("췃\ue301\ue724ﾚ췂\ue309\ue722ﾠ췇\ue308").intern())) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 174971131:
                if (str.equals(m2418("췕\ue31c\ue72aﾞ췕\ue304\ue719ﾞ췂").intern())) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 564365438:
                if (str.equals(m2418("췅\ue30d\ue725ﾗ췃\ue333\ue735ﾏ췊\ue30d\ue735ﾗ췹\ue30d\ue722").intern())) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1844104722:
                if (str.equals(m2418("췏\ue302\ue732ﾚ췔\ue30d\ue725ﾋ췏\ue303\ue728").intern())) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1912999166:
                if (str.equals(m2418("췂\ue31e\ue727ﾈ췹\ue30d\ue722").intern())) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return 1;
            case 1:
                return 6;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 7;
            default:
                return 1;
        }
    }

    public static boolean b(k kVar) {
        if (kVar != null) {
            return c(kVar.J()) == 3 || c(kVar.J()) == 4;
        }
        return false;
    }

    public static long e(String str) {
        JSONObject b2 = b(str);
        if (b2 != null) {
            return b2.optLong(m2418("췓\ue305\ue722").intern(), 0L);
        }
        return 0L;
    }

    public static boolean a(k kVar) {
        return kVar != null && c(kVar.J()) == 9;
    }

    public static String b() {
        return UUID.randomUUID().toString();
    }

    public static void a(@g0 k kVar, @g0 View view) {
        JSONObject b2 = b(kVar.J());
        if (b2 != null) {
            n.f().a(b2.optInt(m2418("췔\ue305\ue732").intern(), 0), b2.optString(m2418("췔\ue309\ue737ﾠ췏\ue308").intern(), ""), kVar.G(), ag.d(view.getRootView()));
        }
    }

    public static Map<String, Object> b(boolean z, k kVar, long j2, long j3, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(m2418("췅\ue31e\ue723ﾞ췒\ue305\ue730ﾚ췹\ue305\ue722").intern(), kVar.G());
        hashMap.put(m2418("췊\ue303\ue727ﾛ췹\ue318\ue72fﾒ췃").intern(), Long.valueOf(j2));
        if (!z) {
            hashMap.put(m2418("췃\ue31e\ue734ﾐ췔\ue333\ue725ﾐ췂\ue309").intern(), Long.valueOf(j3));
            if (TextUtils.isEmpty(str)) {
                str = m2418("췓\ue302\ue72dﾑ췉\ue31b\ue728").intern();
            }
            hashMap.put(m2418("췃\ue31e\ue734ﾐ췔\ue333\ue72bﾚ췕\ue31f\ue727ﾘ췃").intern(), str);
        }
        return hashMap;
    }

    public static synchronized String e() {
        String str;
        synchronized (af.class) {
            if (TextUtils.isEmpty(f3480b) && n.a() != null) {
                PackageInfo packageInfo = n.a().getPackageManager().getPackageInfo(d(), 0);
                f3480b = String.valueOf(packageInfo.versionCode);
                f3481c = packageInfo.versionName;
            }
            str = f3480b;
        }
        return str;
    }

    public static String f(Context context, String str) {
        Throwable th;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String readLine;
        try {
            fileReader = new FileReader(m2418("춉\ue31c\ue734ﾐ췅\ue343\ue72bﾚ췋\ue305\ue728ﾙ췉").intern());
            try {
                bufferedReader = new BufferedReader(fileReader, d.MESSAGE_BASE);
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused4) {
                                }
                            }
                            throw th3;
                        }
                    }
                } while (!readLine.contains(str));
                if (readLine == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused6) {
                    }
                    return null;
                }
                String[] split = readLine.split(m2418("췺\ue31f\ue76d").intern());
                s.b(m2418("췲\ue303\ue729ﾓ췳\ue318\ue72fﾓ췕").intern(), m2418("췁\ue309\ue732ﾫ췉\ue318\ue727ﾓ췫\ue309\ue72bﾐ췔\ue315\ue766ￂ춆").intern() + split[1]);
                String str2 = split[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused7) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused8) {
                }
                return str2;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static String a() {
        String str;
        try {
            str = System.getProperty(m2418("췎\ue318\ue732ﾏ춈\ue30d\ue721ﾚ췈\ue318").intern());
        } catch (Exception unused) {
            str = m2418("췓\ue302\ue70dﾑ췉\ue31b").intern();
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return "";
        }
        String intern = m2418("춝").intern();
        int lastIndexOf = str.lastIndexOf(intern);
        if (lastIndexOf != -1 && str.length() > lastIndexOf) {
            int i2 = lastIndexOf + 1;
            String substring = str.substring(0, i2);
            String substring2 = str.substring(i2);
            str = substring.concat(m2418("춆").intern() + Locale.getDefault().getLanguage() + m2418("춋").intern() + Locale.getDefault().getCountry() + intern).concat(substring2);
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char charAt = str.charAt(i3);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format(m2418("췺\ue319\ue763ￏ춒\ue314").intern(), Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static String b(@g0 Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e2) {
            s.e(m2418("췲\ue303\ue729ﾓ췳\ue318\ue72fﾓ췕").intern(), e2.toString());
            return "";
        }
    }

    public static String a(Context context) {
        com.bytedance.sdk.openadsdk.core.d a2 = com.bytedance.sdk.openadsdk.core.d.a(context);
        String intern = m2418("췒\ue303\ue732ﾞ췊\ue333\ue72bﾚ췋\ue303\ue734ﾆ").intern();
        String b2 = a2.b(intern, (String) null);
        if (b2 != null) {
            return b2;
        }
        String f2 = f(context, m2418("췫\ue309\ue72bﾫ췉\ue318\ue727ﾓ").intern());
        com.bytedance.sdk.openadsdk.core.d.a(context).a(intern, f2);
        return f2;
    }

    public static Map<String, Object> a(long j2, k kVar, com.bytedance.sdk.openadsdk.core.video.b.d dVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue735ﾋ췇\ue31e\ue732ﾠ췂\ue319\ue734ﾞ췒\ue305\ue729ﾑ").intern(), Long.valueOf(j2));
        if (kVar != null) {
            if (!TextUtils.isEmpty(kVar.G())) {
                hashMap.put(m2418("췅\ue31e\ue723ﾞ췒\ue305\ue730ﾚ췹\ue305\ue722").intern(), kVar.G());
            }
            r t = kVar.t();
            if (t != null) {
                hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue734ﾚ췕\ue303\ue72aﾊ췒\ue305\ue729ﾑ").intern(), t.e());
                hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue735ﾖ췜\ue309").intern(), Long.valueOf(t.c()));
            }
        }
        a(hashMap, dVar);
        return hashMap;
    }

    public static Map<String, Object> a(boolean z, k kVar, long j2, long j3, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(m2418("췅\ue31e\ue723ﾞ췒\ue305\ue730ﾚ췹\ue305\ue722").intern(), kVar.G());
        hashMap.put(m2418("췊\ue303\ue727ﾛ췹\ue318\ue72fﾒ췃").intern(), Long.valueOf(j2));
        r t = kVar.t();
        if (t != null) {
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue735ﾖ췜\ue309").intern(), Long.valueOf(t.c()));
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue734ﾚ췕\ue303\ue72aﾊ췒\ue305\ue729ﾑ").intern(), t.e());
        }
        if (!z) {
            hashMap.put(m2418("췃\ue31e\ue734ﾐ췔\ue333\ue725ﾐ췂\ue309").intern(), Long.valueOf(j3));
            if (TextUtils.isEmpty(str)) {
                str = m2418("췓\ue302\ue72dﾑ췉\ue31b\ue728").intern();
            }
            hashMap.put(m2418("췃\ue31e\ue734ﾐ췔\ue333\ue72bﾚ췕\ue31f\ue727ﾘ췃").intern(), str);
        }
        return hashMap;
    }

    public static Map<String, Object> a(k kVar, int i2, int i3, com.bytedance.sdk.openadsdk.core.video.b.d dVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(m2418("췅\ue31e\ue723ﾞ췒\ue305\ue730ﾚ췹\ue305\ue722").intern(), kVar.G());
        hashMap.put(m2418("췃\ue31e\ue734ﾐ췔\ue333\ue725ﾐ췂\ue309").intern(), Integer.valueOf(i2));
        hashMap.put(m2418("췃\ue314\ue732ﾍ췇\ue333\ue723ﾍ췔\ue303\ue734ﾠ췅\ue303\ue722ﾚ").intern(), Integer.valueOf(i3));
        r t = kVar.t();
        if (t != null) {
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue735ﾖ췜\ue309").intern(), Long.valueOf(t.c()));
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue734ﾚ췕\ue303\ue72aﾊ췒\ue305\ue729ﾑ").intern(), t.e());
        }
        a(hashMap, dVar);
        return hashMap;
    }

    public static Map<String, Object> a(k kVar, long j2, com.bytedance.sdk.openadsdk.core.video.b.d dVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(m2418("췅\ue31e\ue723ﾞ췒\ue305\ue730ﾚ췹\ue305\ue722").intern(), kVar.G());
        hashMap.put(m2418("췄\ue319\ue720ﾙ췃\ue31e\ue735ﾠ췒\ue305\ue72bﾚ").intern(), Long.valueOf(j2));
        r t = kVar.t();
        if (t != null) {
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue735ﾖ췜\ue309").intern(), Long.valueOf(t.c()));
            hashMap.put(m2418("췐\ue305\ue722ﾚ췉\ue333\ue734ﾚ췕\ue303\ue72aﾊ췒\ue305\ue729ﾑ").intern(), t.e());
        }
        a(hashMap, dVar);
        return hashMap;
    }

    private static void a(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.video.b.d dVar) {
        String intern = m2418("췐\ue305\ue722ﾚ췉\ue333\ue734ﾚ췕\ue303\ue72aﾊ췒\ue305\ue729ﾑ").intern();
        if (!map.containsKey(intern) && dVar != null) {
            try {
                if (dVar.a() != null) {
                    map.put(intern, String.format(Locale.getDefault(), m2418("춃\ue308\ue791ￚ췂").intern(), Integer.valueOf(dVar.a().getVideoWidth()), Integer.valueOf(dVar.a().getVideoHeight())));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int a(c cVar, boolean z) {
        if (cVar == null || cVar.t() == null || !cVar.t().g()) {
            return 3;
        }
        return !z ? 1 : 0;
    }

    public static JSONObject a(JSONObject jSONObject) {
        String intern = m2418("췅\ue315\ue736ﾗ췃\ue31e").intern();
        String intern2 = m2418("췋\ue309\ue735ﾌ췇\ue30b\ue723").intern();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String a2 = a.a();
                String str = 2 + a2 + a.a(jSONObject.toString(), a.a(a2));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put(intern2, str);
                    jSONObject2.put(intern, 2);
                } else {
                    jSONObject2.put(intern2, jSONObject.toString());
                    jSONObject2.put(intern, 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put(intern2, jSONObject.toString());
            jSONObject2.put(intern, 0);
        }
        return jSONObject2;
    }

    public static JSONObject a(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }
}
