package com.seven.movie.lvideo.mvp.model.entity;

import com.seven.movie.commonservice.content.bean.LVideoPage;
import java.util.List;

/* loaded from: classes14.dex */
public class UploadRule {
    private int buy_high_lastIdx;
    private int buy_low_lastIdx;
    private List<LVideoPage> list;
    private int query_rule;
    private int upper_high_lastIdx;

    public int getBuy_high_lastIdx() {
        return this.buy_high_lastIdx;
    }

    public void setBuy_high_lastIdx(int i) {
        this.buy_high_lastIdx = i;
    }

    public int getBuy_low_lastIdx() {
        return this.buy_low_lastIdx;
    }

    public void setBuy_low_lastIdx(int i) {
        this.buy_low_lastIdx = i;
    }

    public int getQuery_rule() {
        return this.query_rule;
    }

    public void setQuery_rule(int i) {
        this.query_rule = i;
    }

    public int getUpper_high_lastIdx() {
        return this.upper_high_lastIdx;
    }

    public void setUpper_high_lastIdx(int i) {
        this.upper_high_lastIdx = i;
    }

    public List<LVideoPage> getList() {
        return this.list;
    }

    public void setList(List<LVideoPage> list) {
        this.list = list;
    }
}
