package com.seven.movie.commonservice.content.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.content.bean.LVideoPage.VodTagMapsBean;
import java.util.List;

public class LVideoAddr {
    private int commentCount;
    private int duration;
    private int fullDuration;
    private Boolean hasBuy;
    private String ipfsPlayAddr;
    private int isLike;
    private int likeCount;
    private String playAddr;
    private int relation;
    private int rotate;
    private String shareHtmlAddr;
    private int showFull;
    private int size;
    private List<VodTagMapsBean> tagDTOS;
    private String title;
    private int upUId;
    private int vodLocationType;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<VodTagMapsBean> getTagDTOS() {
        return this.tagDTOS;
    }

    public void setTagDTOS(List<VodTagMapsBean> list) {
        this.tagDTOS = list;
    }

    public int getVodLocationType() {
        return this.vodLocationType;
    }

    public void setVodLocationType(int i) {
        this.vodLocationType = i;
    }

    public int getFullDuration() {
        return this.fullDuration;
    }

    public void setFullDuration(int i) {
        this.fullDuration = i;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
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

    public int getIsLike() {
        return this.isLike;
    }

    public void setIsLike(int i) {
        this.isLike = i;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public String getPlayAddr() {
        return StringUtils.emptyString(this.playAddr);
    }

    public void setPlayAddr(String str) {
        this.playAddr = str;
    }

    public int getRelation() {
        return this.relation;
    }

    public void setRelation(int i) {
        this.relation = i;
    }

    public boolean hasRelation() {
        int i = this.relation;
        if (i != 0) {
            if (i != 2) {
                return true;
            }
        }
        return false;
    }

    public boolean isLike() {
        return this.isLike == 1;
    }

    public int getShowFull() {
        return this.showFull;
    }

    public boolean isFullAddr() {
        return this.showFull == 0;
    }

    public void setShowFull(int i) {
        this.showFull = i;
    }

    public String getShareHtmlAddr() {
        return this.shareHtmlAddr;
    }

    public void setShareHtmlAddr(String str) {
        this.shareHtmlAddr = str;
    }

    public String getIpfsPlayAddr() {
        return this.ipfsPlayAddr;
    }

    public void setIpfsPlayAddr(String str) {
        this.ipfsPlayAddr = str;
    }

    public int getUpUId() {
        return this.upUId;
    }

    public void setUpUId(int i) {
        this.upUId = i;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public Boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(Boolean bool) {
        this.hasBuy = bool;
    }

    public boolean isBuy() {
        Boolean bool = this.hasBuy;
        return (bool == null || bool.booleanValue() || this.duration <= 10) ? false : true;
    }
}
