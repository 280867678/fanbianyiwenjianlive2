package com.lzy.okgo.p260d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.lzy.okgo.cookie.SerializableCookie;

/* renamed from: com.lzy.okgo.d.d */
/* loaded from: classes2.dex */
public class CookieManager extends BaseDao<SerializableCookie> {

    /* renamed from: e */
    private static Context f26148e;

    /* renamed from: f */
    private static volatile CookieManager f26149f;

    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: e */
    public String mo10229e() {
        return SerializableCookie.COOKIE;
    }

    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: f */
    public void mo10228f() {
    }

    /* renamed from: g */
    public static CookieManager m10258g() {
        if (f26149f == null) {
            synchronized (CookieManager.class) {
                if (f26149f == null) {
                    f26149f = new CookieManager();
                }
            }
        }
        return f26149f;
    }

    private CookieManager() {
        super(new DBHelper(f26148e));
    }

    /* renamed from: a */
    public static void m10261a(Context context) {
        f26148e = context;
    }

    /* renamed from: b */
    public SerializableCookie mo10236a(Cursor cursor) {
        return SerializableCookie.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo10230c(SerializableCookie serializableCookie) {
        return SerializableCookie.getContentValues(serializableCookie);
    }
}
