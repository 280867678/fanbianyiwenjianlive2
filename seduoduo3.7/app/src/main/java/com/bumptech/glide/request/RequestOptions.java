package com.bumptech.glide.request;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/* loaded from: classes.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m32224b(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return new RequestOptions().mo14616a(diskCacheStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m32225b(@NonNull Key key) {
        return new RequestOptions().mo14619a(key);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m32223b(@NonNull Class<?> cls) {
        return new RequestOptions().mo14612a(cls);
    }
}
