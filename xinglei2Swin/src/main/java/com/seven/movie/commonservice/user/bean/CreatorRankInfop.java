package com.seven.movie.commonservice.user.bean;

import com.seven.movie.commonservice.api.ApiConstant.CREATOR_RANK_TYPE;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.zzz.ipfssdk.CodeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0004H\u0002J\u0010\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0004H\u0002J\u000e\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\nJ\u0006\u00105\u001a\u00020\u0004J\u000e\u00106\u001a\u00020\u00102\u0006\u00104\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001a\u0010-\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00067"}, d2 = {"Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "", "()V", "avatarId", "", "getAvatarId", "()I", "setAvatarId", "(I)V", "avatarPath", "", "getAvatarPath", "()Ljava/lang/String;", "setAvatarPath", "(Ljava/lang/String;)V", "createFlag", "", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "fans", "getFans", "setFans", "incomeIn", "getIncomeIn", "setIncomeIn", "incomeOut", "getIncomeOut", "setIncomeOut", "nickname", "getNickname", "setNickname", "playNum", "getPlayNum", "setPlayNum", "rank", "getRank", "setRank", "userId", "getUserId", "setUserId", "vipType", "getVipType", "setVipType", "workNum", "getWorkNum", "setWorkNum", "getMoneyNum", "num", "getNum", "getTypeName", "rankType", "getUserType", "isConsumer", "CommonService_release"}, k = 1, mv = {1, 4, 0})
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
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            return String.valueOf(i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        double d = (double) i;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("万");
        return stringBuilder.toString();
    }

    private final String getMoneyNum(int i) {
        if (i <= 999900) {
            double d = (double) i;
            Double.isNaN(d);
            i = MoneyUtils.keepNumDigits(Double.valueOf(d / 100.0d), 2);
            Intrinsics.checkNotNullExpressionValue(i, "MoneyUtils.keepNumDigits(num.toDouble()/100.0,2)");
            return i;
        }
        StringBuilder stringBuilder = new StringBuilder();
        double d2 = (double) i;
        Double.isNaN(d2);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d2 / 1000000.0d), 1));
        stringBuilder.append("万");
        return stringBuilder.toString();
    }

    public final int getUserType() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }

    @NotNull
    public final String getTypeName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "rankType");
        switch (str.hashCode()) {
            case -1538525387:
                if (str.equals(CREATOR_RANK_TYPE.POPULARITY) != null) {
                    str = new StringBuilder();
                    str.append(getNum(this.playNum));
                    str.append("次播放");
                    return str.toString();
                }
                break;
            case 2150336:
                if (str.equals(CREATOR_RANK_TYPE.FANS) != null) {
                    str = new StringBuilder();
                    str.append(getNum(this.fans));
                    str.append("粉丝");
                    return str.toString();
                }
                break;
            case 214856694:
                if (str.equals(CREATOR_RANK_TYPE.CONSUMER) != null) {
                    str = new StringBuilder();
                    str.append(getMoneyNum(this.incomeOut));
                    str.append('元');
                    return str.toString();
                }
                break;
            case 1996218127:
                if (str.equals(CREATOR_RANK_TYPE.MAKE_MONEY) != null) {
                    str = new StringBuilder();
                    str.append(getMoneyNum(this.incomeIn));
                    str.append('元');
                    return str.toString();
                }
                break;
            default:
                break;
        }
        return "元";
    }

    public final boolean isConsumer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "rankType");
        if (str.hashCode() == 214856694) {
            if (str.equals(CREATOR_RANK_TYPE.CONSUMER) != null) {
                return true;
            }
        }
        return null;
    }
}
