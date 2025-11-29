package com.niming.weipa.p297db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.LiveData;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.weipa.model.PostWork;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.niming.weipa.db.PostWorkDao_Impl */
/* loaded from: classes2.dex */
public final class PostWorkDao_Impl implements PostWorkDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter __insertionAdapterOfPostWork;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkId;
    private final EntityDeletionOrUpdateAdapter __updateAdapterOfPostWork;

    public PostWorkDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfPostWork = new EntityInsertionAdapter<PostWork>(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `PostWork`(`id`,`localCover`,`localVideo`,`remoteCover`,`remoteVideoPath`,`remoteVideoName`,`progress`,`coverProgress`,`videoProgress`,`coverSize`,`videoSize`,`content`,`type`,`duration`,`workId`,`status`,`topic_id`,`coins`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            public void bind(SupportSQLiteStatement hVar, PostWork postWork) {
                hVar.mo35872a(1, postWork.getId());
                if (postWork.getLocalCover() == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, postWork.getLocalCover());
                }
                if (postWork.getLocalVideo() == null) {
                    hVar.mo35874a(3);
                } else {
                    hVar.mo35871a(3, postWork.getLocalVideo());
                }
                if (postWork.getRemoteCover() == null) {
                    hVar.mo35874a(4);
                } else {
                    hVar.mo35871a(4, postWork.getRemoteCover());
                }
                if (postWork.getRemoteVideoPath() == null) {
                    hVar.mo35874a(5);
                } else {
                    hVar.mo35871a(5, postWork.getRemoteVideoPath());
                }
                if (postWork.getRemoteVideoName() == null) {
                    hVar.mo35874a(6);
                } else {
                    hVar.mo35871a(6, postWork.getRemoteVideoName());
                }
                hVar.mo35872a(7, postWork.getProgress());
                hVar.mo35872a(8, postWork.getCoverProgress());
                hVar.mo35872a(9, postWork.getVideoProgress());
                hVar.mo35872a(10, postWork.getCoverSize());
                hVar.mo35872a(11, postWork.getVideoSize());
                if (postWork.getContent() == null) {
                    hVar.mo35874a(12);
                } else {
                    hVar.mo35871a(12, postWork.getContent());
                }
                if (postWork.getType() == null) {
                    hVar.mo35874a(13);
                } else {
                    hVar.mo35871a(13, postWork.getType());
                }
                hVar.mo35872a(14, postWork.getDuration());
                if (postWork.getWorkId() == null) {
                    hVar.mo35874a(15);
                } else {
                    hVar.mo35871a(15, postWork.getWorkId());
                }
                hVar.mo35872a(16, postWork.getStatus());
                if (postWork.getTopic_id() == null) {
                    hVar.mo35874a(17);
                } else {
                    hVar.mo35871a(17, postWork.getTopic_id());
                }
                hVar.mo35872a(18, postWork.getCoins());
            }
        };
        this.__updateAdapterOfPostWork = new EntityDeletionOrUpdateAdapter<PostWork>(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `PostWork` SET `id` = ?,`localCover` = ?,`localVideo` = ?,`remoteCover` = ?,`remoteVideoPath` = ?,`remoteVideoName` = ?,`progress` = ?,`coverProgress` = ?,`videoProgress` = ?,`coverSize` = ?,`videoSize` = ?,`content` = ?,`type` = ?,`duration` = ?,`workId` = ?,`status` = ?,`topic_id` = ?,`coins` = ? WHERE `id` = ?";
            }

            public void bind(SupportSQLiteStatement hVar, PostWork postWork) {
                hVar.mo35872a(1, postWork.getId());
                if (postWork.getLocalCover() == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, postWork.getLocalCover());
                }
                if (postWork.getLocalVideo() == null) {
                    hVar.mo35874a(3);
                } else {
                    hVar.mo35871a(3, postWork.getLocalVideo());
                }
                if (postWork.getRemoteCover() == null) {
                    hVar.mo35874a(4);
                } else {
                    hVar.mo35871a(4, postWork.getRemoteCover());
                }
                if (postWork.getRemoteVideoPath() == null) {
                    hVar.mo35874a(5);
                } else {
                    hVar.mo35871a(5, postWork.getRemoteVideoPath());
                }
                if (postWork.getRemoteVideoName() == null) {
                    hVar.mo35874a(6);
                } else {
                    hVar.mo35871a(6, postWork.getRemoteVideoName());
                }
                hVar.mo35872a(7, postWork.getProgress());
                hVar.mo35872a(8, postWork.getCoverProgress());
                hVar.mo35872a(9, postWork.getVideoProgress());
                hVar.mo35872a(10, postWork.getCoverSize());
                hVar.mo35872a(11, postWork.getVideoSize());
                if (postWork.getContent() == null) {
                    hVar.mo35874a(12);
                } else {
                    hVar.mo35871a(12, postWork.getContent());
                }
                if (postWork.getType() == null) {
                    hVar.mo35874a(13);
                } else {
                    hVar.mo35871a(13, postWork.getType());
                }
                hVar.mo35872a(14, postWork.getDuration());
                if (postWork.getWorkId() == null) {
                    hVar.mo35874a(15);
                } else {
                    hVar.mo35871a(15, postWork.getWorkId());
                }
                hVar.mo35872a(16, postWork.getStatus());
                if (postWork.getTopic_id() == null) {
                    hVar.mo35874a(17);
                } else {
                    hVar.mo35871a(17, postWork.getTopic_id());
                }
                hVar.mo35872a(18, postWork.getCoins());
                hVar.mo35872a(19, postWork.getId());
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from PostWork where `id`=?";
            }
        };
        this.__preparedStmtOfDeleteByWorkId = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from PostWork where `workId`=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.PostWorkDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from PostWork";
            }
        };
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public long save(PostWork postWork) {
        this.__db.beginTransaction();
        try {
            long insertAndReturnId = this.__insertionAdapterOfPostWork.insertAndReturnId(postWork);
            this.__db.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public void update(PostWork postWork) {
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfPostWork.handle(postWork);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public void delete(long j) {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        this.__db.beginTransaction();
        try {
            acquire.mo35872a(1, j);
            acquire.mo37228b();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(acquire);
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public void deleteByWorkId(String str) {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDeleteByWorkId.acquire();
        this.__db.beginTransaction();
        try {
            if (str == null) {
                acquire.mo35874a(1);
            } else {
                acquire.mo35871a(1, str);
            }
            acquire.mo37228b();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteByWorkId.release(acquire);
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public void deleteAll() {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            acquire.mo37228b();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(acquire);
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public PostWork get(String str) {
        PostWorkDao_Impl postWorkDao_Impl;
        RoomSQLiteQuery mVar;
        Throwable th;
        PostWork postWork;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from PostWork where `id`=?", 1);
        if (str == null) {
            a.mo35874a(1);
            postWorkDao_Impl = this;
        } else {
            a.mo35871a(1, str);
            postWorkDao_Impl = this;
        }
        Cursor query = postWorkDao_Impl.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("localCover");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("localVideo");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("remoteCover");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("remoteVideoPath");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("remoteVideoName");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow(NotificationCompat.f4168al);
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("coverProgress");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("videoProgress");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("coverSize");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("videoSize");
            int columnIndexOrThrow12 = query.getColumnIndexOrThrow(FirebaseAnalytics.C4375b.f24926N);
            int columnIndexOrThrow13 = query.getColumnIndexOrThrow("type");
            int columnIndexOrThrow14 = query.getColumnIndexOrThrow("duration");
            mVar = a;
            try {
                int columnIndexOrThrow15 = query.getColumnIndexOrThrow("workId");
                int columnIndexOrThrow16 = query.getColumnIndexOrThrow("status");
                int columnIndexOrThrow17 = query.getColumnIndexOrThrow("topic_id");
                int columnIndexOrThrow18 = query.getColumnIndexOrThrow("coins");
                if (query.moveToFirst()) {
                    postWork = new PostWork();
                    postWork.setId(query.getLong(columnIndexOrThrow));
                    postWork.setLocalCover(query.getString(columnIndexOrThrow2));
                    postWork.setLocalVideo(query.getString(columnIndexOrThrow3));
                    postWork.setRemoteCover(query.getString(columnIndexOrThrow4));
                    postWork.setRemoteVideoPath(query.getString(columnIndexOrThrow5));
                    postWork.setRemoteVideoName(query.getString(columnIndexOrThrow6));
                    postWork.setProgress(query.getInt(columnIndexOrThrow7));
                    postWork.setCoverProgress(query.getInt(columnIndexOrThrow8));
                    postWork.setVideoProgress(query.getInt(columnIndexOrThrow9));
                    postWork.setCoverSize(query.getLong(columnIndexOrThrow10));
                    postWork.setVideoSize(query.getLong(columnIndexOrThrow11));
                    postWork.setContent(query.getString(columnIndexOrThrow12));
                    postWork.setType(query.getString(columnIndexOrThrow13));
                    postWork.setDuration(query.getLong(columnIndexOrThrow14));
                    postWork.setWorkId(query.getString(columnIndexOrThrow15));
                    postWork.setStatus(query.getInt(columnIndexOrThrow16));
                    postWork.setTopic_id(query.getString(columnIndexOrThrow17));
                    postWork.setCoins(query.getInt(columnIndexOrThrow18));
                } else {
                    postWork = null;
                }
                query.close();
                mVar.m35883a();
                return postWork;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a;
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public PostWork getByWorkId(String str) {
        PostWorkDao_Impl postWorkDao_Impl;
        RoomSQLiteQuery mVar;
        Throwable th;
        PostWork postWork;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from PostWork where `workId`=?", 1);
        if (str == null) {
            a.mo35874a(1);
            postWorkDao_Impl = this;
        } else {
            a.mo35871a(1, str);
            postWorkDao_Impl = this;
        }
        Cursor query = postWorkDao_Impl.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("localCover");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("localVideo");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("remoteCover");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("remoteVideoPath");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("remoteVideoName");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow(NotificationCompat.f4168al);
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("coverProgress");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("videoProgress");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("coverSize");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("videoSize");
            int columnIndexOrThrow12 = query.getColumnIndexOrThrow(FirebaseAnalytics.C4375b.f24926N);
            int columnIndexOrThrow13 = query.getColumnIndexOrThrow("type");
            int columnIndexOrThrow14 = query.getColumnIndexOrThrow("duration");
            mVar = a;
            try {
                int columnIndexOrThrow15 = query.getColumnIndexOrThrow("workId");
                int columnIndexOrThrow16 = query.getColumnIndexOrThrow("status");
                int columnIndexOrThrow17 = query.getColumnIndexOrThrow("topic_id");
                int columnIndexOrThrow18 = query.getColumnIndexOrThrow("coins");
                if (query.moveToFirst()) {
                    postWork = new PostWork();
                    postWork.setId(query.getLong(columnIndexOrThrow));
                    postWork.setLocalCover(query.getString(columnIndexOrThrow2));
                    postWork.setLocalVideo(query.getString(columnIndexOrThrow3));
                    postWork.setRemoteCover(query.getString(columnIndexOrThrow4));
                    postWork.setRemoteVideoPath(query.getString(columnIndexOrThrow5));
                    postWork.setRemoteVideoName(query.getString(columnIndexOrThrow6));
                    postWork.setProgress(query.getInt(columnIndexOrThrow7));
                    postWork.setCoverProgress(query.getInt(columnIndexOrThrow8));
                    postWork.setVideoProgress(query.getInt(columnIndexOrThrow9));
                    postWork.setCoverSize(query.getLong(columnIndexOrThrow10));
                    postWork.setVideoSize(query.getLong(columnIndexOrThrow11));
                    postWork.setContent(query.getString(columnIndexOrThrow12));
                    postWork.setType(query.getString(columnIndexOrThrow13));
                    postWork.setDuration(query.getLong(columnIndexOrThrow14));
                    postWork.setWorkId(query.getString(columnIndexOrThrow15));
                    postWork.setStatus(query.getInt(columnIndexOrThrow16));
                    postWork.setTopic_id(query.getString(columnIndexOrThrow17));
                    postWork.setCoins(query.getInt(columnIndexOrThrow18));
                } else {
                    postWork = null;
                }
                query.close();
                mVar.m35883a();
                return postWork;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a;
        }
    }

    @Override // com.niming.weipa.p297db.PostWorkDao
    public LiveData<List<PostWork>> getAllByLiveData() {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from PostWork order by `id` desc", 0);
        return new ComputableLiveData<List<PostWork>>(this.__db.getQueryExecutor()) { // from class: com.niming.weipa.db.PostWorkDao_Impl.6
            private InvalidationTracker.AbstractC1072b _observer;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.lifecycle.ComputableLiveData
            public List<PostWork> compute() {
                if (this._observer == null) {
                    this._observer = new InvalidationTracker.AbstractC1072b("PostWork", new String[0]) { // from class: com.niming.weipa.db.PostWorkDao_Impl.6.1
                        @Override // androidx.room.InvalidationTracker.AbstractC1072b
                        public void onInvalidated(@NonNull Set<String> set) {
                            invalidate();
                        }
                    };
                    PostWorkDao_Impl.this.__db.getInvalidationTracker().m35913b(this._observer);
                }
                Cursor query = PostWorkDao_Impl.this.__db.query(a);
                try {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("localCover");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("localVideo");
                    int columnIndexOrThrow4 = query.getColumnIndexOrThrow("remoteCover");
                    int columnIndexOrThrow5 = query.getColumnIndexOrThrow("remoteVideoPath");
                    int columnIndexOrThrow6 = query.getColumnIndexOrThrow("remoteVideoName");
                    int columnIndexOrThrow7 = query.getColumnIndexOrThrow(NotificationCompat.f4168al);
                    int columnIndexOrThrow8 = query.getColumnIndexOrThrow("coverProgress");
                    int columnIndexOrThrow9 = query.getColumnIndexOrThrow("videoProgress");
                    int columnIndexOrThrow10 = query.getColumnIndexOrThrow("coverSize");
                    int columnIndexOrThrow11 = query.getColumnIndexOrThrow("videoSize");
                    int columnIndexOrThrow12 = query.getColumnIndexOrThrow(FirebaseAnalytics.C4375b.f24926N);
                    int columnIndexOrThrow13 = query.getColumnIndexOrThrow("type");
                    int columnIndexOrThrow14 = query.getColumnIndexOrThrow("duration");
                    int columnIndexOrThrow15 = query.getColumnIndexOrThrow("workId");
                    int columnIndexOrThrow16 = query.getColumnIndexOrThrow("status");
                    int columnIndexOrThrow17 = query.getColumnIndexOrThrow("topic_id");
                    int columnIndexOrThrow18 = query.getColumnIndexOrThrow("coins");
                    int i = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        PostWork postWork = new PostWork();
                        postWork.setId(query.getLong(columnIndexOrThrow));
                        postWork.setLocalCover(query.getString(columnIndexOrThrow2));
                        postWork.setLocalVideo(query.getString(columnIndexOrThrow3));
                        postWork.setRemoteCover(query.getString(columnIndexOrThrow4));
                        postWork.setRemoteVideoPath(query.getString(columnIndexOrThrow5));
                        postWork.setRemoteVideoName(query.getString(columnIndexOrThrow6));
                        postWork.setProgress(query.getInt(columnIndexOrThrow7));
                        postWork.setCoverProgress(query.getInt(columnIndexOrThrow8));
                        postWork.setVideoProgress(query.getInt(columnIndexOrThrow9));
                        postWork.setCoverSize(query.getLong(columnIndexOrThrow10));
                        postWork.setVideoSize(query.getLong(columnIndexOrThrow11));
                        postWork.setContent(query.getString(columnIndexOrThrow12));
                        postWork.setType(query.getString(columnIndexOrThrow13));
                        postWork.setDuration(query.getLong(i));
                        postWork.setWorkId(query.getString(columnIndexOrThrow15));
                        postWork.setStatus(query.getInt(columnIndexOrThrow16));
                        postWork.setTopic_id(query.getString(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        postWork.setCoins(query.getInt(columnIndexOrThrow18));
                        arrayList.add(postWork);
                        columnIndexOrThrow18 = columnIndexOrThrow18;
                        columnIndexOrThrow2 = columnIndexOrThrow2;
                        columnIndexOrThrow = columnIndexOrThrow;
                        i = i;
                        columnIndexOrThrow15 = columnIndexOrThrow15;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        columnIndexOrThrow3 = columnIndexOrThrow3;
                    }
                    return arrayList;
                } finally {
                    query.close();
                }
            }

            protected void finalize() {
                a.m35883a();
            }
        }.getLiveData();
    }
}
