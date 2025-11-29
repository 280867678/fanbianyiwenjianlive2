package com.one.cucumber.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.C3650ax;
import com.one.cucumber.p292ui.seting.LanguageActivity;
import com.success.wtsecret.wtsecret.C12034g;
import com.success.wtsecret.wtsecret.C12038i;
import com.xiaomi.mipush.sdk.C16737c;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* renamed from: com.one.cucumber.utils.x */
/* loaded from: classes3.dex */
public class C10724x {

    /* renamed from: a */
    public static final int f36422a = 10000;

    /* renamed from: b */
    public static final String f36423b = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: c */
    private static float f36424c = 1024.0f;

    /* renamed from: d */
    private static float f36425d = f36424c * 1024.0f;

    /* renamed from: e */
    private static SimpleDateFormat f36426e = new SimpleDateFormat();

    /* renamed from: a */
    public static String m35996a(String str, Date date) {
        f36426e.applyPattern(str);
        return f36426e.format(date);
    }

    /* renamed from: a */
    public static String m35998a(Double d) {
        if (Double.isNaN(d.doubleValue()) || Double.isInfinite(d.doubleValue())) {
            return "0";
        }
        return new DecimalFormat("##0.00").format(Double.valueOf(new BigDecimal(d + "").setScale(2, 4).doubleValue()));
    }

    /* renamed from: a */
    public static String m36000a(int i) {
        return new DecimalFormat("##0.00").format(new BigDecimal(i + "").setScale(2, 4).intValue());
    }

    /* renamed from: b */
    public static String m35992b(Double d) {
        return new DecimalFormat("##0.0").format(Double.valueOf(new BigDecimal(d + "").setScale(1, 4).doubleValue()));
    }

    /* renamed from: a */
    public static String m35997a(String str) {
        double parseDouble = Double.parseDouble(str);
        if (parseDouble <= 10000.0d) {
            return str;
        }
        return m35992b(Double.valueOf(parseDouble / 10000.0d)) + "万";
    }

    /* renamed from: b */
    public static String m35991b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() <= 5) {
            return str;
        }
        return str.substring(0, 2) + "****" + str.substring(str.length() - 3);
    }

    /* renamed from: a */
    public static String m35999a(long j) {
        float f = (float) j;
        float f2 = f / f36425d;
        if (f2 > 1.0f) {
            return String.format("%.1f", Float.valueOf(f2)) + "G";
        }
        float f3 = f / f36424c;
        if (f3 > 1.0f) {
            return String.format("%.1f", Float.valueOf(f3)) + "M";
        }
        return j + "K";
    }

    /* renamed from: c */
    public static String m35989c(String str) {
        String d = C12038i.m31565d(str, C12034g.m31585a().m31583b());
        if (d == null) {
            return "";
        }
        String[] split = d.split(C16737c.f52602r);
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            arrayList.add(C12038i.m31570b(str2));
        }
        return (String) arrayList.get(0);
    }

    /* renamed from: a */
    public static String m36001a(float f) {
        if (f < 1000.0f) {
            return ((int) f) + "";
        }
        return m36002a(f / 10000.0f) + "W";
    }

    /* renamed from: a */
    public static String m36002a(double d) {
        return String.format("%.1f", Double.valueOf(d));
    }

    /* renamed from: d */
    public static String m35987d(String str) {
        return TextUtils.isEmpty(str) ? "" : str.length() > 15 ? str.substring(0, 15) : str;
    }

    /* renamed from: e */
    public static String m35985e(String str) {
        if (C3650ax.m58987a((CharSequence) str)) {
            return "";
        }
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt <= 0) {
                return "00:00:00";
            }
            int i = parseInt / 60;
            if (i < 60) {
                return m35994b(i) + C16737c.f52579I + m35994b(parseInt % 60) + ":00";
            }
            int i2 = i / 60;
            if (i2 > 99) {
                return "99:59:59";
            }
            int i3 = i % 60;
            return m35994b(i2) + C16737c.f52579I + m35994b(i3) + C16737c.f52579I + m35994b((parseInt - (i2 * 3600)) - (i3 * 60));
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m35994b(int i) {
        if (i < 0 || i >= 10) {
            return "" + i;
        }
        return "0" + i;
    }

    /* renamed from: b */
    public static String m35993b(long j) {
        if (j >= 1000) {
            return m36002a((float) (j / 1000));
        }
        return "0." + j;
    }

    /* renamed from: c */
    public static String m35990c(int i) {
        return BigDecimal.valueOf(Long.valueOf(i).longValue()).divide(new BigDecimal(100)).setScale(2, 4).toString();
    }

    /* renamed from: d */
    public static String m35988d(int i) {
        return BigDecimal.valueOf(Long.valueOf(i).longValue()).divide(new BigDecimal(100)).toString();
    }

    /* renamed from: b */
    public static String m35995b(double d) {
        if (d == 0.0d) {
            return "0.00";
        }
        return new DecimalFormat("0.00").format(d);
    }

    /* renamed from: e */
    public static String m35986e(int i) {
        if (C10633an.m36595a().m36576b(LanguageActivity.f34031d, 1) == 2) {
            if (i > 1000) {
                return String.format("%.1fK", Float.valueOf(i / 1000.0f));
            }
        } else if (i > 10000) {
            return String.format("%.1fW", Float.valueOf(i / 10000.0f));
        }
        return String.valueOf(i);
    }
}
