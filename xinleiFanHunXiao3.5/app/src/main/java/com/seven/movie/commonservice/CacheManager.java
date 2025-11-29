package com.seven.movie.commonservice;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.p071im.service.IMBizService;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000f¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/commonservice/CacheManager;", "", "()V", "cleanIMCache", "", "cleanPlayUserLine", "cleanUserCache", "cleanUserSession", "cleanWalletSession", "fetchPlayerUserLine", "", "Lcom/seven/movie/commonservice/player/bean/PlayerUserLine;", "videoUrl", "", "fetchResolutionType", "", "selectPlayerUserLine", "userLineId", "setResolutionType", "resolutionType", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CacheManager {
    public static final CacheManager INSTANCE = new CacheManager();

    private CacheManager() {
    }

    public final void cleanUserCache() {
        cleanIMCache();
        cleanPlayUserLine();
        cleanWalletSession();
    }

    public final void cleanUserSession() {
        SessionManager.getDefault().cleanSessionUser();
    }

    public final void cleanIMCache() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.CHAT_BIZ_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.CHAT_BIZ_SERVICE)");
        ((IMBizService) convertServiceForUri).cleanIMCache();
    }

    public final void cleanWalletSession() {
        SessionManager.getDefault().clearWalletData();
    }

    @NotNull
    public final List<PlayerUserLine> fetchPlayerUserLine() {
        return new PlayerUserLine().getUserLine();
    }

    @NotNull
    public final List<PlayerUserLine> fetchPlayerUserLine(@NotNull String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        return new PlayerUserLine().getUserLine(videoUrl);
    }

    public final void selectPlayerUserLine(int i) {
        new PlayerUserLine().selectUserLine(i);
    }

    public final void cleanPlayUserLine() {
        new PlayerUserLine().clean();
    }

    public final int fetchResolutionType() {
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(VideoType.CACHE_RESOLUTION_TYPE);
        if (commonIntegerCache == 0) {
            return 1;
        }
        return commonIntegerCache;
    }

    public final void setResolutionType(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            SessionManager.getDefault().putCommonCache(VideoType.CACHE_RESOLUTION_TYPE, i);
        }
    }
}
