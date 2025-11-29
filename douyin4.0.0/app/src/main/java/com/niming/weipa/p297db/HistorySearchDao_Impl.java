package com.niming.weipa.p297db;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.model.SearchHistory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.db.HistorySearchDao_Impl */
/* loaded from: classes2.dex */
public final class HistorySearchDao_Impl implements HistorySearchDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter __insertionAdapterOfSearchHistory;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

    public HistorySearchDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfSearchHistory = new EntityInsertionAdapter<SearchHistory>(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SearchHistory`(`lastTime`,`key`) VALUES (?,?)";
            }

            public void bind(SupportSQLiteStatement hVar, SearchHistory searchHistory) {
                hVar.mo35872a(1, searchHistory.getLastTime());
                if (searchHistory.getKey() == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, searchHistory.getKey());
                }
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from SearchHistory where `key`=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from SearchHistory";
            }
        };
    }

    @Override // com.niming.weipa.p297db.HistorySearchDao
    public void save(SearchHistory searchHistory) {
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfSearchHistory.insert((EntityInsertionAdapter) searchHistory);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.niming.weipa.p297db.HistorySearchDao
    public void delete(String str) {
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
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
            this.__preparedStmtOfDelete.release(acquire);
        }
    }

    @Override // com.niming.weipa.p297db.HistorySearchDao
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

    @Override // com.niming.weipa.p297db.HistorySearchDao
    public SearchHistory get(String str) {
        SearchHistory searchHistory;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from SearchHistory where `key`=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        Cursor query = this.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("lastTime");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(CacheEntity.KEY);
            if (query.moveToFirst()) {
                searchHistory = new SearchHistory();
                searchHistory.setLastTime(query.getLong(columnIndexOrThrow));
                searchHistory.setKey(query.getString(columnIndexOrThrow2));
            } else {
                searchHistory = null;
            }
            return searchHistory;
        } finally {
            query.close();
            a.m35883a();
        }
    }

    @Override // com.niming.weipa.p297db.HistorySearchDao
    public List<SearchHistory> getAll() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from SearchHistory order by lastTime desc limit 10", 0);
        Cursor query = this.__db.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("lastTime");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(CacheEntity.KEY);
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                SearchHistory searchHistory = new SearchHistory();
                searchHistory.setLastTime(query.getLong(columnIndexOrThrow));
                searchHistory.setKey(query.getString(columnIndexOrThrow2));
                arrayList.add(searchHistory);
            }
            return arrayList;
        } finally {
            query.close();
            a.m35883a();
        }
    }
}
