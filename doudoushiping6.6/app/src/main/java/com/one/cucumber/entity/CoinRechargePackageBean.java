package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class CoinRechargePackageBean {
    private List<VipPackageBean> onlineLst;
    private List<VipPackageBean> proxyLst;

    public List<VipPackageBean> getOnlineLst() {
        return this.onlineLst;
    }

    public void setOnlineLst(List<VipPackageBean> list) {
        this.onlineLst = list;
    }

    public List<VipPackageBean> getProxyLst() {
        return this.proxyLst;
    }

    public void setProxyLst(List<VipPackageBean> list) {
        this.proxyLst = list;
    }
}
