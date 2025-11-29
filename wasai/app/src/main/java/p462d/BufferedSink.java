package p462d;

import java.io.IOException;

/* renamed from: d.d */
/* loaded from: classes2.dex */
public interface BufferedSink extends Sink {
    /* renamed from: a */
    long mo246a(Source sVar) throws IOException;

    /* renamed from: a */
    BufferedSink mo245a(Source sVar, long j) throws IOException;

    /* renamed from: b */
    Buffer mo224b();

    /* renamed from: b */
    BufferedSink mo244b(ByteString fVar) throws IOException;

    /* renamed from: b */
    BufferedSink mo243b(String str) throws IOException;

    /* renamed from: c */
    BufferedSink mo242c(byte[] bArr) throws IOException;

    /* renamed from: c */
    BufferedSink mo241c(byte[] bArr, int i, int i2) throws IOException;

    @Override // p462d.Sink, java.io.Flushable
    void flush() throws IOException;

    /* renamed from: h */
    BufferedSink mo240h(int i) throws IOException;

    /* renamed from: i */
    BufferedSink mo239i(int i) throws IOException;

    /* renamed from: j */
    BufferedSink mo238j(int i) throws IOException;

    /* renamed from: k */
    BufferedSink mo237k(int i) throws IOException;

    /* renamed from: n */
    BufferedSink mo236n(long j) throws IOException;

    /* renamed from: o */
    BufferedSink mo235o(long j) throws IOException;

    /* renamed from: p */
    BufferedSink mo234p(long j) throws IOException;

    /* renamed from: x */
    BufferedSink mo233x() throws IOException;
}
