package com.limit.cache.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class MySignInEntity implements Serializable {
    private int count;
    private List<MySignInItemEntity> sign;
    private int sum;
    private boolean today;

    public int getCount() {
        return this.count;
    }

    public List<MySignInItemEntity> getSign() {
        return this.sign;
    }

    public int getSum() {
        return this.sum;
    }

    public boolean isToday() {
        return this.today;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setSign(List<MySignInItemEntity> list) {
        this.sign = list;
    }

    public void setSum(int i) {
        this.sum = i;
    }

    public void setToday(boolean z) {
        this.today = z;
    }
}
