package com.niming.weipa.db;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.b;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import b.k.a.h;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.model.SearchHistory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class HistorySearchDao_Impl implements HistorySearchDao {
    private final RoomDatabase __db;
    private final e1<SearchHistory> __insertionAdapterOfSearchHistory;
    private final y1 __preparedStmtOfDelete;
    private final y1 __preparedStmtOfDeleteAll;

    public HistorySearchDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfSearchHistory = new e1<SearchHistory>(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.1
            @Override // androidx.room.y1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SearchHistory` (`lastTime`,`key`) VALUES (?,?)";
            }

            public void bind(h hVar, SearchHistory searchHistory) {
                hVar.a(1, searchHistory.getLastTime());
                if (searchHistory.getKey() == null) {
                    hVar.d(2);
                } else {
                    hVar.a(2, searchHistory.getKey());
                }
            }
        };
        this.__preparedStmtOfDelete = new y1(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.2
            @Override // androidx.room.y1
            public String createQuery() {
                return "delete from SearchHistory where `key`=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new y1(roomDatabase) { // from class: com.niming.weipa.db.HistorySearchDao_Impl.3
            @Override // androidx.room.y1
            public String createQuery() {
                return "delete from SearchHistory";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.niming.weipa.db.HistorySearchDao
    public void delete(String str) {
        this.__db.assertNotSuspendingTransaction();
        h acquire = this.__preparedStmtOfDelete.acquire();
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
            this.__preparedStmtOfDelete.release(acquire);
        }
    }

    @Override // com.niming.weipa.db.HistorySearchDao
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

    @Override // com.niming.weipa.db.HistorySearchDao
    public SearchHistory get(String str) {
        t1 b2 = t1.b("select * from SearchHistory where `key`=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        SearchHistory searchHistory = null;
        String str2 = null;
        Cursor a2 = c.a(this.__db, b2, false, null);
        try {
            int c2 = b.c(a2, "lastTime");
            int c3 = b.c(a2, CacheEntity.KEY);
            if (a2.moveToFirst()) {
                SearchHistory searchHistory2 = new SearchHistory();
                searchHistory2.setLastTime(a2.getLong(c2));
                if (!a2.isNull(c3)) {
                    str2 = a2.getString(c3);
                }
                searchHistory2.setKey(str2);
                searchHistory = searchHistory2;
            }
            return searchHistory;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // com.niming.weipa.db.HistorySearchDao
    public List<SearchHistory> getAll() {
        t1 b2 = t1.b("select * from SearchHistory order by lastTime desc limit 10", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.__db, b2, false, null);
        try {
            int c2 = b.c(a2, "lastTime");
            int c3 = b.c(a2, CacheEntity.KEY);
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                SearchHistory searchHistory = new SearchHistory();
                searchHistory.setLastTime(a2.getLong(c2));
                searchHistory.setKey(a2.isNull(c3) ? null : a2.getString(c3));
                arrayList.add(searchHistory);
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // com.niming.weipa.db.HistorySearchDao
    public void save(SearchHistory searchHistory) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfSearchHistory.insert((e1<SearchHistory>) searchHistory);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
