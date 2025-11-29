package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.common.a */
/* loaded from: classes.dex */
public class C6640a {

    /* renamed from: a */
    private static String f27640a = null;

    /* renamed from: b */
    private static final String f27641b = "umeng+";

    /* renamed from: c */
    private static final String f27642c = "ek__id";

    /* renamed from: d */
    private static final String f27643d = "ek_key";

    /* renamed from: e */
    private static String f27644e = "";

    /* renamed from: f */
    private static final String f27645f = "umeng_subprocess_info";

    /* renamed from: g */
    private static String f27646g = "";

    /* renamed from: h */
    private static C6640a f27647h;

    private C6640a() {
    }

    /* renamed from: a */
    public static C6640a m3417a() {
        if (f27647h == null) {
            synchronized (C6640a.class) {
                if (f27647h == null) {
                    f27647h = new C6640a();
                }
            }
        }
        return f27647h;
    }

    /* renamed from: c */
    private String m3413c(String str) {
        String str2 = "";
        try {
            String substring = str.substring(1, 9);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < substring.length(); i++) {
                char charAt = substring.charAt(i);
                if (!Character.isDigit(charAt)) {
                    sb.append(charAt);
                } else if (Integer.parseInt(Character.toString(charAt)) == 0) {
                    sb.append(0);
                } else {
                    sb.append(10 - Integer.parseInt(Character.toString(charAt)));
                }
            }
            str2 = sb.toString();
            return str2 + new StringBuilder(str2).reverse().toString();
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public String m3415a(String str) {
        try {
            return TextUtils.isEmpty(f27640a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f27640a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m3416a(Context context) {
        try {
            if (!TextUtils.isEmpty(f27640a)) {
                return;
            }
            String multiProcessSP = UMUtils.getMultiProcessSP(context, f27642c);
            if (!TextUtils.isEmpty(multiProcessSP)) {
                f27644e = m3413c(multiProcessSP);
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f27644e);
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f27645f, 0);
            if (sharedPreferences != null) {
                f27646g = sharedPreferences.getString(f27642c, null);
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f27646g);
            }
            f27640a = m3413c(UMUtils.genId());
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f27640a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public String m3414b(String str) {
        String str2;
        String str3 = null;
        try {
            if (!TextUtils.isEmpty(f27640a)) {
                str = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f27640a.getBytes()));
            }
            return str;
        } catch (Exception unused) {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            if (TextUtils.isEmpty(f27644e)) {
                return null;
            }
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                str2 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f27644e.getBytes()));
            } catch (Exception unused2) {
            }
            try {
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                return str2;
            } catch (Exception unused3) {
                str3 = str2;
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                try {
                    String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f27646g.getBytes()));
                    try {
                        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                        return str4;
                    } catch (Throwable unused4) {
                        str3 = str4;
                        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                        return str3;
                    }
                } catch (Throwable unused5) {
                }
            }
        }
    }
}
