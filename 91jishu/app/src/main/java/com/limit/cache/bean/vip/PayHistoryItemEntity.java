package com.limit.cache.bean.vip;

import java.io.Serializable;

/* loaded from: classes.dex */
public class PayHistoryItemEntity implements Serializable {
    private String addtime;
    private String amount;
    private int status;
    private int type;

    public String getAddtime() {
        return this.addtime;
    }

    public String getAmount() {
        return this.amount;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public void setAddtime(String str) {
        this.addtime = str;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(int i) {
        this.type = i;
    }
}
