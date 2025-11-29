package com.seven.movie.agent.mvp.model.data;

import androidx.collection.ArrayMap;
import com.seven.movie.commonres.utils.data.GameDataHelper;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000eJ\u0006\u0010\u000f\u001a\u00020\bJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\nR\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/agent/mvp/model/data/GameCenterNewHelper;", "", "()V", "map", "Landroidx/collection/ArrayMap;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "getGameGift", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "gameGiftps", "", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "getGamepMapList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryGame", "handleGameCenterData", "games", "setGameMapList", "", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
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
    public final GameCenterListp getGameGift(@NotNull List<GameGiftp> gameGiftps) {
        Intrinsics.checkNotNullParameter(gameGiftps, "gameGiftps");
        GameCenterListp gameCenterListp = new GameCenterListp();
        gameCenterListp.setGameGiftp(gameGiftps);
        gameCenterListp.setPlatformCode(Gamep.GAME_AD);
        gameCenterListp.setBookmarkName("优惠活动");
        return gameCenterListp;
    }

    public final void setGameMapList(@NotNull List<GameCenterListp> games) {
        Intrinsics.checkNotNullParameter(games, "games");
        this.map = new ArrayMap<>();
        int size = games.size();
        for (int i = 0; i < size; i++) {
            List<Gamep> games2 = games.get(i).getGames();
            if (!(games2 == null || games2.isEmpty())) {
                int size2 = games2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ArrayMap<Integer, Gamep> arrayMap = this.map;
                    Intrinsics.checkNotNull(arrayMap);
                    arrayMap.put(Integer.valueOf(games2.get(i2).getId()), games2.get(i2));
                }
            }
        }
    }

    @NotNull
    public final ArrayList<Gamep> getGamepMapList() {
        ArrayList<Gamep> arrayList = new ArrayList<>();
        ArrayList<Integer> historyGameData = GameDataHelper.INSTANCE.getHistoryGameData();
        int size = historyGameData.size();
        for (int i = 0; i < size; i++) {
            ArrayMap<Integer, Gamep> arrayMap = this.map;
            Gamep gamep = arrayMap != null ? arrayMap.get(historyGameData.get(i)) : null;
            if (gamep != null) {
                arrayList.add(gamep);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<GameCenterListp> handleGameCenterData(@NotNull List<GameCenterListp> games) {
        List<GameGiftp> gameGiftp;
        Intrinsics.checkNotNullParameter(games, "games");
        ArrayList arrayList = new ArrayList();
        for (Object obj : games) {
            GameCenterListp gameCenterListp = (GameCenterListp) obj;
            List<Gamep> games2 = gameCenterListp.getGames();
            if (games2 == null || games2.size() != 0 || (gameGiftp = gameCenterListp.getGameGiftp()) == null || gameGiftp.size() != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
