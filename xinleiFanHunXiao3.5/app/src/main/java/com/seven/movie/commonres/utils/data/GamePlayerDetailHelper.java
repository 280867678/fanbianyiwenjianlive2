package com.seven.movie.commonres.utils.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.bean.MultiTypeBaseData;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J0\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000fH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u001a\u001a\u00020\u0017J$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004J\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000fJ$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J8\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0014\u0010\"\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004J\u000e\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0007J\u001c\u0010&\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u0017J\u001c\u0010(\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u0017¨\u0006)"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/GamePlayerDetailHelper;", "", "()V", "addGameNormalData", "", "Lcom/seven/movie/commonservice/player/bean/MultiTypeBaseData;", "games", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "clearGameData", "", "MultiTypeBaseData", "clearSelectGamep", "lists", "getEightHistoryData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gameps", "getGameDetailData", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterp;", "getGamePlayerDetailData", "getHandleGameData", "gameCenterps", "type", "", "getHandleGamepSelectPosition", "list", "position", "getHandleListGamep", "getHistoryGameData", "getHotListGamep", "getListGamep", "gameCenterp", "removeExistGameCenter", "data", "saveGamePlayerDetailData", "gameData", "saveHistoryGameData", "gamep", "setGameDataNoSelect", "multiTypeBaseData", "setGameDataSelect", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class GamePlayerDetailHelper {
    public static final GamePlayerDetailHelper INSTANCE = new GamePlayerDetailHelper();

    private GamePlayerDetailHelper() {
    }

    public final void saveGamePlayerDetailData(@NotNull List<? extends GameCenterp> gameData) {
        Intrinsics.checkNotNullParameter(gameData, "gameData");
        String json = new Gson().toJson(gameData);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(gameData)");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAMECENTER_DETAIL, json);
    }

    private final List<GameCenterp> getGameDetailData() {
        Object fromJson = new Gson().fromJson(SessionManager.getDefault().getCommonCache(ApiConstant.GAMECENTER_DETAIL), new TypeToken<List<? extends GameCenterp>>() { // from class: com.seven.movie.commonres.utils.data.GamePlayerDetailHelper$getGameDetailData$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(fromJson, "Gson().fromJson(MMKVSess…<GameCenterp>>() {}.type)");
        return (List) fromJson;
    }

    @NotNull
    public final List<MultiTypeBaseData> getGamePlayerDetailData() {
        ArrayList arrayList = new ArrayList();
        for (GameCenterp gameCenterp : getGameDetailData()) {
            arrayList.addAll(getListGamep(gameCenterp));
        }
        return addGameNormalData(arrayList);
    }

    public final void saveHistoryGameData(@NotNull Gamep gamep) {
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        ArrayList<Gamep> removeExistGameCenter = removeExistGameCenter(getHistoryGameData(), gamep);
        removeExistGameCenter.add(0, gamep);
        String json = new Gson().toJson(getEightHistoryData(removeExistGameCenter));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(getEightHistoryData(historyDatas))");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAME_HISTORY, json);
    }

    @NotNull
    public final ArrayList<Gamep> getHistoryGameData() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.GAME_HISTORY);
        if (commonCache == null || commonCache.length() == 0) {
            return new ArrayList<>();
        }
        Object fromJson = new Gson().fromJson(commonCache, new TypeToken<ArrayList<Gamep>>() { // from class: com.seven.movie.commonres.utils.data.GamePlayerDetailHelper$getHistoryGameData$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(fromJson, "Gson().fromJson(data, ob…ayList<Gamep>>() {}.type)");
        return (ArrayList) fromJson;
    }

    private final ArrayList<Gamep> removeExistGameCenter(ArrayList<Gamep> arrayList, Gamep gamep) {
        if (arrayList == null) {
            return new ArrayList<>();
        }
        Iterator<Gamep> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "gameps.iterator()");
        while (it2.hasNext()) {
            Gamep next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            if (next.getId() == gamep.getId()) {
                it2.remove();
            }
        }
        return arrayList;
    }

    private final ArrayList<Gamep> getEightHistoryData(ArrayList<Gamep> arrayList) {
        if (arrayList.size() <= 8) {
            return arrayList;
        }
        ArrayList<Gamep> arrayList2 = new ArrayList<>();
        for (int i = 0; i <= 7; i++) {
            arrayList2.add(arrayList.get(i));
        }
        return arrayList2;
    }

    private final List<Gamep> getListGamep(GameCenterp gameCenterp) {
        ArrayList<Gamep> list = gameCenterp.getGameList();
        String platformCode = gameCenterp.getPlatformCode();
        gameCenterp.getPlatformId();
        String platformName = gameCenterp.getPlatformName();
        Iterator<Gamep> it2 = list.iterator();
        while (it2.hasNext()) {
            Gamep game = it2.next();
            Intrinsics.checkNotNullExpressionValue(game, "game");
            game.setPlatformCode(platformCode);
            game.setPlatformName(platformName);
        }
        Intrinsics.checkNotNullExpressionValue(list, "list");
        return list;
    }

    @NotNull
    public final List<GameCenterp> getHandleGameData(@NotNull List<? extends GameCenterp> gameCenterps, int i) {
        Intrinsics.checkNotNullParameter(gameCenterps, "gameCenterps");
        ArrayList arrayList = new ArrayList();
        for (GameCenterp gameCenterp : gameCenterps) {
            GameCenterp gameCenterp2 = new GameCenterp();
            gameCenterp2.setPlatformCode(gameCenterp.getPlatformCode());
            gameCenterp2.setPlatformId(gameCenterp.getPlatformId());
            gameCenterp2.setPlatformName(gameCenterp.getPlatformName());
            gameCenterp2.setSelect(gameCenterp.isSelect());
            ArrayList<Gamep> arrayList2 = new ArrayList<>();
            Iterator<Gamep> it2 = gameCenterp.getGameList().iterator();
            while (it2.hasNext()) {
                Gamep gamep = it2.next();
                Intrinsics.checkNotNullExpressionValue(gamep, "gamep");
                if (gamep.getShowLocation() == i) {
                    arrayList2.add(gamep);
                }
            }
            gameCenterp2.setGameList(arrayList2);
            arrayList.add(gameCenterp2);
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<Gamep> getHandleListGamep(@NotNull List<? extends GameCenterp> gameCenterps) {
        Intrinsics.checkNotNullParameter(gameCenterps, "gameCenterps");
        ArrayList<Gamep> arrayList = new ArrayList<>();
        for (GameCenterp gameCenterp : gameCenterps) {
            arrayList.addAll(getListGamep(gameCenterp));
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<Gamep> getHotListGamep(@NotNull List<? extends Gamep> gameps) {
        Intrinsics.checkNotNullParameter(gameps, "gameps");
        ArrayList<Gamep> arrayList = new ArrayList<>();
        for (Gamep gamep : gameps) {
            if (gamep.isRecomendNo()) {
                arrayList.add(gamep);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Gamep> getHandleGamepSelectPosition(@NotNull List<? extends Gamep> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Gamep> clearSelectGamep = clearSelectGamep(list);
        clearSelectGamep.get(i).setSelect(true);
        return clearSelectGamep;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Gamep> clearSelectGamep(List<? extends Gamep> list) {
        for (Gamep gamep : list) {
            if (gamep.isSelect()) {
                gamep.setSelect(false);
            }
        }
        return list;
    }

    public final void clearGameData(@NotNull List<MultiTypeBaseData> MultiTypeBaseData) {
        Intrinsics.checkNotNullParameter(MultiTypeBaseData, "MultiTypeBaseData");
        for (MultiTypeBaseData multiTypeBaseData : MultiTypeBaseData) {
            if (multiTypeBaseData.getData() instanceof Gamep) {
                Object data = multiTypeBaseData.getData();
                if (data != null) {
                    ((Gamep) data).setSelect(false);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
                }
            }
        }
    }

    public final void setGameDataSelect(@NotNull List<MultiTypeBaseData> multiTypeBaseData, int i) {
        Intrinsics.checkNotNullParameter(multiTypeBaseData, "multiTypeBaseData");
        if (multiTypeBaseData.get(i).getData() instanceof Gamep) {
            Object data = multiTypeBaseData.get(i).getData();
            if (data != null) {
                ((Gamep) data).setSelect(true);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }

    public final void setGameDataNoSelect(@NotNull List<MultiTypeBaseData> multiTypeBaseData, int i) {
        Intrinsics.checkNotNullParameter(multiTypeBaseData, "multiTypeBaseData");
        if (multiTypeBaseData.get(i).getData() instanceof Gamep) {
            Object data = multiTypeBaseData.get(i).getData();
            if (data != null) {
                ((Gamep) data).setSelect(false);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }

    private final List<MultiTypeBaseData> addGameNormalData(List<? extends Gamep> list) {
        ArrayList arrayList = new ArrayList();
        for (Gamep gamep : list) {
            MultiTypeBaseData multiTypeBaseData = new MultiTypeBaseData();
            multiTypeBaseData.setPosterType(1);
            multiTypeBaseData.setData(gamep);
            arrayList.add(multiTypeBaseData);
        }
        MultiTypeBaseData multiTypeBaseData2 = new MultiTypeBaseData();
        multiTypeBaseData2.setData(new Gamep());
        multiTypeBaseData2.setPosterType(2);
        arrayList.add(multiTypeBaseData2);
        return arrayList;
    }
}
