package com.umeng.weixin.handler;

import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;

/* renamed from: com.umeng.weixin.handler.a */
/* loaded from: classes5.dex */
class RunnableC16532a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMShareListener f51927a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51928b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16532a(UmengWXHandler umengWXHandler, UMShareListener uMShareListener) {
        this.f51928b = umengWXHandler;
        this.f51927a = uMShareListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        SHARE_MEDIA share_media;
        UMShareListener b = this.f51928b.m23129b(this.f51927a);
        share_media = this.f51928b.f51924i;
        b.onError(share_media, new Throwable(UmengErrorCode.NotInstall.getMessage()));
    }
}
