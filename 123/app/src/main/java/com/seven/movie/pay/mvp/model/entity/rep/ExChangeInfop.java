package com.seven.movie.pay.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes2.dex */
public class ExChangeInfop {
    private List<ExchangeCodep> agentGoodsDTOList;
    private boolean hasFirstPay;
    private String nickName;
    private int unifiedPrice;

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public int getUnifiedPrice() {
        return this.unifiedPrice;
    }

    public void setUnifiedPrice(int i) {
        this.unifiedPrice = i;
    }

    public List<ExchangeCodep> getAgentGoodsDTOList() {
        return this.agentGoodsDTOList;
    }

    public void setAgentGoodsDTOList(List<ExchangeCodep> list) {
        this.agentGoodsDTOList = list;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }
}
