package com.seven.movie.home.mvp.p080ui.utils;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\u00020\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/utils/PlayerTransform;", "", "()V", "checkClarity", "", "resolution", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "checkLiveUrl", "", "url", "getPosition", "", AopConstants.TIME_KEY, "position", "getVideoRes", "resolutionType", "getVideoSize", "pVideoAddr", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "hasFree", "sizeMap", "", "provideUrl", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.utils.PlayerTransform */
/* loaded from: classes12.dex */
public final class PlayerTransform {
    public static final PlayerTransform INSTANCE = new PlayerTransform();

    @Nullable
    public final String getVideoRes(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VideoType.TYPE_V360P_RESOLUTION : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : VideoType.TYPE_V360P_RESOLUTION;
    }

    public final boolean hasFree(@Nullable Map<String, String> map) {
        return map != null;
    }

    private PlayerTransform() {
    }

    @Nullable
    public final String provideUrl(int i, @NotNull PVideoAddr pVideoAddr) {
        Intrinsics.checkNotNullParameter(pVideoAddr, "pVideoAddr");
        if (i == 1) {
            SessionManager sessionManager = SessionManager.getDefault();
            VideoType m3u8FormatMap = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap, "pVideoAddr.m3u8FormatMap");
            return sessionManager.getVideoHost(m3u8FormatMap.getV360P());
        } else if (i == 2) {
            SessionManager sessionManager2 = SessionManager.getDefault();
            VideoType m3u8FormatMap2 = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap2, "pVideoAddr.m3u8FormatMap");
            return sessionManager2.getVideoHost(m3u8FormatMap2.getV480P());
        } else if (i == 3) {
            SessionManager sessionManager3 = SessionManager.getDefault();
            VideoType m3u8FormatMap3 = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap3, "pVideoAddr.m3u8FormatMap");
            return sessionManager3.getVideoHost(m3u8FormatMap3.getV720P());
        } else if (i == 4) {
            SessionManager sessionManager4 = SessionManager.getDefault();
            VideoType m3u8FormatMap4 = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap4, "pVideoAddr.m3u8FormatMap");
            return sessionManager4.getVideoHost(m3u8FormatMap4.getV1080P());
        } else if (i != 5) {
            SessionManager sessionManager5 = SessionManager.getDefault();
            VideoType m3u8FormatMap5 = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap5, "pVideoAddr.m3u8FormatMap");
            return sessionManager5.getVideoHost(m3u8FormatMap5.getV360P());
        } else {
            SessionManager sessionManager6 = SessionManager.getDefault();
            VideoType m3u8FormatMap6 = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(m3u8FormatMap6, "pVideoAddr.m3u8FormatMap");
            return sessionManager6.getVideoHost(m3u8FormatMap6.getFree());
        }
    }

    @Nullable
    public final String getVideoSize(int i, @NotNull PVideoAddr pVideoAddr) {
        Intrinsics.checkNotNullParameter(pVideoAddr, "pVideoAddr");
        if (pVideoAddr.getSizeMap() == null) {
            return "0";
        }
        if (i == 1) {
            VideoSize sizeMap = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(sizeMap, "pVideoAddr.sizeMap");
            return String.valueOf(sizeMap.getV360P());
        } else if (i == 2) {
            VideoSize sizeMap2 = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(sizeMap2, "pVideoAddr.sizeMap");
            return String.valueOf(sizeMap2.getV480P());
        } else if (i == 3) {
            VideoSize sizeMap3 = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(sizeMap3, "pVideoAddr.sizeMap");
            return String.valueOf(sizeMap3.getV720P());
        } else if (i != 4) {
            VideoSize sizeMap4 = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(sizeMap4, "pVideoAddr.sizeMap");
            return String.valueOf(sizeMap4.getV360P());
        } else {
            VideoSize sizeMap5 = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(sizeMap5, "pVideoAddr.sizeMap");
            return String.valueOf(sizeMap5.getV1080P());
        }
    }

    public final boolean checkClarity(@NotNull ResourceEntity resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (resolution.getResolution() == 1) {
            return true;
        }
        if (sessionUser == null || !(!Intrinsics.areEqual("", resolution.getUrl()))) {
            return false;
        }
        if (resolution.getResolution() == 2 && sessionUser.isHdHigh()) {
            return true;
        }
        if (resolution.getResolution() != 3 || !sessionUser.isFullHdHigh()) {
            return resolution.getResolution() == 4 && sessionUser.isHigh();
        }
        return true;
    }

    public final int getPosition(@NotNull String time, int i) {
        Intrinsics.checkNotNullParameter(time, "time");
        int i2 = i * 1000;
        if (!StringUtils.isNotEmpty(time)) {
            return i2;
        }
        try {
            return Integer.parseInt(time);
        } catch (Exception e) {
            e.printStackTrace();
            return i2;
        }
    }

    @NotNull
    public final String checkLiveUrl(@NotNull String url) {
        boolean contains;
        Intrinsics.checkNotNullParameter(url, "url");
        contains = StringsKt__StringsKt.contains((CharSequence) url, (CharSequence) "/_s3/", false);
        if (!contains) {
            return url;
        }
        return url + "#SearchImg";
    }
}
