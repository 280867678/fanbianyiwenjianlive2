package com.niming.weipa.p297db;

import androidx.core.app.NotificationCompat;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p059c.TableInfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.cache.CacheEntity;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: com.niming.weipa.db.AppDataBase_Impl */
/* loaded from: classes2.dex */
public final class AppDataBase_Impl extends AppDataBase {
    private volatile HistorySearchDao _historySearchDao;
    private volatile MessageDao _messageDao;
    private volatile PostWorkDao _postWorkDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar) {
        return aVar.f8129a.mo34853a(SupportSQLiteOpenHelper.C0781b.m37246a(aVar.f8130b).m37243a(aVar.f8131c).m37244a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC1083a(4) { // from class: com.niming.weipa.db.AppDataBase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `SearchHistory` (`lastTime` INTEGER NOT NULL, `key` TEXT NOT NULL, PRIMARY KEY(`key`))");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `MessageModel` (`id` TEXT NOT NULL, `userId` TEXT, `msg` TEXT, `type` TEXT, `status` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `PostWork` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `localCover` TEXT, `localVideo` TEXT, `remoteCover` TEXT, `remoteVideoPath` TEXT, `remoteVideoName` TEXT, `progress` INTEGER NOT NULL, `coverProgress` INTEGER NOT NULL, `videoProgress` INTEGER NOT NULL, `coverSize` INTEGER NOT NULL, `videoSize` INTEGER NOT NULL, `content` TEXT, `type` TEXT, `duration` INTEGER NOT NULL, `workId` TEXT, `status` INTEGER NOT NULL, `topic_id` TEXT, `coins` INTEGER NOT NULL)");
                cVar.mo37264c(RoomMasterTable.f8261d);
                cVar.mo37264c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"f7007df1cb66080f863194ab6d9f8595\")");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("DROP TABLE IF EXISTS `SearchHistory`");
                cVar.mo37264c("DROP TABLE IF EXISTS `MessageModel`");
                cVar.mo37264c("DROP TABLE IF EXISTS `PostWork`");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (AppDataBase_Impl.this.mCallbacks != null) {
                    int size = AppDataBase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) AppDataBase_Impl.this.mCallbacks.get(i)).m35982a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onOpen(SupportSQLiteDatabase cVar) {
                AppDataBase_Impl.this.mDatabase = cVar;
                AppDataBase_Impl.this.internalInitInvalidationTracker(cVar);
                if (AppDataBase_Impl.this.mCallbacks != null) {
                    int size = AppDataBase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) AppDataBase_Impl.this.mCallbacks.get(i)).mo34852b(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            protected void validateMigration(SupportSQLiteDatabase cVar) {
                HashMap hashMap = new HashMap(2);
                hashMap.put("lastTime", new TableInfo.C1062a("lastTime", "INTEGER", true, 0));
                hashMap.put(CacheEntity.KEY, new TableInfo.C1062a(CacheEntity.KEY, "TEXT", true, 1));
                TableInfo hVar = new TableInfo("SearchHistory", hashMap, new HashSet(0), new HashSet(0));
                TableInfo a = TableInfo.m35944a(cVar, "SearchHistory");
                if (hVar.equals(a)) {
                    HashMap hashMap2 = new HashMap(7);
                    hashMap2.put("id", new TableInfo.C1062a("id", "TEXT", true, 1));
                    hashMap2.put("userId", new TableInfo.C1062a("userId", "TEXT", false, 0));
                    hashMap2.put("msg", new TableInfo.C1062a("msg", "TEXT", false, 0));
                    hashMap2.put("type", new TableInfo.C1062a("type", "TEXT", false, 0));
                    hashMap2.put("status", new TableInfo.C1062a("status", "INTEGER", true, 0));
                    hashMap2.put("createdAt", new TableInfo.C1062a("createdAt", "INTEGER", true, 0));
                    hashMap2.put("isRead", new TableInfo.C1062a("isRead", "INTEGER", true, 0));
                    TableInfo hVar2 = new TableInfo("MessageModel", hashMap2, new HashSet(0), new HashSet(0));
                    TableInfo a2 = TableInfo.m35944a(cVar, "MessageModel");
                    if (hVar2.equals(a2)) {
                        HashMap hashMap3 = new HashMap(18);
                        hashMap3.put("id", new TableInfo.C1062a("id", "INTEGER", true, 1));
                        hashMap3.put("localCover", new TableInfo.C1062a("localCover", "TEXT", false, 0));
                        hashMap3.put("localVideo", new TableInfo.C1062a("localVideo", "TEXT", false, 0));
                        hashMap3.put("remoteCover", new TableInfo.C1062a("remoteCover", "TEXT", false, 0));
                        hashMap3.put("remoteVideoPath", new TableInfo.C1062a("remoteVideoPath", "TEXT", false, 0));
                        hashMap3.put("remoteVideoName", new TableInfo.C1062a("remoteVideoName", "TEXT", false, 0));
                        hashMap3.put(NotificationCompat.f4168al, new TableInfo.C1062a(NotificationCompat.f4168al, "INTEGER", true, 0));
                        hashMap3.put("coverProgress", new TableInfo.C1062a("coverProgress", "INTEGER", true, 0));
                        hashMap3.put("videoProgress", new TableInfo.C1062a("videoProgress", "INTEGER", true, 0));
                        hashMap3.put("coverSize", new TableInfo.C1062a("coverSize", "INTEGER", true, 0));
                        hashMap3.put("videoSize", new TableInfo.C1062a("videoSize", "INTEGER", true, 0));
                        hashMap3.put(FirebaseAnalytics.C4375b.f24926N, new TableInfo.C1062a(FirebaseAnalytics.C4375b.f24926N, "TEXT", false, 0));
                        hashMap3.put("type", new TableInfo.C1062a("type", "TEXT", false, 0));
                        hashMap3.put("duration", new TableInfo.C1062a("duration", "INTEGER", true, 0));
                        hashMap3.put("workId", new TableInfo.C1062a("workId", "TEXT", false, 0));
                        hashMap3.put("status", new TableInfo.C1062a("status", "INTEGER", true, 0));
                        hashMap3.put("topic_id", new TableInfo.C1062a("topic_id", "TEXT", false, 0));
                        hashMap3.put("coins", new TableInfo.C1062a("coins", "INTEGER", true, 0));
                        TableInfo hVar3 = new TableInfo("PostWork", hashMap3, new HashSet(0), new HashSet(0));
                        TableInfo a3 = TableInfo.m35944a(cVar, "PostWork");
                        if (!hVar3.equals(a3)) {
                            throw new IllegalStateException("Migration didn't properly handle PostWork(com.niming.weipa.model.PostWork).\n Expected:\n" + hVar3 + "\n Found:\n" + a3);
                        }
                        return;
                    }
                    throw new IllegalStateException("Migration didn't properly handle MessageModel(com.niming.weipa.model.MessageModel).\n Expected:\n" + hVar2 + "\n Found:\n" + a2);
                }
                throw new IllegalStateException("Migration didn't properly handle SearchHistory(com.niming.weipa.model.SearchHistory).\n Expected:\n" + hVar + "\n Found:\n" + a);
            }
        }, "f7007df1cb66080f863194ab6d9f8595", "0d4b0ebcf96c5fc219667e2381d5aa4c")).m37245a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, "SearchHistory", "MessageModel", "PostWork");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo35860b();
        try {
            super.beginTransaction();
            b.mo37264c("DELETE FROM `SearchHistory`");
            b.mo37264c("DELETE FROM `MessageModel`");
            b.mo37264c("DELETE FROM `PostWork`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            b.mo37269b("PRAGMA wal_checkpoint(FULL)").close();
            if (!b.mo37262e()) {
                b.mo37264c("VACUUM");
            }
        }
    }

    @Override // com.niming.weipa.p297db.AppDataBase
    public HistorySearchDao historySearchDao() {
        HistorySearchDao historySearchDao;
        if (this._historySearchDao != null) {
            return this._historySearchDao;
        }
        synchronized (this) {
            if (this._historySearchDao == null) {
                this._historySearchDao = new HistorySearchDao_Impl(this);
            }
            historySearchDao = this._historySearchDao;
        }
        return historySearchDao;
    }

    @Override // com.niming.weipa.p297db.AppDataBase
    public MessageDao messageDao() {
        MessageDao messageDao;
        if (this._messageDao != null) {
            return this._messageDao;
        }
        synchronized (this) {
            if (this._messageDao == null) {
                this._messageDao = new MessageDao_Impl(this);
            }
            messageDao = this._messageDao;
        }
        return messageDao;
    }

    @Override // com.niming.weipa.p297db.AppDataBase
    public PostWorkDao postWorkDao() {
        PostWorkDao postWorkDao;
        if (this._postWorkDao != null) {
            return this._postWorkDao;
        }
        synchronized (this) {
            if (this._postWorkDao == null) {
                this._postWorkDao = new PostWorkDao_Impl(this);
            }
            postWorkDao = this._postWorkDao;
        }
        return postWorkDao;
    }
}
