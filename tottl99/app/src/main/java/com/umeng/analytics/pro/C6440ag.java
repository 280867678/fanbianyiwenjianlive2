package com.umeng.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* renamed from: com.umeng.analytics.pro.ag */
/* loaded from: classes.dex */
class C6440ag implements AbstractC6576z {

    /* renamed from: a */
    private static final String f23939a = "content://cn.nubia.provider.deviceid.dataid/oaid";

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        Cursor query = context.getContentResolver().query(Uri.parse(f23939a), null, null, null, null);
        if (query != null) {
            if (query.moveToNext()) {
                str = query.getString(query.getColumnIndex("device_ids_grndid"));
            }
            query.close();
        }
        return str;
    }
}
