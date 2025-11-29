package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;

/* renamed from: com.umeng.weixin.handler.i */
/* loaded from: classes5.dex */
class RunnableC16540i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51946a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51947b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16540i(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener) {
        this.f51947b = umengWXHandler;
        this.f51946a = uMAuthListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f51947b.m23127e(this.f51946a).onComplete(SHARE_MEDIA.WEIXIN, 1, null);
    }
}
