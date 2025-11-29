package com.seven.movie.commonservice.user.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0004H\u0002J\u0010\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0004H\u0002J\u000e\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\nJ\u0006\u00105\u001a\u00020\u0004J\u000e\u00106\u001a\u00020\u00102\u0006\u00104\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001a\u0010-\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00067"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "", "()V", "avatarId", "", "getAvatarId", "()I", "setAvatarId", "(I)V", "avatarPath", "", "getAvatarPath", "()Ljava/lang/String;", "setAvatarPath", "(Ljava/lang/String;)V", "createFlag", "", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "fans", "getFans", "setFans", "incomeIn", "getIncomeIn", "setIncomeIn", "incomeOut", "getIncomeOut", "setIncomeOut", "nickname", "getNickname", "setNickname", "playNum", "getPlayNum", "setPlayNum", "rank", "getRank", "setRank", "userId", "getUserId", "setUserId", "vipType", "getVipType", "setVipType", "workNum", "getWorkNum", "setWorkNum", "getMoneyNum", "num", "getNum", "getTypeName", "rankType", "getUserType", "isConsumer", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CreatorRankInfop {
    private int avatarId;
    @Nullable
    private String avatarPath;
    private boolean createFlag;
    private int fans;
    private int incomeIn;
    private int incomeOut;
    @Nullable
    private String nickname;
    private int playNum;
    private int rank;
    private int userId;
    private int vipType;
    private int workNum;

    public final int getAvatarId() {
        return this.avatarId;
    }

    public final void setAvatarId(int i) {
        this.avatarId = i;
    }

    @Nullable
    public final String getAvatarPath() {
        return this.avatarPath;
    }

    public final void setAvatarPath(@Nullable String str) {
        this.avatarPath = str;
    }

    public final int getFans() {
        return this.fans;
    }

    public final void setFans(int i) {
        this.fans = i;
    }

    public final int getIncomeIn() {
        return this.incomeIn;
    }

    public final void setIncomeIn(int i) {
        this.incomeIn = i;
    }

    public final int getIncomeOut() {
        return this.incomeOut;
    }

    public final void setIncomeOut(int i) {
        this.incomeOut = i;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final int getPlayNum() {
        return this.playNum;
    }

    public final void setPlayNum(int i) {
        this.playNum = i;
    }

    public final int getRank() {
        return this.rank;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final int getWorkNum() {
        return this.workNum;
    }

    public final void setWorkNum(int i) {
        this.workNum = i;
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

    private final String getNum(int i) {
        if (i <= 9999) {
            return String.valueOf(i);
        }
        StringBuilder sb = new StringBuilder();
        double d = i;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("万");
        return sb.toString();
    }

    private final String getMoneyNum(int i) {
        if (i <= 999900) {
            double d = i;
            Double.isNaN(d);
            String keepNumDigits = MoneyUtils.keepNumDigits(Double.valueOf(d / 100.0d), 2);
            Intrinsics.checkNotNullExpressionValue(keepNumDigits, "MoneyUtils.keepNumDigits(num.toDouble()/100.0,2)");
            return keepNumDigits;
        }
        StringBuilder sb = new StringBuilder();
        double d2 = i;
        Double.isNaN(d2);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d2 / 1000000.0d), 1));
        sb.append("万");
        return sb.toString();
    }

    public final int getUserType() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }

    @NotNull
    public final String getTypeName(@NotNull String rankType) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        switch (rankType.hashCode()) {
            case -1538525387:
                if (!rankType.equals(ApiConstant.CREATOR_RANK_TYPE.POPULARITY)) {
                    return "元";
                }
                return getNum(this.playNum) + "次播放";
            case 2150336:
                if (!rankType.equals(ApiConstant.CREATOR_RANK_TYPE.FANS)) {
                    return "元";
                }
                return getNum(this.fans) + "粉丝";
            case 214856694:
                if (!rankType.equals(ApiConstant.CREATOR_RANK_TYPE.CONSUMER)) {
                    return "元";
                }
                return getMoneyNum(this.incomeOut) + (char) 20803;
            case 1996218127:
                if (!rankType.equals(ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY)) {
                    return "元";
                }
                return getMoneyNum(this.incomeIn) + (char) 20803;
            default:
                return "元";
        }
    }

    public final boolean isConsumer(@NotNull String rankType) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        return rankType.hashCode() == 214856694 && rankType.equals(ApiConstant.CREATOR_RANK_TYPE.CONSUMER);
    }
}
