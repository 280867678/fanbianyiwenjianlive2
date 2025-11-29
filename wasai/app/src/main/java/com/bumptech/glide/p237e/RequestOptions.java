package com.bumptech.glide.p237e;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;

/* renamed from: com.bumptech.glide.e.h */
/* loaded from: classes.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {

    /* renamed from: a */
    private static RequestOptions f13576a;

    /* renamed from: b */
    private static RequestOptions f13577b;

    /* renamed from: b */
    public static RequestOptions m11314b(DiskCacheStrategy jVar) {
        return new RequestOptions().m11402a(jVar);
    }

    /* renamed from: c */
    public static RequestOptions m11311c(boolean z) {
        if (z) {
            if (f13576a == null) {
                f13576a = new RequestOptions().m11387b(true).m11373m();
            }
            return f13576a;
        }
        if (f13577b == null) {
            f13577b = new RequestOptions().m11387b(false).m11373m();
        }
        return f13577b;
    }

    /* renamed from: b */
    public static RequestOptions m11313b(Key gVar) {
        return new RequestOptions().m11398a(gVar);
    }

    /* renamed from: b */
    public static RequestOptions m11312b(Class<?> cls) {
        return new RequestOptions().m11394a(cls);
    }
}
