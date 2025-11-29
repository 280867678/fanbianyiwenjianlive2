package com.one.tomato.entity;

/* loaded from: classes.dex */
public class ReplysVoListBean {
    private int articleId;
    private int commentId;
    private String createTimeStr;
    private String fromMemberAvatar;
    private String fromMemberName;
    private int fromUserId;
    private String fromUserMsg;
    private int id;
    private int isLouzhu;
    private int memberId;
    private String replyMsg;
    private int replyType;
    private String secImageUrl;
    private int sendStatus;
    private int status;
    private String toMemberName;
    private int toUserId;
    private String uploadUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplysVoListBean)) {
            return false;
        }
        ReplysVoListBean replysVoListBean = (ReplysVoListBean) obj;
        return this == replysVoListBean || this.id == replysVoListBean.getId();
    }

    public int getArticleId() {
        return this.articleId;
    }

    public int getCommentId() {
        return this.commentId;
    }

    public String getCreateTimeStr() {
        return this.createTimeStr;
    }

    public String getFromMemberAvatar() {
        return this.fromMemberAvatar;
    }

    public String getFromMemberName() {
        return this.fromMemberName;
    }

    public int getFromUserId() {
        return this.fromUserId;
    }

    public String getFromUserMsg() {
        return this.fromUserMsg;
    }

    public int getId() {
        return this.id;
    }

    public int getIsLouzhu() {
        return this.isLouzhu;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public String getReplyMsg() {
        return this.replyMsg;
    }

    public int getReplyType() {
        return this.replyType;
    }

    public String getSecImageUrl() {
        return this.secImageUrl;
    }

    public int getSendStatus() {
        return this.sendStatus;
    }

    public int getStatus() {
        return this.status;
    }

    public String getToMemberName() {
        return this.toMemberName;
    }

    public int getToUserId() {
        return this.toUserId;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        return this.id;
    }

    public void setArticleId(int i) {
        this.articleId = i;
    }

    public void setCommentId(int i) {
        this.commentId = i;
    }

    public void setCreateTimeStr(String str) {
        this.createTimeStr = str;
    }

    public void setFromMemberAvatar(String str) {
        this.fromMemberAvatar = str;
    }

    public void setFromMemberName(String str) {
        this.fromMemberName = str;
    }

    public void setFromUserId(int i) {
        this.fromUserId = i;
    }

    public void setFromUserMsg(String str) {
        this.fromUserMsg = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsLouzhu(int i) {
        this.isLouzhu = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setReplyMsg(String str) {
        this.replyMsg = str;
    }

    public void setReplyType(int i) {
        this.replyType = i;
    }

    public void setSecImageUrl(String str) {
        this.secImageUrl = str;
    }

    public void setSendStatus(int i) {
        this.sendStatus = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setToMemberName(String str) {
        this.toMemberName = str;
    }

    public void setToUserId(int i) {
        this.toUserId = i;
    }

    public void setUploadUrl(String str) {
        this.uploadUrl = str;
    }
}
