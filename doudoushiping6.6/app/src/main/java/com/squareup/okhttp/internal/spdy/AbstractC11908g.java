package com.squareup.okhttp.internal.spdy;

import java.io.IOException;

/* renamed from: com.squareup.okhttp.internal.spdy.g */
/* loaded from: classes5.dex */
public interface AbstractC11908g {

    /* renamed from: a */
    public static final AbstractC11908g f40484a = new AbstractC11908g() { // from class: com.squareup.okhttp.internal.spdy.g.1
        @Override // com.squareup.okhttp.internal.spdy.AbstractC11908g
        /* renamed from: a */
        public void mo32283a(C11932n nVar) throws IOException {
            nVar.m32143a(ErrorCode.REFUSED_STREAM);
        }
    };

    /* renamed from: a */
    void mo32283a(C11932n nVar) throws IOException;
}
