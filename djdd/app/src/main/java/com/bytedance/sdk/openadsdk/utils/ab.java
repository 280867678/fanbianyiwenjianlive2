package com.bytedance.sdk.openadsdk.utils;

import a.b.a.g0;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: SPUtils.java */
/* loaded from: classes.dex */
public class ab {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, ab> f3475a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences f3476b;

    private ab(String str, Context context) {
        if (context != null) {
            this.f3476b = StubApp.getOrigApplicationContext(context.getApplicationContext()).getSharedPreferences(str, 0);
        }
    }

    public static ab a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = m2409("\uefc9몓䦘ﾞ\uefd9몸䦴ﾛ\uefd6몸䦴ﾏ").intern();
        }
        ab abVar = f3475a.get(str);
        if (abVar != null) {
            return abVar;
        }
        ab abVar2 = new ab(str, context);
        f3475a.put(str, abVar2);
        return abVar2;
    }

    /* renamed from: ًًًٌٌٌٌٌٌٍُُُُُِّّّّْٟٖٜٖٟٕٜٔٝٛٞٔٗٞٝ٘ٗٚ٘  reason: not valid java name and contains not printable characters */
    private static String m2409(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61373));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47847));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18887));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌَََََُُُُُُِِّّْْْْٜٜ٘ٓٙٔٔٞٚٝٗٞٚٙٙ٘ٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2410(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 211137054;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String b(@g0 String str, @g0 String str2) {
        try {
            return this.f3476b.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public int b(@g0 String str, int i2) {
        try {
            return this.f3476b.getInt(str, i2);
        } catch (Throwable unused) {
            return i2;
        }
    }

    public long b(@g0 String str, long j2) {
        try {
            return this.f3476b.getLong(str, j2);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public Set<String> b(@g0 String str, @g0 Set<String> set) {
        try {
            return this.f3476b.getStringSet(str, set);
        } catch (Throwable unused) {
            return set;
        }
    }

    public void a(@g0 String str, @g0 String str2) {
        try {
            this.f3476b.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public void b(@g0 String str) {
        try {
            this.f3476b.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    public String a(@g0 String str) {
        try {
            return b(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(@g0 String str, int i2) {
        try {
            this.f3476b.edit().putInt(str, i2).apply();
        } catch (Throwable unused) {
        }
    }

    public void a(@g0 String str, long j2) {
        try {
            this.f3476b.edit().putLong(str, j2).apply();
        } catch (Throwable unused) {
        }
    }

    public void a(@g0 String str, @g0 Set<String> set) {
        try {
            this.f3476b.edit().putStringSet(str, set).apply();
        } catch (Throwable unused) {
        }
    }
}
