package com.seven.movie.home.mvp.ui.utils;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\u00020\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/home/mvp/ui/utils/PlayerTransform;", "", "()V", "checkClarity", "", "resolution", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "checkLiveUrl", "", "url", "getPosition", "", "time", "position", "getVideoRes", "resolutionType", "getVideoSize", "pVideoAddr", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "hasFree", "sizeMap", "", "provideUrl", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PlayerTransform {
    public static final PlayerTransform INSTANCE = new PlayerTransform();

    @Nullable
    public final String getVideoRes(int i) {
        String str = VideoType.TYPE_V360P_RESOLUTION;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? str : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : str;
    }

    public final boolean hasFree(@Nullable Map<String, String> map) {
        return map != null;
    }

    private PlayerTransform() {
    }

    @Nullable
    public final String provideUrl(int i, @NotNull PVideoAddr pVideoAddr) {
        Intrinsics.checkNotNullParameter(pVideoAddr, "pVideoAddr");
        String str = "pVideoAddr.m3u8FormatMap";
        if (i == 1) {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getV360P());
        } else if (i == 2) {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getV480P());
        } else if (i == 3) {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getV720P());
        } else if (i == 4) {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getV1080P());
        } else if (i != 5) {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getV360P());
        } else {
            i = SessionManager.getDefault();
            pVideoAddr = pVideoAddr.getM3u8FormatMap();
            Intrinsics.checkNotNullExpressionValue(pVideoAddr, str);
            return i.getVideoHost(pVideoAddr.getFree());
        }
    }

    @Nullable
    public final String getVideoSize(int i, @NotNull PVideoAddr pVideoAddr) {
        Intrinsics.checkNotNullParameter(pVideoAddr, "pVideoAddr");
        if (pVideoAddr.getSizeMap() == null) {
            return "0";
        }
        String str = "pVideoAddr.sizeMap";
        if (i == 1) {
            i = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(i, str);
            return String.valueOf(i.getV360P());
        } else if (i == 2) {
            i = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(i, str);
            return String.valueOf(i.getV480P());
        } else if (i == 3) {
            i = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(i, str);
            return String.valueOf(i.getV720P());
        } else if (i != 4) {
            i = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(i, str);
            return String.valueOf(i.getV360P());
        } else {
            i = pVideoAddr.getSizeMap();
            Intrinsics.checkNotNullExpressionValue(i, str);
            return String.valueOf(i.getV1080P());
        }
    }

    public final boolean checkClarity(@NotNull ResourceEntity resourceEntity) {
        Intrinsics.checkNotNullParameter(resourceEntity, "resolution");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (resourceEntity.getResolution() == 1) {
            return true;
        }
        if (sessionUser != null) {
            if ((Intrinsics.areEqual("", resourceEntity.getUrl()) ^ 1) != 0) {
                if (resourceEntity.getResolution() == 2 && sessionUser.isHdHigh()) {
                    return true;
                }
                if (resourceEntity.getResolution() == 3 && sessionUser.isFullHdHigh()) {
                    return true;
                }
                if (resourceEntity.getResolution() == 4 && sessionUser.isHigh() != null) {
                    return true;
                }
            }
        }
        return null;
    }

    public final int getPosition(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, AopConstants.TIME_KEY);
        i *= 1000;
        if (StringUtils.isNotEmpty(str)) {
            try {
                i = Integer.parseInt(str);
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
        return i;
    }

    @NotNull
    public final String checkLiveUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        if (!StringsKt.contains(str, "/_s3/", false)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("#SearchImg");
        return stringBuilder.toString();
    }
}
