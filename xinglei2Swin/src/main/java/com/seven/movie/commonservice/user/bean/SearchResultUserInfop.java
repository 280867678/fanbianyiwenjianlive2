package com.seven.movie.commonservice.user.bean;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.CodeState;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b!\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020\u0004H\u0002J\u0006\u0010+\u001a\u00020\u0004J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\nH\u0002J\u0006\u0010.\u001a\u00020\nJ\b\u0010/\u001a\u00020\u0004H\u0002J\u0006\u00100\u001a\u00020\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001a\u0010$\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001a\u0010'\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000e¨\u00061"}, d2 = {"Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "", "()V", "avatarUrl", "", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "count", "", "getCount", "()I", "setCount", "(I)V", "createFlag", "", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "fansCount", "getFansCount", "setFansCount", "longCount", "getLongCount", "setLongCount", "nickName", "getNickName", "setNickName", "relation", "getRelation", "setRelation", "shortCount", "getShortCount", "setShortCount", "upUid", "getUpUid", "setUpUid", "vipType", "getVipType", "setVipType", "getFans", "getFansAndWorksInfo", "getNum", "num", "getUserType", "getWorks", "isShowAttention", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class SearchResultUserInfop {
    @Nullable
    private String avatarUrl;
    private int count;
    private boolean createFlag;
    private int fansCount;
    private int longCount;
    @Nullable
    private String nickName;
    private int relation;
    private int shortCount;
    private int upUid;
    private int vipType;

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final int getFansCount() {
        return this.fansCount;
    }

    public final void setFansCount(int i) {
        this.fansCount = i;
    }

    public final int getLongCount() {
        return this.longCount;
    }

    public final void setLongCount(int i) {
        this.longCount = i;
    }

    @Nullable
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@Nullable String str) {
        this.nickName = str;
    }

    public final int getShortCount() {
        return this.shortCount;
    }

    public final void setShortCount(int i) {
        this.shortCount = i;
    }

    public final int getUpUid() {
        return this.upUid;
    }

    public final void setUpUid(int i) {
        this.upUid = i;
    }

    public final int getRelation() {
        return this.relation;
    }

    public final void setRelation(int i) {
        this.relation = i;
    }

    public final boolean getCreateFlag() {
        return this.createFlag;
    }

    public final void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public final int getVipType() {
        return this.vipType;
    }

    public final void setVipType(int i) {
        this.vipType = i;
    }

    public final int getUserType() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }

    private final String getFans() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getNum(this.fansCount));
        stringBuilder.append("个粉丝");
        return stringBuilder.toString();
    }

    private final String getWorks() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getNum(this.count));
        stringBuilder.append("个作品");
        return stringBuilder.toString();
    }

    @NotNull
    public final String getFansAndWorksInfo() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getFans());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_TWO);
        stringBuilder.append(getWorks());
        return stringBuilder.toString();
    }

    private final String getNum(int i) {
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            return String.valueOf(i);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[1];
        double d = (double) ((float) i);
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 10000.0d);
        i = String.format("%.1fw", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(i, "java.lang.String.format(format, *args)");
        return i;
    }

    public final boolean isShowAttention() {
        int i = this.relation;
        if (i != 0) {
            if (i != 2) {
                return false;
            }
        }
        return true;
    }
}
