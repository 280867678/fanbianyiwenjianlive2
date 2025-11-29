package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.w */
/* loaded from: classes.dex */
public class EncryptHelper {

    /* renamed from: a */
    private static String f3850a = null;

    /* renamed from: b */
    private static final String f3851b = "umeng+";

    /* renamed from: c */
    private static final String f3852c = "ek__id";

    /* renamed from: d */
    private static final String f3853d = "ek_key";

    /* renamed from: e */
    private static EncryptHelper f3854e;

    private EncryptHelper() {
    }

    /* renamed from: a */
    public static EncryptHelper m11048a() {
        if (f3854e == null) {
            synchronized (EncryptHelper.class) {
                if (f3854e == null) {
                    f3854e = new EncryptHelper();
                }
            }
        }
        return f3854e;
    }

    /* renamed from: b */
    public String m11045b(String str) {
        try {
            return TextUtils.isEmpty(f3850a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f3850a.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m11047a(Context context) {
        try {
            if (TextUtils.isEmpty(f3850a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, f3852c);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(context).getString(f3852c, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = DeviceConfig.getDBencryptID(context);
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(context, f3852c, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String substring = multiProcessSP.substring(1, 9);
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
                    f3850a = sb.toString();
                }
                if (!TextUtils.isEmpty(f3850a)) {
                    f3850a += new StringBuilder(f3850a).reverse().toString();
                    String multiProcessSP2 = UMUtils.getMultiProcessSP(context, f3853d);
                    if (TextUtils.isEmpty(multiProcessSP2)) {
                        UMUtils.setMultiProcessSP(context, f3853d, m11046a(f3851b));
                    } else {
                        f3851b.equals(m11045b(multiProcessSP2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public String m11046a(String str) {
        try {
            return TextUtils.isEmpty(f3850a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f3850a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
