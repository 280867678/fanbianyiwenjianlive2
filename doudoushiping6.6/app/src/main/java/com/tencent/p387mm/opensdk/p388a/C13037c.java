package com.tencent.p387mm.opensdk.p388a;

import android.net.Uri;
import android.provider.BaseColumns;
import android.util.Log;

/* renamed from: com.tencent.mm.opensdk.a.c */
/* loaded from: classes5.dex */
public final class C13037c {

    /* renamed from: com.tencent.mm.opensdk.a.c$a */
    /* loaded from: classes5.dex */
    public static final class C13038a {
        /* renamed from: a */
        public static Object m27391a(int i, String str) {
            try {
                switch (i) {
                    case 1:
                        return Integer.valueOf(str);
                    case 2:
                        return Long.valueOf(str);
                    case 3:
                        return str;
                    case 4:
                        return Boolean.valueOf(str);
                    case 5:
                        return Float.valueOf(str);
                    case 6:
                        return Double.valueOf(str);
                    default:
                        Log.e("MicroMsg.SDK.PluginProvider.Resolver", "unknown type");
                        return null;
                }
            } catch (Exception e) {
                Log.e("MicroMsg.SDK.PluginProvider.Resolver", "resolveObj exception:" + e.getMessage());
                return null;
            }
        }
    }

    /* renamed from: com.tencent.mm.opensdk.a.c$b */
    /* loaded from: classes5.dex */
    public static final class C13039b implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.parse("content://com.tencent.mm.sdk.plugin.provider/sharedpref");
    }
}
