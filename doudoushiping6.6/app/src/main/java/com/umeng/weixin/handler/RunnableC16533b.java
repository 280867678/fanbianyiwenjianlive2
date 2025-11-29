package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.b */
/* loaded from: classes5.dex */
public class RunnableC16533b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51929a;

    /* renamed from: b */
    final /* synthetic */ String f51930b;

    /* renamed from: c */
    final /* synthetic */ UmengWXHandler f51931c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16533b(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener, String str) {
        this.f51931c = umengWXHandler;
        this.f51929a = uMAuthListener;
        this.f51930b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMAuthListener e = this.f51931c.m23127e(this.f51929a);
        SHARE_MEDIA share_media = SHARE_MEDIA.WEIXIN;
        e.onError(share_media, 2, new Throwable(UmengErrorCode.RequestForUserProfileFailed.getMessage() + this.f51930b));
    }
}
