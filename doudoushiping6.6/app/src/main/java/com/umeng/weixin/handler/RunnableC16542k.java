package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.k */
/* loaded from: classes5.dex */
public class RunnableC16542k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f51950a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51951b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16542k(UmengWXHandler umengWXHandler, Map map) {
        this.f51951b = umengWXHandler;
        this.f51950a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMAuthListener uMAuthListener;
        UmengWXHandler umengWXHandler = this.f51951b;
        uMAuthListener = umengWXHandler.f51925j;
        umengWXHandler.m23127e(uMAuthListener).onComplete(SHARE_MEDIA.WEIXIN, 0, this.f51950a);
    }
}
