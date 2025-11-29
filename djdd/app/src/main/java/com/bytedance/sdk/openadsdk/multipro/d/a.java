package com.bytedance.sdk.openadsdk.multipro.d;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SPMultiHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Context f3456a;

    public static boolean a() {
        if (f3456a != null && n.a() != null) {
            return true;
        }
        s.b(m2389("\u0dee䝗꾭\uffdfෙ䝐꾦ﾋෟ䝇꾼\uffdf\u0dd5䝙꿨ﾬ\u0dea䝷꾭ﾓ්䝚꾺\uffdfී䝌꿨ﾑා䝓꾤ￓක䝏꾤ﾚෛ䝌꾭\uffdfී䝑꾡ﾋී䝞꾤ﾖව䝚꿨ﾌෞ䝔꿨ﾖු䜟꾥ﾞී䝑꿨ﾏ\u0dc8䝐꾫ﾚ\u0dc9䝌").intern());
        return false;
    }

    private static ContentResolver b() {
        try {
            if (a()) {
                return c().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Context c() {
        Context context = f3456a;
        return context == null ? n.a() : context;
    }

    private static String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(e.f3460b);
        String intern = m2389("ඕ").intern();
        sb.append(intern);
        sb.append(m2389("\u0dce䝠꾻ﾏ").intern());
        sb.append(intern);
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍَََََِِّّْْْٖٖٜٜٔٚٔٞٓٚٓٔٝٙٓ٘ٙٗٞٔٛٚ  reason: not valid java name and contains not printable characters */
    private static String m2389(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3514));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18239));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45000));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍََََُِِّٕٜٟٜٜٜٕٗٞٔٞ٘ٗ٘ٝٔٓٗٚٙٙٔٗٙٛٚٞٝٗ  reason: not valid java name and contains not printable characters */
    private static int m2390(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-71191164);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(Context context) {
        f3456a = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return m2389("අ䝌꾸ﾠො䝖꾤ﾚ\u0de5䝑꾩ﾒෟ䜂").intern() + str;
    }

    public static synchronized void a(String str, String str2, Boolean bool) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("ෘ䝐꾧ﾓෟ䝞꾦").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), bool);
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static String b(String str, String str2, String str3) {
        if (!a()) {
            return str3;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("\u0dc9䝋꾺ﾖු䝘").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type != null) {
                    if (!type.equals(m2389("ු䝊꾤ﾓ").intern())) {
                        return type;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return str3;
    }

    @TargetApi(11)
    public static Set<String> b(String str, String str2, Set<String> set) {
        String intern = m2389("ඖ䜟").intern();
        if (!a()) {
            return set;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("\u0dc9䝋꾺ﾖු䝘꾗ﾌෟ䝋").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type == null || type.equals(m2389("ු䝊꾤ﾓ").intern()) || !type.matches(m2389("\u0de6䝤꿦ￕ\u0de6䝢").intern())) {
                    return set;
                }
                String[] split = type.substring(1, type.length() - 1).split(intern);
                HashSet hashSet = new HashSet();
                for (String str3 : split) {
                    hashSet.add(str3.replace(m2389("\u0de5䝠꾋ﾰ\u0df7䝲꾉ﾠ\u0de5").intern(), intern));
                }
                return hashSet;
            }
        } catch (Throwable unused) {
        }
        return set;
    }

    public static synchronized void a(String str, String str2, String str3) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("\u0dc9䝋꾺ﾖු䝘").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), str3);
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Integer num) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("ී䝑꾼").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), num);
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Long l) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("ූ䝐꾦ﾘ").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), l);
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Float f2) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("ො䝓꾧ﾞ\u0dce").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), f2);
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Set<String> set) {
        synchronized (a.class) {
            if (a()) {
                try {
                    ContentResolver b2 = b();
                    if (b2 != null) {
                        Uri parse = Uri.parse(d() + m2389("\u0dc9䝋꾺ﾖු䝘꾗ﾌෟ䝋").intern() + m2389("ඕ").intern() + str2 + b(str));
                        ContentValues contentValues = new ContentValues();
                        HashSet hashSet = new HashSet();
                        for (String str3 : set) {
                            hashSet.add(str3.replace(m2389("ඖ").intern(), m2389("\u0de5䝠꾋ﾰ\u0df7䝲꾉ﾠ\u0de5").intern()));
                        }
                        contentValues.put(m2389("\u0dcc䝞꾤ﾊෟ").intern(), hashSet.toString());
                        b2.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static int a(String str, String str2, int i2) {
        if (!a()) {
            return i2;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("ී䝑꾼").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type != null && !type.equals(m2389("ු䝊꾤ﾓ").intern())) {
                    return Integer.parseInt(type);
                }
            }
        } catch (Throwable unused) {
        }
        return i2;
    }

    public static float a(String str, String str2, float f2) {
        if (!a()) {
            return f2;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("ො䝓꾧ﾞ\u0dce").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type != null && !type.equals(m2389("ු䝊꾤ﾓ").intern())) {
                    return Float.parseFloat(type);
                }
            }
        } catch (Throwable unused) {
        }
        return f2;
    }

    public static boolean a(String str, String str2, boolean z) {
        if (!a()) {
            return z;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("ෘ䝐꾧ﾓෟ䝞꾦").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type != null && !type.equals(m2389("ු䝊꾤ﾓ").intern())) {
                    return Boolean.parseBoolean(type);
                }
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public static long a(String str, String str2, long j2) {
        if (!a()) {
            return j2;
        }
        try {
            ContentResolver b2 = b();
            if (b2 != null) {
                String type = b2.getType(Uri.parse(d() + m2389("ූ䝐꾦ﾘ").intern() + m2389("ඕ").intern() + str2 + b(str)));
                if (type != null && !type.equals(m2389("ු䝊꾤ﾓ").intern())) {
                    return Long.parseLong(type);
                }
            }
        } catch (Throwable unused) {
        }
        return j2;
    }

    public static void a(String str, String str2) {
        if (a()) {
            try {
                ContentResolver b2 = b();
                if (b2 != null) {
                    b2.delete(Uri.parse(d() + m2389("ූ䝐꾦ﾘ").intern() + m2389("ඕ").intern() + str2 + b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        if (a()) {
            try {
                ContentResolver b2 = b();
                if (b2 != null) {
                    b2.delete(Uri.parse(d() + m2389("ෙ䝓꾭ﾞු").intern() + b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
