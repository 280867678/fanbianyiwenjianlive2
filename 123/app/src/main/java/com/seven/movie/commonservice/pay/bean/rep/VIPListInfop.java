package com.seven.movie.commonservice.pay.bean.rep;

import java.util.List;

/* loaded from: classes10.dex */
public class VIPListInfop {
    private boolean hasFirstPay;
    private String nickName;
    private RebateConfig rebateConfDTO;
    private List<VIPInfop> vipDTOList;

    public RebateConfig getRebateConfDTO() {
        return this.rebateConfDTO;
    }

    public void setRebateConfDTO(RebateConfig rebateConfig) {
        this.rebateConfDTO = rebateConfig;
    }

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public List<VIPInfop> getVipDTOList() {
        return this.vipDTOList;
    }

    public void setVipDTOList(List<VIPInfop> list) {
        this.vipDTOList = list;
    }
}
