package com.seven.movie.player.app.service;

import com.common.use.util.Md5Utils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.systemsetting.service.MatchZipDomain;
import com.seven.movie.commonservice.utils.UrlParse;
import com.seven.movie.net.global.CryptoHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u0002J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/player/app/service/DownloadZip;", "", "zipUrlPath", "", "keyId", "(Ljava/lang/String;Ljava/lang/String;)V", "ZIP_KEY_TAG", "cacheData", "decryptBody", "content", "fetchCacheKey", "url", "fetchFile", "", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "fetchNetwork", "zipUrl", "putCacheFile", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class DownloadZip {
    private final String ZIP_KEY_TAG = "zkt_";
    private String keyId;
    private String zipUrlPath;

    public DownloadZip(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "zipUrlPath");
        Intrinsics.checkNotNullParameter(str2, "keyId");
        String str3 = "";
        this.zipUrlPath = str3;
        this.keyId = str3;
        this.zipUrlPath = str;
        this.keyId = str2;
    }

    private final String cacheData() {
        return SessionManager.getDefault().getCommonCache(fetchCacheKey(this.zipUrlPath));
    }

    private final void putCacheFile(String str) {
        Object obj;
        if (str != null) {
            if (str.length() != 0) {
                obj = null;
                if (obj != null) {
                    SessionManager.getDefault().putCommonCache(fetchCacheKey(this.zipUrlPath), str);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            SessionManager.getDefault().putCommonCache(fetchCacheKey(this.zipUrlPath), str);
        }
    }

    private final String fetchCacheKey(String str) {
        str = UrlParse.fetchPath(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.ZIP_KEY_TAG);
        stringBuilder.append(Md5Utils.to32Str(str));
        return stringBuilder.toString();
    }

    public final void fetchFile(@Nullable BizCallback<String> bizCallback) {
        if (StringUtils.isEmpty(this.zipUrlPath)) {
            if (bizCallback != null) {
                bizCallback.onError();
            }
            return;
        }
        Object cacheData = cacheData();
        if (StringUtils.isNotEmpty(cacheData)) {
            cacheData = cacheData != null ? decryptBody(cacheData, this.keyId) : null;
            if (bizCallback != null) {
                bizCallback.onSuccess(cacheData);
            }
            return;
        }
        String fetchSourceUrl = MatchZipDomain.getInstance().fetchSourceUrl(this.zipUrlPath);
        Intrinsics.checkNotNullExpressionValue(fetchSourceUrl, "resourceUrl");
        fetchNetwork(fetchSourceUrl, bizCallback);
    }

    private final void fetchNetwork(String str, BizCallback<String> bizCallback) {
        OkHttpManager.getInstance().request(str, new DownloadZip$fetchNetwork$1(this, str, bizCallback));
    }

    private final String decryptBody(String str, String str2) {
        if (StringUtils.isEmpty(str2)) {
            return str;
        }
        return new CryptoHelper().decryptBodyWithIV(str, Md5Utils.to16Str(str2));
    }
}
