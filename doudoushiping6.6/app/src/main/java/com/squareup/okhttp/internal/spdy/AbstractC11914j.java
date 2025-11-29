package com.squareup.okhttp.internal.spdy;

import java.io.IOException;
import java.util.List;
import okio.AbstractC20178e;

/* renamed from: com.squareup.okhttp.internal.spdy.j */
/* loaded from: classes5.dex */
public interface AbstractC11914j {

    /* renamed from: a */
    public static final AbstractC11914j f40493a = new AbstractC11914j() { // from class: com.squareup.okhttp.internal.spdy.j.1
        @Override // com.squareup.okhttp.internal.spdy.AbstractC11914j
        /* renamed from: a */
        public void mo32271a(int i, ErrorCode errorCode) {
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11914j
        /* renamed from: a */
        public boolean mo32270a(int i, List<C11897c> list) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11914j
        /* renamed from: a */
        public boolean mo32269a(int i, List<C11897c> list, boolean z) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11914j
        /* renamed from: a */
        public boolean mo32268a(int i, AbstractC20178e eVar, int i2, boolean z) throws IOException {
            eVar.mo7338i(i2);
            return true;
        }
    };

    /* renamed from: a */
    void mo32271a(int i, ErrorCode errorCode);

    /* renamed from: a */
    boolean mo32270a(int i, List<C11897c> list);

    /* renamed from: a */
    boolean mo32269a(int i, List<C11897c> list, boolean z);

    /* renamed from: a */
    boolean mo32268a(int i, AbstractC20178e eVar, int i2, boolean z) throws IOException;
}
