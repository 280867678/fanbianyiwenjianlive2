package com.slzhibo.library.model;

import java.util.List;

public class LotteryUserRankEntity extends AnchorEntity {
    public List<LotteryPrizeEntity> awardList;

    public List<LotteryPrizeEntity> getPropList() {
        List list = this.awardList;
        if (list != null && list.size() < 3) {
            this.awardList.add(null);
            this.awardList.add(null);
        }
        list = this.awardList;
        if (list == null || list.size() <= 3) {
            return this.awardList;
        }
        return this.awardList.subList(0, 3);
    }
}
