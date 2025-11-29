package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.e */
/* loaded from: classes5.dex */
public class RunnableC16536e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51938a;

    /* renamed from: b */
    final /* synthetic */ Map f51939b;

    /* renamed from: c */
    final /* synthetic */ UmengWXHandler f51940c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16536e(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener, Map map) {
        this.f51940c = umengWXHandler;
        this.f51938a = uMAuthListener;
        this.f51939b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f51940c.m23127e(this.f51938a).onComplete(SHARE_MEDIA.WEIXIN, 2, this.f51939b);
    }
}
