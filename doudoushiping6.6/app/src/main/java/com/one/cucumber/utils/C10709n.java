package com.one.cucumber.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.xiaomi.mipush.sdk.C16737c;
import com.youdao.sdk.app.other.AbstractC17353t;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.one.cucumber.utils.n */
/* loaded from: classes4.dex */
public class C10709n {

    /* renamed from: a */
    public static final String f36359a = "{$targetName}";

    /* renamed from: b */
    public static final String f36360b = "{$targetName1}";

    /* renamed from: c */
    public static final String f36361c = "{$targetNumber}";

    /* renamed from: d */
    public static final String f36362d = "{$targetRechargeCoins}";

    /* renamed from: e */
    public static final String f36363e = "{$targetCarrier}";

    /* renamed from: f */
    public static final String f36364f = "EXTRA_USER_LOGIN_SUCCESS";

    /* renamed from: g */
    private static final long f36365g = 1024;

    /* renamed from: h */
    private static final long f36366h = 1048576;

    /* renamed from: i */
    private static final long f36367i = 1073741824;

    /* renamed from: a */
    public static int[] m36138a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return new int[]{(int) (displayMetrics.density * displayMetrics.widthPixels), (int) (displayMetrics.density * displayMetrics.heightPixels)};
    }

    /* renamed from: a */
    public static String m36140a(long j) {
        Object obj;
        String str = "" + (j / 60) + C16737c.f52579I;
        long j2 = j % 60;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (j2 < 10) {
            obj = "0" + j2;
        } else {
            obj = Long.valueOf(j2);
        }
        sb.append(obj);
        return sb.toString();
    }

    /* renamed from: a */
    public static String m36141a(int i) {
        String str;
        Object obj;
        int i2 = i % 1000;
        int i3 = i / 1000;
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        if (i4 < 10) {
            str = "0" + i4;
        } else {
            str = String.valueOf(i4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str + C16737c.f52579I);
        if (i5 < 10) {
            obj = "0" + i5;
        } else {
            obj = Integer.valueOf(i5);
        }
        sb.append(obj);
        String str2 = sb.toString() + ".";
        if (i2 < 100) {
            return str2 + "0" + (i2 / 10);
        } else if (i2 < 10) {
            return str2 + AbstractC17353t.f55153h;
        } else {
            return str2 + (i2 / 10);
        }
    }

    /* renamed from: b */
    public static String m36134b(long j) {
        double d;
        String str;
        if (j < 1048576) {
            double d2 = j;
            Double.isNaN(d2);
            d = d2 / 1024.0d;
            str = "K";
        } else if (j < 1073741824) {
            double d3 = j;
            Double.isNaN(d3);
            d = d3 / 1048576.0d;
            str = "M";
        } else {
            double d4 = j;
            Double.isNaN(d4);
            d = d4 / 1.073741824E9d;
            str = "G";
        }
        BigDecimal bigDecimal = new BigDecimal(d);
        return bigDecimal.setScale(2, 4).doubleValue() + str;
    }

    /* renamed from: a */
    public static String m36139a(long j, ContentResolver contentResolver) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm aa");
        String string = Settings.System.getString(contentResolver, "time_12_24");
        if (!TextUtils.isEmpty(string) && string.equals("24")) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        }
        return simpleDateFormat.format(Long.valueOf(j));
    }

    /* renamed from: a */
    public static String m36136a(String str, String str2, String str3) {
        return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) ? str3 : str3.replace(str, str2);
    }

    /* renamed from: a */
    public static String m36142a() {
        return new SimpleDateFormat("'img'_yyyyMMdd_HHmmss").format(new Date(System.currentTimeMillis()));
    }

    /* renamed from: b */
    public static String m36135b(int i) {
        if (i < 0) {
            return "0";
        }
        if (i <= 9999) {
            return String.valueOf(i);
        }
        if (i <= 999999) {
            return (i / 1000) + "K";
        } else if (i > 9999999) {
            return "999M+";
        } else {
            return (i / 1000000) + "M";
        }
    }

    /* renamed from: a */
    public static int m36137a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m36133b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
