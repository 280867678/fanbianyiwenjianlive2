package com.amazonaws.auth;

import android.support.p019v4.media.session.PlaybackStateCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.StringUtils;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public final class AwsChunkedEncodingInputStream extends SdkInputStream {

    /* renamed from: a */
    protected static final String f5985a = "UTF-8";

    /* renamed from: b */
    private static final int f5986b = 255;

    /* renamed from: c */
    private static final int f5987c = 131072;

    /* renamed from: d */
    private static final int f5988d = 262144;

    /* renamed from: e */
    private static final String f5989e = "\r\n";

    /* renamed from: f */
    private static final String f5990f = "AWS4-HMAC-SHA256-PAYLOAD";

    /* renamed from: g */
    private static final String f5991g = ";chunk-signature=";

    /* renamed from: h */
    private static final int f5992h = 64;

    /* renamed from: i */
    private static final byte[] f5993i = new byte[0];

    /* renamed from: v */
    private static final Log f5994v = LogFactory.m65837a(AwsChunkedEncodingInputStream.class);

    /* renamed from: j */
    private InputStream f5995j;

    /* renamed from: k */
    private final int f5996k;

    /* renamed from: l */
    private final byte[] f5997l;

    /* renamed from: m */
    private final String f5998m;

    /* renamed from: n */
    private final String f5999n;

    /* renamed from: o */
    private final String f6000o;

    /* renamed from: p */
    private String f6001p;

    /* renamed from: q */
    private final AWS4Signer f6002q;

    /* renamed from: r */
    private ChunkContentIterator f6003r;

    /* renamed from: s */
    private DecodedStreamBuffer f6004s;

    /* renamed from: t */
    private boolean f6005t;

    /* renamed from: u */
    private boolean f6006u;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream, byte[] bArr, String str, String str2, String str3, AWS4Signer aWS4Signer) {
        this(inputStream, 262144, bArr, str, str2, str3, aWS4Signer);
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream, int i, byte[] bArr, String str, String str2, String str3, AWS4Signer aWS4Signer) {
        this.f5995j = null;
        this.f6005t = true;
        this.f6006u = false;
        if (inputStream instanceof AwsChunkedEncodingInputStream) {
            AwsChunkedEncodingInputStream awsChunkedEncodingInputStream = (AwsChunkedEncodingInputStream) inputStream;
            i = Math.max(awsChunkedEncodingInputStream.f5996k, i);
            this.f5995j = awsChunkedEncodingInputStream.f5995j;
            this.f6004s = awsChunkedEncodingInputStream.f6004s;
        } else {
            this.f5995j = inputStream;
            this.f6004s = null;
        }
        if (i >= 131072) {
            this.f5996k = i;
            this.f5997l = bArr;
            this.f5998m = str;
            this.f5999n = str2;
            this.f6000o = str3;
            this.f6001p = str3;
            this.f6002q = aWS4Signer;
            return;
        }
        throw new IllegalArgumentException("Max buffer size should not be less than chunk size");
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        if (read == -1) {
            return read;
        }
        if (f5994v.mo65855a()) {
            f5994v.mo65850b("One byte read from the stream.");
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m65898e();
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            ChunkContentIterator chunkContentIterator = this.f6003r;
            if (chunkContentIterator == null || !chunkContentIterator.m66230a()) {
                if (this.f6006u) {
                    return -1;
                }
                this.f6006u = m66232b();
            }
            int a = this.f6003r.m66229a(bArr, i, i2);
            if (a > 0) {
                this.f6005t = false;
                if (f5994v.mo65855a()) {
                    Log log = f5994v;
                    log.mo65850b(a + " byte read from the stream.");
                }
            }
            return a;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        int read;
        if (j <= 0) {
            return 0L;
        }
        int min = (int) Math.min((long) PlaybackStateCompat.ACTION_SET_REPEAT_MODE, j);
        byte[] bArr = new byte[min];
        long j2 = j;
        while (j2 > 0 && (read = read(bArr, 0, min)) >= 0) {
            j2 -= read;
        }
        return j - j2;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        m65898e();
        if (!this.f6005t) {
            throw new UnsupportedOperationException("Chunk-encoded stream only supports mark() at the start of the stream.");
        } else if (this.f5995j.markSupported()) {
            if (f5994v.mo65855a()) {
                f5994v.mo65850b("AwsChunkedEncodingInputStream marked at the start of the stream (will directly mark the wrapped stream since it's mark-supported).");
            }
            this.f5995j.mark(Integer.MAX_VALUE);
        } else {
            if (f5994v.mo65855a()) {
                f5994v.mo65850b("AwsChunkedEncodingInputStream marked at the start of the stream (initializing the buffer since the wrapped stream is not mark-supported).");
            }
            this.f6004s = new DecodedStreamBuffer(this.f5996k);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        m65898e();
        this.f6003r = null;
        this.f6001p = this.f6000o;
        if (this.f5995j.markSupported()) {
            if (f5994v.mo65855a()) {
                f5994v.mo65850b("AwsChunkedEncodingInputStream reset (will reset the wrapped stream because it is mark-supported).");
            }
            this.f5995j.reset();
        } else {
            if (f5994v.mo65855a()) {
                f5994v.mo65850b("AwsChunkedEncodingInputStream reset (will use the buffer of the decoded stream).");
            }
            if (this.f6004s != null) {
                this.f6004s.m66177c();
            } else {
                throw new IOException("Cannot reset the stream because the mark is not set.");
            }
        }
        this.f6003r = null;
        this.f6005t = true;
        this.f6006u = false;
    }

    /* renamed from: a */
    public static long m66234a(long j) {
        long j2;
        if (j >= 0) {
            long j3 = j / 131072;
            long j4 = j % 131072;
            long b = j3 * m66231b(131072L);
            if (j4 > 0) {
                j2 = m66231b(j4);
            } else {
                j2 = 0;
            }
            return b + j2 + m66231b(0L);
        }
        throw new IllegalArgumentException("Nonnegative content length expected.");
    }

    /* renamed from: b */
    private static long m66231b(long j) {
        return Long.toHexString(j).length() + 17 + 64 + 2 + j + 2;
    }

    /* renamed from: b */
    private boolean m66232b() throws IOException {
        byte[] bArr;
        byte[] bArr2 = new byte[131072];
        int i = 0;
        while (i < 131072) {
            DecodedStreamBuffer decodedStreamBuffer = this.f6004s;
            if (decodedStreamBuffer == null || !decodedStreamBuffer.m66181a()) {
                int read = this.f5995j.read(bArr2, i, 131072 - i);
                if (read == -1) {
                    break;
                }
                DecodedStreamBuffer decodedStreamBuffer2 = this.f6004s;
                if (decodedStreamBuffer2 != null) {
                    decodedStreamBuffer2.m66179a(bArr2, i, read);
                }
                i += read;
            } else {
                i++;
                bArr2[i] = this.f6004s.m66178b();
            }
        }
        if (i == 0) {
            this.f6003r = new ChunkContentIterator(m66233a(f5993i));
            return true;
        }
        if (i < bArr2.length) {
            bArr = new byte[i];
            System.arraycopy(bArr2, 0, bArr, 0, i);
        } else {
            bArr = bArr2;
        }
        this.f6003r = new ChunkContentIterator(m66233a(bArr));
        return false;
    }

    /* renamed from: a */
    private byte[] m66233a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(bArr.length));
        String a = BinaryUtils.m61970a(this.f6002q.m66252a("AWS4-HMAC-SHA256-PAYLOAD\n" + this.f5998m + "\n" + this.f5999n + "\n" + this.f6001p + "\n" + BinaryUtils.m61970a(this.f6002q.m66245d("")) + "\n" + BinaryUtils.m61970a(this.f6002q.m66250a(bArr)), this.f5997l, SigningAlgorithm.HmacSHA256));
        this.f6001p = a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f5991g);
        sb2.append(a);
        sb.append(sb2.toString());
        sb.append("\r\n");
        try {
            byte[] bytes = sb.toString().getBytes(StringUtils.f9201a);
            byte[] bytes2 = "\r\n".getBytes(StringUtils.f9201a);
            byte[] bArr2 = new byte[bytes.length + bArr.length + bytes2.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            System.arraycopy(bytes2, 0, bArr2, bytes.length + bArr.length, bytes2.length);
            return bArr2;
        } catch (Exception e) {
            throw new AmazonClientException("Unable to sign the chunked data. " + e.getMessage(), e);
        }
    }

    @Override // com.amazonaws.internal.SdkInputStream
    /* renamed from: a */
    protected InputStream mo63227a() {
        return this.f5995j;
    }
}
