package com.seven.movie.commonservice.content.bean;

import com.common.use.util.StringUtils;
import java.util.List;

public class PUpVideoPage {
    private int buyIncomeTotal;
    private int buyPeopleTotal;
    private int canDownload;
    private int commentCount;
    private int duration;
    private int favoritesCount;
    private String gmtModified;
    private int id;
    private int isFree;
    private int isTop;
    private String name;
    private int price;
    private int showState;
    private int totalPlayNum;
    private int type;
    private List<String> typeNameList;
    private UpInfop upIdInfo;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private int vodIssuerId;
    private String vodNumber;
    private String vodTags;

    public int getIsTop() {
        return this.isTop;
    }

    public void setIsTop(int i) {
        this.isTop = i;
    }

    public List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public void setTypeNameList(List<String> list) {
        this.typeNameList = list;
    }

    public UpInfop getUpIdInfo() {
        return this.upIdInfo;
    }

    public void setUpIdInfo(UpInfop upInfop) {
        this.upIdInfo = upInfop;
    }

    public int getBuyIncomeTotal() {
        return this.buyIncomeTotal;
    }

    public void setBuyIncomeTotal(int i) {
        this.buyIncomeTotal = i;
    }

    public int getBuyPeopleTotal() {
        return this.buyPeopleTotal;
    }

    public void setBuyPeopleTotal(int i) {
        this.buyPeopleTotal = i;
    }

    public int getCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public String getGmtModified() {
        return this.gmtModified;
    }

    public void setGmtModified(String str) {
        this.gmtModified = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getShowState() {
        return this.showState;
    }

    public void setShowState(int i) {
        this.showState = i;
    }

    public int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public int getVodIssuerId() {
        return this.vodIssuerId;
    }

    public void setVodIssuerId(int i) {
        this.vodIssuerId = i;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public String getVodTags() {
        return this.vodTags;
    }

    public void setVodTags(String str) {
        this.vodTags = str;
    }

    public String getHorizontalLargeUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object horizontalLarge = vodImgRsBean.getHorizontalLarge();
        return StringUtils.isEmpty(horizontalLarge) ? str : horizontalLarge;
    }

    public String getHorizontalLabelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object horizontalPath = vodImgRsBean.getHorizontalPath();
        return StringUtils.isEmpty(horizontalPath) ? str : horizontalPath;
    }

    public String getUpName() {
        UpInfop upInfop = this.upIdInfo;
        if (upInfop == null) {
            return "";
        }
        return StringUtils.emptyString(upInfop.getUpName());
    }

    public boolean isShowPrice() {
        return this.isFree == 2 && this.price > 0;
    }
}
