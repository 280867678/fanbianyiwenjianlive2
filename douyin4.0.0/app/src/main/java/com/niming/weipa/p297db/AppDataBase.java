package com.niming.weipa.p297db;

import androidx.annotation.NonNull;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.p057a.Migration;
import com.niming.weipa.App;
import com.niming.weipa.model.MessageModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.SearchHistory;

@Database(entities = {SearchHistory.class, MessageModel.class, PostWork.class}, version = 4)
/* renamed from: com.niming.weipa.db.AppDataBase */
/* loaded from: classes2.dex */
public abstract class AppDataBase extends RoomDatabase {
    static final Migration MIGRATION_1_2 = new Migration(1, 2) { // from class: com.niming.weipa.db.AppDataBase.1
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c("CREATE TABLE IF NOT EXISTS `PostWork` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `localCover` TEXT, `localVideo` TEXT, `remoteCover` TEXT, `remoteVideoPath` TEXT, `remoteVideoName` TEXT, `progress` INTEGER NOT NULL, `coverProgress` INTEGER NOT NULL, `videoProgress` INTEGER NOT NULL, `coverSize` INTEGER NOT NULL, `videoSize` INTEGER NOT NULL, `content` TEXT, `type` TEXT, `duration` INTEGER NOT NULL, `workId` TEXT, `status` INTEGER NOT NULL)");
        }
    };
    static final Migration MIGRATION_2_3 = new Migration(2, 3) { // from class: com.niming.weipa.db.AppDataBase.2
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            try {
                cVar.mo37264c("ALTER TABLE `PostWork` ADD COLUMN `topic_id` TEXT ");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    static final Migration MIGRATION_2_4 = new Migration(2, 4) { // from class: com.niming.weipa.db.AppDataBase.3
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            try {
                cVar.mo37264c("ALTER TABLE `PostWork` ADD COLUMN `topic_id` TEXT ");
                cVar.mo37264c("ALTER TABLE `PostWork` ADD COLUMN `coins` INTEGER NOT NULL DEFAULT 0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    static final Migration MIGRATION_3_4 = new Migration(3, 4) { // from class: com.niming.weipa.db.AppDataBase.4
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            try {
                cVar.mo37264c("ALTER TABLE `PostWork` ADD COLUMN `coins` INTEGER NOT NULL DEFAULT 0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private static AppDataBase sInstance;

    public abstract HistorySearchDao historySearchDao();

    public abstract MessageDao messageDao();

    public abstract PostWorkDao postWorkDao();

    public static synchronized AppDataBase getInstance() {
        AppDataBase appDataBase;
        synchronized (AppDataBase.class) {
            if (sInstance == null) {
                sInstance = (AppDataBase) Room.m35896a(App.m12094a(), AppDataBase.class, "app_dy_db").m35988a(MIGRATION_2_4, MIGRATION_3_4).m35996a().m35983e();
            }
            appDataBase = sInstance;
        }
        return appDataBase;
    }
}
