package com.previewlibrary;

import com.previewlibrary.p313a.AbstractC11287a;

/* renamed from: com.previewlibrary.b */
/* loaded from: classes3.dex */
public class C11290b {

    /* renamed from: a */
    private volatile AbstractC11287a f38608a;

    /* renamed from: a */
    public static C11290b m34009a() {
        return C11292a.f38609a;
    }

    private C11290b() {
    }

    /* renamed from: com.previewlibrary.b$a */
    /* loaded from: classes3.dex */
    private static class C11292a {

        /* renamed from: a */
        static C11290b f38609a = new C11290b();

        private C11292a() {
        }
    }

    /* renamed from: a */
    public void m34008a(AbstractC11287a aVar) {
        this.f38608a = aVar;
    }

    /* renamed from: b */
    public AbstractC11287a m34007b() {
        if (this.f38608a != null) {
            return this.f38608a;
        }
        throw new NullPointerException("ZoomMediaLoader loader  no init");
    }
}
