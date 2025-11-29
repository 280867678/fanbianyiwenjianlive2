package com.one.cucumber.entity.rank;

import com.one.cucumber.entity.Type;

/* loaded from: classes4.dex */
public class RankActressBean extends Type {
    private String films;
    private String headImg;
    private String myInviteCode;
    private String name;
    private int rankNumber;
    private int starId;
    private float startLevel;

    public RankActressBean(int i, String str, String str2, float f, String str3, int i2, String str4) {
        this.rankNumber = i;
        this.name = str;
        this.films = str2;
        this.startLevel = f;
        this.headImg = str3;
        this.starId = i2;
        this.myInviteCode = str4;
        setType(5);
    }

    public int getRankNumber() {
        return this.rankNumber;
    }

    public void setRankNumber(int i) {
        this.rankNumber = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getFilms() {
        return this.films;
    }

    public void setFilms(String str) {
        this.films = str;
    }

    public float getStartLevel() {
        return this.startLevel;
    }

    public void setStartLevel(float f) {
        this.startLevel = f;
    }

    public String getHeadImg() {
        return this.headImg;
    }

    public void setHeadImg(String str) {
        this.headImg = str;
    }

    public int getStarId() {
        return this.starId;
    }

    public void setStarId(int i) {
        this.starId = i;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    @Override // com.one.cucumber.entity.Type
    public String toString() {
        return "RankActressBean{rankNumber=" + this.rankNumber + ", name='" + this.name + "', films='" + this.films + "', startLevel=" + this.startLevel + ", headImg='" + this.headImg + "', starId=" + this.starId + '}';
    }
}
