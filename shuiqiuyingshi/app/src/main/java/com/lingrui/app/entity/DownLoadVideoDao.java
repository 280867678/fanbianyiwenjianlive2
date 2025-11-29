package com.lingrui.app.entity;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.lingrui.app.converter.GreenDaoConverter;
import com.umeng.analytics.pro.aq;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* loaded from: classes6.dex */
public class DownLoadVideoDao extends AbstractDao<DownLoadVideo, Long> {
    public static final String TABLENAME = "DOWN_LOAD_VIDEO";
    private final GreenDaoConverter parsingAddressConverter = new GreenDaoConverter();

    /* loaded from: classes6.dex */
    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, aq.d);
        public static final Property VodId = new Property(1, Integer.TYPE, "vodId", false, "VOD_ID");
        public static final Property VodName = new Property(2, String.class, "vodName", false, "VOD_NAME");
        public static final Property VodPic = new Property(3, String.class, "vodPic", false, "VOD_PIC");
        public static final Property TypeId = new Property(4, Integer.TYPE, "typeId", false, "TYPE_ID");
        public static final Property Position = new Property(5, Integer.TYPE, "position", false, "POSITION");
        public static final Property PlaySourcePosition = new Property(6, Integer.TYPE, "playSourcePosition", false, "PLAY_SOURCE_POSITION");
        public static final Property VodCurrentTime = new Property(7, Integer.TYPE, "vodCurrentTime", false, "VOD_CURRENT_TIME");
        public static final Property VodRemainTime = new Property(8, Integer.TYPE, "vodRemainTime", false, "VOD_REMAIN_TIME");
        public static final Property VodTotalTime = new Property(9, Integer.TYPE, "vodTotalTime", false, "VOD_TOTAL_TIME");
        public static final Property DownLoadStatus = new Property(10, Integer.TYPE, "downLoadStatus", false, "DOWN_LOAD_STATUS");
        public static final Property ParsingAddress = new Property(11, String.class, "parsingAddress", false, "PARSING_ADDRESS");
        public static final Property PlayAddress = new Property(12, String.class, "playAddress", false, "PLAY_ADDRESS");
        public static final Property ParsingDownloadAddress = new Property(13, String.class, "parsingDownloadAddress", false, "PARSING_DOWNLOAD_ADDRESS");
        public static final Property UserAgent = new Property(14, String.class, TTDownloadField.TT_USERAGENT, false, "USER_AGENT");
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public final boolean isEntityUpdateable() {
        return true;
    }

    public DownLoadVideoDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public DownLoadVideoDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"DOWN_LOAD_VIDEO\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"VOD_ID\" INTEGER NOT NULL ,\"VOD_NAME\" TEXT,\"VOD_PIC\" TEXT,\"TYPE_ID\" INTEGER NOT NULL ,\"POSITION\" INTEGER NOT NULL ,\"PLAY_SOURCE_POSITION\" INTEGER NOT NULL ,\"VOD_CURRENT_TIME\" INTEGER NOT NULL ,\"VOD_REMAIN_TIME\" INTEGER NOT NULL ,\"VOD_TOTAL_TIME\" INTEGER NOT NULL ,\"DOWN_LOAD_STATUS\" INTEGER NOT NULL ,\"PARSING_ADDRESS\" TEXT,\"PLAY_ADDRESS\" TEXT,\"PARSING_DOWNLOAD_ADDRESS\" TEXT,\"USER_AGENT\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"DOWN_LOAD_VIDEO\"");
        database.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(DatabaseStatement databaseStatement, DownLoadVideo downLoadVideo) {
        databaseStatement.clearBindings();
        Long id = downLoadVideo.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, downLoadVideo.getVodId());
        String vodName = downLoadVideo.getVodName();
        if (vodName != null) {
            databaseStatement.bindString(3, vodName);
        }
        String vodPic = downLoadVideo.getVodPic();
        if (vodPic != null) {
            databaseStatement.bindString(4, vodPic);
        }
        databaseStatement.bindLong(5, downLoadVideo.getTypeId());
        databaseStatement.bindLong(6, downLoadVideo.getPosition());
        databaseStatement.bindLong(7, downLoadVideo.getPlaySourcePosition());
        databaseStatement.bindLong(8, downLoadVideo.getVodCurrentTime());
        databaseStatement.bindLong(9, downLoadVideo.getVodRemainTime());
        databaseStatement.bindLong(10, downLoadVideo.getVodTotalTime());
        databaseStatement.bindLong(11, downLoadVideo.getDownLoadStatus());
        List<String> parsingAddress = downLoadVideo.getParsingAddress();
        if (parsingAddress != null) {
            databaseStatement.bindString(12, this.parsingAddressConverter.convertToDatabaseValue(parsingAddress));
        }
        String playAddress = downLoadVideo.getPlayAddress();
        if (playAddress != null) {
            databaseStatement.bindString(13, playAddress);
        }
        String parsingDownloadAddress = downLoadVideo.getParsingDownloadAddress();
        if (parsingDownloadAddress != null) {
            databaseStatement.bindString(14, parsingDownloadAddress);
        }
        String userAgent = downLoadVideo.getUserAgent();
        if (userAgent != null) {
            databaseStatement.bindString(15, userAgent);
        }
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public final void bindValues(SQLiteStatement sQLiteStatement, DownLoadVideo downLoadVideo) {
        sQLiteStatement.clearBindings();
        Long id = downLoadVideo.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, downLoadVideo.getVodId());
        String vodName = downLoadVideo.getVodName();
        if (vodName != null) {
            sQLiteStatement.bindString(3, vodName);
        }
        String vodPic = downLoadVideo.getVodPic();
        if (vodPic != null) {
            sQLiteStatement.bindString(4, vodPic);
        }
        sQLiteStatement.bindLong(5, downLoadVideo.getTypeId());
        sQLiteStatement.bindLong(6, downLoadVideo.getPosition());
        sQLiteStatement.bindLong(7, downLoadVideo.getPlaySourcePosition());
        sQLiteStatement.bindLong(8, downLoadVideo.getVodCurrentTime());
        sQLiteStatement.bindLong(9, downLoadVideo.getVodRemainTime());
        sQLiteStatement.bindLong(10, downLoadVideo.getVodTotalTime());
        sQLiteStatement.bindLong(11, downLoadVideo.getDownLoadStatus());
        List<String> parsingAddress = downLoadVideo.getParsingAddress();
        if (parsingAddress != null) {
            sQLiteStatement.bindString(12, this.parsingAddressConverter.convertToDatabaseValue(parsingAddress));
        }
        String playAddress = downLoadVideo.getPlayAddress();
        if (playAddress != null) {
            sQLiteStatement.bindString(13, playAddress);
        }
        String parsingDownloadAddress = downLoadVideo.getParsingDownloadAddress();
        if (parsingDownloadAddress != null) {
            sQLiteStatement.bindString(14, parsingDownloadAddress);
        }
        String userAgent = downLoadVideo.getUserAgent();
        if (userAgent != null) {
            sQLiteStatement.bindString(15, userAgent);
        }
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* renamed from: readKey */
    public Long mo2357readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* renamed from: readEntity */
    public DownLoadVideo mo2356readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = cursor.getInt(i + 1);
        int i4 = i + 2;
        String string = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string2 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = cursor.getInt(i + 4);
        int i7 = cursor.getInt(i + 5);
        int i8 = cursor.getInt(i + 6);
        int i9 = cursor.getInt(i + 7);
        int i10 = cursor.getInt(i + 8);
        int i11 = cursor.getInt(i + 9);
        int i12 = cursor.getInt(i + 10);
        int i13 = i + 11;
        List<String> convertToEntityProperty = cursor.isNull(i13) ? null : this.parsingAddressConverter.convertToEntityProperty(cursor.getString(i13));
        int i14 = i + 12;
        String string3 = cursor.isNull(i14) ? null : cursor.getString(i14);
        int i15 = i + 13;
        String string4 = cursor.isNull(i15) ? null : cursor.getString(i15);
        int i16 = i + 14;
        return new DownLoadVideo(valueOf, i3, string, string2, i6, i7, i8, i9, i10, i11, i12, convertToEntityProperty, string3, string4, cursor.isNull(i16) ? null : cursor.getString(i16));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DownLoadVideo downLoadVideo, int i) {
        int i2 = i + 0;
        String str = null;
        downLoadVideo.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        downLoadVideo.setVodId(cursor.getInt(i + 1));
        int i3 = i + 2;
        downLoadVideo.setVodName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 3;
        downLoadVideo.setVodPic(cursor.isNull(i4) ? null : cursor.getString(i4));
        downLoadVideo.setTypeId(cursor.getInt(i + 4));
        downLoadVideo.setPosition(cursor.getInt(i + 5));
        downLoadVideo.setPlaySourcePosition(cursor.getInt(i + 6));
        downLoadVideo.setVodCurrentTime(cursor.getInt(i + 7));
        downLoadVideo.setVodRemainTime(cursor.getInt(i + 8));
        downLoadVideo.setVodTotalTime(cursor.getInt(i + 9));
        downLoadVideo.setDownLoadStatus(cursor.getInt(i + 10));
        int i5 = i + 11;
        downLoadVideo.setParsingAddress(cursor.isNull(i5) ? null : this.parsingAddressConverter.convertToEntityProperty(cursor.getString(i5)));
        int i6 = i + 12;
        downLoadVideo.setPlayAddress(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 13;
        downLoadVideo.setParsingDownloadAddress(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 14;
        if (!cursor.isNull(i8)) {
            str = cursor.getString(i8);
        }
        downLoadVideo.setUserAgent(str);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public final Long updateKeyAfterInsert(DownLoadVideo downLoadVideo, long j) {
        downLoadVideo.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(DownLoadVideo downLoadVideo) {
        if (downLoadVideo != null) {
            return downLoadVideo.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DownLoadVideo downLoadVideo) {
        return downLoadVideo.getId() != null;
    }
}
