package com.seven.movie.commonservice.user.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000e¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/UploadTokenFeedBackResponse;", "", "()V", "accessKey", "", "getAccessKey", "()Ljava/lang/String;", "bucket", "getBucket", "endpoint", "getEndpoint", "locationType", "", "getLocationType", "()I", "setLocationType", "(I)V", "secretKey", "getSecretKey", "token", "getToken", "uploadFeedAddrPrefix", "getUploadFeedAddrPrefix", "uploadMaxDuration", "getUploadMaxDuration", "uploadMaxSize", "getUploadMaxSize", "uploadMinDuration", "getUploadMinDuration", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class UploadTokenFeedBackResponse {
    @Nullable
    private final String accessKey;
    @Nullable
    private final String bucket;
    @Nullable
    private final String endpoint;
    private int locationType;
    @Nullable
    private final String secretKey;
    @Nullable
    private final String token;
    @Nullable
    private final String uploadFeedAddrPrefix;
    private final int uploadMaxDuration;
    private final int uploadMaxSize;
    private final int uploadMinDuration;

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final String getBucket() {
        return this.bucket;
    }

    @Nullable
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    public final String getSecretKey() {
        return this.secretKey;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final String getUploadFeedAddrPrefix() {
        return this.uploadFeedAddrPrefix;
    }

    public final int getUploadMaxDuration() {
        return this.uploadMaxDuration;
    }

    public final int getUploadMaxSize() {
        return this.uploadMaxSize;
    }

    public final int getUploadMinDuration() {
        return this.uploadMinDuration;
    }

    public final int getLocationType() {
        return this.locationType;
    }

    public final void setLocationType(int i) {
        this.locationType = i;
    }
}
