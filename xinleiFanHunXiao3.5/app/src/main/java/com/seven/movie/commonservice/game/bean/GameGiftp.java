package com.seven.movie.commonservice.game.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0002J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\u0006\u0010$\u001a\u00020%J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006'"}, m104d2 = {"Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "", "imgUrl", "", "paramsSwitch", "", "subtitle", "targetType", "targetValue", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getParamsSwitch", "()I", "setParamsSwitch", "(I)V", "getSubtitle", "setSubtitle", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "getH5Url", "url", "hashCode", "toPBootADs", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "toString", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class GameGiftp {
    @Nullable
    private String imgUrl;
    private int paramsSwitch;
    @Nullable
    private String subtitle;
    private int targetType;
    @Nullable
    private String targetValue;

    public GameGiftp() {
        this(null, 0, null, 0, null, 31, null);
    }

    public static /* synthetic */ GameGiftp copy$default(GameGiftp gameGiftp, String str, int i, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = gameGiftp.imgUrl;
        }
        if ((i3 & 2) != 0) {
            i = gameGiftp.paramsSwitch;
        }
        if ((i3 & 4) != 0) {
            str2 = gameGiftp.subtitle;
        }
        if ((i3 & 8) != 0) {
            i2 = gameGiftp.targetType;
        }
        if ((i3 & 16) != 0) {
            str3 = gameGiftp.targetValue;
        }
        return gameGiftp.copy(str, i, str2, i2, str3);
    }

    @Nullable
    public final String component1() {
        return this.imgUrl;
    }

    public final int component2() {
        return this.paramsSwitch;
    }

    @Nullable
    public final String component3() {
        return this.subtitle;
    }

    public final int component4() {
        return this.targetType;
    }

    @Nullable
    public final String component5() {
        return this.targetValue;
    }

    @NotNull
    public final GameGiftp copy(@Nullable String str, int i, @Nullable String str2, int i2, @Nullable String str3) {
        return new GameGiftp(str, i, str2, i2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameGiftp)) {
            return false;
        }
        GameGiftp gameGiftp = (GameGiftp) obj;
        return Intrinsics.areEqual(this.imgUrl, gameGiftp.imgUrl) && this.paramsSwitch == gameGiftp.paramsSwitch && Intrinsics.areEqual(this.subtitle, gameGiftp.subtitle) && this.targetType == gameGiftp.targetType && Intrinsics.areEqual(this.targetValue, gameGiftp.targetValue);
    }

    public int hashCode() {
        String str = this.imgUrl;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.paramsSwitch) * 31;
        String str2 = this.subtitle;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.targetType) * 31;
        String str3 = this.targetValue;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "GameGiftp(imgUrl=" + this.imgUrl + ", paramsSwitch=" + this.paramsSwitch + ", subtitle=" + this.subtitle + ", targetType=" + this.targetType + ", targetValue=" + this.targetValue + ")";
    }

    public GameGiftp(@Nullable String str, int i, @Nullable String str2, int i2, @Nullable String str3) {
        this.imgUrl = str;
        this.paramsSwitch = i;
        this.subtitle = str2;
        this.targetType = i2;
        this.targetValue = str3;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final void setImgUrl(@Nullable String str) {
        this.imgUrl = str;
    }

    public final int getParamsSwitch() {
        return this.paramsSwitch;
    }

    public final void setParamsSwitch(int i) {
        this.paramsSwitch = i;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final int getTargetType() {
        return this.targetType;
    }

    public final void setTargetType(int i) {
        this.targetType = i;
    }

    public /* synthetic */ GameGiftp(String str, int i, String str2, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? null : str2, (i3 & 8) == 0 ? i2 : 0, (i3 & 16) != 0 ? null : str3);
    }

    @Nullable
    public final String getTargetValue() {
        return this.targetValue;
    }

    public final void setTargetValue(@Nullable String str) {
        this.targetValue = str;
    }

    @NotNull
    public final PBootADs toPBootADs() {
        PBootADs pBootADs = new PBootADs();
        pBootADs.setTargetType(this.targetType);
        pBootADs.setTargetValue(this.targetValue);
        pBootADs.setAndroidUrl(getH5Url(this.targetValue));
        pBootADs.setParamsSwitch(this.paramsSwitch);
        return pBootADs;
    }

    private final String getH5Url(String str) {
        boolean startsWith$default;
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url)");
        String str2 = null;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(emptyString, "http", false, 2, null);
        if (startsWith$default) {
            return str != null ? str : "";
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand != null) {
            str2 = sessionBrand.getH5DownUrl();
        }
        return Intrinsics.stringPlus(str2, str);
    }
}
