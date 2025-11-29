package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.w */
/* loaded from: classes2.dex */
public class EncryptHelper {

    /* renamed from: a */
    public static String f34255a;

    /* renamed from: b */
    public static EncryptHelper f34256b;

    /* renamed from: a */
    public static EncryptHelper m7187a() {
        if (f34256b == null) {
            synchronized (EncryptHelper.class) {
                if (f34256b == null) {
                    f34256b = new EncryptHelper();
                }
            }
        }
        return f34256b;
    }

    /* renamed from: b */
    public String m7184b(String str) {
        try {
            return TextUtils.isEmpty(f34255a) ? str : new String(DataHelper.m6695a(Base64.decode(str.getBytes(), 0), f34255a.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m7186a(Context context) {
        try {
            if (TextUtils.isEmpty(f34255a)) {
                String b = UMUtils.m6326b(context, "ek__id");
                if (TextUtils.isEmpty(b)) {
                    b = PreferenceWrapper.m6519a(context).getString("ek__id", null);
                    if (TextUtils.isEmpty(b)) {
                        b = DeviceConfig.m6663h(context);
                    }
                    if (!TextUtils.isEmpty(b)) {
                        UMUtils.m6329a(context, "ek__id", b);
                    }
                }
                if (!TextUtils.isEmpty(b)) {
                    String substring = b.substring(1, 9);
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
                    f34255a = sb.toString();
                }
                if (!TextUtils.isEmpty(f34255a)) {
                    f34255a += new StringBuilder(f34255a).reverse().toString();
                    String b2 = UMUtils.m6326b(context, "ek_key");
                    if (TextUtils.isEmpty(b2)) {
                        UMUtils.m6329a(context, "ek_key", m7185a("umeng+"));
                    } else {
                        "umeng+".equals(m7184b(b2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public String m7185a(String str) {
        try {
            return TextUtils.isEmpty(f34255a) ? str : Base64.encodeToString(DataHelper.m6692b(str.getBytes(), f34255a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
