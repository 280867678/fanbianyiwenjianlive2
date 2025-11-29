package com.one.cucumber.entity.rank;

import com.one.cucumber.entity.Type;

/* loaded from: classes4.dex */
public class RankTrendingBean extends Type {
    private int arrow;
    private String keyWord;
    private String popularity;
    private int rankNumber;
    private String title;

    public RankTrendingBean(int i, String str, String str2, int i2, String str3) {
        this.rankNumber = i;
        this.title = str;
        this.popularity = str2;
        this.arrow = i2;
        this.keyWord = str3;
        setType(4);
    }

    public int getRankNumber() {
        return this.rankNumber;
    }

    public void setRankNumber(int i) {
        this.rankNumber = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getPopularity() {
        return this.popularity;
    }

    public void setPopularity(String str) {
        this.popularity = str;
    }

    public int getArrow() {
        return this.arrow;
    }

    public void setArrow(int i) {
        this.arrow = i;
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }

    @Override // com.one.cucumber.entity.Type
    public String toString() {
        return "RankTrendingBean{rankNumber=" + this.rankNumber + ", title='" + this.title + "', popularity='" + this.popularity + "', arrow=" + this.arrow + ", keyWord='" + this.keyWord + "'}";
    }
}
