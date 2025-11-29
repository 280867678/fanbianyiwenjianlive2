package com.p262mh.webappStart.util;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;

/* renamed from: com.mh.webappStart.util.p */
/* loaded from: classes4.dex */
public class C8267p {
    /* renamed from: a */
    public static String m43304a(Activity activity, Uri uri) {
        Cursor managedQuery = activity.managedQuery(uri, new String[]{"_data"}, null, null, null);
        int columnIndexOrThrow = managedQuery.getColumnIndexOrThrow("_data");
        managedQuery.moveToFirst();
        return managedQuery.getString(columnIndexOrThrow);
    }

    /* renamed from: a */
    public static int m43303a(Object obj) {
        return Integer.parseInt(String.valueOf(Math.round(((Double) obj).doubleValue())));
    }

    /* renamed from: b */
    public static float m43302b(Object obj) {
        return Float.parseFloat(String.valueOf(obj));
    }
}
