package com.alipay.sdk.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.p113a.C1634a;

/* renamed from: com.alipay.sdk.util.k */
/* loaded from: classes.dex */
public class C1709k {

    /* renamed from: a */
    private static final String f11549a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m32495a(Context context) {
        if (EnvUtils.m32830b()) {
            return C1634a.f11095b;
        }
        if (context == null) {
            return C1634a.f11094a;
        }
        String str = C1634a.f11094a;
        return TextUtils.isEmpty(str) ? C1634a.f11094a : str;
    }

    /* renamed from: b */
    private static String m32494b(Context context) {
        Cursor query = context.getContentResolver().query(Uri.parse(f11549a), null, null, null, null);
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
