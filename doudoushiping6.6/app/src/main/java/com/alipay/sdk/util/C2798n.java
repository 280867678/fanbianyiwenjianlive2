package com.alipay.sdk.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.p078a.C2719a;

/* renamed from: com.alipay.sdk.util.n */
/* loaded from: classes2.dex */
public class C2798n {

    /* renamed from: a */
    private static final String f5777a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m66541a(Context context) {
        if (EnvUtils.m66876b()) {
            return C2719a.f5337b;
        }
        if (context == null) {
            return C2719a.f5336a;
        }
        String str = C2719a.f5336a;
        return TextUtils.isEmpty(str) ? C2719a.f5336a : str;
    }

    /* renamed from: b */
    private static String m66540b(Context context) {
        Cursor query = context.getContentResolver().query(Uri.parse(f5777a), null, null, null, null);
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
