package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.xiaomi.push.C6369cg;

/* renamed from: com.xiaomi.push.cd */
/* loaded from: classes2.dex */
public class C6366cd extends C6369cg.C6374e {

    /* renamed from: a */
    private String f24141a;

    public C6366cd(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f24141a = "MessageInsertJob";
        this.f24141a = str2;
    }

    /* renamed from: a */
    public static C6366cd m2424a(Context context, String str, C6548hj hjVar) {
        byte[] a = C6581ip.m1017a(hjVar);
        if (a == null || a.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", hjVar.m1610d());
        contentValues.put("messageItem", a);
        contentValues.put("appId", C6355bu.m2489a(context).m2480b());
        contentValues.put("packageName", C6355bu.m2489a(context).m2491a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new C6366cd(str, contentValues, "a job build to insert message to db");
    }
}
