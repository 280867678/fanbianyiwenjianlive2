package com.seven.movie.player.app.service;

import com.common.use.util.Md5Utils;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.systemsetting.service.MatchZipDomain;
import com.seven.movie.commonservice.utils.UrlParse;
import com.seven.movie.net.global.CryptoHelper;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u0002J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/player/app/service/DownloadZip;", "", "zipUrlPath", "", "keyId", "(Ljava/lang/String;Ljava/lang/String;)V", "ZIP_KEY_TAG", "cacheData", "decryptBody", UriUtil.LOCAL_CONTENT_SCHEME, "fetchCacheKey", "url", "fetchFile", "", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "fetchNetwork", "zipUrl", "putCacheFile", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class DownloadZip {
    private final String ZIP_KEY_TAG = "zkt_";
    private String keyId;
    private String zipUrlPath;

    public DownloadZip(@NotNull String zipUrlPath, @NotNull String keyId) {
        Intrinsics.checkNotNullParameter(zipUrlPath, "zipUrlPath");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        this.zipUrlPath = "";
        this.keyId = "";
        this.zipUrlPath = zipUrlPath;
        this.keyId = keyId;
    }

    private final String cacheData() {
        return SessionManager.getDefault().getCommonCache(fetchCacheKey(this.zipUrlPath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void putCacheFile(String str) {
        if (!(str == null || str.length() == 0)) {
            SessionManager.getDefault().putCommonCache(fetchCacheKey(this.zipUrlPath), str);
        }
    }

    private final String fetchCacheKey(String str) {
        String fetchPath = UrlParse.fetchPath(str);
        return this.ZIP_KEY_TAG + Md5Utils.to32Str(fetchPath);
    }

    public final void fetchFile(@Nullable BizCallback<String> bizCallback) {
        boolean startsWith$default;
        String decryptBody;
        if (!StringUtils.isEmpty(this.zipUrlPath)) {
            String cacheData = cacheData();
            if (StringUtils.isNotEmpty(cacheData)) {
                if (cacheData != null) {
                    try {
                        decryptBody = decryptBody(cacheData, this.keyId);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    decryptBody = null;
                }
                if (bizCallback != null) {
                    bizCallback.onSuccess(decryptBody);
                    return;
                }
                return;
            }
            String resourceUrl = MatchZipDomain.getInstance().fetchSourceUrl(this.zipUrlPath);
            Intrinsics.checkNotNullExpressionValue(resourceUrl, "resourceUrl");
            startsWith$default = StringsKt__StringsJVMKt.startsWith$default(resourceUrl, "http", false, 2, null);
            if (!startsWith$default) {
                resourceUrl = HImageConfig.getImgUrlNoMBack(this.zipUrlPath);
            }
            String resourceUrl2 = MatchZipDomain.getInstance().filterZipUrl(resourceUrl);
            Intrinsics.checkNotNullExpressionValue(resourceUrl2, "resourceUrl");
            fetchNetwork(resourceUrl2, bizCallback);
        } else if (bizCallback != null) {
            bizCallback.onError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchNetwork(final String str, final BizCallback<String> bizCallback) {
        OkHttpManager.getInstance().request(str, new Callback() { // from class: com.seven.movie.player.app.service.DownloadZip$fetchNetwork$1
            @Override // okhttp3.Callback
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                String changeSourceUrl = MatchZipDomain.getInstance().changeSourceUrl(str);
                Timber.Tree tag = Timber.tag("DownloadZip");
                tag.mo18i("change zip url: " + changeSourceUrl, new Object[0]);
                if (StringUtils.isEmpty(changeSourceUrl)) {
                    e.printStackTrace();
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onError("文件下载失败!" + e.getMessage());
                        return;
                    }
                    return;
                }
                DownloadZip.this.fetchNetwork(str, bizCallback);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x005a A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:4:0x0017, B:6:0x004e, B:12:0x005a, B:14:0x005e, B:15:0x0065, B:17:0x007a), top: B:34:0x0017 }] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0065 A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:4:0x0017, B:6:0x004e, B:12:0x005a, B:14:0x005e, B:15:0x0065, B:17:0x007a), top: B:34:0x0017 }] */
            @Override // okhttp3.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(@NotNull Call call, @NotNull Response response) {
                boolean z;
                String str2;
                String decryptBody;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    try {
                        ResponseBody body = response.body();
                        Intrinsics.checkNotNull(body);
                        BufferedSource source = body.source();
                        source.request(Long.MAX_VALUE);
                        Buffer buffer = source.buffer();
                        String parseContent = RequestInterceptor.parseContent(response.newBuilder().build().body(), response.headers().get("Content-Encoding"), buffer.clone());
                        if (!(parseContent == null || parseContent.length() == 0)) {
                            z = false;
                            if (!z) {
                                BizCallback bizCallback2 = bizCallback;
                                if (bizCallback2 != null) {
                                    bizCallback2.onError("文件下载失败! Error reading data:null ");
                                    return;
                                }
                                return;
                            }
                            DownloadZip.this.putCacheFile(parseContent);
                            DownloadZip downloadZip = DownloadZip.this;
                            str2 = DownloadZip.this.keyId;
                            decryptBody = downloadZip.decryptBody(parseContent, str2);
                            BizCallback bizCallback3 = bizCallback;
                            if (bizCallback3 != null) {
                                bizCallback3.onSuccess(decryptBody);
                                return;
                            }
                            return;
                        }
                        z = true;
                        if (!z) {
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        String changeSourceUrl = MatchZipDomain.getInstance().changeSourceUrl(str);
                        Timber.Tree tag = Timber.tag("DownloadZip");
                        tag.mo18i("change zip url: " + changeSourceUrl, new Object[0]);
                        if (StringUtils.isEmpty(changeSourceUrl)) {
                            e.printStackTrace();
                            BizCallback bizCallback4 = bizCallback;
                            if (bizCallback4 != null) {
                                bizCallback4.onError("文件下载失败!" + e.getMessage());
                                return;
                            }
                            return;
                        }
                        DownloadZip.this.fetchNetwork(str, bizCallback);
                    }
                } else {
                    String newZipUrl = MatchZipDomain.getInstance().changeSourceUrl(str);
                    Timber.Tree tag2 = Timber.tag("DownloadZip");
                    tag2.mo18i("change zip url: " + newZipUrl, new Object[0]);
                    if (StringUtils.isEmpty(newZipUrl)) {
                        int code = response.code();
                        String message = response.message();
                        BizCallback bizCallback5 = bizCallback;
                        if (bizCallback5 != null) {
                            bizCallback5.onError("文件下载失败!" + code + ',' + message);
                            return;
                        }
                        return;
                    }
                    DownloadZip downloadZip2 = DownloadZip.this;
                    Intrinsics.checkNotNullExpressionValue(newZipUrl, "newZipUrl");
                    downloadZip2.fetchNetwork(newZipUrl, bizCallback);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decryptBody(String str, String str2) {
        if (StringUtils.isEmpty(str2)) {
            return str;
        }
        return new CryptoHelper().decryptBodyWithIV(str, Md5Utils.to16Str(str2));
    }
}
