package com.lzy.okgo.p260d;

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
    static final String f26150a = "cache";

    /* renamed from: b */
    static final String f26151b = "cookie";

    /* renamed from: c */
    static final String f26152c = "download";

    /* renamed from: d */
    static final String f26153d = "upload";

    /* renamed from: e */
    static final Lock f26154e = new ReentrantLock();

    /* renamed from: f */
    private static final String f26155f = "okgo.db";

    /* renamed from: g */
    private static final int f26156g = 1;

    /* renamed from: h */
    private TableEntity f26157h;

    /* renamed from: i */
    private TableEntity f26158i;

    /* renamed from: j */
    private TableEntity f26159j;

    /* renamed from: k */
    private TableEntity f26160k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DBHelper() {
        this(OkGo.m10376a().m10365b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DBHelper(Context context) {
        super(context, f26155f, (SQLiteDatabase.CursorFactory) null, 1);
        this.f26157h = new TableEntity(f26150a);
        this.f26158i = new TableEntity("cookie");
        this.f26159j = new TableEntity(f26152c);
        this.f26160k = new TableEntity(f26153d);
        this.f26157h.m10240a(new ColumnEntity(CacheEntity.KEY, "VARCHAR", true, true)).m10240a(new ColumnEntity(CacheEntity.LOCAL_EXPIRE, "INTEGER")).m10240a(new ColumnEntity("head", "BLOB")).m10240a(new ColumnEntity("data", "BLOB"));
        this.f26158i.m10240a(new ColumnEntity("host", "VARCHAR")).m10240a(new ColumnEntity("name", "VARCHAR")).m10240a(new ColumnEntity(SerializableCookie.DOMAIN, "VARCHAR")).m10240a(new ColumnEntity("cookie", "BLOB")).m10240a(new ColumnEntity("host", "name", SerializableCookie.DOMAIN));
        this.f26159j.m10240a(new ColumnEntity(Progress.TAG, "VARCHAR", true, true)).m10240a(new ColumnEntity("url", "VARCHAR")).m10240a(new ColumnEntity(Progress.FOLDER, "VARCHAR")).m10240a(new ColumnEntity(Progress.FILE_PATH, "VARCHAR")).m10240a(new ColumnEntity(Progress.FILE_NAME, "VARCHAR")).m10240a(new ColumnEntity(Progress.FRACTION, "VARCHAR")).m10240a(new ColumnEntity(Progress.TOTAL_SIZE, "INTEGER")).m10240a(new ColumnEntity(Progress.CURRENT_SIZE, "INTEGER")).m10240a(new ColumnEntity("status", "INTEGER")).m10240a(new ColumnEntity(Progress.PRIORITY, "INTEGER")).m10240a(new ColumnEntity(Progress.DATE, "INTEGER")).m10240a(new ColumnEntity(Progress.REQUEST, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA1, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA2, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA3, "BLOB"));
        this.f26160k.m10240a(new ColumnEntity(Progress.TAG, "VARCHAR", true, true)).m10240a(new ColumnEntity("url", "VARCHAR")).m10240a(new ColumnEntity(Progress.FOLDER, "VARCHAR")).m10240a(new ColumnEntity(Progress.FILE_PATH, "VARCHAR")).m10240a(new ColumnEntity(Progress.FILE_NAME, "VARCHAR")).m10240a(new ColumnEntity(Progress.FRACTION, "VARCHAR")).m10240a(new ColumnEntity(Progress.TOTAL_SIZE, "INTEGER")).m10240a(new ColumnEntity(Progress.CURRENT_SIZE, "INTEGER")).m10240a(new ColumnEntity("status", "INTEGER")).m10240a(new ColumnEntity(Progress.PRIORITY, "INTEGER")).m10240a(new ColumnEntity(Progress.DATE, "INTEGER")).m10240a(new ColumnEntity(Progress.REQUEST, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA1, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA2, "BLOB")).m10240a(new ColumnEntity(Progress.EXTRA3, "BLOB"));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(this.f26157h.m10242a());
        sQLiteDatabase.execSQL(this.f26158i.m10242a());
        sQLiteDatabase.execSQL(this.f26159j.m10242a());
        sQLiteDatabase.execSQL(this.f26160k.m10242a());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (DBUtils.m10257a(sQLiteDatabase, this.f26157h)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cache");
        }
        if (DBUtils.m10257a(sQLiteDatabase, this.f26158i)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cookie");
        }
        if (DBUtils.m10257a(sQLiteDatabase, this.f26159j)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download");
        }
        if (DBUtils.m10257a(sQLiteDatabase, this.f26160k)) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS upload");
        }
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, i, i2);
    }
}
