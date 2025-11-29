package com.lzy.okgo.p284d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.lzy.okgo.cookie.SerializableCookie;

/* renamed from: com.lzy.okgo.d.d */
/* loaded from: classes2.dex */
public class CookieManager extends BaseDao<SerializableCookie> {

    /* renamed from: e */
    private static Context f28332e;

    /* renamed from: f */
    private static volatile CookieManager f28333f;

    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: e */
    public String mo12642e() {
        return SerializableCookie.COOKIE;
    }

    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: f */
    public void mo12641f() {
    }

    /* renamed from: g */
    public static CookieManager m12671g() {
        if (f28333f == null) {
            synchronized (CookieManager.class) {
                if (f28333f == null) {
                    f28333f = new CookieManager();
                }
            }
        }
        return f28333f;
    }

    private CookieManager() {
        super(new DBHelper(f28332e));
    }

    /* renamed from: a */
    public static void m12674a(Context context) {
        f28332e = context;
    }

    /* renamed from: b */
    public SerializableCookie mo12649a(Cursor cursor) {
        return SerializableCookie.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo12643c(SerializableCookie serializableCookie) {
        return SerializableCookie.getContentValues(serializableCookie);
    }
}
