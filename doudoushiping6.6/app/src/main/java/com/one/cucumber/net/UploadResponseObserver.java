package com.one.cucumber.net;

/* loaded from: classes4.dex */
public interface UploadResponseObserver<T> extends ResponseObserver {
    void onLoading(T t, long j, long j2, boolean z);

    void onStarted(T t);

    void onWaiting(T t);
}
