package com.niming.weipa.p273db;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import com.niming.weipa.model.MessageModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.db.MessageDao_Impl */
/* loaded from: classes2.dex */
public final class MessageDao_Impl implements MessageDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter __insertionAdapterOfMessageModel;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

    public MessageDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfMessageModel = new EntityInsertionAdapter<MessageModel>(roomDatabase) { // from class: com.niming.weipa.db.MessageDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `MessageModel`(`id`,`userId`,`msg`,`type`,`status`,`createdAt`,`isRead`) VALUES (?,?,?,?,?,?,?)";
            }

            public void bind(SupportSQLiteStatement hVar, MessageModel messageModel) {
                if (messageModel.getId() == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, messageModel.getId());
                }
                if (messageModel.getUserId() == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, messageModel.getUserId());
                }
                if (messageModel.getMsg() == null) {
                    hVar.mo31877a(3);
                } else {
                    hVar.mo31874a(3, messageModel.getMsg());
                }
                if (messageModel.getType() == null) {
                    hVar.mo31877a(4);
                } else {
                    hVar.mo31874a(4, messageModel.getType());
                }
                hVar.mo31875a(5, messageModel.getStatus());
                hVar.mo31875a(6, messageModel.getCreatedAt());
                hVar.mo31875a(7, messageModel.isRead() ? 1L : 0L);
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.MessageDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from MessageModel where `id`=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.MessageDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from MessageModel";
            }
        };
    }

    @Override // com.niming.weipa.p273db.MessageDao
    public void save(MessageModel messageModel) {
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMessageModel.insert((EntityInsertionAdapter) messageModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.niming.weipa.p273db.MessageDao
    public void delete(String str) {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        this.__db.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            acquire.mo33547b();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(acquire);
        }
    }

    @Override // com.niming.weipa.p273db.MessageDao
    public void deleteAll() {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            acquire.mo33547b();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(acquire);
        }
    }

    @Override // com.niming.weipa.p273db.MessageDao
    public MessageModel get(String str) {
        MessageModel messageModel;
        boolean z = true;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("select * from MessageModel where `id`=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("userId");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("msg");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("type");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("status");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("createdAt");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("isRead");
            if (query.moveToFirst()) {
                messageModel = new MessageModel();
                messageModel.setId(query.getString(columnIndexOrThrow));
                messageModel.setUserId(query.getString(columnIndexOrThrow2));
                messageModel.setMsg(query.getString(columnIndexOrThrow3));
                messageModel.setType(query.getString(columnIndexOrThrow4));
                messageModel.setStatus(query.getInt(columnIndexOrThrow5));
                messageModel.setCreatedAt(query.getLong(columnIndexOrThrow6));
                if (query.getInt(columnIndexOrThrow7) == 0) {
                    z = false;
                }
                messageModel.setRead(z);
            } else {
                messageModel = null;
            }
            return messageModel;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // com.niming.weipa.p273db.MessageDao
    public List<MessageModel> getAll() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("select * from MessageModel order by createdAt desc", 0);
        Cursor query = this.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("userId");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("msg");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("type");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("status");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("createdAt");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("isRead");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                MessageModel messageModel = new MessageModel();
                messageModel.setId(query.getString(columnIndexOrThrow));
                messageModel.setUserId(query.getString(columnIndexOrThrow2));
                messageModel.setMsg(query.getString(columnIndexOrThrow3));
                messageModel.setType(query.getString(columnIndexOrThrow4));
                messageModel.setStatus(query.getInt(columnIndexOrThrow5));
                messageModel.setCreatedAt(query.getLong(columnIndexOrThrow6));
                messageModel.setRead(query.getInt(columnIndexOrThrow7) != 0);
                arrayList.add(messageModel);
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }
}
