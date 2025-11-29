package com.lzy.okgo.p016db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.lzy.okgo.cookie.SerializableCookie;

/* renamed from: com.lzy.okgo.db.CookieManager */
/* loaded from: classes.dex */
public class CookieManager extends BaseDao<SerializableCookie> {
    public static Context context;
    public static volatile CookieManager instance;

    public CookieManager() {
        super(new DBHelper(context));
    }

    public static CookieManager getInstance() {
        if (instance == null) {
            synchronized (CookieManager.class) {
                if (instance == null) {
                    instance = new CookieManager();
                }
            }
        }
        return instance;
    }

    public static void init(Context context2) {
        context = context2;
    }

    @Override // com.lzy.okgo.p016db.BaseDao
    public String getTableName() {
        return "cookie";
    }

    @Override // com.lzy.okgo.p016db.BaseDao
    public void unInit() {
    }

    public ContentValues getContentValues(SerializableCookie serializableCookie) {
        return SerializableCookie.getContentValues(serializableCookie);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.p016db.BaseDao
    public SerializableCookie parseCursorToBean(Cursor cursor) {
        return SerializableCookie.parseCursorToBean(cursor);
    }
}
