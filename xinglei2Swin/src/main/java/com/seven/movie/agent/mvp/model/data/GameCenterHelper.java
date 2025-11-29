package com.seven.movie.agent.mvp.model.data;

import com.common.use.util.StringUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.List;

public class GameCenterHelper {
    private static GameCenterHelper gameCenterHelper;

    public static GameCenterHelper getInstance() {
        if (gameCenterHelper == null) {
            gameCenterHelper = new GameCenterHelper();
        }
        return gameCenterHelper;
    }

    public String[] getGameCenterTitles(List<GameCenterp> list) {
        List arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(((GameCenterp) list.get(i)).getPlatformName()));
        }
        if (ChannelInfoMgr.isUniversalPromotionSwitch() != null) {
            arrayList.add("推广");
        }
        return getTitles(arrayList);
    }

    public List<String> getGameCenterListTitles(List<GameCenterp> list) {
        List<String> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(((GameCenterp) list.get(i)).getPlatformName()));
        }
        if (ChannelInfoMgr.isUniversalPromotionSwitch() != null) {
            arrayList.add("推广");
        }
        return arrayList;
    }

    private boolean isHistory(String[] strArr) {
        for (String emptyString : strArr) {
            if ("历史".equals(StringUtils.emptyString(emptyString))) {
                return 1;
            }
        }
        return false;
    }

    public boolean isHot(String[] strArr) {
        for (String emptyString : strArr) {
            if ("推荐".equals(StringUtils.emptyString(emptyString))) {
                return 1;
            }
        }
        return false;
    }

    public int getHostoryPosition(String[] strArr) {
        return isHot(strArr) != null ? 1 : null;
    }

    public boolean isAddHistory(String[] strArr) {
        GameCenterp historyGame = getHistoryGame();
        return (isHistory(strArr) != null || historyGame.getGameList() == null || historyGame.getGameList().size() <= null) ? null : 1;
    }

    public List<GameCenterp> addData(List<GameCenterp> list) {
        int i;
        GameCenterp addHotData = getAddHotData(list);
        if (addHotData.getGameList() == null || addHotData.getGameList().size() == 0) {
            i = 0;
        } else {
            i = 1;
            list.add(0, getAddHotData(list));
        }
        if (getHistoryGame().getGameList() != null && getHistoryGame().getGameList().size() > 0) {
            list.add(i, getHistoryGame());
        }
        return list;
    }

    public GameCenterp getAddHotData(List<GameCenterp> list) {
        GameCenterp gameCenterp = new GameCenterp();
        GamePlayerDetailHelper gamePlayerDetailHelper = GamePlayerDetailHelper.INSTANCE;
        gameCenterp.setGameList(gamePlayerDetailHelper.getHotListGamep(gamePlayerDetailHelper.getHandleListGamep(list)));
        gameCenterp.setPlatformName("推荐");
        return gameCenterp;
    }

    public GameCenterp getHistoryGame() {
        GameCenterp gameCenterp = new GameCenterp();
        gameCenterp.setGameList(GamePlayerDetailHelper.INSTANCE.getHistoryGameData());
        gameCenterp.setPlatformCode(Gamep.HISTORY);
        gameCenterp.setPlatformName("历史记录");
        return gameCenterp;
    }

    public String[] getTitles(List<String> list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = (String) list.get(i);
        }
        return strArr;
    }
}
