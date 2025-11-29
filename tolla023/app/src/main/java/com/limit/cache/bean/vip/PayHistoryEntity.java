package com.limit.cache.bean.vip;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class PayHistoryEntity implements Serializable {
    private int count;
    private String give;
    private List<PayHistoryItemEntity> list;
    private String sum;

    public int getCount() {
        return this.count;
    }

    public String getGive() {
        return this.give;
    }

    public List<PayHistoryItemEntity> getList() {
        return this.list;
    }

    public String getSum() {
        return this.sum;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setGive(String str) {
        this.give = str;
    }

    public void setList(List<PayHistoryItemEntity> list) {
        this.list = list;
    }

    public void setSum(String str) {
        this.sum = str;
    }
}
