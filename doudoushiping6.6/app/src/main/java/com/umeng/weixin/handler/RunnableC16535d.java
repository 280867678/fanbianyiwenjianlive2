package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.d */
/* loaded from: classes5.dex */
public class RunnableC16535d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51935a;

    /* renamed from: b */
    final /* synthetic */ Map f51936b;

    /* renamed from: c */
    final /* synthetic */ UmengWXHandler f51937c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16535d(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener, Map map) {
        this.f51937c = umengWXHandler;
        this.f51935a = uMAuthListener;
        this.f51936b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMAuthListener e = this.f51937c.m23127e(this.f51935a);
        SHARE_MEDIA share_media = SHARE_MEDIA.WEIXIN;
        e.onError(share_media, 2, new Throwable(UmengErrorCode.RequestForUserProfileFailed.getMessage() + ((String) this.f51936b.get("errcode"))));
    }
}
