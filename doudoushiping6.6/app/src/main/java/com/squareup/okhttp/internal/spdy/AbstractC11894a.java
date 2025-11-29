package com.squareup.okhttp.internal.spdy;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.AbstractC20178e;
import okio.ByteString;

/* renamed from: com.squareup.okhttp.internal.spdy.a */
/* loaded from: classes5.dex */
public interface AbstractC11894a extends Closeable {

    /* renamed from: com.squareup.okhttp.internal.spdy.a$a */
    /* loaded from: classes5.dex */
    public interface AbstractC11895a {
        /* renamed from: a */
        void mo32158a();

        /* renamed from: a */
        void mo32157a(int i, int i2, int i3, boolean z);

        /* renamed from: a */
        void mo32156a(int i, int i2, List<C11897c> list) throws IOException;

        /* renamed from: a */
        void mo32155a(int i, long j);

        /* renamed from: a */
        void mo32154a(int i, ErrorCode errorCode);

        /* renamed from: a */
        void mo32153a(int i, ErrorCode errorCode, ByteString byteString);

        /* renamed from: a */
        void mo32152a(int i, String str, ByteString byteString, String str2, int i2, long j);

        /* renamed from: a */
        void mo32151a(boolean z, int i, int i2);

        /* renamed from: a */
        void mo32150a(boolean z, int i, AbstractC20178e eVar, int i2) throws IOException;

        /* renamed from: a */
        void mo32149a(boolean z, C11916k kVar);

        /* renamed from: a */
        void mo32148a(boolean z, boolean z2, int i, int i2, List<C11897c> list, HeadersMode headersMode);
    }

    /* renamed from: a */
    void mo32246a() throws IOException;

    /* renamed from: a */
    boolean mo32245a(AbstractC11895a aVar) throws IOException;
}
