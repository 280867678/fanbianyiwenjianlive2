package com.seven.movie.commonservice.lvideo.bean;

/* loaded from: classes10.dex */
public class CommentBean {
    private int avatarId;
    private String avatarUrl;
    private int commentCount;
    private String content;
    private int createTime;

    /* renamed from: id */
    private int f1944id;
    private boolean isUp;
    private boolean likeFlag;
    private int likeNum;
    private String nickName;
    private int reportNum;
    private int userId;
    private int userState;

    public boolean isUp() {
        return this.isUp;
    }

    public void setUp(boolean z) {
        this.isUp = z;
    }

    public int getAvatarId() {
        return this.avatarId;
    }

    public void setAvatarId(int i) {
        this.avatarId = i;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getId() {
        return this.f1944id;
    }

    public void setId(int i) {
        this.f1944id = i;
    }

    public boolean isLikeFlag() {
        return this.likeFlag;
    }

    public void setLikeFlag(boolean z) {
        this.likeFlag = z;
    }

    public int getLikeNum() {
        return this.likeNum;
    }

    public void setLikeNum(int i) {
        this.likeNum = i;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public int getReportNum() {
        return this.reportNum;
    }

    public void setReportNum(int i) {
        this.reportNum = i;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public int getUserState() {
        return this.userState;
    }

    public void setUserState(int i) {
        this.userState = i;
    }

    public int getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(int i) {
        this.createTime = i;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }
}
