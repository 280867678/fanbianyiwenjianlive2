package com.seven.movie.commonservice.comment.bean;

import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010F\u001a\u00020\u0004J\u0006\u0010G\u001a\u00020*J\u0006\u0010H\u001a\u00020*J\u0006\u0010I\u001a\u00020JR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001c\u00101\u001a\u00020\u00048FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR\u001a\u00104\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\u000eR\u001a\u00107\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010\bR\u001a\u0010:\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\f\"\u0004\b<\u0010\u000eR\u001a\u0010=\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0006\"\u0004\b?\u0010\bR\u001a\u0010@\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0006\"\u0004\bB\u0010\bR\u001a\u0010C\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0006\"\u0004\bE\u0010\b¨\u0006K"}, m104d2 = {"Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "", "()V", "avatarId", "", "getAvatarId", "()I", "setAvatarId", "(I)V", "avatarUrl", "", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "childComment", "getChildComment", "()Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "setChildComment", "(Lcom/seven/movie/commonservice/comment/bean/PQueryComment;)V", "childCommentCount", "getChildCommentCount", "setChildCommentCount", "commentCount", "getCommentCount", "setCommentCount", "communityUserId", "getCommunityUserId", "setCommunityUserId", UriUtil.LOCAL_CONTENT_SCHEME, "getContent", "setContent", "createTime", "", "getCreateTime", "()J", "setCreateTime", "(J)V", "id", "getId", "setId", "isUp", "", "()Z", "setUp", "(Z)V", "likeFlag", "getLikeFlag", "setLikeFlag", "likeNum", "getLikeNum", "setLikeNum", "nickName", "getNickName", "setNickName", "reportNum", "getReportNum", "setReportNum", "toNickName", "getToNickName", "setToNickName", "userId", "getUserId", "setUserId", "userState", "getUserState", "setUserState", "vipType", "getVipType", "setVipType", "getUserType", "isDeletePermission", "isSelf", "likeComment", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PQueryComment {
    private int avatarId;
    @Nullable
    private PQueryComment childComment;
    private int childCommentCount;
    private int commentCount;
    private long createTime;

    /* renamed from: id */
    private int f1914id;
    private boolean isUp;
    private boolean likeFlag;
    private int likeNum;
    private int reportNum;
    private int userId;
    private int userState;
    private int vipType;
    @NotNull
    private String avatarUrl = "";
    @NotNull
    private String content = "";
    @NotNull
    private String nickName = "";
    @NotNull
    private String toNickName = "";
    private int communityUserId = -1;

    public final int getId() {
        return this.f1914id;
    }

    public final void setId(int i) {
        this.f1914id = i;
    }

    public final int getAvatarId() {
        return this.avatarId;
    }

    public final void setAvatarId(int i) {
        this.avatarId = i;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarUrl = str;
    }

    public final int getChildCommentCount() {
        return this.childCommentCount;
    }

    public final void setChildCommentCount(int i) {
        this.childCommentCount = i;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final void setCommentCount(int i) {
        this.commentCount = i;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final boolean isUp() {
        return this.isUp;
    }

    public final void setUp(boolean z) {
        this.isUp = z;
    }

    public final boolean getLikeFlag() {
        return this.likeFlag;
    }

    public final void setLikeFlag(boolean z) {
        this.likeFlag = z;
    }

    public final void setLikeNum(int i) {
        this.likeNum = i;
    }

    public final int getLikeNum() {
        int i = this.likeNum;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    @NotNull
    public final String getToNickName() {
        return this.toNickName;
    }

    public final void setToNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toNickName = str;
    }

    public final int getReportNum() {
        return this.reportNum;
    }

    public final void setReportNum(int i) {
        this.reportNum = i;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final int getUserState() {
        return this.userState;
    }

    public final void setUserState(int i) {
        this.userState = i;
    }

    public final int getVipType() {
        return this.vipType;
    }

    public final void setVipType(int i) {
        this.vipType = i;
    }

    public final int getCommunityUserId() {
        return this.communityUserId;
    }

    public final void setCommunityUserId(int i) {
        this.communityUserId = i;
    }

    public final int getUserType() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }

    public final void likeComment() {
        if (this.likeFlag) {
            this.likeFlag = false;
            this.likeNum = getLikeNum() - 1;
            return;
        }
        this.likeFlag = true;
        this.likeNum = getLikeNum() + 1;
    }

    @Nullable
    public final PQueryComment getChildComment() {
        return this.childComment;
    }

    public final void setChildComment(@Nullable PQueryComment pQueryComment) {
        this.childComment = pQueryComment;
    }

    public final boolean isSelf() {
        return this.userId == this.communityUserId;
    }

    public final boolean isDeletePermission() {
        int i = this.userId;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        return i == sessionManager.getUserId();
    }
}
