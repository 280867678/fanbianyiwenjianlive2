package com.niming.weipa.utils;

import com.wechat.zeroone_twenty_five_0125.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: CommonUtils.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    static SimpleDateFormat f9309a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* compiled from: CommonUtils.java */
    /* loaded from: classes2.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final k f9310a = new k();

        private b() {
        }
    }

    public static int a(int i) {
        switch (i) {
            case 1:
                return R.drawable.icon_vip_qingtong;
            case 2:
                return R.drawable.icon_vip_baiying;
            case 3:
                return R.drawable.icon_vip_huangjin;
            case 4:
                return R.drawable.icon_vip_zhuanshi;
            case 5:
                return R.drawable.icon_vip_zhizun;
            case 6:
                return R.drawable.icon_vip_caojizhizun;
            default:
                return 0;
        }
    }

    public static k a() {
        return b.f9310a;
    }

    private k() {
    }

    public boolean a(String str, String str2, boolean z, long j) {
        try {
            return Long.valueOf(f9309a.parse(str2).getTime()).longValue() > Long.valueOf((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)) == 0 ? Calendar.getInstance().getTimeInMillis() : j + f9309a.parse(str).getTime()).longValue();
        } catch (Throwable unused) {
            return z;
        }
    }

    public String a(String str, String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }
}
