package com.niming.weipa.utils;

import com.wechat.gogogo_0423.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.niming.weipa.utils.k */
/* loaded from: classes2.dex */
public class CommonUtils {

    /* renamed from: a */
    static SimpleDateFormat f32660a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: a */
    public static int m6532a(int i) {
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

    private CommonUtils() {
    }

    /* renamed from: a */
    public static CommonUtils m6533a() {
        return C6553a.f32661a;
    }

    /* renamed from: a */
    public boolean m6530a(String str, String str2, boolean z, long j) {
        try {
            return Long.valueOf(f32660a.parse(str2).getTime()).longValue() > Long.valueOf((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)) == 0 ? Calendar.getInstance().getTimeInMillis() : j + f32660a.parse(str).getTime()).longValue();
        } catch (Throwable unused) {
            return z;
        }
    }

    /* compiled from: CommonUtils.java */
    /* renamed from: com.niming.weipa.utils.k$a */
    /* loaded from: classes2.dex */
    private static class C6553a {

        /* renamed from: a */
        static final CommonUtils f32661a = new CommonUtils();

        private C6553a() {
        }
    }

    /* renamed from: a */
    public String m6531a(String str, String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }
}
