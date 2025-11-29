package com.lingrui.app.entity;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.umeng.analytics.pro.aq;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* loaded from: classes6.dex */
public class SearchHistoricalRecordDao extends AbstractDao<SearchHistoricalRecord, Long> {
    public static final String TABLENAME = "SEARCH_HISTORICAL_RECORD";

    /* loaded from: classes6.dex */
    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, aq.d);
        public static final Property SearchContent = new Property(1, String.class, "searchContent", false, "SEARCH_CONTENT");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
        return true;
    }

    public SearchHistoricalRecordDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public SearchHistoricalRecordDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"SEARCH_HISTORICAL_RECORD\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"SEARCH_CONTENT\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"SEARCH_HISTORICAL_RECORD\"");
        database.execSQL(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(DatabaseStatement databaseStatement, SearchHistoricalRecord searchHistoricalRecord) {
        databaseStatement.clearBindings();
        Long id = searchHistoricalRecord.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String searchContent = searchHistoricalRecord.getSearchContent();
        if (searchContent != null) {
            databaseStatement.bindString(2, searchContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(SQLiteStatement sQLiteStatement, SearchHistoricalRecord searchHistoricalRecord) {
        sQLiteStatement.clearBindings();
        Long id = searchHistoricalRecord.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String searchContent = searchHistoricalRecord.getSearchContent();
        if (searchContent != null) {
            sQLiteStatement.bindString(2, searchContent);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    /* renamed from: readKey */
    public Long mo2357readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    /* renamed from: readEntity */
    public SearchHistoricalRecord mo2356readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        String str = null;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        if (!cursor.isNull(i3)) {
            str = cursor.getString(i3);
        }
        return new SearchHistoricalRecord(valueOf, str);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, SearchHistoricalRecord searchHistoricalRecord, int i) {
        int i2 = i + 0;
        String str = null;
        searchHistoricalRecord.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        if (!cursor.isNull(i3)) {
            str = cursor.getString(i3);
        }
        searchHistoricalRecord.setSearchContent(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final Long updateKeyAfterInsert(SearchHistoricalRecord searchHistoricalRecord, long j) {
        searchHistoricalRecord.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(SearchHistoricalRecord searchHistoricalRecord) {
        if (searchHistoricalRecord != null) {
            return searchHistoricalRecord.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(SearchHistoricalRecord searchHistoricalRecord) {
        return searchHistoricalRecord.getId() != null;
    }
}
