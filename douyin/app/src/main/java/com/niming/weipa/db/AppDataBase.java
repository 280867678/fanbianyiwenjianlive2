package com.niming.weipa.db;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.a2.c;
import androidx.room.q1;
import com.niming.framework.base_app.BaseApplication;
import com.niming.weipa.model.MessageModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.SearchHistory;

@Database(entities = {SearchHistory.class, MessageModel.class, PostWork.class}, version = 4)
/* loaded from: classes2.dex */
public abstract class AppDataBase extends RoomDatabase {
    static final c MIGRATION_1_2 = new c(1, 2) { // from class: com.niming.weipa.db.AppDataBase.1
        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b("CREATE TABLE IF NOT EXISTS `PostWork` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `localCover` TEXT, `localVideo` TEXT, `remoteCover` TEXT, `remoteVideoPath` TEXT, `remoteVideoName` TEXT, `progress` INTEGER NOT NULL, `coverProgress` INTEGER NOT NULL, `videoProgress` INTEGER NOT NULL, `coverSize` INTEGER NOT NULL, `videoSize` INTEGER NOT NULL, `content` TEXT, `type` TEXT, `duration` INTEGER NOT NULL, `workId` TEXT, `status` INTEGER NOT NULL)");
        }
    };
    static final c MIGRATION_2_3 = new c(2, 3) { // from class: com.niming.weipa.db.AppDataBase.2
        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            try {
                cVar.b("ALTER TABLE `PostWork` ADD COLUMN `topic_id` TEXT ");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    static final c MIGRATION_2_4 = new c(2, 4) { // from class: com.niming.weipa.db.AppDataBase.3
        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            try {
                cVar.b("ALTER TABLE `PostWork` ADD COLUMN `topic_id` TEXT ");
                cVar.b("ALTER TABLE `PostWork` ADD COLUMN `coins` INTEGER NOT NULL DEFAULT 0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    static final c MIGRATION_3_4 = new c(3, 4) { // from class: com.niming.weipa.db.AppDataBase.4
        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            try {
                cVar.b("ALTER TABLE `PostWork` ADD COLUMN `coins` INTEGER NOT NULL DEFAULT 0");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private static AppDataBase sInstance;

    public static synchronized AppDataBase getInstance() {
        AppDataBase appDataBase;
        synchronized (AppDataBase.class) {
            if (sInstance == null) {
                sInstance = (AppDataBase) q1.a(BaseApplication.a(), AppDataBase.class, "app_dy_db").a(MIGRATION_2_4, MIGRATION_3_4).a().b();
            }
            appDataBase = sInstance;
        }
        return appDataBase;
    }

    public abstract HistorySearchDao historySearchDao();

    public abstract MessageDao messageDao();

    public abstract PostWorkDao postWorkDao();
}
