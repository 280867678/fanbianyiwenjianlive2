package com.bytedance.sdk.openadsdk.multipro;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* compiled from: ITTProvider.java */
/* loaded from: classes.dex */
public interface a {
    int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr);

    int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr);

    Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2);

    Uri a(@g0 Uri uri, @h0 ContentValues contentValues);

    @g0
    String a();

    String a(@g0 Uri uri);

    void a(Context context);

    void b();
}
