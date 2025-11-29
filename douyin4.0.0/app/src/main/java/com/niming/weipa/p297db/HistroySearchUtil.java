package com.niming.weipa.p297db;

import com.niming.weipa.model.SearchHistory;
import java.util.List;

/* renamed from: com.niming.weipa.db.HistroySearchUtil */
/* loaded from: classes2.dex */
public class HistroySearchUtil {
    public static void remove(String str) {
        AppDataBase.getInstance().historySearchDao().delete(str);
    }

    public static void save(String str) {
        SearchHistory searchHistory = new SearchHistory();
        searchHistory.setKey(str);
        searchHistory.setLastTime(System.currentTimeMillis());
        save(searchHistory);
    }

    public static void removeALL() {
        AppDataBase.getInstance().historySearchDao().deleteAll();
    }

    private static void save(SearchHistory searchHistory) {
        AppDataBase.getInstance().historySearchDao().save(searchHistory);
    }

    public static List<SearchHistory> getSearchHistories() {
        return AppDataBase.getInstance().historySearchDao().getAll();
    }
}
