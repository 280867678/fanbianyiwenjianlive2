package com.seven.movie.imgsearch.mvp.model.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/model/entity/ImgSearchDomain;", "", "()V", "apiDomainUrl", "", "getApiDomainUrl", "()Ljava/lang/String;", "setApiDomainUrl", "(Ljava/lang/String;)V", "secretId", "getSecretId", "setSecretId", "secretKey", "getSecretKey", "setSecretKey", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgSearchDomain {
    @Nullable
    private String apiDomainUrl;
    @Nullable
    private String secretId;
    @Nullable
    private String secretKey;

    public ImgSearchDomain() {
        String str = "";
        this.secretId = str;
        this.secretKey = str;
        this.apiDomainUrl = str;
    }

    @Nullable
    public final String getSecretId() {
        return this.secretId;
    }

    public final void setSecretId(@Nullable String str) {
        this.secretId = str;
    }

    @Nullable
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final void setSecretKey(@Nullable String str) {
        this.secretKey = str;
    }

    @Nullable
    public final String getApiDomainUrl() {
        return this.apiDomainUrl;
    }

    public final void setApiDomainUrl(@Nullable String str) {
        this.apiDomainUrl = str;
    }
}
