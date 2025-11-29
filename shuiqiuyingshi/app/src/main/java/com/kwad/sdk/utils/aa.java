package com.kwad.sdk.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public final class aa {

    /* renamed from: a  reason: collision with root package name */
    private static String f3699a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3700b;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f3699a) || f3700b || !am.b()) {
            return f3699a;
        }
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.xiaomi.market.provider.DirectMailProvider"), null, null, null, null);
            f3699a = a(cursor);
        } catch (Throwable unused) {
        }
        com.kwad.sdk.crash.utils.b.a(cursor);
        f3700b = TextUtils.isEmpty(f3699a);
        return f3699a;
    }

    private static String a(Cursor cursor) {
        int columnIndex;
        if (cursor == null || cursor.isClosed()) {
            com.kwad.sdk.core.d.b.c("MiMarketHelper", "cursor is null");
            return "";
        }
        cursor.moveToFirst();
        int columnIndex2 = cursor.getColumnIndex("support");
        return ((columnIndex2 <= 0 || cursor.getInt(columnIndex2) != 0) && (columnIndex = cursor.getColumnIndex("detailStyle")) > 0) ? cursor.getString(columnIndex) : "";
    }
}
