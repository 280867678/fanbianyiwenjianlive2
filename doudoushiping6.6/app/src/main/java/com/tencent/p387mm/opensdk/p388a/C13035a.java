package com.tencent.p387mm.opensdk.p388a;

import android.os.Bundle;
import android.util.Log;

/* renamed from: com.tencent.mm.opensdk.a.a */
/* loaded from: classes5.dex */
public final class C13035a {
    /* renamed from: a */
    public static int m27394a(Bundle bundle, String str) {
        if (bundle == null) {
            return -1;
        }
        try {
            return bundle.getInt(str, -1);
        } catch (Exception e) {
            Log.e("MicroMsg.IntentUtil", "getIntExtra exception:" + e.getMessage());
            return -1;
        }
    }

    /* renamed from: b */
    public static String m27393b(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getString(str);
        } catch (Exception e) {
            Log.e("MicroMsg.IntentUtil", "getStringExtra exception:" + e.getMessage());
            return null;
        }
    }
}
