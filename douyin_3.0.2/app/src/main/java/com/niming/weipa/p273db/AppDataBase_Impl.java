package com.niming.weipa.p273db;

import androidx.core.app.NotificationCompat;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p057c.TableInfo;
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
        return aVar.f6824a.mo33561a(SupportSQLiteOpenHelper.C0646b.m33565a(aVar.f6825b).m33562a(aVar.f6826c).m33563a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC0927a(4) { // from class: com.niming.weipa.db.AppDataBase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `SearchHistory` (`lastTime` INTEGER NOT NULL, `key` TEXT NOT NULL, PRIMARY KEY(`key`))");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `MessageModel` (`id` TEXT NOT NULL, `userId` TEXT, `msg` TEXT, `type` TEXT, `status` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `PostWork` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `localCover` TEXT, `localVideo` TEXT, `remoteCover` TEXT, `remoteVideoPath` TEXT, `remoteVideoName` TEXT, `progress` INTEGER NOT NULL, `coverProgress` INTEGER NOT NULL, `videoProgress` INTEGER NOT NULL, `coverSize` INTEGER NOT NULL, `videoSize` INTEGER NOT NULL, `content` TEXT, `type` TEXT, `duration` INTEGER NOT NULL, `workId` TEXT, `status` INTEGER NOT NULL, `topic_id` TEXT, `coins` INTEGER NOT NULL)");
                cVar.mo33588c(RoomMasterTable.f6905d);
                cVar.mo33588c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"f7007df1cb66080f863194ab6d9f8595\")");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("DROP TABLE IF EXISTS `SearchHistory`");
                cVar.mo33588c("DROP TABLE IF EXISTS `MessageModel`");
                cVar.mo33588c("DROP TABLE IF EXISTS `PostWork`");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (AppDataBase_Impl.this.mCallbacks != null) {
                    int size = AppDataBase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) AppDataBase_Impl.this.mCallbacks.get(i)).m31942a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void onOpen(SupportSQLiteDatabase cVar) {
                AppDataBase_Impl.this.mDatabase = cVar;
                AppDataBase_Impl.this.internalInitInvalidationTracker(cVar);
                if (AppDataBase_Impl.this.mCallbacks != null) {
                    int size = AppDataBase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) AppDataBase_Impl.this.mCallbacks.get(i)).mo30878b(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void validateMigration(SupportSQLiteDatabase cVar) {
                HashMap hashMap = new HashMap(2);
                hashMap.put("lastTime", new TableInfo.C0918a("lastTime", "INTEGER", true, 0));
                hashMap.put(CacheEntity.KEY, new TableInfo.C0918a(CacheEntity.KEY, "TEXT", true, 1));
                TableInfo bVar = new TableInfo("SearchHistory", hashMap, new HashSet(0), new HashSet(0));
                TableInfo a = TableInfo.m31925a(cVar, "SearchHistory");
                if (bVar.equals(a)) {
                    HashMap hashMap2 = new HashMap(7);
                    hashMap2.put("id", new TableInfo.C0918a("id", "TEXT", true, 1));
                    hashMap2.put("userId", new TableInfo.C0918a("userId", "TEXT", false, 0));
                    hashMap2.put("msg", new TableInfo.C0918a("msg", "TEXT", false, 0));
                    hashMap2.put("type", new TableInfo.C0918a("type", "TEXT", false, 0));
                    hashMap2.put("status", new TableInfo.C0918a("status", "INTEGER", true, 0));
                    hashMap2.put("createdAt", new TableInfo.C0918a("createdAt", "INTEGER", true, 0));
                    hashMap2.put("isRead", new TableInfo.C0918a("isRead", "INTEGER", true, 0));
                    TableInfo bVar2 = new TableInfo("MessageModel", hashMap2, new HashSet(0), new HashSet(0));
                    TableInfo a2 = TableInfo.m31925a(cVar, "MessageModel");
                    if (bVar2.equals(a2)) {
                        HashMap hashMap3 = new HashMap(18);
                        hashMap3.put("id", new TableInfo.C0918a("id", "INTEGER", true, 1));
                        hashMap3.put("localCover", new TableInfo.C0918a("localCover", "TEXT", false, 0));
                        hashMap3.put("localVideo", new TableInfo.C0918a("localVideo", "TEXT", false, 0));
                        hashMap3.put("remoteCover", new TableInfo.C0918a("remoteCover", "TEXT", false, 0));
                        hashMap3.put("remoteVideoPath", new TableInfo.C0918a("remoteVideoPath", "TEXT", false, 0));
                        hashMap3.put("remoteVideoName", new TableInfo.C0918a("remoteVideoName", "TEXT", false, 0));
                        hashMap3.put(NotificationCompat.f2837aj, new TableInfo.C0918a(NotificationCompat.f2837aj, "INTEGER", true, 0));
                        hashMap3.put("coverProgress", new TableInfo.C0918a("coverProgress", "INTEGER", true, 0));
                        hashMap3.put("videoProgress", new TableInfo.C0918a("videoProgress", "INTEGER", true, 0));
                        hashMap3.put("coverSize", new TableInfo.C0918a("coverSize", "INTEGER", true, 0));
                        hashMap3.put("videoSize", new TableInfo.C0918a("videoSize", "INTEGER", true, 0));
                        hashMap3.put(FirebaseAnalytics.C4012b.f22900N, new TableInfo.C0918a(FirebaseAnalytics.C4012b.f22900N, "TEXT", false, 0));
                        hashMap3.put("type", new TableInfo.C0918a("type", "TEXT", false, 0));
                        hashMap3.put("duration", new TableInfo.C0918a("duration", "INTEGER", true, 0));
                        hashMap3.put("workId", new TableInfo.C0918a("workId", "TEXT", false, 0));
                        hashMap3.put("status", new TableInfo.C0918a("status", "INTEGER", true, 0));
                        hashMap3.put("topic_id", new TableInfo.C0918a("topic_id", "TEXT", false, 0));
                        hashMap3.put("coins", new TableInfo.C0918a("coins", "INTEGER", true, 0));
                        TableInfo bVar3 = new TableInfo("PostWork", hashMap3, new HashSet(0), new HashSet(0));
                        TableInfo a3 = TableInfo.m31925a(cVar, "PostWork");
                        if (!bVar3.equals(a3)) {
                            throw new IllegalStateException("Migration didn't properly handle PostWork(com.niming.weipa.model.PostWork).\n Expected:\n" + bVar3 + "\n Found:\n" + a3);
                        }
                        return;
                    }
                    throw new IllegalStateException("Migration didn't properly handle MessageModel(com.niming.weipa.model.MessageModel).\n Expected:\n" + bVar2 + "\n Found:\n" + a2);
                }
                throw new IllegalStateException("Migration didn't properly handle SearchHistory(com.niming.weipa.model.SearchHistory).\n Expected:\n" + bVar + "\n Found:\n" + a);
            }
        }, "f7007df1cb66080f863194ab6d9f8595", "0d4b0ebcf96c5fc219667e2381d5aa4c")).m33564a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, "SearchHistory", "MessageModel", "PostWork");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo33570b();
        try {
            super.beginTransaction();
            b.mo33588c("DELETE FROM `SearchHistory`");
            b.mo33588c("DELETE FROM `MessageModel`");
            b.mo33588c("DELETE FROM `PostWork`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            b.mo33593b("PRAGMA wal_checkpoint(FULL)").close();
            if (!b.mo33586e()) {
                b.mo33588c("VACUUM");
            }
        }
    }

    @Override // com.niming.weipa.p273db.AppDataBase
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

    @Override // com.niming.weipa.p273db.AppDataBase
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

    @Override // com.niming.weipa.p273db.AppDataBase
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
