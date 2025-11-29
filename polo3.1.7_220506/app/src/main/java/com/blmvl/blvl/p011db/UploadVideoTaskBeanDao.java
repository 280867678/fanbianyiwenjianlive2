package com.blmvl.blvl.p011db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.support.p001v4.app.NotificationCompat;
import android.support.transition.Transition;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.luck.picture.lib.model.LocalMediaLoader;
import p067e.p103c.p104a.p106d.DaoSession;
import org1.greenrobot.greendao.AbstractDao;
import org1.greenrobot.greendao.Property;
import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p530h.DatabaseStatement;
import org1.greenrobot.greendao.p532j.DaoConfig;

/* renamed from: com.blmvl.blvl.db.UploadVideoTaskBeanDao */
/* loaded from: classes.dex */
public class UploadVideoTaskBeanDao extends AbstractDao<UploadVideoTaskBean, Long> {
    public static final String TABLENAME = "UPLOAD_VIDEO_TASK_BEAN";

    /* renamed from: com.blmvl.blvl.db.UploadVideoTaskBeanDao$Properties */
    /* loaded from: classes.dex */
    public static class Properties {

        /* renamed from: Id */
        public static final Property f1065Id = new Property(0, Long.class, Transition.MATCH_ID_STR, true, "_id");
        public static final Property UserId = new Property(1, String.class, "userId", false, "USER_ID");
        public static final Property TaskId = new Property(2, Long.TYPE, "taskId", false, "TASK_ID");
        public static final Property Title = new Property(3, String.class, "title", false, "TITLE");
        public static final Property Tags = new Property(4, String.class, "tags", false, "TAGS");
        public static final Property LocalCoverUrl = new Property(5, String.class, "localCoverUrl", false, "LOCAL_COVER_URL");
        public static final Property CoverUrl = new Property(6, String.class, "CoverUrl", false, "COVER_URL");
        public static final Property LocalVideoUrl = new Property(7, String.class, "localVideoUrl", false, "LOCAL_VIDEO_URL");
        public static final Property VideoUrl = new Property(8, String.class, "videoUrl", false, "VIDEO_URL");
        public static final Property VideoPrice = new Property(9, Integer.TYPE, "videoPrice", false, "VIDEO_PRICE");
        public static final Property CoverHeight = new Property(10, Integer.TYPE, "coverHeight", false, "COVER_HEIGHT");
        public static final Property CoverWidth = new Property(11, Integer.TYPE, "coverWidth", false, "COVER_WIDTH");
        public static final Property Progress = new Property(12, Integer.TYPE, NotificationCompat.CATEGORY_PROGRESS, false, "PROGRESS");
        public static final Property AddTime = new Property(13, Long.TYPE, "addTime", false, "ADD_TIME");
        public static final Property Duration = new Property(14, Long.TYPE, LocalMediaLoader.DURATION, false, "DURATION");
    }

    public UploadVideoTaskBeanDao(DaoConfig aVar, DaoSession bVar) {
        super(aVar, bVar);
    }

    /* renamed from: b */
    public static void m20577b(Database aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"UPLOAD_VIDEO_TASK_BEAN\"");
        aVar.mo228a(sb.toString());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p522h.p523a.p528b.AbstractDao
    /* renamed from: b */
    public Long mo256b(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    /* renamed from: a */
    public static void m20580a(Database aVar, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        aVar.mo228a("CREATE TABLE " + str + "\"UPLOAD_VIDEO_TASK_BEAN\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"USER_ID\" TEXT,\"TASK_ID\" INTEGER NOT NULL ,\"TITLE\" TEXT,\"TAGS\" TEXT,\"LOCAL_COVER_URL\" TEXT,\"COVER_URL\" TEXT,\"LOCAL_VIDEO_URL\" TEXT,\"VIDEO_URL\" TEXT,\"VIDEO_PRICE\" INTEGER NOT NULL ,\"COVER_HEIGHT\" INTEGER NOT NULL ,\"COVER_WIDTH\" INTEGER NOT NULL ,\"PROGRESS\" INTEGER NOT NULL ,\"ADD_TIME\" INTEGER NOT NULL ,\"DURATION\" INTEGER NOT NULL );");
        aVar.mo228a("CREATE UNIQUE INDEX " + str + "IDX_UPLOAD_VIDEO_TASK_BEAN_TASK_ID ON \"UPLOAD_VIDEO_TASK_BEAN\" (\"TASK_ID\" ASC);");
    }

    /* renamed from: b */
    public boolean mo244f(UploadVideoTaskBean uploadVideoTaskBean) {
        return uploadVideoTaskBean.getId() != null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo266a(DatabaseStatement cVar, UploadVideoTaskBean uploadVideoTaskBean) {
        cVar.mo221a();
        Long id = uploadVideoTaskBean.getId();
        if (id != null) {
            cVar.mo220a(1, id.longValue());
        }
        String userId = uploadVideoTaskBean.getUserId();
        if (userId != null) {
            cVar.mo219a(2, userId);
        }
        cVar.mo220a(3, uploadVideoTaskBean.getTaskId());
        String title = uploadVideoTaskBean.getTitle();
        if (title != null) {
            cVar.mo219a(4, title);
        }
        String tags = uploadVideoTaskBean.getTags();
        if (tags != null) {
            cVar.mo219a(5, tags);
        }
        String localCoverUrl = uploadVideoTaskBean.getLocalCoverUrl();
        if (localCoverUrl != null) {
            cVar.mo219a(6, localCoverUrl);
        }
        String coverUrl = uploadVideoTaskBean.getCoverUrl();
        if (coverUrl != null) {
            cVar.mo219a(7, coverUrl);
        }
        String localVideoUrl = uploadVideoTaskBean.getLocalVideoUrl();
        if (localVideoUrl != null) {
            cVar.mo219a(8, localVideoUrl);
        }
        String videoUrl = uploadVideoTaskBean.getVideoUrl();
        if (videoUrl != null) {
            cVar.mo219a(9, videoUrl);
        }
        cVar.mo220a(10, uploadVideoTaskBean.getVideoPrice());
        cVar.mo220a(11, uploadVideoTaskBean.getCoverHeight());
        cVar.mo220a(12, uploadVideoTaskBean.getCoverWidth());
        cVar.mo220a(13, uploadVideoTaskBean.getProgress());
        cVar.mo220a(14, uploadVideoTaskBean.getAddTime());
        cVar.mo220a(15, uploadVideoTaskBean.getDuration());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo267a(SQLiteStatement sQLiteStatement, UploadVideoTaskBean uploadVideoTaskBean) {
        sQLiteStatement.clearBindings();
        Long id = uploadVideoTaskBean.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String userId = uploadVideoTaskBean.getUserId();
        if (userId != null) {
            sQLiteStatement.bindString(2, userId);
        }
        sQLiteStatement.bindLong(3, uploadVideoTaskBean.getTaskId());
        String title = uploadVideoTaskBean.getTitle();
        if (title != null) {
            sQLiteStatement.bindString(4, title);
        }
        String tags = uploadVideoTaskBean.getTags();
        if (tags != null) {
            sQLiteStatement.bindString(5, tags);
        }
        String localCoverUrl = uploadVideoTaskBean.getLocalCoverUrl();
        if (localCoverUrl != null) {
            sQLiteStatement.bindString(6, localCoverUrl);
        }
        String coverUrl = uploadVideoTaskBean.getCoverUrl();
        if (coverUrl != null) {
            sQLiteStatement.bindString(7, coverUrl);
        }
        String localVideoUrl = uploadVideoTaskBean.getLocalVideoUrl();
        if (localVideoUrl != null) {
            sQLiteStatement.bindString(8, localVideoUrl);
        }
        String videoUrl = uploadVideoTaskBean.getVideoUrl();
        if (videoUrl != null) {
            sQLiteStatement.bindString(9, videoUrl);
        }
        sQLiteStatement.bindLong(10, uploadVideoTaskBean.getVideoPrice());
        sQLiteStatement.bindLong(11, uploadVideoTaskBean.getCoverHeight());
        sQLiteStatement.bindLong(12, uploadVideoTaskBean.getCoverWidth());
        sQLiteStatement.bindLong(13, uploadVideoTaskBean.getProgress());
        sQLiteStatement.bindLong(14, uploadVideoTaskBean.getAddTime());
        sQLiteStatement.bindLong(15, uploadVideoTaskBean.getDuration());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p522h.p523a.p528b.AbstractDao
    /* renamed from: a */
    public UploadVideoTaskBean mo270a(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        long j = cursor.getLong(i + 2);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 5;
        String string4 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 6;
        String string5 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 7;
        String string6 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i + 8;
        return new UploadVideoTaskBean(valueOf, string, j, string2, string3, string4, string5, string6, cursor.isNull(i9) ? null : cursor.getString(i9), cursor.getInt(i + 9), cursor.getInt(i + 10), cursor.getInt(i + 11), cursor.getInt(i + 12), cursor.getLong(i + 13), cursor.getLong(i + 14));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final Long mo264a(UploadVideoTaskBean uploadVideoTaskBean, long j) {
        uploadVideoTaskBean.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* renamed from: a */
    public Long mo248d(UploadVideoTaskBean uploadVideoTaskBean) {
        if (uploadVideoTaskBean != null) {
            return uploadVideoTaskBean.getId();
        }
        return null;
    }
}
