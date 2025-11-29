package com.seven.movie.commondata.entity.req;

import java.util.List;

/* loaded from: classes10.dex */
public class SearchInfoq {
    private int ageRange;
    private int area;
    private int chineseSubtitle;
    private int durationRange;
    private int isMosaic;
    private int type;
    private List<Integer> typeIdList;
    private int vodClassfiy;
    private int yearId;
    private String cup = "";
    private int queryType = 2;

    public int getYearId() {
        return this.yearId;
    }

    public void setYearId(int i) {
        this.yearId = i;
    }

    public int getIsMosaic() {
        return this.isMosaic;
    }

    public void setIsMosaic(int i) {
        this.isMosaic = i;
    }

    public int getChineseSubtitle() {
        return this.chineseSubtitle;
    }

    public void setChineseSubtitle(int i) {
        this.chineseSubtitle = i;
    }

    public int getAgeRange() {
        return this.ageRange;
    }

    public void setAgeRange(int i) {
        this.ageRange = i;
    }

    public int getArea() {
        return this.area;
    }

    public void setArea(int i) {
        this.area = i;
    }

    public String getCup() {
        return this.cup;
    }

    public void setCup(String str) {
        if (str == null) {
            this.cup = "";
        } else {
            this.cup = str;
        }
    }

    public int getVodClassfiy() {
        return this.vodClassfiy;
    }

    public void setVodClassfiy(int i) {
        this.vodClassfiy = i;
    }

    public int getDurationRange() {
        return this.durationRange;
    }

    public void setDurationRange(int i) {
        this.durationRange = i;
    }

    public int getQueryType() {
        return this.queryType;
    }

    public void setQueryType(int i) {
        this.queryType = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public List<Integer> getTypeIdList() {
        return this.typeIdList;
    }

    public void setTypeIdList(List<Integer> list) {
        this.typeIdList = list;
    }
}
