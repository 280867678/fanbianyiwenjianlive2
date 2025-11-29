package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.j */
/* loaded from: classes5.dex */
public class RunnableC16541j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51948a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51949b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16541j(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener) {
        this.f51949b = umengWXHandler;
        this.f51948a = uMAuthListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        SHARE_MEDIA share_media;
        UMAuthListener e = this.f51949b.m23127e(this.f51948a);
        share_media = this.f51949b.f51924i;
        e.onError(share_media, 0, new Throwable(UmengErrorCode.NotInstall.getMessage()));
    }
}
