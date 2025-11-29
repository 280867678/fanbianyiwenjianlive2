package d.l.c;

import android.content.ContentValues;
import android.content.Context;
import d.l.c.y0;

/* loaded from: classes.dex */
public class v0 extends y0.e {

    /* renamed from: i  reason: collision with root package name */
    private String f10933i;

    public v0(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f10933i = "MessageInsertJob";
        this.f10933i = str2;
    }

    public static v0 a(Context context, String str, s6 s6Var) {
        byte[] a2 = z7.a(s6Var);
        if (a2 == null || a2.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", s6Var.d());
        contentValues.put("messageItem", a2);
        contentValues.put("appId", m0.a(context).b());
        contentValues.put("packageName", m0.a(context).m5836a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new v0(str, contentValues, "a job build to insert message to db");
    }
}
