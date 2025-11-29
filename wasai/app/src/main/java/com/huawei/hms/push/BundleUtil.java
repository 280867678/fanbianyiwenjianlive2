package com.huawei.hms.push;

import android.os.Bundle;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.push.h */
/* loaded from: classes.dex */
public class BundleUtil {
    /* renamed from: a */
    public static String m8171a(Bundle bundle, String str) {
        try {
            return bundle.getString(str);
        } catch (Exception e) {
            HMSLog.m7977b("BundleUtil", "getString exception" + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static String m8170b(Bundle bundle, String str) {
        try {
            String string = bundle.getString(str);
            return string == null ? "" : string;
        } catch (Exception e) {
            HMSLog.m7977b("BundleUtil", "getString exception" + e.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static byte[] m8169c(Bundle bundle, String str) {
        try {
            byte[] byteArray = bundle.getByteArray(str);
            return byteArray == null ? new byte[0] : byteArray;
        } catch (Exception e) {
            HMSLog.m7977b("BundleUtil", "getByteArray exception" + e.getMessage());
            return new byte[0];
        }
    }
}
