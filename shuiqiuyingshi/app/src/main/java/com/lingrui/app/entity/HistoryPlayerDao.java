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
public class HistoryPlayerDao extends AbstractDao<HistoryPlayer, Long> {
    public static final String TABLENAME = "HISTORY_PLAYER";

    /* loaded from: classes6.dex */
    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, aq.d);
        public static final Property VodId = new Property(1, Integer.TYPE, "vodId", false, "VOD_ID");
        public static final Property VodName = new Property(2, String.class, "vodName", false, "VOD_NAME");
        public static final Property VodPic = new Property(3, String.class, "vodPic", false, "VOD_PIC");
        public static final Property VodScore = new Property(4, String.class, "vodScore", false, "VOD_SCORE");
        public static final Property TypeId = new Property(5, Integer.TYPE, "typeId", false, "TYPE_ID");
        public static final Property VodEn = new Property(6, String.class, "vodEn", false, "VOD_EN");
        public static final Property VodTimeAdd = new Property(7, String.class, "vodTimeAdd", false, "VOD_TIME_ADD");
        public static final Property VodRemarks = new Property(8, String.class, "vodRemarks", false, "VOD_REMARKS");
        public static final Property VodCurrentTime = new Property(9, Integer.TYPE, "vodCurrentTime", false, "VOD_CURRENT_TIME");
        public static final Property VodRemainTime = new Property(10, Integer.TYPE, "vodRemainTime", false, "VOD_REMAIN_TIME");
        public static final Property VodTotalTime = new Property(11, Integer.TYPE, "vodTotalTime", false, "VOD_TOTAL_TIME");
        public static final Property WatchThe = new Property(12, String.class, "WatchThe", false, "WATCH_THE");
        public static final Property CurrentPosition = new Property(13, Integer.TYPE, "currentPosition", false, "CURRENT_POSITION");
        public static final Property PlaySourcePosition = new Property(14, Integer.TYPE, "playSourcePosition", false, "PLAY_SOURCE_POSITION");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
        return true;
    }

    public HistoryPlayerDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public HistoryPlayerDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"HISTORY_PLAYER\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"VOD_ID\" INTEGER NOT NULL ,\"VOD_NAME\" TEXT,\"VOD_PIC\" TEXT,\"VOD_SCORE\" TEXT,\"TYPE_ID\" INTEGER NOT NULL ,\"VOD_EN\" TEXT,\"VOD_TIME_ADD\" TEXT,\"VOD_REMARKS\" TEXT,\"VOD_CURRENT_TIME\" INTEGER NOT NULL ,\"VOD_REMAIN_TIME\" INTEGER NOT NULL ,\"VOD_TOTAL_TIME\" INTEGER NOT NULL ,\"WATCH_THE\" TEXT,\"CURRENT_POSITION\" INTEGER NOT NULL ,\"PLAY_SOURCE_POSITION\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"HISTORY_PLAYER\"");
        database.execSQL(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(DatabaseStatement databaseStatement, HistoryPlayer historyPlayer) {
        databaseStatement.clearBindings();
        Long id = historyPlayer.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, historyPlayer.getVodId());
        String vodName = historyPlayer.getVodName();
        if (vodName != null) {
            databaseStatement.bindString(3, vodName);
        }
        String vodPic = historyPlayer.getVodPic();
        if (vodPic != null) {
            databaseStatement.bindString(4, vodPic);
        }
        String vodScore = historyPlayer.getVodScore();
        if (vodScore != null) {
            databaseStatement.bindString(5, vodScore);
        }
        databaseStatement.bindLong(6, historyPlayer.getTypeId());
        String vodEn = historyPlayer.getVodEn();
        if (vodEn != null) {
            databaseStatement.bindString(7, vodEn);
        }
        String vodTimeAdd = historyPlayer.getVodTimeAdd();
        if (vodTimeAdd != null) {
            databaseStatement.bindString(8, vodTimeAdd);
        }
        String vodRemarks = historyPlayer.getVodRemarks();
        if (vodRemarks != null) {
            databaseStatement.bindString(9, vodRemarks);
        }
        databaseStatement.bindLong(10, historyPlayer.getVodCurrentTime());
        databaseStatement.bindLong(11, historyPlayer.getVodRemainTime());
        databaseStatement.bindLong(12, historyPlayer.getVodTotalTime());
        String watchThe = historyPlayer.getWatchThe();
        if (watchThe != null) {
            databaseStatement.bindString(13, watchThe);
        }
        databaseStatement.bindLong(14, historyPlayer.getCurrentPosition());
        databaseStatement.bindLong(15, historyPlayer.getPlaySourcePosition());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(SQLiteStatement sQLiteStatement, HistoryPlayer historyPlayer) {
        sQLiteStatement.clearBindings();
        Long id = historyPlayer.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, historyPlayer.getVodId());
        String vodName = historyPlayer.getVodName();
        if (vodName != null) {
            sQLiteStatement.bindString(3, vodName);
        }
        String vodPic = historyPlayer.getVodPic();
        if (vodPic != null) {
            sQLiteStatement.bindString(4, vodPic);
        }
        String vodScore = historyPlayer.getVodScore();
        if (vodScore != null) {
            sQLiteStatement.bindString(5, vodScore);
        }
        sQLiteStatement.bindLong(6, historyPlayer.getTypeId());
        String vodEn = historyPlayer.getVodEn();
        if (vodEn != null) {
            sQLiteStatement.bindString(7, vodEn);
        }
        String vodTimeAdd = historyPlayer.getVodTimeAdd();
        if (vodTimeAdd != null) {
            sQLiteStatement.bindString(8, vodTimeAdd);
        }
        String vodRemarks = historyPlayer.getVodRemarks();
        if (vodRemarks != null) {
            sQLiteStatement.bindString(9, vodRemarks);
        }
        sQLiteStatement.bindLong(10, historyPlayer.getVodCurrentTime());
        sQLiteStatement.bindLong(11, historyPlayer.getVodRemainTime());
        sQLiteStatement.bindLong(12, historyPlayer.getVodTotalTime());
        String watchThe = historyPlayer.getWatchThe();
        if (watchThe != null) {
            sQLiteStatement.bindString(13, watchThe);
        }
        sQLiteStatement.bindLong(14, historyPlayer.getCurrentPosition());
        sQLiteStatement.bindLong(15, historyPlayer.getPlaySourcePosition());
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
    public HistoryPlayer mo2356readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        String str = null;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = cursor.getInt(i + 1);
        int i4 = i + 2;
        String string = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string2 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string3 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = cursor.getInt(i + 5);
        int i8 = i + 6;
        String string4 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i + 7;
        String string5 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i + 8;
        String string6 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = cursor.getInt(i + 9);
        int i12 = cursor.getInt(i + 10);
        int i13 = cursor.getInt(i + 11);
        int i14 = i + 12;
        if (!cursor.isNull(i14)) {
            str = cursor.getString(i14);
        }
        return new HistoryPlayer(valueOf, i3, string, string2, string3, i7, string4, string5, string6, i11, i12, i13, str, cursor.getInt(i + 13), cursor.getInt(i + 14));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, HistoryPlayer historyPlayer, int i) {
        int i2 = i + 0;
        String str = null;
        historyPlayer.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        historyPlayer.setVodId(cursor.getInt(i + 1));
        int i3 = i + 2;
        historyPlayer.setVodName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 3;
        historyPlayer.setVodPic(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 4;
        historyPlayer.setVodScore(cursor.isNull(i5) ? null : cursor.getString(i5));
        historyPlayer.setTypeId(cursor.getInt(i + 5));
        int i6 = i + 6;
        historyPlayer.setVodEn(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 7;
        historyPlayer.setVodTimeAdd(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 8;
        historyPlayer.setVodRemarks(cursor.isNull(i8) ? null : cursor.getString(i8));
        historyPlayer.setVodCurrentTime(cursor.getInt(i + 9));
        historyPlayer.setVodRemainTime(cursor.getInt(i + 10));
        historyPlayer.setVodTotalTime(cursor.getInt(i + 11));
        int i9 = i + 12;
        if (!cursor.isNull(i9)) {
            str = cursor.getString(i9);
        }
        historyPlayer.setWatchThe(str);
        historyPlayer.setCurrentPosition(cursor.getInt(i + 13));
        historyPlayer.setPlaySourcePosition(cursor.getInt(i + 14));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public final Long updateKeyAfterInsert(HistoryPlayer historyPlayer, long j) {
        historyPlayer.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(HistoryPlayer historyPlayer) {
        if (historyPlayer != null) {
            return historyPlayer.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(HistoryPlayer historyPlayer) {
        return historyPlayer.getId() != null;
    }
}
