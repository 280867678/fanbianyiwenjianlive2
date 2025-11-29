package com.one.tomato.entity;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class CommentList implements Serializable {
    private int articleId;
    private String avatar;
    private String commentTime;
    private String content;
    private String createTime;
    private int goodNum;
    private Object hotCommentList;
    private int id;
    private boolean isGold;
    private int isLouzhu;
    private int isThumbDown;
    private int isThumbUp;
    private int loadStatus;
    private int memberId;
    private String memberName;
    private int pointOnNum;
    private int replyCount;
    private List<ReplysVoListBean> replysVoList;
    private String secImageUrl;
    private int sendStatus;
    private String sex;
    private String status;
    private String uploadUrl;

    public CommentList(int i) {
        this.loadStatus = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentList)) {
            return false;
        }
        CommentList commentList = (CommentList) obj;
        return this == commentList || this.id == commentList.getId();
    }

    public int getArticleId() {
        return this.articleId;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getCommentTime() {
        return this.commentTime;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public int getGoodNum() {
        return this.goodNum;
    }

    public Object getHotCommentList() {
        return this.hotCommentList;
    }

    public int getId() {
        return this.id;
    }

    public int getIsLouzhu() {
        return this.isLouzhu;
    }

    public int getIsThumbDown() {
        return this.isThumbDown;
    }

    public int getIsThumbUp() {
        return this.isThumbUp;
    }

    public int getLoadStatus() {
        return this.loadStatus;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public String getMemberName() {
        return this.memberName;
    }

    public int getPointOnNum() {
        return this.pointOnNum;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public List<ReplysVoListBean> getReplysVoList() {
        return this.replysVoList;
    }

    public String getSecImageUrl() {
        return this.secImageUrl;
    }

    public int getSendStatus() {
        return this.sendStatus;
    }

    public String getSex() {
        return this.sex;
    }

    public String getStatus() {
        return this.status;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean isGold() {
        return this.isGold;
    }

    public void setArticleId(int i) {
        this.articleId = i;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCommentTime(String str) {
        this.commentTime = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setGold(boolean z) {
        this.isGold = z;
    }

    public void setGoodNum(int i) {
        this.goodNum = i;
    }

    public void setHotCommentList(Object obj) {
        this.hotCommentList = obj;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsLouzhu(int i) {
        this.isLouzhu = i;
    }

    public void setIsThumbDown(int i) {
        this.isThumbDown = i;
    }

    public void setIsThumbUp(int i) {
        this.isThumbUp = i;
    }

    public void setLoadStatus(int i) {
        this.loadStatus = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setMemberName(String str) {
        this.memberName = str;
    }

    public void setPointOnNum(int i) {
        this.pointOnNum = i;
    }

    public void setReplyCount(int i) {
        this.replyCount = i;
    }

    public void setReplysVoList(List<ReplysVoListBean> list) {
        this.replysVoList = list;
    }

    public void setSecImageUrl(String str) {
        this.secImageUrl = str;
    }

    public void setSendStatus(int i) {
        this.sendStatus = i;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setUploadUrl(String str) {
        this.uploadUrl = str;
    }

    public CommentList() {
    }

    public CommentList(int i, int i2) {
        this.loadStatus = i;
        this.id = i2;
    }
}
