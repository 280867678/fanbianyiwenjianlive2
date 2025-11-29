package com.seven.movie.commonservice.wallet.listener;

import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import java.util.List;

public interface OnPromotionGamesListener {
    void getPromotionGames(List<PromotionGamep> list);
}
