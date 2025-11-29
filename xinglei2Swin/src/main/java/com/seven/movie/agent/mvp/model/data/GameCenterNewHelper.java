package com.seven.movie.agent.mvp.model.data;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.seven.movie.commonres.utils.data.GameDataHelper;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000eJ\u0006\u0010\u000f\u001a\u00020\bJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\nR\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/seven/movie/agent/mvp/model/data/GameCenterNewHelper;", "", "()V", "map", "Landroidx/collection/ArrayMap;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "getGameGift", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "gameGiftps", "", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "getGamepMapList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryGame", "handleGameCenterData", "games", "setGameMapList", "", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterNewHelper {
    private ArrayMap<Integer, Gamep> map;

    @NotNull
    public final GameCenterListp getHistoryGame() {
        GameCenterListp gameCenterListp = new GameCenterListp();
        gameCenterListp.setGames(getGamepMapList());
        gameCenterListp.setPlatformCode(Gamep.HISTORY);
        gameCenterListp.setBookmarkName("历史记录");
        return gameCenterListp;
    }

    @NotNull
    public final GameCenterListp getGameGift(@NotNull List<GameGiftp> list) {
        Intrinsics.checkNotNullParameter(list, "gameGiftps");
        GameCenterListp gameCenterListp = new GameCenterListp();
        gameCenterListp.setGameGiftp(list);
        gameCenterListp.setPlatformCode(Gamep.GAME_AD);
        gameCenterListp.setBookmarkName("优惠活动");
        return gameCenterListp;
    }

    public final void setGameMapList(@NotNull List<GameCenterListp> list) {
        Intrinsics.checkNotNullParameter(list, "games");
        this.map = new ArrayMap();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj;
            int size2;
            int i2;
            List games = ((GameCenterListp) list.get(i)).getGames();
            if (games != null) {
                if (!games.isEmpty()) {
                    obj = null;
                    if (obj == null) {
                        size2 = games.size();
                        for (i2 = 0; i2 < size2; i2++) {
                            Map map = this.map;
                            Intrinsics.checkNotNull(map);
                            map.put(Integer.valueOf(((Gamep) games.get(i2)).getId()), games.get(i2));
                        }
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                size2 = games.size();
                for (i2 = 0; i2 < size2; i2++) {
                    Map map2 = this.map;
                    Intrinsics.checkNotNull(map2);
                    map2.put(Integer.valueOf(((Gamep) games.get(i2)).getId()), games.get(i2));
                }
            }
        }
    }

    @NotNull
    public final ArrayList<Gamep> getGamepMapList() {
        ArrayList<Gamep> arrayList = new ArrayList();
        Object historyGameData = GameDataHelper.INSTANCE.getHistoryGameData();
        int size = historyGameData.size();
        for (int i = 0; i < size; i++) {
            SimpleArrayMap simpleArrayMap = this.map;
            Object obj = simpleArrayMap != null ? (Gamep) simpleArrayMap.get(historyGameData.get(i)) : null;
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<GameCenterListp> handleGameCenterData(@NotNull List<GameCenterListp> list) {
        Intrinsics.checkNotNullParameter(list, "games");
        Object arrayList = new ArrayList();
        for (Object next : list) {
            Object obj;
            GameCenterListp gameCenterListp = (GameCenterListp) next;
            List games = gameCenterListp.getGames();
            if (games != null && games.size() == 0) {
                List gameGiftp = gameCenterListp.getGameGiftp();
                if (gameGiftp != null) {
                    if (gameGiftp.size() == 0) {
                        obj = null;
                        if (obj != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
            obj = 1;
            if (obj != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
