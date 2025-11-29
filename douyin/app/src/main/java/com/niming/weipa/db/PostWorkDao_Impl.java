package com.niming.weipa.db;

import android.database.Cursor;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.c2.b;
import androidx.room.c2.c;
import androidx.room.d1;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import b.k.a.h;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.weipa.model.PostWork;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class PostWorkDao_Impl implements PostWorkDao {
    private final RoomDatabase __db;
    private final e1<PostWork> __insertionAdapterOfPostWork;
    private final y1 __preparedStmtOfDelete;
    private final y1 __preparedStmtOfDeleteAll;
    private final y1 __preparedStmtOfDeleteByWorkId;
    private final d1<PostWork> __updateAdapterOfPostWork;

    public PostWorkDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfPostWork = new e1<PostWork>(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.1
            @Override // androidx.room.y1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `PostWork` (`id`,`localCover`,`localVideo`,`remoteCover`,`remoteVideoPath`,`remoteVideoName`,`progress`,`coverProgress`,`videoProgress`,`coverSize`,`videoSize`,`content`,`type`,`duration`,`workId`,`status`,`topic_id`,`coins`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            public void bind(h hVar, PostWork postWork) {
                hVar.a(1, postWork.getId());
                if (postWork.getLocalCover() == null) {
                    hVar.d(2);
                } else {
                    hVar.a(2, postWork.getLocalCover());
                }
                if (postWork.getLocalVideo() == null) {
                    hVar.d(3);
                } else {
                    hVar.a(3, postWork.getLocalVideo());
                }
                if (postWork.getRemoteCover() == null) {
                    hVar.d(4);
                } else {
                    hVar.a(4, postWork.getRemoteCover());
                }
                if (postWork.getRemoteVideoPath() == null) {
                    hVar.d(5);
                } else {
                    hVar.a(5, postWork.getRemoteVideoPath());
                }
                if (postWork.getRemoteVideoName() == null) {
                    hVar.d(6);
                } else {
                    hVar.a(6, postWork.getRemoteVideoName());
                }
                hVar.a(7, postWork.getProgress());
                hVar.a(8, postWork.getCoverProgress());
                hVar.a(9, postWork.getVideoProgress());
                hVar.a(10, postWork.getCoverSize());
                hVar.a(11, postWork.getVideoSize());
                if (postWork.getContent() == null) {
                    hVar.d(12);
                } else {
                    hVar.a(12, postWork.getContent());
                }
                if (postWork.getType() == null) {
                    hVar.d(13);
                } else {
                    hVar.a(13, postWork.getType());
                }
                hVar.a(14, postWork.getDuration());
                if (postWork.getWorkId() == null) {
                    hVar.d(15);
                } else {
                    hVar.a(15, postWork.getWorkId());
                }
                hVar.a(16, postWork.getStatus());
                if (postWork.getTopic_id() == null) {
                    hVar.d(17);
                } else {
                    hVar.a(17, postWork.getTopic_id());
                }
                hVar.a(18, postWork.getCoins());
            }
        };
        this.__updateAdapterOfPostWork = new d1<PostWork>(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.2
            @Override // androidx.room.d1, androidx.room.y1
            public String createQuery() {
                return "UPDATE OR ABORT `PostWork` SET `id` = ?,`localCover` = ?,`localVideo` = ?,`remoteCover` = ?,`remoteVideoPath` = ?,`remoteVideoName` = ?,`progress` = ?,`coverProgress` = ?,`videoProgress` = ?,`coverSize` = ?,`videoSize` = ?,`content` = ?,`type` = ?,`duration` = ?,`workId` = ?,`status` = ?,`topic_id` = ?,`coins` = ? WHERE `id` = ?";
            }

            public void bind(h hVar, PostWork postWork) {
                hVar.a(1, postWork.getId());
                if (postWork.getLocalCover() == null) {
                    hVar.d(2);
                } else {
                    hVar.a(2, postWork.getLocalCover());
                }
                if (postWork.getLocalVideo() == null) {
                    hVar.d(3);
                } else {
                    hVar.a(3, postWork.getLocalVideo());
                }
                if (postWork.getRemoteCover() == null) {
                    hVar.d(4);
                } else {
                    hVar.a(4, postWork.getRemoteCover());
                }
                if (postWork.getRemoteVideoPath() == null) {
                    hVar.d(5);
                } else {
                    hVar.a(5, postWork.getRemoteVideoPath());
                }
                if (postWork.getRemoteVideoName() == null) {
                    hVar.d(6);
                } else {
                    hVar.a(6, postWork.getRemoteVideoName());
                }
                hVar.a(7, postWork.getProgress());
                hVar.a(8, postWork.getCoverProgress());
                hVar.a(9, postWork.getVideoProgress());
                hVar.a(10, postWork.getCoverSize());
                hVar.a(11, postWork.getVideoSize());
                if (postWork.getContent() == null) {
                    hVar.d(12);
                } else {
                    hVar.a(12, postWork.getContent());
                }
                if (postWork.getType() == null) {
                    hVar.d(13);
                } else {
                    hVar.a(13, postWork.getType());
                }
                hVar.a(14, postWork.getDuration());
                if (postWork.getWorkId() == null) {
                    hVar.d(15);
                } else {
                    hVar.a(15, postWork.getWorkId());
                }
                hVar.a(16, postWork.getStatus());
                if (postWork.getTopic_id() == null) {
                    hVar.d(17);
                } else {
                    hVar.a(17, postWork.getTopic_id());
                }
                hVar.a(18, postWork.getCoins());
                hVar.a(19, postWork.getId());
            }
        };
        this.__preparedStmtOfDelete = new y1(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.3
            @Override // androidx.room.y1
            public String createQuery() {
                return "delete from PostWork where `id`=?";
            }
        };
        this.__preparedStmtOfDeleteByWorkId = new y1(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.4
            @Override // androidx.room.y1
            public String createQuery() {
                return "delete from PostWork where `workId`=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new y1(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.5
            @Override // androidx.room.y1
            public String createQuery() {
                return "delete from PostWork";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public void delete(long j) {
        this.__db.assertNotSuspendingTransaction();
        h acquire = this.__preparedStmtOfDelete.acquire();
        acquire.a(1, j);
        this.__db.beginTransaction();
        try {
            acquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(acquire);
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        h acquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            acquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(acquire);
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public void deleteByWorkId(String str) {
        this.__db.assertNotSuspendingTransaction();
        h acquire = this.__preparedStmtOfDeleteByWorkId.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.__db.beginTransaction();
        try {
            acquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteByWorkId.release(acquire);
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public PostWork get(String str) {
        t1 t1Var;
        Throwable th;
        PostWork postWork;
        t1 b2 = t1.b("select * from PostWork where `id`=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.__db, b2, false, null);
        try {
            int c2 = b.c(a2, "id");
            int c3 = b.c(a2, "localCover");
            int c4 = b.c(a2, "localVideo");
            int c5 = b.c(a2, "remoteCover");
            int c6 = b.c(a2, "remoteVideoPath");
            int c7 = b.c(a2, "remoteVideoName");
            int c8 = b.c(a2, NotificationCompat.l0);
            int c9 = b.c(a2, "coverProgress");
            int c10 = b.c(a2, "videoProgress");
            int c11 = b.c(a2, "coverSize");
            int c12 = b.c(a2, "videoSize");
            int c13 = b.c(a2, FirebaseAnalytics.b.N);
            int c14 = b.c(a2, "type");
            int c15 = b.c(a2, "duration");
            t1Var = b2;
            try {
                int c16 = b.c(a2, "workId");
                int c17 = b.c(a2, "status");
                int c18 = b.c(a2, "topic_id");
                int c19 = b.c(a2, "coins");
                if (a2.moveToFirst()) {
                    postWork = new PostWork();
                    postWork.setId(a2.getLong(c2));
                    postWork.setLocalCover(a2.isNull(c3) ? null : a2.getString(c3));
                    postWork.setLocalVideo(a2.isNull(c4) ? null : a2.getString(c4));
                    postWork.setRemoteCover(a2.isNull(c5) ? null : a2.getString(c5));
                    postWork.setRemoteVideoPath(a2.isNull(c6) ? null : a2.getString(c6));
                    postWork.setRemoteVideoName(a2.isNull(c7) ? null : a2.getString(c7));
                    postWork.setProgress(a2.getInt(c8));
                    postWork.setCoverProgress(a2.getInt(c9));
                    postWork.setVideoProgress(a2.getInt(c10));
                    postWork.setCoverSize(a2.getLong(c11));
                    postWork.setVideoSize(a2.getLong(c12));
                    postWork.setContent(a2.isNull(c13) ? null : a2.getString(c13));
                    postWork.setType(a2.isNull(c14) ? null : a2.getString(c14));
                    postWork.setDuration(a2.getLong(c15));
                    postWork.setWorkId(a2.isNull(c16) ? null : a2.getString(c16));
                    postWork.setStatus(a2.getInt(c17));
                    postWork.setTopic_id(a2.isNull(c18) ? null : a2.getString(c18));
                    postWork.setCoins(a2.getInt(c19));
                } else {
                    postWork = null;
                }
                a2.close();
                t1Var.d();
                return postWork;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public LiveData<List<PostWork>> getAllByLiveData() {
        final t1 b2 = t1.b("select * from PostWork order by `id` desc", 0);
        return this.__db.getInvalidationTracker().a(new String[]{"PostWork"}, false, (Callable) new Callable<List<PostWork>>() { // from class: com.niming.weipa.db.PostWorkDao_Impl.6
            protected void finalize() {
                b2.d();
            }

            @Override // java.util.concurrent.Callable
            public List<PostWork> call() throws Exception {
                String str;
                String str2;
                Cursor a2 = c.a(PostWorkDao_Impl.this.__db, b2, false, null);
                try {
                    int c2 = b.c(a2, "id");
                    int c3 = b.c(a2, "localCover");
                    int c4 = b.c(a2, "localVideo");
                    int c5 = b.c(a2, "remoteCover");
                    int c6 = b.c(a2, "remoteVideoPath");
                    int c7 = b.c(a2, "remoteVideoName");
                    int c8 = b.c(a2, NotificationCompat.l0);
                    int c9 = b.c(a2, "coverProgress");
                    int c10 = b.c(a2, "videoProgress");
                    int c11 = b.c(a2, "coverSize");
                    int c12 = b.c(a2, "videoSize");
                    int c13 = b.c(a2, FirebaseAnalytics.b.N);
                    int c14 = b.c(a2, "type");
                    int c15 = b.c(a2, "duration");
                    int c16 = b.c(a2, "workId");
                    int c17 = b.c(a2, "status");
                    int c18 = b.c(a2, "topic_id");
                    int c19 = b.c(a2, "coins");
                    int i = c15;
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        PostWork postWork = new PostWork();
                        postWork.setId(a2.getLong(c2));
                        postWork.setLocalCover(a2.isNull(c3) ? null : a2.getString(c3));
                        postWork.setLocalVideo(a2.isNull(c4) ? null : a2.getString(c4));
                        postWork.setRemoteCover(a2.isNull(c5) ? null : a2.getString(c5));
                        postWork.setRemoteVideoPath(a2.isNull(c6) ? null : a2.getString(c6));
                        postWork.setRemoteVideoName(a2.isNull(c7) ? null : a2.getString(c7));
                        postWork.setProgress(a2.getInt(c8));
                        postWork.setCoverProgress(a2.getInt(c9));
                        postWork.setVideoProgress(a2.getInt(c10));
                        postWork.setCoverSize(a2.getLong(c11));
                        postWork.setVideoSize(a2.getLong(c12));
                        postWork.setContent(a2.isNull(c13) ? null : a2.getString(c13));
                        if (a2.isNull(c14)) {
                            c2 = c2;
                            str = null;
                        } else {
                            c2 = c2;
                            str = a2.getString(c14);
                        }
                        postWork.setType(str);
                        postWork.setDuration(a2.getLong(i));
                        postWork.setWorkId(a2.isNull(c16) ? null : a2.getString(c16));
                        postWork.setStatus(a2.getInt(c17));
                        if (a2.isNull(c18)) {
                            c18 = c18;
                            str2 = null;
                        } else {
                            String string = a2.getString(c18);
                            c18 = c18;
                            str2 = string;
                        }
                        postWork.setTopic_id(str2);
                        postWork.setCoins(a2.getInt(c19));
                        arrayList.add(postWork);
                        c19 = c19;
                        c3 = c3;
                        i = i;
                        c16 = c16;
                        c17 = c17;
                        c4 = c4;
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public PostWork getByWorkId(String str) {
        t1 t1Var;
        Throwable th;
        PostWork postWork;
        t1 b2 = t1.b("select * from PostWork where `workId`=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.__db, b2, false, null);
        try {
            int c2 = b.c(a2, "id");
            int c3 = b.c(a2, "localCover");
            int c4 = b.c(a2, "localVideo");
            int c5 = b.c(a2, "remoteCover");
            int c6 = b.c(a2, "remoteVideoPath");
            int c7 = b.c(a2, "remoteVideoName");
            int c8 = b.c(a2, NotificationCompat.l0);
            int c9 = b.c(a2, "coverProgress");
            int c10 = b.c(a2, "videoProgress");
            int c11 = b.c(a2, "coverSize");
            int c12 = b.c(a2, "videoSize");
            int c13 = b.c(a2, FirebaseAnalytics.b.N);
            int c14 = b.c(a2, "type");
            int c15 = b.c(a2, "duration");
            t1Var = b2;
            try {
                int c16 = b.c(a2, "workId");
                int c17 = b.c(a2, "status");
                int c18 = b.c(a2, "topic_id");
                int c19 = b.c(a2, "coins");
                if (a2.moveToFirst()) {
                    postWork = new PostWork();
                    postWork.setId(a2.getLong(c2));
                    postWork.setLocalCover(a2.isNull(c3) ? null : a2.getString(c3));
                    postWork.setLocalVideo(a2.isNull(c4) ? null : a2.getString(c4));
                    postWork.setRemoteCover(a2.isNull(c5) ? null : a2.getString(c5));
                    postWork.setRemoteVideoPath(a2.isNull(c6) ? null : a2.getString(c6));
                    postWork.setRemoteVideoName(a2.isNull(c7) ? null : a2.getString(c7));
                    postWork.setProgress(a2.getInt(c8));
                    postWork.setCoverProgress(a2.getInt(c9));
                    postWork.setVideoProgress(a2.getInt(c10));
                    postWork.setCoverSize(a2.getLong(c11));
                    postWork.setVideoSize(a2.getLong(c12));
                    postWork.setContent(a2.isNull(c13) ? null : a2.getString(c13));
                    postWork.setType(a2.isNull(c14) ? null : a2.getString(c14));
                    postWork.setDuration(a2.getLong(c15));
                    postWork.setWorkId(a2.isNull(c16) ? null : a2.getString(c16));
                    postWork.setStatus(a2.getInt(c17));
                    postWork.setTopic_id(a2.isNull(c18) ? null : a2.getString(c18));
                    postWork.setCoins(a2.getInt(c19));
                } else {
                    postWork = null;
                }
                a2.close();
                t1Var.d();
                return postWork;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public long save(PostWork postWork) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long insertAndReturnId = this.__insertionAdapterOfPostWork.insertAndReturnId(postWork);
            this.__db.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.niming.weipa.db.PostWorkDao
    public void update(PostWork postWork) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfPostWork.handle(postWork);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
