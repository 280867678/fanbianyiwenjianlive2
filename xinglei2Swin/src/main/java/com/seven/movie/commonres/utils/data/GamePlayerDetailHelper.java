package com.seven.movie.commonres.utils.data;

import com.google.gson.Gson;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J0\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000fH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u001a\u001a\u00020\u0017J$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004J\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000fJ$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J8\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000ej\b\u0012\u0004\u0012\u00020\u0007`\u000f2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0014\u0010\"\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004J\u000e\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0007J\u001c\u0010&\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u0017J\u001c\u0010(\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u0017¨\u0006)"}, d2 = {"Lcom/seven/movie/commonres/utils/data/GamePlayerDetailHelper;", "", "()V", "addGameNormalData", "", "Lcom/seven/movie/commonservice/player/bean/MultiTypeBaseData;", "games", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "clearGameData", "", "MultiTypeBaseData", "clearSelectGamep", "lists", "getEightHistoryData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gameps", "getGameDetailData", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterp;", "getGamePlayerDetailData", "getHandleGameData", "gameCenterps", "type", "", "getHandleGamepSelectPosition", "list", "position", "getHandleListGamep", "getHistoryGameData", "getHotListGamep", "getListGamep", "gameCenterp", "removeExistGameCenter", "data", "saveGamePlayerDetailData", "gameData", "saveHistoryGameData", "gamep", "setGameDataNoSelect", "multiTypeBaseData", "setGameDataSelect", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GamePlayerDetailHelper {
    public static final GamePlayerDetailHelper INSTANCE = new GamePlayerDetailHelper();

    private GamePlayerDetailHelper() {
    }

    public final void saveGamePlayerDetailData(@NotNull List<? extends GameCenterp> list) {
        Intrinsics.checkNotNullParameter(list, "gameData");
        String toJson = new Gson().toJson(list);
        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(gameData)");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAMECENTER_DETAIL, toJson);
    }

    private final List<GameCenterp> getGameDetailData() {
        Object fromJson = new Gson().fromJson(SessionManager.getDefault().getCommonCache(ApiConstant.GAMECENTER_DETAIL), new GamePlayerDetailHelper$getGameDetailData$1().getType());
        Intrinsics.checkNotNullExpressionValue(fromJson, "Gson().fromJson(MMKVSess…<GameCenterp>>() {}.type)");
        return (List) fromJson;
    }

    @NotNull
    public final List<MultiTypeBaseData> getGamePlayerDetailData() {
        List arrayList = new ArrayList();
        for (GameCenterp listGamep : getGameDetailData()) {
            arrayList.addAll(getListGamep(listGamep));
        }
        return addGameNormalData(arrayList);
    }

    public final void saveHistoryGameData(@NotNull Gamep gamep) {
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        ArrayList removeExistGameCenter = removeExistGameCenter(getHistoryGameData(), gamep);
        removeExistGameCenter.add(0, gamep);
        String toJson = new Gson().toJson(getEightHistoryData(removeExistGameCenter));
        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(getEightHistoryData(historyDatas))");
        SessionManager.getDefault().putCommonCache(ApiConstant.GAME_HISTORY, toJson);
    }

    @NotNull
    public final ArrayList<Gamep> getHistoryGameData() {
        Object obj;
        Object commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.GAME_HISTORY);
        if (commonCache != null) {
            if (commonCache.length() != 0) {
                obj = null;
                if (obj != null) {
                    return new ArrayList();
                }
                commonCache = new Gson().fromJson(commonCache, new GamePlayerDetailHelper$getHistoryGameData$1().getType());
                Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(data, ob…ayList<Gamep>>() {}.type)");
                return (ArrayList) commonCache;
            }
        }
        obj = 1;
        if (obj != null) {
            return new ArrayList();
        }
        commonCache = new Gson().fromJson(commonCache, new GamePlayerDetailHelper$getHistoryGameData$1().getType());
        Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(data, ob…ayList<Gamep>>() {}.type)");
        return (ArrayList) commonCache;
    }

    private final ArrayList<Gamep> removeExistGameCenter(ArrayList<Gamep> arrayList, Gamep gamep) {
        if (arrayList == null) {
            return new ArrayList();
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "gameps.iterator()");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            if (((Gamep) next).getId() == gamep.getId()) {
                it.remove();
            }
        }
        return arrayList;
    }

    private final ArrayList<Gamep> getEightHistoryData(ArrayList<Gamep> arrayList) {
        if (arrayList.size() <= 8) {
            return arrayList;
        }
        ArrayList<Gamep> arrayList2 = new ArrayList();
        for (int i = 0; i <= 7; i++) {
            arrayList2.add(arrayList.get(i));
        }
        return arrayList2;
    }

    private final List<Gamep> getListGamep(GameCenterp gameCenterp) {
        List gameList = gameCenterp.getGameList();
        String platformCode = gameCenterp.getPlatformCode();
        gameCenterp.getPlatformId();
        gameCenterp = gameCenterp.getPlatformName();
        Iterator it = gameList.iterator();
        while (it.hasNext()) {
            Gamep gamep = (Gamep) it.next();
            Intrinsics.checkNotNullExpressionValue(gamep, OpenInstallDataUtils.GAME);
            gamep.setPlatformCode(platformCode);
            gamep.setPlatformName(gameCenterp);
        }
        Intrinsics.checkNotNullExpressionValue(gameList, "list");
        return gameList;
    }

    @NotNull
    public final List<GameCenterp> getHandleGameData(@NotNull List<? extends GameCenterp> list, int i) {
        Intrinsics.checkNotNullParameter(list, "gameCenterps");
        List arrayList = new ArrayList();
        for (GameCenterp gameCenterp : list) {
            GameCenterp gameCenterp2 = new GameCenterp();
            gameCenterp2.setPlatformCode(gameCenterp.getPlatformCode());
            gameCenterp2.setPlatformId(gameCenterp.getPlatformId());
            gameCenterp2.setPlatformName(gameCenterp.getPlatformName());
            gameCenterp2.setSelect(gameCenterp.isSelect());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = gameCenterp.getGameList().iterator();
            while (it.hasNext()) {
                Gamep gamep = (Gamep) it.next();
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
    public final ArrayList<Gamep> getHandleListGamep(@NotNull List<? extends GameCenterp> list) {
        Intrinsics.checkNotNullParameter(list, "gameCenterps");
        ArrayList<Gamep> arrayList = new ArrayList();
        for (GameCenterp listGamep : list) {
            arrayList.addAll(getListGamep(listGamep));
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<Gamep> getHotListGamep(@NotNull List<? extends Gamep> list) {
        Intrinsics.checkNotNullParameter(list, "gameps");
        ArrayList<Gamep> arrayList = new ArrayList();
        for (Gamep gamep : list) {
            if (gamep.isRecomendNo()) {
                arrayList.add(gamep);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Gamep> getHandleGamepSelectPosition(@NotNull List<? extends Gamep> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        list = clearSelectGamep(list);
        ((Gamep) list.get(i)).setSelect(true);
        return list;
    }

    private final List<Gamep> clearSelectGamep(List<? extends Gamep> list) {
        for (Gamep gamep : list) {
            if (gamep.isSelect()) {
                gamep.setSelect(false);
            }
        }
        return list;
    }

    public final void clearGameData(@NotNull List<MultiTypeBaseData> list) {
        Intrinsics.checkNotNullParameter(list, "MultiTypeBaseData");
        for (MultiTypeBaseData multiTypeBaseData : list) {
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

    public final void setGameDataSelect(@NotNull List<MultiTypeBaseData> list, int i) {
        Intrinsics.checkNotNullParameter(list, "multiTypeBaseData");
        if (((MultiTypeBaseData) list.get(i)).getData() instanceof Gamep) {
            list = ((MultiTypeBaseData) list.get(i)).getData();
            if (list != null) {
                ((Gamep) list).setSelect(1);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }

    public final void setGameDataNoSelect(@NotNull List<MultiTypeBaseData> list, int i) {
        Intrinsics.checkNotNullParameter(list, "multiTypeBaseData");
        if (((MultiTypeBaseData) list.get(i)).getData() instanceof Gamep) {
            list = ((MultiTypeBaseData) list.get(i)).getData();
            if (list != null) {
                ((Gamep) list).setSelect(0);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }

    private final List<MultiTypeBaseData> addGameNormalData(List<? extends Gamep> list) {
        List arrayList = new ArrayList();
        for (Gamep gamep : list) {
            MultiTypeBaseData multiTypeBaseData = new MultiTypeBaseData();
            multiTypeBaseData.setPosterType(1);
            multiTypeBaseData.setData(gamep);
            arrayList.add(multiTypeBaseData);
        }
        list = new MultiTypeBaseData();
        list.setData(new Gamep());
        list.setPosterType(2);
        arrayList.add(list);
        return arrayList;
    }
}
