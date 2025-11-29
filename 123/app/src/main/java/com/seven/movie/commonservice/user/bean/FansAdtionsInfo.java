package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class FansAdtionsInfo {
    public static final int MESSAGE = 2;
    public static final int VIDEO = 1;
    private int commentId;
    private int id;
    private int likeType;
    private String path;
    private int vodInfoCommentId;

    public int getCommentId() {
        return this.commentId;
    }

    public void setCommentId(int i) {
        this.commentId = i;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getVodInfoCommentId() {
        return this.vodInfoCommentId;
    }

    public void setVodInfoCommentId(int i) {
        this.vodInfoCommentId = i;
    }

    public int getLikeType() {
        return this.likeType;
    }

    public void setLikeType(int i) {
        this.likeType = i;
    }
}
