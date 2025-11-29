package com.seven.movie.player.mvp.model.entity.rep;

public class PFemaleByParams {
    private String cup;
    private String headImg;
    private int id;
    private boolean isLike;
    private String name;
    private int vodNum;
    private String yearBirth;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getHeadImg() {
        return this.headImg;
    }

    public void setHeadImg(String str) {
        this.headImg = str;
    }

    public String getCup() {
        return this.cup;
    }

    public void setCup(String str) {
        this.cup = str;
    }

    public int getVodNum() {
        return this.vodNum;
    }

    public void setVodNum(int i) {
        this.vodNum = i;
    }

    public boolean isIsLike() {
        return this.isLike;
    }

    public void setIsLike(boolean z) {
        this.isLike = z;
    }

    public String getYearBirth() {
        return this.yearBirth;
    }

    public void setYearBirth(String str) {
        this.yearBirth = str;
    }

    public String getKey() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        String str = "_";
        stringBuilder.append(str);
        stringBuilder.append(this.cup);
        stringBuilder.append(str);
        stringBuilder.append(this.yearBirth);
        return stringBuilder.toString();
    }
}
