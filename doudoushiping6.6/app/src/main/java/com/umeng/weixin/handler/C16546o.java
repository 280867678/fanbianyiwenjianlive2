package com.umeng.weixin.handler;

import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.p418c.C16302a;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.o */
/* loaded from: classes5.dex */
public class C16546o implements UMAuthListener {

    /* renamed from: a */
    final /* synthetic */ UMAuthListener f51958a;

    /* renamed from: b */
    final /* synthetic */ UmengWXHandler f51959b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16546o(UmengWXHandler umengWXHandler, UMAuthListener uMAuthListener) {
        this.f51959b = umengWXHandler;
        this.f51958a = uMAuthListener;
    }

    @Override // com.umeng.socialize.UMAuthListener
    public void onCancel(SHARE_MEDIA share_media, int i) {
        this.f51959b.m23127e(this.f51958a).onCancel(share_media, i);
    }

    @Override // com.umeng.socialize.UMAuthListener
    public void onComplete(SHARE_MEDIA share_media, int i, Map map) {
        C16302a.m23289a(new RunnableC16547p(this), true);
    }

    @Override // com.umeng.socialize.UMAuthListener
    public void onError(SHARE_MEDIA share_media, int i, Throwable th) {
        this.f51959b.m23127e(this.f51958a).onError(share_media, i, th);
    }

    @Override // com.umeng.socialize.UMAuthListener
    public void onStart(SHARE_MEDIA share_media) {
    }
}
