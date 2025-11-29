package com.umeng.weixin.p432a;

import android.os.Bundle;

/* renamed from: com.umeng.weixin.a.g */
/* loaded from: classes5.dex */
public class C16526g {
    /* renamed from: a */
    public static int m22477a(Bundle bundle, String str) {
        if (bundle == null) {
            return -1;
        }
        try {
            return bundle.getInt(str, -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: b */
    public static String m22476b(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
