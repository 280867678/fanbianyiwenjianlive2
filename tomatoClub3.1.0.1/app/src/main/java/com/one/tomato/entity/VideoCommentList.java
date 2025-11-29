package com.one.tomato.entity;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public class VideoCommentList {
    private int articleId;
    private String avatar;
    private int commentId;
    private String commentTime;
    private String content;
    private String createTime;
    private String fromContent;
    private int goodNum;
    private int id;
    private boolean isReply;
    private int isThumbsUp;
    private int memberId;
    private String name;
    private int parentMemberId;
    private ArrayList<VideoCommentList> replyList;
    private int replyNum;
    private int replyStatus;
    private String toMemberAvatar;
    private int toMemberId;
    private String toMemberName;
    private Object type;

    public VideoCommentList() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoCommentList) && getId() == ((VideoCommentList) obj).getId();
    }

    public int getArticleId() {
        return this.articleId;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getCommentId() {
        return this.commentId;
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

    public String getFromContent() {
        return this.fromContent;
    }

    public int getGoodNum() {
        return this.goodNum;
    }

    public int getId() {
        return this.id;
    }

    public int getIsThumbsUp() {
        return this.isThumbsUp;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public String getName() {
        return this.name;
    }

    public int getParentMemberId() {
        return this.parentMemberId;
    }

    public ArrayList<VideoCommentList> getReplyList() {
        return this.replyList;
    }

    public int getReplyNum() {
        return this.replyNum;
    }

    public int getReplyStatus() {
        return this.replyStatus;
    }

    public String getToMemberAvatar() {
        return this.toMemberAvatar;
    }

    public int getToMemberId() {
        return this.toMemberId;
    }

    public String getToMemberName() {
        return this.toMemberName;
    }

    public Object getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(getId()));
    }

    public boolean isReply() {
        return this.isReply;
    }

    public void setArticleId(int i) {
        this.articleId = i;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCommentId(int i) {
        this.commentId = i;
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

    public void setFromContent(String str) {
        this.fromContent = str;
    }

    public void setGoodNum(int i) {
        this.goodNum = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsThumbsUp(int i) {
        this.isThumbsUp = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParentMemberId(int i) {
        this.parentMemberId = i;
    }

    public void setReply(boolean z) {
        this.isReply = z;
    }

    public void setReplyList(ArrayList<VideoCommentList> arrayList) {
        this.replyList = arrayList;
    }

    public void setReplyNum(int i) {
        this.replyNum = i;
    }

    public void setReplyStatus(int i) {
        this.replyStatus = i;
    }

    public void setToMemberAvatar(String str) {
        this.toMemberAvatar = str;
    }

    public void setToMemberId(int i) {
        this.toMemberId = i;
    }

    public void setToMemberName(String str) {
        this.toMemberName = str;
    }

    public void setType(Object obj) {
        this.type = obj;
    }

    public VideoCommentList(int i) {
        this.id = i;
    }
}
