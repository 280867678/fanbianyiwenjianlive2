package com.one.tomato.entity;

/* loaded from: classes.dex */
public class MessagePermission {
    private int articleFlag;
    private int commentFlag;
    private String createTime;
    private int id;
    private int interactiveMsg;
    private int memberId;
    private int noticeMsg;
    private int replyFlag;
    private int systemMsg;

    public int getArticleFlag() {
        return this.articleFlag;
    }

    public int getCommentFlag() {
        return this.commentFlag;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public int getId() {
        return this.id;
    }

    public int getInteractiveMsg() {
        return this.interactiveMsg;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public int getNoticeMsg() {
        return this.noticeMsg;
    }

    public int getReplyFlag() {
        return this.replyFlag;
    }

    public int getSystemMsg() {
        return this.systemMsg;
    }

    public void setArticleFlag(int i) {
        this.articleFlag = i;
    }

    public void setCommentFlag(int i) {
        this.commentFlag = i;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setInteractiveMsg(int i) {
        this.interactiveMsg = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setNoticeMsg(int i) {
        this.noticeMsg = i;
    }

    public void setReplyFlag(int i) {
        this.replyFlag = i;
    }

    public void setSystemMsg(int i) {
        this.systemMsg = i;
    }
}
