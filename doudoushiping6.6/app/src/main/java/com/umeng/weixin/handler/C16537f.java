package com.umeng.weixin.handler;

import com.umeng.socialize.bean.SHARE_MEDIA;

/* renamed from: com.umeng.weixin.handler.f */
/* loaded from: classes5.dex */
/* synthetic */ class C16537f {

    /* renamed from: a */
    static final /* synthetic */ int[] f51941a = new int[SHARE_MEDIA.values().length];

    static {
        try {
            f51941a[SHARE_MEDIA.WEIXIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f51941a[SHARE_MEDIA.WEIXIN_CIRCLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f51941a[SHARE_MEDIA.WEIXIN_FAVORITE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
