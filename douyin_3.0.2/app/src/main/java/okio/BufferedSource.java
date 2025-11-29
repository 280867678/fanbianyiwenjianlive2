package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* renamed from: okio.e */
/* loaded from: classes2.dex */
public interface BufferedSource extends ReadableByteChannel, AbstractC6539x {
    /* renamed from: a */
    int mo662a(C6533p pVar) throws IOException;

    /* renamed from: a */
    int mo660a(byte[] bArr) throws IOException;

    /* renamed from: a */
    int mo659a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    long mo671a(byte b) throws IOException;

    /* renamed from: a */
    long mo670a(byte b, long j) throws IOException;

    /* renamed from: a */
    long mo669a(byte b, long j, long j2) throws IOException;

    /* renamed from: a */
    long mo663a(ByteString byteString, long j) throws IOException;

    /* renamed from: a */
    long mo661a(Sink wVar) throws IOException;

    /* renamed from: a */
    String mo667a(long j, Charset charset) throws IOException;

    /* renamed from: a */
    String mo664a(Charset charset) throws IOException;

    /* renamed from: a */
    void mo668a(long j) throws IOException;

    /* renamed from: a */
    boolean mo666a(long j, ByteString byteString) throws IOException;

    /* renamed from: a */
    boolean mo665a(long j, ByteString byteString, int i, int i2) throws IOException;

    /* renamed from: b */
    long mo657b(ByteString byteString) throws IOException;

    /* renamed from: b */
    long mo656b(ByteString byteString, long j) throws IOException;

    /* renamed from: b */
    void mo655b(C6525c cVar, long j) throws IOException;

    /* renamed from: b */
    void mo654b(byte[] bArr) throws IOException;

    /* renamed from: b */
    boolean mo658b(long j) throws IOException;

    /* renamed from: c */
    long mo652c(ByteString byteString) throws IOException;

    /* renamed from: c */
    C6525c mo653c();

    /* renamed from: d */
    ByteString mo651d(long j) throws IOException;

    /* renamed from: e */
    String mo650e(long j) throws IOException;

    /* renamed from: f */
    String mo649f(long j) throws IOException;

    /* renamed from: g */
    boolean mo648g() throws IOException;

    /* renamed from: h */
    InputStream mo647h();

    /* renamed from: h */
    byte[] mo646h(long j) throws IOException;

    /* renamed from: i */
    void mo645i(long j) throws IOException;

    /* renamed from: j */
    byte mo644j() throws IOException;

    /* renamed from: k */
    short mo643k() throws IOException;

    /* renamed from: l */
    int mo642l() throws IOException;

    /* renamed from: m */
    long mo641m() throws IOException;

    /* renamed from: n */
    short mo640n() throws IOException;

    /* renamed from: o */
    int mo639o() throws IOException;

    /* renamed from: p */
    long mo638p() throws IOException;

    /* renamed from: q */
    long mo637q() throws IOException;

    /* renamed from: r */
    long mo636r() throws IOException;

    /* renamed from: s */
    ByteString mo635s() throws IOException;

    /* renamed from: t */
    String mo634t() throws IOException;

    @Nullable
    /* renamed from: u */
    String mo633u() throws IOException;

    /* renamed from: v */
    String mo632v() throws IOException;

    /* renamed from: w */
    int mo631w() throws IOException;

    /* renamed from: x */
    byte[] mo630x() throws IOException;
}
