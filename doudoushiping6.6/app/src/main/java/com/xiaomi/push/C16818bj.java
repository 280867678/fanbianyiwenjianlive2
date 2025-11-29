package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.tomatolive.library.utils.LogConstants;
import com.xiaomi.push.C16821bm;

/* renamed from: com.xiaomi.push.bj */
/* loaded from: classes3.dex */
public class C16818bj extends C16821bm.C16826e {

    /* renamed from: a */
    private String f52798a;

    public C16818bj(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f52798a = "MessageInsertJob";
        this.f52798a = str2;
    }

    /* renamed from: a */
    public static C16818bj m21300a(Context context, String str, C17026hj hjVar) {
        byte[] a = C17001gp.m20341a(hjVar);
        if (a == null || a.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", hjVar.m20276d());
        contentValues.put("messageItem", a);
        contentValues.put(LogConstants.APP_ID, C16809ba.m21318a(context).m21311b());
        contentValues.put("packageName", C16809ba.m21318a(context).m21319a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new C16818bj(str, contentValues, "a job build to insert message to db");
    }
}
