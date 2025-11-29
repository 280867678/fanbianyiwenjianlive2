package com.seven.movie.search.mvp.model;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.GsonUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.search.C5441R;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public class HistoryUtils {
    public static final String HISTORY_KEY = "history_key";
    private static final int MAX_NUM = 10;

    public static void saveData(String str) {
        LinkedList<String> historyData = getHistoryData();
        if (historyData == null) {
            historyData = new LinkedList<>();
        }
        filterData(historyData, str);
        historyData.add(0, str);
        SessionManager.getDefault().putCommonCache(HISTORY_KEY, GsonUtils.toJson(getMAXList(historyData)));
    }

    public static Map<String, LinkedList<String>> getMAXList(LinkedList<String> linkedList) {
        LinkedList linkedList2 = new LinkedList();
        int i = 10;
        if (linkedList.size() <= 10) {
            i = linkedList.size();
        }
        for (int i2 = 0; i2 < i; i2++) {
            linkedList2.add(linkedList.get(i2));
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(AppManager.getAppManager().getTopActivity().getResources().getString(C5441R.string.public_app_name), linkedList);
        return arrayMap;
    }

    public static boolean filterData(LinkedList<String> linkedList, String str) {
        return linkedList.remove(str);
    }

    public static LinkedList<String> getHistoryData() {
        String commonCache = SessionManager.getDefault().getCommonCache(HISTORY_KEY);
        if (TextUtils.isEmpty(commonCache)) {
            return new LinkedList<>();
        }
        return (LinkedList) ((Map) GsonUtils.fromJson(commonCache, new TypeToken<Map<String, LinkedList<String>>>() { // from class: com.seven.movie.search.mvp.model.HistoryUtils.1
        }.getType())).get(AppManager.getAppManager().getTopActivity().getResources().getString(C5441R.string.public_app_name));
    }

    public static void clearHistoryData() {
        SessionManager.getDefault().putCommonCache(HISTORY_KEY, "");
    }
}
