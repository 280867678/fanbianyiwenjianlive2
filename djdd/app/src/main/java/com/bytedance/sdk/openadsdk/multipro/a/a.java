package com.bytedance.sdk.openadsdk.multipro.a;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DBMultiAdapter.java */
/* loaded from: classes.dex */
public class a {
    private static ContentResolver a(Context context) {
        if (context == null) {
            try {
                context = n.a();
            } catch (Throwable unused) {
                return null;
            }
        }
        return context.getContentResolver();
    }

    /* renamed from: ًٌٌٌٍٍَِِِِّّّْٖٖٟٚٗٗٞٞ٘ٝٗٔ٘ٙٚٚٛٝٗٛٛٔٓٔٚ  reason: not valid java name and contains not printable characters */
    private static String m2293(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54658));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34598));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53733));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍَََُُِِِّّٖٕٜٖٟٜٟٖٖٝ٘ٛٗٛٛٞٗٔٝٔ٘ٚٓٗٝٚٞٝ  reason: not valid java name and contains not printable characters */
    private static int m2294(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-645257661);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(e.f3460b);
        String intern = m2293("햭").intern();
        sb.append(intern);
        sb.append(m2293("헶蝹톁ﾝ").intern());
        sb.append(intern);
        sb.append(m2293("헶蝒톊ﾏ헧蝈톖ﾛ헩蜈톁ﾝ").intern());
        sb.append(intern);
        return sb.toString();
    }

    public static synchronized void a(Context context, String str, ContentValues contentValues) {
        synchronized (a.class) {
            if (contentValues != null) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        ContentResolver a2 = a(context);
                        if (a2 != null) {
                            a2.insert(Uri.parse(a() + str), contentValues);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static synchronized int a(Context context, String str, String str2, String[] strArr) {
        synchronized (a.class) {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                ContentResolver a2 = a(context);
                if (a2 != null) {
                    return a2.delete(Uri.parse(a() + str), str2, strArr);
                }
            } catch (Throwable unused) {
            }
            return 0;
        }
    }

    public static synchronized int a(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        synchronized (a.class) {
            if (contentValues != null) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        ContentResolver a2 = a(context);
                        if (a2 != null) {
                            return a2.update(Uri.parse(a() + str), contentValues, str2, strArr);
                        }
                    } catch (Throwable unused) {
                    }
                    return 0;
                }
            }
            return 0;
        }
    }

    public static synchronized Cursor a(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        synchronized (a.class) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                ContentResolver a2 = a(context);
                if (a2 != null) {
                    return a2.query(Uri.parse(a() + str), strArr, str2, strArr2, str5);
                }
            } catch (Throwable unused) {
            }
            return null;
        }
    }

    public static synchronized void a(Context context, String str) {
        synchronized (a.class) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    ContentResolver a2 = a(context);
                    if (a2 != null) {
                        a2.getType(Uri.parse(a() + m2293("헷蝈톎ﾑ헭蝑톋").intern() + m2293("햭").intern() + m2293("헧蝞톀ﾜ헑蝷톩").intern() + m2293("햽蝕톔ﾓ햿").intern() + str));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
