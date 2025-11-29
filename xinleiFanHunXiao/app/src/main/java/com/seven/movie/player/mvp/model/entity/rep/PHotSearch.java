package com.seven.movie.player.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes2.dex */
public class PHotSearch {
    private List<RankListBean> rankList;
    private int type;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public List<RankListBean> getRankList() {
        return this.rankList;
    }

    public void setRankList(List<RankListBean> list) {
        this.rankList = list;
    }
}
