package com.one.cucumber.entity.rank;

import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.Type;

/* loaded from: classes4.dex */
public class RankBigBean extends Type {
    private AddressBean addressBean;
    private int arrow;
    private String img;
    private String leftBottomText;
    private String leftTopText;
    private int movId;
    private int rankNumber;
    private String rightBottomText;
    private String title;
    private int vipFlag;

    public RankBigBean(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4) {
        this.title = "";
        this.leftTopText = "";
        this.leftBottomText = "";
        this.rightBottomText = "";
        this.rankNumber = i;
        this.title = str;
        this.leftTopText = str2;
        this.leftBottomText = str3;
        this.rightBottomText = str4;
        this.arrow = i2;
        this.img = str5;
        this.movId = i3;
        this.vipFlag = i4;
        setType(2);
    }

    public RankBigBean(int i, String str, int i2, String str2, int i3, int i4, AddressBean addressBean) {
        this.title = "";
        this.leftTopText = "";
        this.leftBottomText = "";
        this.rightBottomText = "";
        this.rankNumber = i;
        this.title = str;
        this.arrow = i2;
        this.img = str2;
        this.movId = i3;
        this.vipFlag = i4;
        this.addressBean = addressBean;
        setType(2);
    }

    public AddressBean getAddressBean() {
        return this.addressBean;
    }

    public void setAddressBean(AddressBean addressBean) {
        this.addressBean = addressBean;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getRankNumber() {
        return this.rankNumber;
    }

    public RankBigBean setRankNumber(int i) {
        this.rankNumber = i;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public RankBigBean setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getLeftTopText() {
        return this.leftTopText;
    }

    public RankBigBean setLeftTopText(String str) {
        this.leftTopText = str;
        return this;
    }

    public String getLeftBottomText() {
        return this.leftBottomText;
    }

    public RankBigBean setLeftBottomText(String str) {
        this.leftBottomText = str;
        return this;
    }

    public String getRightBottomText() {
        return this.rightBottomText;
    }

    public RankBigBean setRightBottomText(String str) {
        this.rightBottomText = str;
        return this;
    }

    public int getArrow() {
        return this.arrow;
    }

    public RankBigBean setArrow(int i) {
        this.arrow = i;
        return this;
    }

    public String getImg() {
        return this.img;
    }

    public RankBigBean setImg(String str) {
        this.img = str;
        return this;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    @Override // com.one.cucumber.entity.Type
    public String toString() {
        return "RankBigBean{rankNumber=" + this.rankNumber + ", title='" + this.title + "', leftTopText='" + this.leftTopText + "', leftBottomText='" + this.leftBottomText + "', rightBottomText='" + this.rightBottomText + "', arrow=" + this.arrow + ", img='" + this.img + "', movId=" + this.movId + '}';
    }
}
