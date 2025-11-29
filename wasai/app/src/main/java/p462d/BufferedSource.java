package p462d;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* renamed from: d.e */
/* loaded from: classes2.dex */
public interface BufferedSource extends Source {
    /* renamed from: a */
    long mo232a(byte b) throws IOException;

    /* renamed from: a */
    long mo227a(Sink rVar) throws IOException;

    /* renamed from: a */
    String mo226a(Charset charset) throws IOException;

    /* renamed from: a */
    void mo230a(long j) throws IOException;

    /* renamed from: a */
    void mo225a(byte[] bArr) throws IOException;

    /* renamed from: a */
    boolean mo229a(long j, ByteString fVar) throws IOException;

    /* renamed from: b */
    Buffer mo224b();

    /* renamed from: b */
    boolean mo223b(long j) throws IOException;

    /* renamed from: d */
    ByteString mo220d(long j) throws IOException;

    /* renamed from: d */
    boolean mo221d() throws IOException;

    /* renamed from: e */
    InputStream mo219e();

    /* renamed from: e */
    String mo218e(long j) throws IOException;

    /* renamed from: g */
    byte mo217g() throws IOException;

    /* renamed from: h */
    short mo216h() throws IOException;

    /* renamed from: h */
    byte[] mo215h(long j) throws IOException;

    /* renamed from: i */
    int mo214i() throws IOException;

    /* renamed from: i */
    void mo213i(long j) throws IOException;

    /* renamed from: k */
    short mo212k() throws IOException;

    /* renamed from: l */
    int mo211l() throws IOException;

    /* renamed from: m */
    long mo210m() throws IOException;

    /* renamed from: n */
    long mo209n() throws IOException;

    /* renamed from: q */
    String mo208q() throws IOException;

    /* renamed from: s */
    byte[] mo207s() throws IOException;
}
