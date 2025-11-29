package com.hex.wanshiwu.v2.nidongde.p364sg.p365db;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao.SGDao;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao.SGDao_Impl;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.SGRoomDatabase_Impl */
/* loaded from: classes2.dex */
public final class SGRoomDatabase_Impl extends SGRoomDatabase {

    /* renamed from: p */
    public volatile SGDao f31227p;

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.SGRoomDatabase
    /* renamed from: n */
    public SGDao mo11325n() {
        SGDao sGDao;
        if (this.f31227p != null) {
            return this.f31227p;
        }
        synchronized (this) {
            if (this.f31227p == null) {
                this.f31227p = new SGDao_Impl(this);
            }
            sGDao = this.f31227p;
        }
        return sGDao;
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: c */
    public InvalidationTracker mo11334c() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "sg_sort", "sg_video", "qk_sort", "qk_video", "xrk_sort", "xrk_video", "ytb_sort", "ytb_video");
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: h */
    public Map<Class<?>, List<Class<?>>> mo11328h() {
        HashMap hashMap = new HashMap();
        hashMap.put(SGDao.class, SGDao_Impl.m11308e());
        return hashMap;
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo11339a(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.f5541a.mo36733a(SupportSQLiteOpenHelper.Configuration.m36757a(databaseConfiguration.f5542b).m36754a(databaseConfiguration.f5543c).m36755a(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(3) { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.SGRoomDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: a */
            public void mo11324a(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `sg_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `sg_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `cover` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `qk_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `qk_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `coverpath` TEXT NOT NULL, `videopath` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `xrk_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `xrk_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `cover` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `ytb_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS `ytb_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `coverpath` TEXT NOT NULL, `videopath` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.mo36740c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '76f3685801da9fbde540a9cf82edef7b')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: b */
            public void mo11323b(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `sg_sort`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `sg_video`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `qk_sort`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `qk_video`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `xrk_sort`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `xrk_video`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `ytb_sort`");
                supportSQLiteDatabase.mo36740c("DROP TABLE IF EXISTS `ytb_video`");
                if (SGRoomDatabase_Impl.this.f5636h != null) {
                    int size = SGRoomDatabase_Impl.this.f5636h.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) SGRoomDatabase_Impl.this.f5636h.get(i)).m36862b(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: c */
            public void mo11322c(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (SGRoomDatabase_Impl.this.f5636h != null) {
                    int size = SGRoomDatabase_Impl.this.f5636h.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) SGRoomDatabase_Impl.this.f5636h.get(i)).m36863a(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: d */
            public void mo11321d(SupportSQLiteDatabase supportSQLiteDatabase) {
                SGRoomDatabase_Impl.this.f5629a = supportSQLiteDatabase;
                SGRoomDatabase_Impl.this.m36880a(supportSQLiteDatabase);
                if (SGRoomDatabase_Impl.this.f5636h != null) {
                    int size = SGRoomDatabase_Impl.this.f5636h.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) SGRoomDatabase_Impl.this.f5636h.get(i)).m36861c(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: e */
            public void mo11320e(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: f */
            public void mo11319f(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.m36820a(supportSQLiteDatabase);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* renamed from: g */
            public RoomOpenHelper.ValidationResult mo11318g(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap hashMap = new HashMap(2);
                hashMap.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap.put(VUserManagerService.TAG_NAME, new TableInfo.Column(VUserManagerService.TAG_NAME, "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("sg_sort", hashMap, new HashSet(0), new HashSet(0));
                TableInfo a = TableInfo.m36814a(supportSQLiteDatabase, "sg_sort");
                if (!tableInfo.equals(a)) {
                    return new RoomOpenHelper.ValidationResult(false, "sg_sort(com.hex.wanshiwu.v2.nidongde.sg.db.model.SGSort).\n Expected:\n" + tableInfo + "\n Found:\n" + a);
                }
                HashMap hashMap2 = new HashMap(4);
                hashMap2.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap2.put(NiDongDeListActivity.TITLE, new TableInfo.Column(NiDongDeListActivity.TITLE, "TEXT", true, 0, null, 1));
                hashMap2.put("sort_id", new TableInfo.Column("sort_id", "INTEGER", true, 0, null, 1));
                hashMap2.put("cover", new TableInfo.Column("cover", "TEXT", true, 0, null, 1));
                TableInfo tableInfo2 = new TableInfo("sg_video", hashMap2, new HashSet(0), new HashSet(0));
                TableInfo a2 = TableInfo.m36814a(supportSQLiteDatabase, "sg_video");
                if (!tableInfo2.equals(a2)) {
                    return new RoomOpenHelper.ValidationResult(false, "sg_video(com.hex.wanshiwu.v2.nidongde.sg.db.model.SGVideo).\n Expected:\n" + tableInfo2 + "\n Found:\n" + a2);
                }
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap3.put(VUserManagerService.TAG_NAME, new TableInfo.Column(VUserManagerService.TAG_NAME, "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("qk_sort", hashMap3, new HashSet(0), new HashSet(0));
                TableInfo a3 = TableInfo.m36814a(supportSQLiteDatabase, "qk_sort");
                if (!tableInfo3.equals(a3)) {
                    return new RoomOpenHelper.ValidationResult(false, "qk_sort(com.hex.wanshiwu.v2.nidongde.sg.db.model.QKSort).\n Expected:\n" + tableInfo3 + "\n Found:\n" + a3);
                }
                HashMap hashMap4 = new HashMap(5);
                hashMap4.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap4.put(NiDongDeListActivity.TITLE, new TableInfo.Column(NiDongDeListActivity.TITLE, "TEXT", true, 0, null, 1));
                hashMap4.put("sort_id", new TableInfo.Column("sort_id", "INTEGER", true, 0, null, 1));
                hashMap4.put("coverpath", new TableInfo.Column("coverpath", "TEXT", true, 0, null, 1));
                hashMap4.put("videopath", new TableInfo.Column("videopath", "TEXT", true, 0, null, 1));
                TableInfo tableInfo4 = new TableInfo("qk_video", hashMap4, new HashSet(0), new HashSet(0));
                TableInfo a4 = TableInfo.m36814a(supportSQLiteDatabase, "qk_video");
                if (!tableInfo4.equals(a4)) {
                    return new RoomOpenHelper.ValidationResult(false, "qk_video(com.hex.wanshiwu.v2.nidongde.sg.db.model.QKVideo).\n Expected:\n" + tableInfo4 + "\n Found:\n" + a4);
                }
                HashMap hashMap5 = new HashMap(2);
                hashMap5.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap5.put(VUserManagerService.TAG_NAME, new TableInfo.Column(VUserManagerService.TAG_NAME, "TEXT", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("xrk_sort", hashMap5, new HashSet(0), new HashSet(0));
                TableInfo a5 = TableInfo.m36814a(supportSQLiteDatabase, "xrk_sort");
                if (!tableInfo5.equals(a5)) {
                    return new RoomOpenHelper.ValidationResult(false, "xrk_sort(com.hex.wanshiwu.v2.nidongde.sg.db.model.XRKSort).\n Expected:\n" + tableInfo5 + "\n Found:\n" + a5);
                }
                HashMap hashMap6 = new HashMap(4);
                hashMap6.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap6.put(NiDongDeListActivity.TITLE, new TableInfo.Column(NiDongDeListActivity.TITLE, "TEXT", true, 0, null, 1));
                hashMap6.put("sort_id", new TableInfo.Column("sort_id", "INTEGER", true, 0, null, 1));
                hashMap6.put("cover", new TableInfo.Column("cover", "TEXT", true, 0, null, 1));
                TableInfo tableInfo6 = new TableInfo("xrk_video", hashMap6, new HashSet(0), new HashSet(0));
                TableInfo a6 = TableInfo.m36814a(supportSQLiteDatabase, "xrk_video");
                if (!tableInfo6.equals(a6)) {
                    return new RoomOpenHelper.ValidationResult(false, "xrk_video(com.hex.wanshiwu.v2.nidongde.sg.db.model.XRKVideo).\n Expected:\n" + tableInfo6 + "\n Found:\n" + a6);
                }
                HashMap hashMap7 = new HashMap(2);
                hashMap7.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap7.put(VUserManagerService.TAG_NAME, new TableInfo.Column(VUserManagerService.TAG_NAME, "TEXT", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("ytb_sort", hashMap7, new HashSet(0), new HashSet(0));
                TableInfo a7 = TableInfo.m36814a(supportSQLiteDatabase, "ytb_sort");
                if (!tableInfo7.equals(a7)) {
                    return new RoomOpenHelper.ValidationResult(false, "ytb_sort(com.hex.wanshiwu.v2.nidongde.sg.db.model.YTBSort).\n Expected:\n" + tableInfo7 + "\n Found:\n" + a7);
                }
                HashMap hashMap8 = new HashMap(5);
                hashMap8.put(VUserManagerService.ATTR_ID, new TableInfo.Column(VUserManagerService.ATTR_ID, "INTEGER", true, 1, null, 1));
                hashMap8.put(NiDongDeListActivity.TITLE, new TableInfo.Column(NiDongDeListActivity.TITLE, "TEXT", true, 0, null, 1));
                hashMap8.put("sort_id", new TableInfo.Column("sort_id", "INTEGER", true, 0, null, 1));
                hashMap8.put("coverpath", new TableInfo.Column("coverpath", "TEXT", true, 0, null, 1));
                hashMap8.put("videopath", new TableInfo.Column("videopath", "TEXT", true, 0, null, 1));
                TableInfo tableInfo8 = new TableInfo("ytb_video", hashMap8, new HashSet(0), new HashSet(0));
                TableInfo a8 = TableInfo.m36814a(supportSQLiteDatabase, "ytb_video");
                if (tableInfo8.equals(a8)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "ytb_video(com.hex.wanshiwu.v2.nidongde.sg.db.model.YTBVideo).\n Expected:\n" + tableInfo8 + "\n Found:\n" + a8);
            }
        }, "76f3685801da9fbde540a9cf82edef7b", "229ab8d288642a773165fd43671fa3ee")).m36756a());
    }
}
