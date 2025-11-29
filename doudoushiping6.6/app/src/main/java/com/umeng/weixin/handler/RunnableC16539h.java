package com.umeng.weixin.handler;

import android.os.Bundle;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.h */
/* loaded from: classes5.dex */
public class RunnableC16539h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Bundle f51944a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51945b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16539h(UmengWXHandler umengWXHandler, Bundle bundle) {
        this.f51945b = umengWXHandler;
        this.f51944a = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMShareListener uMShareListener;
        SHARE_MEDIA share_media;
        UmengWXHandler umengWXHandler = this.f51945b;
        uMShareListener = umengWXHandler.f51926n;
        UMShareListener b = umengWXHandler.m23129b(uMShareListener);
        share_media = this.f51945b.f51924i;
        b.onError(share_media, new Throwable(UmengErrorCode.UnKnowCode.getMessage() + this.f51944a.getString("error")));
    }
}
