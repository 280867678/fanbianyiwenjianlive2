package com.seven.movie.player.app.service;

import androidx.core.app.NotificationCompat;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.ZipHelper;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.systemsetting.service.MatchZipDomain;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/seven/movie/player/app/service/DownloadZip$fetchNetwork$1", "Lokhttp3/Callback;", "onFailure", "", "call", "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class DownloadZip$fetchNetwork$1 implements Callback {
    final /* synthetic */ BizCallback $callback;
    final /* synthetic */ String $zipUrl;
    final /* synthetic */ DownloadZip this$0;

    DownloadZip$fetchNetwork$1(DownloadZip downloadZip, String str, BizCallback bizCallback) {
        this.this$0 = downloadZip;
        this.$zipUrl = str;
        this.$callback = bizCallback;
    }

    public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(iOException, "e");
        call = MatchZipDomain.getInstance().changeSourceUrl(this.$zipUrl);
        Tree tag = Timber.tag("DownloadZip");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("change zip url: ");
        stringBuilder.append(call);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (StringUtils.isEmpty(call) != null) {
            iOException.printStackTrace();
            call = this.$callback;
            if (call != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("文件下载失败!");
                stringBuilder2.append(iOException.getMessage());
                call.onError(stringBuilder2.toString());
            }
            return;
        }
        this.this$0.fetchNetwork(this.$zipUrl, this.$callback);
    }

    public void onResponse(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(response, "response");
        String str = "文件下载失败!";
        String str2 = "change zip url: ";
        String str3 = "DownloadZip";
        Tree tag;
        StringBuilder stringBuilder;
        if (response.isSuccessful() != null) {
            try {
                call = response.body();
                Intrinsics.checkNotNull(call);
                call = call.source();
                call.request(Long.MAX_VALUE);
                call = ZipHelper.decompressForGzip(call.buffer().clone().readByteArray());
                if (call != null) {
                    if (call.length() != null) {
                        response = null;
                        if (response == null) {
                            call = this.$callback;
                            if (call != null) {
                                call.onError("文件下载失败! Error reading data:null ");
                            }
                        } else {
                            this.this$0.putCacheFile(call);
                            call = this.this$0.decryptBody(call, this.this$0.keyId);
                            response = this.$callback;
                            if (response != null) {
                                response.onSuccess(call);
                            }
                        }
                    }
                }
                response = true;
                if (response == null) {
                    this.this$0.putCacheFile(call);
                    call = this.this$0.decryptBody(call, this.this$0.keyId);
                    response = this.$callback;
                    if (response != null) {
                        response.onSuccess(call);
                    }
                } else {
                    call = this.$callback;
                    if (call != null) {
                        call.onError("文件下载失败! Error reading data:null ");
                    }
                }
            } catch (Call call2) {
                call2.printStackTrace();
                response = MatchZipDomain.getInstance().changeSourceUrl(this.$zipUrl);
                tag = Timber.tag(str3);
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(response);
                tag.i(stringBuilder.toString(), new Object[0]);
                if (StringUtils.isEmpty(response) != null) {
                    call2.printStackTrace();
                    response = this.$callback;
                    if (response != null) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append(call2.getMessage());
                        response.onError(stringBuilder2.toString());
                    }
                    return;
                }
                this.this$0.fetchNetwork(this.$zipUrl, this.$callback);
            }
        } else {
            call2 = MatchZipDomain.getInstance().changeSourceUrl(this.$zipUrl);
            tag = Timber.tag(str3);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(call2);
            tag.i(stringBuilder.toString(), new Object[0]);
            if (StringUtils.isEmpty(call2)) {
                call2 = response.code();
                response = response.message();
                BizCallback bizCallback = this.$callback;
                if (bizCallback != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str);
                    stringBuilder3.append(call2);
                    stringBuilder3.append(',');
                    stringBuilder3.append(response);
                    bizCallback.onError(stringBuilder3.toString());
                }
                return;
            }
            response = this.this$0;
            Intrinsics.checkNotNullExpressionValue(call2, "newZipUrl");
            response.fetchNetwork(call2, this.$callback);
        }
    }
}
