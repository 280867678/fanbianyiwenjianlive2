package com.seven.movie.commonservice.uploadfile.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001a\u0010'\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\b¨\u0006-"}, m104d2 = {"Lcom/seven/movie/commonservice/uploadfile/bean/UploadMinioTokenp;", "", "()V", "accessKey", "", "getAccessKey", "()Ljava/lang/String;", "setAccessKey", "(Ljava/lang/String;)V", "bucket", "getBucket", "setBucket", "endpoint", "getEndpoint", "setEndpoint", "secretKey", "getSecretKey", "setSecretKey", "token", "getToken", "setToken", "uploadAddrPrefix", "getUploadAddrPrefix", "setUploadAddrPrefix", "uploadAvatarAddrPrefix", "getUploadAvatarAddrPrefix", "setUploadAvatarAddrPrefix", "uploadLongAddrPrefix", "getUploadLongAddrPrefix", "setUploadLongAddrPrefix", "uploadMaxDuration", "", "getUploadMaxDuration", "()I", "setUploadMaxDuration", "(I)V", "uploadMaxSize", "getUploadMaxSize", "setUploadMaxSize", "uploadMinDuration", "getUploadMinDuration", "setUploadMinDuration", "uploadPostsAddrPrefix", "getUploadPostsAddrPrefix", "setUploadPostsAddrPrefix", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class UploadMinioTokenp {
    @Nullable
    private String accessKey;
    @Nullable
    private String bucket;
    @Nullable
    private String endpoint;
    @Nullable
    private String secretKey;
    @Nullable
    private String token;
    @Nullable
    private String uploadAddrPrefix;
    @Nullable
    private String uploadAvatarAddrPrefix;
    @Nullable
    private String uploadLongAddrPrefix;
    private int uploadMaxDuration;
    private int uploadMaxSize;
    private int uploadMinDuration;
    @Nullable
    private String uploadPostsAddrPrefix;

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final void setAccessKey(@Nullable String str) {
        this.accessKey = str;
    }

    @Nullable
    public final String getBucket() {
        return this.bucket;
    }

    public final void setBucket(@Nullable String str) {
        this.bucket = str;
    }

    @Nullable
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final void setEndpoint(@Nullable String str) {
        this.endpoint = str;
    }

    @Nullable
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final void setSecretKey(@Nullable String str) {
        this.secretKey = str;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public final void setToken(@Nullable String str) {
        this.token = str;
    }

    @Nullable
    public final String getUploadAddrPrefix() {
        return this.uploadAddrPrefix;
    }

    public final void setUploadAddrPrefix(@Nullable String str) {
        this.uploadAddrPrefix = str;
    }

    @Nullable
    public final String getUploadAvatarAddrPrefix() {
        return this.uploadAvatarAddrPrefix;
    }

    public final void setUploadAvatarAddrPrefix(@Nullable String str) {
        this.uploadAvatarAddrPrefix = str;
    }

    @Nullable
    public final String getUploadLongAddrPrefix() {
        return this.uploadLongAddrPrefix;
    }

    public final void setUploadLongAddrPrefix(@Nullable String str) {
        this.uploadLongAddrPrefix = str;
    }

    public final int getUploadMaxDuration() {
        return this.uploadMaxDuration;
    }

    public final void setUploadMaxDuration(int i) {
        this.uploadMaxDuration = i;
    }

    public final int getUploadMaxSize() {
        return this.uploadMaxSize;
    }

    public final void setUploadMaxSize(int i) {
        this.uploadMaxSize = i;
    }

    public final int getUploadMinDuration() {
        return this.uploadMinDuration;
    }

    public final void setUploadMinDuration(int i) {
        this.uploadMinDuration = i;
    }

    @Nullable
    public final String getUploadPostsAddrPrefix() {
        return this.uploadPostsAddrPrefix;
    }

    public final void setUploadPostsAddrPrefix(@Nullable String str) {
        this.uploadPostsAddrPrefix = str;
    }
}
