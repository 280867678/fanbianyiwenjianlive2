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
public class C6613a {

    /* renamed from: a */
    private static String f24794a = null;

    /* renamed from: b */
    private static final String f24795b = "umeng+";

    /* renamed from: c */
    private static final String f24796c = "ek__id";

    /* renamed from: d */
    private static final String f24797d = "ek_key";

    /* renamed from: e */
    private static String f24798e = "";

    /* renamed from: f */
    private static final String f24799f = "umeng_subprocess_info";

    /* renamed from: g */
    private static String f24800g = "";

    /* renamed from: h */
    private static C6613a f24801h;

    private C6613a() {
    }

    /* renamed from: a */
    public static C6613a m28847a() {
        if (f24801h == null) {
            synchronized (C6613a.class) {
                if (f24801h == null) {
                    f24801h = new C6613a();
                }
            }
        }
        return f24801h;
    }

    /* renamed from: c */
    private String m28848c(String str) {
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
    public String mo23919a(String str) {
        try {
            return TextUtils.isEmpty(f24794a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f24794a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void mo23920a(Context context) {
        try {
            if (!TextUtils.isEmpty(f24794a)) {
                return;
            }
            String multiProcessSP = UMUtils.getMultiProcessSP(context, f24796c);
            if (!TextUtils.isEmpty(multiProcessSP)) {
                f24798e = m28848c(multiProcessSP);
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f24798e);
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f24799f, 0);
            if (sharedPreferences != null) {
                f24800g = sharedPreferences.getString(f24796c, null);
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f24800g);
            }
            f24794a = m28848c(UMUtils.genId());
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f24794a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public String mo23921b(String str) {
        String str2;
        String str3 = null;
        try {
            if (!TextUtils.isEmpty(f24794a)) {
                str = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24794a.getBytes()));
            }
            return str;
        } catch (Exception unused) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            if (TextUtils.isEmpty(f24798e)) {
                return null;
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                str2 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24798e.getBytes()));
            } catch (Exception unused2) {
            }
            try {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                return str2;
            } catch (Exception unused3) {
                str3 = str2;
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                try {
                    String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24800g.getBytes()));
                    try {
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                        return str4;
                    } catch (Throwable unused4) {
                        str3 = str4;
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                        return str3;
                    }
                } catch (Throwable unused5) {
                }
            }
        }
    }
}
