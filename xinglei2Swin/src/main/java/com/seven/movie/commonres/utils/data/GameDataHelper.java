package com.seven.movie.commonres.utils.data;

import com.google.gson.Gson;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J0\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002J8\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/commonres/utils/data/GameDataHelper;", "", "()V", "getHistoryGameData", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getSixHistoryData", "gamepsId", "removeExistGameCenter", "id", "saveHistoryGameData", "", "gameId", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameDataHelper {
    public static final GameDataHelper INSTANCE = new GameDataHelper();

    private GameDataHelper() {
    }

    public final void saveHistoryGameData(int i) {
        ArrayList removeExistGameCenter = removeExistGameCenter(getHistoryGameData(), i);
        removeExistGameCenter.add(0, Integer.valueOf(i));
        String toJson = new Gson().toJson(getSixHistoryData(removeExistGameCenter));
        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(getSixHistoryData(historyDatas))");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAME_HISTORY, toJson);
    }

    @NotNull
    public final ArrayList<Integer> getHistoryGameData() {
        Object obj;
        Object commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.GAME_HISTORY);
        if (commonCache != null) {
            if (commonCache.length() != 0) {
                obj = null;
                if (obj != null) {
                    return new ArrayList();
                }
                commonCache = new Gson().fromJson(commonCache, new GameDataHelper$getHistoryGameData$1().getType());
                Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(data, ob…rrayList<Int>>() {}.type)");
                return (ArrayList) commonCache;
            }
        }
        obj = 1;
        if (obj != null) {
            return new ArrayList();
        }
        commonCache = new Gson().fromJson(commonCache, new GameDataHelper$getHistoryGameData$1().getType());
        Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(data, ob…rrayList<Int>>() {}.type)");
        return (ArrayList) commonCache;
    }

    private final ArrayList<Integer> removeExistGameCenter(ArrayList<Integer> arrayList, int i) {
        if (arrayList == null) {
            return new ArrayList();
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "gamepsId.iterator()");
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num != null) {
                if (num.intValue() == i) {
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    private final ArrayList<Integer> getSixHistoryData(ArrayList<Integer> arrayList) {
        if (arrayList.size() <= 6) {
            return arrayList;
        }
        ArrayList<Integer> arrayList2 = new ArrayList();
        for (int i = 0; i <= 5; i++) {
            arrayList2.add(arrayList.get(i));
        }
        return arrayList2;
    }
}
