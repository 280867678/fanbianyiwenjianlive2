package com.seven.movie.commonservice.content.bean;

import java.util.List;

public class HistoryRecordp {
    private int elseNum;
    private List<PVideoPage> hisList;

    public int getElseNum() {
        return this.elseNum;
    }

    public void setElseNum(int i) {
        this.elseNum = i;
    }

    public List<PVideoPage> getHisList() {
        return this.hisList;
    }

    public void setHisList(List<PVideoPage> list) {
        this.hisList = list;
    }
}
