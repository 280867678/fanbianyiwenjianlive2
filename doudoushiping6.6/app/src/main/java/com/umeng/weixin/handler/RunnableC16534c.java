package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.c */
/* loaded from: classes5.dex */
public class RunnableC16534c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51932a;

    /* renamed from: b */
    final /* synthetic */ String f51933b;

    /* renamed from: c */
    final /* synthetic */ UmengWXHandler f51934c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16534c(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener, String str) {
        this.f51934c = umengWXHandler;
        this.f51932a = uMAuthListener;
        this.f51933b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMAuthListener e = this.f51934c.m23127e(this.f51932a);
        SHARE_MEDIA share_media = SHARE_MEDIA.WEIXIN;
        e.onError(share_media, 2, new Throwable(UmengErrorCode.RequestForUserProfileFailed.getMessage() + this.f51933b));
    }
}
