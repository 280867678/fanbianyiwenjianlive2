package com.lzy.okgo.p284d;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.Progress;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.lzy.okgo.d.e */
/* loaded from: classes2.dex */
class DBHelper extends SQLiteOpenHelper {

    /* renamed from: a */
    static final String f28334a = "cache";

    /* renamed from: b */
    static final String f28335b = "cookie";

    /* renamed from: c */
    static final String f28336c = "download";

    /* renamed from: d */
    static final String f28337d = "upload";

    /* renamed from: e */
    static final Lock f28338e = new ReentrantLock();

    /* renamed from: f */
    private static final String f28339f = "okgo.db";

    /* renamed from: g */
    private static final int f28340g = 1;

    /* renamed from: h */
    private TableEntity f28341h;

    /* renamed from: i */
    private TableEntity f28342i;

    /* renamed from: j */
    private TableEntity f28343j;

    /* renamed from: k */
    private TableEntity f28344k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DBHelper() {
        this(OkGo.m12789a().m12778b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DBHelper(Context context) {
        super(context, f28339f, (SQLiteDatabase.CursorFactory) null, 1);
        this.f28341h = new TableEntity(f28334a);
        this.f28342i = new TableEntity("cookie");
        this.f28343j = new TableEntity(f28336c);
        this.f28344k = new TableEntity(f28337d);
        this.f28341h.m12653a(new ColumnEntity(CacheEntity.KEY, "VARCHAR", true, true)).m12653a(new ColumnEntity(CacheEntity.LOCAL_EXPIRE, "INTEGER")).m12653a(new ColumnEntity("head", "BLOB")).m12653a(new ColumnEntity("data", "BLOB"));
        this.f28342i.m12653a(new ColumnEntity("host", "VARCHAR")).m12653a(new ColumnEntity("name", "VARCHAR")).m12653a(new ColumnEntity(SerializableCookie.DOMAIN, "VARCHAR")).m12653a(new ColumnEntity("cookie", "BLOB")).m12653a(new ColumnEntity("host", "name", SerializableCookie.DOMAIN));
        this.f28343j.m12653a(new ColumnEntity(Progress.TAG, "VARCHAR", true, true)).m12653a(new ColumnEntity("url", "VARCHAR")).m12653a(new ColumnEntity(Progress.FOLDER, "VARCHAR")).m12653a(new ColumnEntity(Progress.FILE_PATH, "VARCHAR")).m12653a(new ColumnEntity(Progress.FILE_NAME, "VARCHAR")).m12653a(new ColumnEntity(Progress.FRACTION, "VARCHAR")).m12653a(new ColumnEntity(Progress.TOTAL_SIZE, "INTEGER")).m12653a(new ColumnEntity(Progress.CURRENT_SIZE, "INTEGER")).m12653a(new ColumnEntity("status", "INTEGER")).m12653a(new ColumnEntity(Progress.PRIORITY, "INTEGER")).m12653a(new ColumnEntity(Progress.DATE, "INTEGER")).m12653a(new ColumnEntity(Progress.REQUEST, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA1, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA2, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA3, "BLOB"));
        this.f28344k.m12653a(new ColumnEntity(Progress.TAG, "VARCHAR", true, true)).m12653a(new ColumnEntity("url", "VARCHAR")).m12653a(new ColumnEntity(Progress.FOLDER, "VARCHAR")).m12653a(new ColumnEntity(Progress.FILE_PATH, "VARCHAR")).m12653a(new ColumnEntity(Progress.FILE_NAME, "VARCHAR")).m12653a(new ColumnEntity(Progress.FRACTION, "VARCHAR")).m12653a(new ColumnEntity(Progress.TOTAL_SIZE, "INTEGER")).m12653a(new ColumnEntity(Progress.CURRENT_SIZE, "INTEGER")).m12653a(new ColumnEntity("status", "INTEGER")).m12653a(new ColumnEntity(Progress.PRIORITY, "INTEGER")).m12653a(new ColumnEntity(Progress.DATE, "INTEGER")).m12653a(new ColumnEntity(Progress.REQUEST, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA1, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA2, "BLOB")).m12653a(new ColumnEntity(Progress.EXTRA3, "BLOB"));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(this.f28341h.m12655a());
        sQLiteDatabase.execSQL(this.f28342i.m12655a());
        sQLiteDatabase.execSQL(this.f28343j.m12655a());
        sQLiteDatabase.execSQL(this.f28344k.m12655a());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (DBUtils.m12670a(sQLiteDatabase, this.f28341h)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cache");
        }
        if (DBUtils.m12670a(sQLiteDatabase, this.f28342i)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cookie");
        }
        if (DBUtils.m12670a(sQLiteDatabase, this.f28343j)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download");
        }
        if (DBUtils.m12670a(sQLiteDatabase, this.f28344k)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS upload");
        }
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, i, i2);
    }
}
