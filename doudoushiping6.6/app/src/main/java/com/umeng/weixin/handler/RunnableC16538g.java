package com.umeng.weixin.handler;

import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.utils.C16508g;

/* renamed from: com.umeng.weixin.handler.g */
/* loaded from: classes5.dex */
class RunnableC16538g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMShareListener f51942a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51943b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16538g(UmengWXHandler umengWXHandler, UMShareListener uMShareListener) {
        this.f51943b = umengWXHandler;
        this.f51942a = uMShareListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        SHARE_MEDIA share_media;
        UMShareListener b = this.f51943b.m23129b(this.f51942a);
        share_media = this.f51943b.f51924i;
        b.onError(share_media, new Throwable(UmengErrorCode.ShareDataTypeIllegal.getMessage() + C16508g.f51747O));
    }
}
