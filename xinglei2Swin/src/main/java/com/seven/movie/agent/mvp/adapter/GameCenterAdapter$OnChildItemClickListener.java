package com.seven.movie.agent.mvp.adapter;

import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.wallet.bean.Gamep;

public interface GameCenterAdapter$OnChildItemClickListener {
    void getGameData(Gamep gamep);

    void getGameGifts(GameGiftp gameGiftp);
}
