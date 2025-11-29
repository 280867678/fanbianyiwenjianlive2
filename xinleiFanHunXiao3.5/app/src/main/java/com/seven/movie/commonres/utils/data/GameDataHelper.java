package com.seven.movie.commonres.utils.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J0\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002J8\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/GameDataHelper;", "", "()V", "getHistoryGameData", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getSixHistoryData", "gamepsId", "removeExistGameCenter", "id", "saveHistoryGameData", "", "gameId", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class GameDataHelper {
    public static final GameDataHelper INSTANCE = new GameDataHelper();

    private GameDataHelper() {
    }

    public final void saveHistoryGameData(int i) {
        ArrayList<Integer> removeExistGameCenter = removeExistGameCenter(getHistoryGameData(), i);
        removeExistGameCenter.add(0, Integer.valueOf(i));
        String json = new Gson().toJson(getSixHistoryData(removeExistGameCenter));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(getSixHistoryData(historyDatas))");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAME_HISTORY, json);
    }

    @NotNull
    public final ArrayList<Integer> getHistoryGameData() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.GAME_HISTORY);
        if (commonCache == null || commonCache.length() == 0) {
            return new ArrayList<>();
        }
        Object fromJson = new Gson().fromJson(commonCache, new TypeToken<ArrayList<Integer>>() { // from class: com.seven.movie.commonres.utils.data.GameDataHelper$getHistoryGameData$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(fromJson, "Gson().fromJson(data, ob…rrayList<Int>>() {}.type)");
        return (ArrayList) fromJson;
    }

    private final ArrayList<Integer> removeExistGameCenter(ArrayList<Integer> arrayList, int i) {
        if (arrayList == null) {
            return new ArrayList<>();
        }
        Iterator<Integer> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "gamepsId.iterator()");
        while (it2.hasNext()) {
            Integer next = it2.next();
            if (next != null && next.intValue() == i) {
                it2.remove();
            }
        }
        return arrayList;
    }

    private final ArrayList<Integer> getSixHistoryData(ArrayList<Integer> arrayList) {
        if (arrayList.size() <= 6) {
            return arrayList;
        }
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        for (int i = 0; i <= 5; i++) {
            arrayList2.add(arrayList.get(i));
        }
        return arrayList2;
    }
}
