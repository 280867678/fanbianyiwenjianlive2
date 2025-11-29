package com.umeng.socialize.net.base;

import com.umeng.socialize.net.utils.AbstractC16446d;
import com.umeng.socialize.net.utils.C16444c;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p418c.C16310c;

/* renamed from: com.umeng.socialize.net.base.a */
/* loaded from: classes5.dex */
public class C16394a extends C16444c {
    /* renamed from: a */
    public C16395b m22962a(URequest uRequest) {
        if (C16310c.f50899m) {
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException unused) {
            }
        }
        return (C16395b) super.m22806a(uRequest, (Class<AbstractC16446d>) uRequest.f51453h);
    }
}
