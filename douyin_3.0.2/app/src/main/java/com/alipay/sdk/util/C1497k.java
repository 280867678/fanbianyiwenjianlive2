package com.alipay.sdk.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.p106a.C1422a;

/* renamed from: com.alipay.sdk.util.k */
/* loaded from: classes.dex */
public class C1497k {

    /* renamed from: a */
    private static final String f10019a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m28651a(Context context) {
        if (EnvUtils.m28986b()) {
            return C1422a.f9565b;
        }
        if (context == null) {
            return C1422a.f9564a;
        }
        String str = C1422a.f9564a;
        return TextUtils.isEmpty(str) ? C1422a.f9564a : str;
    }

    /* renamed from: b */
    private static String m28650b(Context context) {
        Cursor query = context.getContentResolver().query(Uri.parse(f10019a), null, null, null, null);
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
