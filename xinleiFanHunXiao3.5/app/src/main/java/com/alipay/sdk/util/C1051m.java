package com.alipay.sdk.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.cons.C1001a;

/* renamed from: com.alipay.sdk.util.m */
/* loaded from: classes.dex */
public class C1051m {

    /* renamed from: a */
    private static final String f662a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m1992a(Context context) {
        if (EnvUtils.isSandBox()) {
            return C1001a.f409b;
        }
        if (context == null) {
            return C1001a.f408a;
        }
        String str = C1001a.f408a;
        return TextUtils.isEmpty(str) ? C1001a.f408a : str;
    }

    /* renamed from: b */
    private static String m1991b(Context context) {
        Cursor query = context.getContentResolver().query(Uri.parse(f662a), null, null, null, null);
        String str = null;
        if (query != null && query.getCount() > 0) {
            if (query.moveToFirst()) {
                str = query.getString(query.getColumnIndex("url"));
            }
            query.close();
        }
        return str;
    }
}
