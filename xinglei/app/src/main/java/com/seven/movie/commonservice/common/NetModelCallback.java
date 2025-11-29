package com.seven.movie.commonservice.common;

/* loaded from: classes10.dex */
public interface NetModelCallback<T> {

    /* renamed from: com.seven.movie.commonservice.common.NetModelCallback$-CC  reason: invalid class name */
    /* loaded from: classes10.dex */
    public final /* synthetic */ class CC {
        public static void $default$onError(NetModelCallback netModelCallback, Throwable th) {
        }
    }

    void onError(Throwable th);

    void onFail(String str);

    void onSuccess(T t);
}
