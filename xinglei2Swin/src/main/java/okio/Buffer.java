package okio;

import com.amazonaws.services.s3.internal.Constants;
import com.google.android.exoplayer2.C;
import com.slzhibo.library.utils.LogConstants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.internal.BufferKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0000H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0000H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u0000J$\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\fJ \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0000H\u0016J\b\u0010!\u001a\u00020\u0000H\u0016J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0002\b+J\u0015\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\fH\u0007¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001dH\u0002J\u000e\u00102\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00103\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00104\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\fH\u0016J \u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001dH\u0016J\u0018\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020#H\u0016J\u0006\u0010?\u001a\u00020\u001dJ\b\u0010@\u001a\u00020\u0019H\u0016J\b\u0010A\u001a\u00020\u0001H\u0016J\u0018\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J(\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020GH\u0016J \u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010H\u001a\u00020\f2\u0006\u0010E\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010M\u001a\u00020)H\u0016J\b\u0010N\u001a\u00020GH\u0016J\u0010\u0010N\u001a\u00020G2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010O\u001a\u00020\u001dH\u0016J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010P\u001a\u00020\fH\u0016J\u000e\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=J\u0016\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\fJ \u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010S\u001a\u00020#H\u0002J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020GH\u0016J\u0018\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010U\u001a\u00020\fH\u0016J\b\u0010V\u001a\u00020/H\u0016J\b\u0010W\u001a\u00020/H\u0016J\b\u0010X\u001a\u00020\fH\u0016J\b\u0010Y\u001a\u00020\fH\u0016J\b\u0010Z\u001a\u00020[H\u0016J\b\u0010\\\u001a\u00020[H\u0016J\u0010\u0010]\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J\u0018\u0010]\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010^\u001a\u00020_H\u0016J\u0012\u0010`\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010a\u001a\u00020\u001fH\u0016J\u0010\u0010a\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010b\u001a\u00020/H\u0016J\n\u0010c\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010d\u001a\u00020\u001fH\u0016J\u0010\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020\fH\u0016J\u0010\u0010f\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010g\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010h\u001a\u00020/2\u0006\u0010i\u001a\u00020jH\u0016J\u0006\u0010k\u001a\u00020\u001dJ\u0006\u0010l\u001a\u00020\u001dJ\u0006\u0010m\u001a\u00020\u001dJ\r\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\bnJ\u0010\u0010o\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u000e\u0010p\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020/J\b\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020\u001fH\u0016J\u0015\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020/H\u0000¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020/2\u0006\u0010x\u001a\u00020FH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020GH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001dH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020z2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010{\u001a\u00020\f2\u0006\u0010x\u001a\u00020zH\u0016J\u0010\u0010|\u001a\u00020\u00002\u0006\u00106\u001a\u00020/H\u0016J\u0010\u0010}\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0011\u0010\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0011\u0010\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020/H\u0016J\u001a\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J,\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u001f2\u0007\u0010\u0001\u001a\u00020/2\u0007\u0010\u0001\u001a\u00020/2\u0006\u0010^\u001a\u00020_H\u0016J\u001b\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u001fH\u0016J$\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u001f2\u0007\u0010\u0001\u001a\u00020/2\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0001\u001a\u00020\u00002\u0007\u0010\u0001\u001a\u00020/H\u0016R\u0014\u0010\u0006\u001a\u00020\u00008VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u000e¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0001"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "()V", "buffer", "getBuffer", "()Lokio/Buffer;", "head", "Lokio/Segment;", "<set-?>", "", "size", "()J", "setSize$okio", "(J)V", "clear", "", "clone", "close", "completeSegmentByteCount", "copy", "copyTo", "out", "Ljava/io/OutputStream;", "offset", "byteCount", "digest", "Lokio/ByteString;", "algorithm", "", "emit", "emitCompleteSegments", "equals", "", "other", "", "exhausted", "flush", "get", "", "pos", "getByte", "index", "-deprecated_getByte", "hashCode", "", "hmac", "key", "hmacSha1", "hmacSha256", "hmacSha512", "indexOf", "b", "fromIndex", "toIndex", "bytes", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "md5", "outputStream", "peek", "rangeEquals", "bytesOffset", "read", "sink", "Ljava/nio/ByteBuffer;", "", "readAll", "Lokio/Sink;", "readAndWriteUnsafe", "Lokio/Buffer$UnsafeCursor;", "unsafeCursor", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFrom", "input", "forever", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "charset", "Ljava/nio/charset/Charset;", "readUnsafe", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lokio/Options;", "sha1", "sha256", "sha512", "-deprecated_size", "skip", "snapshot", "timeout", "Lokio/Timeout;", "toString", "writableSegment", "minimumCapacity", "writableSegment$okio", "write", "source", "byteString", "Lokio/Source;", "writeAll", "writeByte", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "beginIndex", "endIndex", "writeTo", "writeUtf8", "writeUtf8CodePoint", "codePoint", "UnsafeCursor", "okio"}, k = 1, mv = {1, 1, 16})
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    @Nullable
    @JvmField
    public Segment head;
    private long size;

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return buffer.copyTo(buffer2, j);
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return buffer.copyTo(buffer2, j, j2);
    }

    @NotNull
    public Buffer buffer() {
        return this;
    }

    public void close() {
    }

    @NotNull
    @JvmOverloads
    public final Buffer copyTo(@NotNull OutputStream outputStream) throws IOException {
        return copyTo$default(this, outputStream, 0, 0, 6, null);
    }

    @NotNull
    @JvmOverloads
    public final Buffer copyTo(@NotNull OutputStream outputStream, long j) throws IOException {
        return copyTo$default(this, outputStream, j, 0, 4, null);
    }

    @NotNull
    public Buffer emit() {
        return this;
    }

    @NotNull
    public Buffer emitCompleteSegments() {
        return this;
    }

    public void flush() {
    }

    @NotNull
    public Buffer getBuffer() {
        return this;
    }

    public boolean isOpen() {
        return true;
    }

    @NotNull
    @JvmOverloads
    public final Buffer$UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @NotNull
    @JvmOverloads
    public final Buffer$UnsafeCursor readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @NotNull
    @JvmOverloads
    public final Buffer writeTo(@NotNull OutputStream outputStream) throws IOException {
        return writeTo$default(this, outputStream, 0, 2, null);
    }

    public final void setSize$okio(long j) {
        this.size = j;
    }

    @JvmName(name = "size")
    public final long size() {
        return this.size;
    }

    @NotNull
    public OutputStream outputStream() {
        return new Buffer$outputStream$1(this);
    }

    public boolean exhausted() {
        return this.size == 0;
    }

    public void require(long j) throws EOFException {
        if (this.size < j) {
            throw new EOFException();
        }
    }

    public boolean request(long j) {
        return this.size >= j ? 1 : 0;
    }

    @NotNull
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @NotNull
    public InputStream inputStream() {
        return new Buffer$inputStream$1(this);
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, OutputStream outputStream, long j, long j2, int i, Object obj) throws IOException {
        if ((i & 2) != null) {
            j = 0;
        }
        long j3 = j;
        if ((i & 4) != null) {
            j2 = buffer.size - j3;
        }
        return buffer.copyTo(outputStream, j3, j2);
    }

    @NotNull
    @JvmOverloads
    public final Buffer copyTo(@NotNull OutputStream outputStream, long j, long j2) throws IOException {
        Intrinsics.checkParameterIsNotNull(outputStream, "out");
        -Util.checkOffsetAndCount(this.size, j, j2);
        if (j2 == 0) {
            return this;
        }
        Segment segment = this.head;
        while (true) {
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.limit;
            int i2 = segment.pos;
            if (j < ((long) (i - i2))) {
                break;
            }
            j -= (long) (i - i2);
            segment = segment.next;
        }
        while (j2 > 0) {
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            j = (int) (((long) segment.pos) + j);
            int min = (int) Math.min((long) (segment.limit - j), j2);
            outputStream.write(segment.data, j, min);
            j2 -= (long) min;
            segment = segment.next;
            j = 0;
        }
        return this;
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "out");
        return copyTo(buffer, j, this.size - j);
    }

    public static /* synthetic */ Buffer writeTo$default(Buffer buffer, OutputStream outputStream, long j, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            j = buffer.size;
        }
        return buffer.writeTo(outputStream, j);
    }

    @NotNull
    @JvmOverloads
    public final Buffer writeTo(@NotNull OutputStream outputStream, long j) throws IOException {
        Intrinsics.checkParameterIsNotNull(outputStream, "out");
        -Util.checkOffsetAndCount(this.size, 0, j);
        Segment segment = this.head;
        while (j > 0) {
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int min = (int) Math.min(j, (long) (segment.limit - segment.pos));
            outputStream.write(segment.data, segment.pos, min);
            segment.pos += min;
            long j2 = (long) min;
            this.size -= j2;
            j -= j2;
            if (segment.pos == segment.limit) {
                Segment pop = segment.pop();
                this.head = pop;
                SegmentPool.INSTANCE.recycle(segment);
                segment = pop;
            }
        }
        return this;
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream inputStream) throws IOException {
        Intrinsics.checkParameterIsNotNull(inputStream, "input");
        readFrom(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream inputStream, long j) throws IOException {
        Intrinsics.checkParameterIsNotNull(inputStream, "input");
        if ((j >= 0 ? 1 : null) != null) {
            readFrom(inputStream, j, false);
            return this;
        }
        inputStream = new StringBuilder();
        inputStream.append("byteCount < 0: ");
        inputStream.append(j);
        throw new IllegalArgumentException(inputStream.toString().toString());
    }

    private final void readFrom(InputStream inputStream, long j, boolean z) throws IOException {
        while (true) {
            if (j <= 0) {
                if (!z) {
                    return;
                }
            }
            Segment writableSegment$okio = writableSegment$okio(1);
            int read = inputStream.read(writableSegment$okio.data, writableSegment$okio.limit, (int) Math.min(j, (long) (8192 - writableSegment$okio.limit)));
            if (read == -1) {
                break;
            }
            writableSegment$okio.limit += read;
            long j2 = (long) read;
            this.size += j2;
            j -= j2;
        }
        if (writableSegment$okio.pos == writableSegment$okio.limit) {
            this.head = writableSegment$okio.pop();
            SegmentPool.INSTANCE.recycle(writableSegment$okio);
        }
        if (!z) {
            throw new EOFException();
        }
    }

    public short readShortLe() throws EOFException {
        return -Util.reverseBytes(readShort());
    }

    public int readIntLe() throws EOFException {
        return -Util.reverseBytes(readInt());
    }

    public long readLongLe() throws EOFException {
        return -Util.reverseBytes(readLong());
    }

    @NotNull
    public String readUtf8() {
        return readString(this.size, Charsets.UTF_8);
    }

    @NotNull
    public String readUtf8(long j) throws EOFException {
        return readString(j, Charsets.UTF_8);
    }

    @NotNull
    public String readString(@NotNull Charset charset) {
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        return readString(this.size, charset);
    }

    @NotNull
    public String readString(long j, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            charset = new StringBuilder();
            charset.append("byteCount: ");
            charset.append(j);
            throw new IllegalArgumentException(charset.toString().toString());
        } else if (this.size < j) {
            throw new EOFException();
        } else if (j == 0) {
            return "";
        } else {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            if (((long) i) + j > ((long) segment.limit)) {
                return new String(readByteArray(j), charset);
            }
            int i2 = (int) j;
            String str = new String(segment.data, i, i2, charset);
            segment.pos += i2;
            this.size -= j;
            if (segment.pos == segment.limit) {
                this.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            }
            return str;
        }
    }

    @NotNull
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    public int read(@NotNull ByteBuffer byteBuffer) throws IOException {
        Intrinsics.checkParameterIsNotNull(byteBuffer, "sink");
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), segment.limit - segment.pos);
        byteBuffer.put(segment.data, segment.pos, min);
        segment.pos += min;
        this.size -= (long) min;
        if (segment.pos == segment.limit) {
            this.head = segment.pop();
            SegmentPool.INSTANCE.recycle(segment);
        }
        return min;
    }

    @NotNull
    public Buffer writeUtf8(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "string");
        return writeUtf8(str, 0, str.length());
    }

    @NotNull
    public Buffer writeString(@NotNull String str, @NotNull Charset charset) {
        Intrinsics.checkParameterIsNotNull(str, "string");
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        return writeString(str, 0, str.length(), charset);
    }

    @NotNull
    public Buffer writeString(@NotNull String str, int i, int i2, @NotNull Charset charset) {
        Intrinsics.checkParameterIsNotNull(str, "string");
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        Object obj = 1;
        if ((i >= 0 ? 1 : null) != null) {
            if ((i2 >= i ? 1 : null) != null) {
                if (i2 > str.length()) {
                    obj = null;
                }
                if (obj == null) {
                    i = new StringBuilder();
                    i.append("endIndex > string.length: ");
                    i.append(i2);
                    i.append(" > ");
                    i.append(str.length());
                    throw new IllegalArgumentException(i.toString().toString());
                } else if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
                    return writeUtf8(str, i, i2);
                } else {
                    str = str.substring(i, i2);
                    Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (str != null) {
                        byte[] bytes = str.getBytes(charset);
                        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                        return write(bytes, 0, bytes.length);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            str = new StringBuilder();
            str.append("endIndex < beginIndex: ");
            str.append(i2);
            str.append(" < ");
            str.append(i);
            throw new IllegalArgumentException(str.toString().toString());
        }
        str = new StringBuilder();
        str.append("beginIndex < 0: ");
        str.append(i);
        throw new IllegalArgumentException(str.toString().toString());
    }

    public int write(@NotNull ByteBuffer byteBuffer) throws IOException {
        Intrinsics.checkParameterIsNotNull(byteBuffer, LogConstants.ENTER_SOURCE);
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            Segment writableSegment$okio = writableSegment$okio(1);
            int min = Math.min(i, 8192 - writableSegment$okio.limit);
            byteBuffer.get(writableSegment$okio.data, writableSegment$okio.limit, min);
            i -= min;
            writableSegment$okio.limit += min;
        }
        this.size += (long) remaining;
        return remaining;
    }

    @NotNull
    public Buffer writeShortLe(int i) {
        return writeShort(-Util.reverseBytes((short) i));
    }

    @NotNull
    public Buffer writeIntLe(int i) {
        return writeInt(-Util.reverseBytes(i));
    }

    @NotNull
    public Buffer writeLongLe(long j) {
        return writeLong(-Util.reverseBytes(j));
    }

    public long indexOf(byte b) {
        return indexOf(b, 0, Long.MAX_VALUE);
    }

    public long indexOf(byte b, long j) {
        return indexOf(b, j, Long.MAX_VALUE);
    }

    public long indexOf(@NotNull ByteString byteString) throws IOException {
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        return indexOf(byteString, 0);
    }

    public long indexOfElement(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "targetBytes");
        return indexOfElement(byteString, 0);
    }

    public boolean rangeEquals(long j, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        return rangeEquals(j, byteString, 0, byteString.size());
    }

    @NotNull
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @NotNull
    public final ByteString md5() {
        return digest("MD5");
    }

    @NotNull
    public final ByteString sha1() {
        return digest(McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    @NotNull
    public final ByteString sha256() {
        return digest("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return digest("SHA-512");
    }

    private final ByteString digest(String str) {
        str = MessageDigest.getInstance(str);
        Segment segment = this.head;
        if (segment != null) {
            byte[] bArr = segment.data;
            int i = segment.pos;
            str.update(bArr, i, segment.limit - i);
            Segment segment2 = segment.next;
            if (segment2 == null) {
                Intrinsics.throwNpe();
            }
            while (segment2 != segment) {
                byte[] bArr2 = segment2.data;
                int i2 = segment2.pos;
                str.update(bArr2, i2, segment2.limit - i2);
                segment2 = segment2.next;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
            }
        }
        str = str.digest();
        Intrinsics.checkExpressionValueIsNotNull(str, "messageDigest.digest()");
        return new ByteString(str);
    }

    @NotNull
    public final ByteString hmacSha1(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return hmac(Constants.HMAC_SHA1_ALGORITHM, byteString);
    }

    @NotNull
    public final ByteString hmacSha256(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return hmac("HmacSHA256", byteString);
    }

    @NotNull
    public final ByteString hmacSha512(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return hmac("HmacSHA512", byteString);
    }

    private final ByteString hmac(String str, ByteString byteString) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            Object obj = this.head;
            if (obj != null) {
                instance.update(obj.data, obj.pos, obj.limit - obj.pos);
                byteString = obj.next;
                if (byteString == null) {
                    Intrinsics.throwNpe();
                }
                while (byteString != obj) {
                    instance.update(byteString.data, byteString.pos, byteString.limit - byteString.pos);
                    byteString = byteString.next;
                    if (byteString == null) {
                        Intrinsics.throwNpe();
                    }
                }
            }
            byteString = instance.doFinal();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "mac.doFinal()");
            return new ByteString(byteString);
        } catch (String str2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public String toString() {
        return snapshot().toString();
    }

    @NotNull
    public Buffer clone() {
        return copy();
    }

    public static /* synthetic */ Buffer$UnsafeCursor readUnsafe$default(Buffer buffer, Buffer$UnsafeCursor buffer$UnsafeCursor, int i, Object obj) {
        if ((i & 1) != 0) {
            buffer$UnsafeCursor = new Buffer$UnsafeCursor();
        }
        return buffer.readUnsafe(buffer$UnsafeCursor);
    }

    @NotNull
    @JvmOverloads
    public final Buffer$UnsafeCursor readUnsafe(@NotNull Buffer$UnsafeCursor buffer$UnsafeCursor) {
        Intrinsics.checkParameterIsNotNull(buffer$UnsafeCursor, "unsafeCursor");
        if ((buffer$UnsafeCursor.buffer == null ? 1 : null) != null) {
            buffer$UnsafeCursor.buffer = this;
            buffer$UnsafeCursor.readWrite = false;
            return buffer$UnsafeCursor;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    public static /* synthetic */ Buffer$UnsafeCursor readAndWriteUnsafe$default(Buffer buffer, Buffer$UnsafeCursor buffer$UnsafeCursor, int i, Object obj) {
        if ((i & 1) != 0) {
            buffer$UnsafeCursor = new Buffer$UnsafeCursor();
        }
        return buffer.readAndWriteUnsafe(buffer$UnsafeCursor);
    }

    @NotNull
    @JvmOverloads
    public final Buffer$UnsafeCursor readAndWriteUnsafe(@NotNull Buffer$UnsafeCursor buffer$UnsafeCursor) {
        Intrinsics.checkParameterIsNotNull(buffer$UnsafeCursor, "unsafeCursor");
        if ((buffer$UnsafeCursor.buffer == null ? 1 : null) != null) {
            buffer$UnsafeCursor.buffer = this;
            buffer$UnsafeCursor.readWrite = true;
            return buffer$UnsafeCursor;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}))
    @JvmName(name = "-deprecated_getByte")
    public final byte -deprecated_getByte(long j) {
        return getByte(j);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final long -deprecated_size() {
        return this.size;
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer buffer, long j, long j2) {
        Intrinsics.checkParameterIsNotNull(buffer, "out");
        -Util.checkOffsetAndCount(size(), j, j2);
        if (j2 != 0) {
            buffer.setSize$okio(buffer.size() + j2);
            Segment segment = this.head;
            while (true) {
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                int i = segment.limit;
                int i2 = segment.pos;
                if (j < ((long) (i - i2))) {
                    break;
                }
                j -= (long) (i - i2);
                segment = segment.next;
            }
            while (j2 > 0) {
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                Segment sharedCopy = segment.sharedCopy();
                sharedCopy.pos += (int) j;
                sharedCopy.limit = Math.min(sharedCopy.pos + ((int) j2), sharedCopy.limit);
                j = buffer.head;
                if (j == null) {
                    sharedCopy.prev = sharedCopy;
                    sharedCopy.next = sharedCopy.prev;
                    buffer.head = sharedCopy.next;
                } else {
                    if (j == null) {
                        Intrinsics.throwNpe();
                    }
                    j = j.prev;
                    if (j == null) {
                        Intrinsics.throwNpe();
                    }
                    j.push(sharedCopy);
                }
                j2 -= (long) (sharedCopy.limit - sharedCopy.pos);
                segment = segment.next;
                j = 0;
            }
        }
        return this;
    }

    public final long completeSegmentByteCount() {
        long size = size();
        if (size == 0) {
            return 0;
        }
        Segment segment = this.head;
        if (segment == null) {
            Intrinsics.throwNpe();
        }
        segment = segment.prev;
        if (segment == null) {
            Intrinsics.throwNpe();
        }
        int i = segment.limit;
        if (i < 8192 && segment.owner) {
            size -= (long) (i - segment.pos);
        }
        return size;
    }

    public byte readByte() throws EOFException {
        if (size() != 0) {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            int i3 = i + 1;
            byte b = segment.data[i];
            setSize$okio(size() - 1);
            if (i3 == i2) {
                this.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    @JvmName(name = "getByte")
    public final byte getByte(long j) {
        -Util.checkOffsetAndCount(size(), j, 1);
        Segment segment = this.head;
        if (segment == null) {
            Intrinsics.throwNpe();
            return null.data[(int) ((((long) null.pos) + j) - -1)];
        } else if (size() - j < j) {
            r1 = size();
            while (r1 > j) {
                segment = segment.prev;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                r1 -= (long) (segment.limit - segment.pos);
            }
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            return segment.data[(int) ((((long) segment.pos) + j) - r1)];
        } else {
            r1 = 0;
            while (true) {
                long j2 = ((long) (segment.limit - segment.pos)) + r1;
                if (j2 > j) {
                    break;
                }
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                r1 = j2;
            }
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            return segment.data[(int) ((((long) segment.pos) + j) - r1)];
        }
    }

    public short readShort() throws EOFException {
        if (size() >= 2) {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = i3 + 1;
            i = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            setSize$okio(size() - 2);
            if (i4 == i2) {
                this.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i4;
            }
            return (short) i;
        }
        throw new EOFException();
    }

    public int readInt() throws EOFException {
        if (size() >= 4) {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (((long) (i2 - i)) < 4) {
                return ((((readByte() & 255) << 24) | ((readByte() & 255) << 16)) | ((readByte() & 255) << 8)) | (readByte() & 255);
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = i3 + 1;
            i = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            i3 = i4 + 1;
            i |= (bArr[i4] & 255) << 8;
            i4 = i3 + 1;
            i |= bArr[i3] & 255;
            setSize$okio(size() - 4);
            if (i4 == i2) {
                this.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i4;
            }
            return i;
        }
        throw new EOFException();
    }

    public long readLong() throws EOFException {
        if (size() >= 8) {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (((long) (i2 - i)) < 8) {
                return ((((long) readInt()) & BodyPartID.bodyIdMax) << 32) | (BodyPartID.bodyIdMax & ((long) readInt()));
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            i = i3 + 1;
            i3 = i + 1;
            long j = (((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i3]) & 255) << 48)) | ((((long) bArr[i]) & 255) << 40);
            i = i3 + 1;
            long j2 = ((((long) bArr[i3]) & 255) << 32) | j;
            int i4 = i + 1;
            i = i4 + 1;
            j2 = (j2 | ((((long) bArr[i]) & 255) << 24)) | ((((long) bArr[i4]) & 255) << 16);
            i4 = i + 1;
            i = i4 + 1;
            j2 = (j2 | ((((long) bArr[i]) & 255) << 8)) | (((long) bArr[i4]) & 255);
            setSize$okio(size() - 8);
            if (i == i2) {
                this.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i;
            }
            return j2;
        }
        throw new EOFException();
    }

    public long readDecimalLong() throws EOFException {
        Buffer buffer = this;
        long j = 0;
        if (size() != 0) {
            int i = 0;
            long j2 = -7;
            Object obj = null;
            Object obj2 = null;
            do {
                Segment segment;
                Segment segment2 = buffer.head;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                byte[] bArr = segment2.data;
                int i2 = segment2.pos;
                int i3 = segment2.limit;
                while (i2 < i3) {
                    byte[] bArr2;
                    byte b = bArr[i2];
                    byte b2 = (byte) 48;
                    if (b < b2 || b > ((byte) 57)) {
                        segment = segment2;
                        bArr2 = bArr;
                        if (b == ((byte) 45) && i == 0) {
                            j2--;
                            obj = 1;
                        } else if (i != 0) {
                            obj2 = 1;
                            if (i2 != i3) {
                                buffer.head = segment.pop();
                                SegmentPool.INSTANCE.recycle(segment);
                            } else {
                                segment.pos = i2;
                            }
                            if (obj2 == null) {
                                break;
                            }
                        } else {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Expected leading [0-9] or '-' character but was 0x");
                            stringBuilder.append(-Util.toHexString(b));
                            throw new NumberFormatException(stringBuilder.toString());
                        }
                    }
                    int i4 = b2 - b;
                    if (j >= BufferKt.OVERFLOW_ZONE) {
                        segment = segment2;
                        bArr2 = bArr;
                        if (j != BufferKt.OVERFLOW_ZONE || ((long) i4) >= j2) {
                            j = (j * 10) + ((long) i4);
                        }
                    }
                    Buffer writeByte = new Buffer().writeDecimalLong(j).writeByte((int) b);
                    if (obj == null) {
                        writeByte.readByte();
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Number too large: ");
                    stringBuilder2.append(writeByte.readUtf8());
                    throw new NumberFormatException(stringBuilder2.toString());
                    i2++;
                    i++;
                    segment2 = segment;
                    bArr = bArr2;
                }
                segment = segment2;
                if (i2 != i3) {
                    segment.pos = i2;
                } else {
                    buffer.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
                if (obj2 == null) {
                    break;
                }
            } while (buffer.head != null);
            setSize$okio(size() - ((long) i));
            return obj != null ? j : -j;
        } else {
            throw new EOFException();
        }
    }

    public long readHexadecimalUnsignedLong() throws EOFException {
        if (size() != 0) {
            int i = 0;
            long j = 0;
            Object obj = null;
            do {
                Segment segment = this.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                byte[] bArr = segment.data;
                int i2 = segment.pos;
                int i3 = segment.limit;
                while (i2 < i3) {
                    int i4;
                    int i5 = bArr[i2];
                    byte b = (byte) 48;
                    if (i5 < b || i5 > ((byte) 57)) {
                        i4 = (byte) 97;
                        if (i5 < i4 || i5 > ((byte) 102)) {
                            b = (byte) 65;
                            if (i5 < b || i5 > ((byte) 70)) {
                                if (i != 0) {
                                    obj = 1;
                                    if (i2 != i3) {
                                        this.head = segment.pop();
                                        SegmentPool.INSTANCE.recycle(segment);
                                    } else {
                                        segment.pos = i2;
                                    }
                                    if (obj == null) {
                                        break;
                                    }
                                } else {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Expected leading [0-9a-fA-F] character but was 0x");
                                    stringBuilder.append(-Util.toHexString(i5));
                                    throw new NumberFormatException(stringBuilder.toString());
                                }
                            }
                        }
                        i4 = (i5 - i4) + 10;
                    } else {
                        i4 = i5 - b;
                    }
                    if ((-1152921504606846976L & j) == 0) {
                        j = (j << 4) | ((long) i4);
                        i2++;
                        i++;
                    } else {
                        Buffer writeByte = new Buffer().writeHexadecimalUnsignedLong(j).writeByte(i5);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Number too large: ");
                        stringBuilder2.append(writeByte.readUtf8());
                        throw new NumberFormatException(stringBuilder2.toString());
                    }
                }
                if (i2 != i3) {
                    segment.pos = i2;
                } else {
                    this.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
                if (obj == null) {
                    break;
                }
            } while (this.head != null);
            setSize$okio(size() - ((long) i));
            return j;
        }
        throw new EOFException();
    }

    @NotNull
    public ByteString readByteString() {
        return readByteString(size());
    }

    @NotNull
    public ByteString readByteString(long j) throws EOFException {
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("byteCount: ");
            stringBuilder.append(j);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        } else if (size() < j) {
            throw new EOFException();
        } else if (j < ((long) 4096)) {
            return new ByteString(readByteArray(j));
        } else {
            ByteString snapshot = snapshot((int) j);
            skip(j);
            return snapshot;
        }
    }

    public int select(@NotNull Options options) {
        Intrinsics.checkParameterIsNotNull(options, "options");
        int selectPrefix$default = BufferKt.selectPrefix$default(this, options, false, 2, null);
        if (selectPrefix$default == -1) {
            return -1;
        }
        skip((long) options.getByteStrings$okio()[selectPrefix$default].size());
        return selectPrefix$default;
    }

    public void readFully(@NotNull Buffer buffer, long j) throws EOFException {
        Intrinsics.checkParameterIsNotNull(buffer, "sink");
        if (size() >= j) {
            buffer.write(this, j);
        } else {
            buffer.write(this, size());
            throw new EOFException();
        }
    }

    public long readAll(@NotNull Sink sink) throws IOException {
        Intrinsics.checkParameterIsNotNull(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @Nullable
    public String readUtf8Line() throws EOFException {
        long indexOf = indexOf((byte) 10);
        if (indexOf != -1) {
            return BufferKt.readUtf8Line(this, indexOf);
        }
        return size() != 0 ? readUtf8(size()) : null;
    }

    @NotNull
    public String readUtf8LineStrict(long j) throws EOFException {
        if ((j >= 0 ? 1 : null) != null) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            byte b = (byte) 10;
            long indexOf = indexOf(b, 0, j2);
            if (indexOf != -1) {
                return BufferKt.readUtf8Line(this, indexOf);
            }
            if (j2 < size() && getByte(j2 - 1) == ((byte) 13) && getByte(j2) == b) {
                return BufferKt.readUtf8Line(this, j2);
            }
            Buffer buffer = new Buffer();
            copyTo(buffer, 0, Math.min((long) 32, size()));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\\n not found: limit=");
            stringBuilder.append(Math.min(size(), j));
            stringBuilder.append(" content=");
            stringBuilder.append(buffer.readByteString().hex());
            stringBuilder.append(8230);
            throw new EOFException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("limit < 0: ");
        stringBuilder.append(j);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    public int readUtf8CodePoint() throws EOFException {
        if (size() != 0) {
            int i;
            int i2;
            int i3;
            byte b = getByte(0);
            int i4 = 1;
            if ((b & 128) == 0) {
                i = b & 127;
                i2 = 1;
                i3 = 0;
            } else if ((b & 224) == 192) {
                i = b & 31;
                i2 = 2;
                i3 = 128;
            } else if ((b & 240) == 224) {
                i = b & 15;
                i2 = 3;
                i3 = 2048;
            } else if ((b & 248) == 240) {
                i = b & 7;
                i2 = 4;
                i3 = 65536;
            } else {
                skip(1);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            long j = (long) i2;
            if (size() >= j) {
                while (i4 < i2) {
                    long j2 = (long) i4;
                    b = getByte(j2);
                    if ((b & 192) == 128) {
                        i = (i << 6) | (b & 63);
                        i4++;
                    } else {
                        skip(j2);
                        return Utf8.REPLACEMENT_CODE_POINT;
                    }
                }
                skip(j);
                if (i > 1114111) {
                    return Utf8.REPLACEMENT_CODE_POINT;
                }
                if (55296 <= i) {
                    if (57343 >= i) {
                        return Utf8.REPLACEMENT_CODE_POINT;
                    }
                }
                if (i < i3) {
                    return Utf8.REPLACEMENT_CODE_POINT;
                }
                return i;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("size < ");
            stringBuilder.append(i2);
            stringBuilder.append(": ");
            stringBuilder.append(size());
            stringBuilder.append(" (to read code point prefixed 0x");
            stringBuilder.append(-Util.toHexString(b));
            stringBuilder.append(')');
            throw new EOFException(stringBuilder.toString());
        }
        throw new EOFException();
    }

    @NotNull
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @NotNull
    public byte[] readByteArray(long j) throws EOFException {
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("byteCount: ");
            stringBuilder.append(j);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        } else if (size() >= j) {
            j = new byte[((int) j)];
            readFully(j);
            return j;
        } else {
            throw new EOFException();
        }
    }

    public int read(@NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        return read(bArr, 0, bArr.length);
    }

    public void readFully(@NotNull byte[] bArr) throws EOFException {
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public int read(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        -Util.checkOffsetAndCount((long) bArr.length, (long) i, (long) i2);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        i2 = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i3 = segment.pos;
        ArraysKt.copyInto(bArr2, bArr, i, i3, i3 + i2);
        segment.pos += i2;
        setSize$okio(size() - ((long) i2));
        if (segment.pos != segment.limit) {
            return i2;
        }
        this.head = segment.pop();
        SegmentPool.INSTANCE.recycle(segment);
        return i2;
    }

    public final void clear() {
        skip(size());
    }

    public void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.head;
            if (segment != null) {
                int min = (int) Math.min(j, (long) (segment.limit - segment.pos));
                long j2 = (long) min;
                setSize$okio(size() - j2);
                j -= j2;
                segment.pos += min;
                if (segment.pos == segment.limit) {
                    this.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @NotNull
    public Buffer write(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @NotNull
    public Buffer write(@NotNull ByteString byteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(byteString, "byteString");
        byteString.write$okio(this, i, i2);
        return this;
    }

    @NotNull
    public Buffer writeUtf8(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "string");
        if ((i >= 0 ? 1 : null) != null) {
            if ((i2 >= i ? 1 : null) != null) {
                if ((i2 <= str.length() ? 1 : null) != null) {
                    while (i < i2) {
                        char charAt = str.charAt(i);
                        int i3;
                        int min;
                        int i4;
                        int i5;
                        if (charAt < '') {
                            Segment writableSegment$okio = writableSegment$okio(1);
                            byte[] bArr = writableSegment$okio.data;
                            i3 = writableSegment$okio.limit - i;
                            min = Math.min(i2, 8192 - i3);
                            i4 = i + 1;
                            bArr[i + i3] = (byte) charAt;
                            while (i4 < min) {
                                i = str.charAt(i4);
                                if (i >= 128) {
                                    break;
                                }
                                i5 = i4 + 1;
                                bArr[i4 + i3] = (byte) i;
                                i4 = i5;
                            }
                            i3 += i4;
                            i = writableSegment$okio.limit;
                            i3 -= i;
                            writableSegment$okio.limit = i + i3;
                            setSize$okio(size() + ((long) i3));
                            i = i4;
                        } else {
                            if (charAt < 'ࠀ') {
                                Segment writableSegment$okio2 = writableSegment$okio(2);
                                byte[] bArr2 = writableSegment$okio2.data;
                                min = writableSegment$okio2.limit;
                                bArr2[min] = (byte) ((charAt >> 6) | 192);
                                bArr2[min + 1] = (byte) ((charAt & 63) | 128);
                                writableSegment$okio2.limit = min + 2;
                                setSize$okio(size() + 2);
                            } else {
                                Segment writableSegment$okio3;
                                byte[] bArr3;
                                if (charAt >= '?') {
                                    if (charAt <= '?') {
                                        i3 = i + 1;
                                        if (i3 < i2) {
                                            min = str.charAt(i3);
                                        } else {
                                            min = 0;
                                        }
                                        if (charAt <= CharCompanionObject.MAX_HIGH_SURROGATE && Utf8.LOG_SURROGATE_HEADER <= min) {
                                            if (57343 >= min) {
                                                i5 = (((charAt & 1023) << 10) | (min & 1023)) + 65536;
                                                writableSegment$okio3 = writableSegment$okio(4);
                                                bArr3 = writableSegment$okio3.data;
                                                i4 = writableSegment$okio3.limit;
                                                bArr3[i4] = (byte) ((i5 >> 18) | 240);
                                                bArr3[i4 + 1] = (byte) (((i5 >> 12) & 63) | 128);
                                                bArr3[i4 + 2] = (byte) (((i5 >> 6) & 63) | 128);
                                                bArr3[i4 + 3] = (byte) ((i5 & 63) | 128);
                                                writableSegment$okio3.limit = i4 + 4;
                                                setSize$okio(size() + 4);
                                                i += 2;
                                            }
                                        }
                                        writeByte(63);
                                        i = i3;
                                    }
                                }
                                writableSegment$okio3 = writableSegment$okio(3);
                                bArr3 = writableSegment$okio3.data;
                                i4 = writableSegment$okio3.limit;
                                bArr3[i4] = (byte) ((charAt >> 12) | 224);
                                bArr3[i4 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                                bArr3[i4 + 2] = (byte) ((charAt & 63) | 128);
                                writableSegment$okio3.limit = i4 + 3;
                                setSize$okio(size() + 3);
                            }
                            i++;
                        }
                    }
                    return this;
                }
                i = new StringBuilder();
                i.append("endIndex > string.length: ");
                i.append(i2);
                i.append(" > ");
                i.append(str.length());
                throw new IllegalArgumentException(i.toString().toString());
            }
            str = new StringBuilder();
            str.append("endIndex < beginIndex: ");
            str.append(i2);
            str.append(" < ");
            str.append(i);
            throw new IllegalArgumentException(str.toString().toString());
        }
        str = new StringBuilder();
        str.append("beginIndex < 0: ");
        str.append(i);
        throw new IllegalArgumentException(str.toString().toString());
    }

    @NotNull
    public Buffer writeUtf8CodePoint(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            r3 = writableSegment$okio(2);
            r4 = r3.data;
            r5 = r3.limit;
            r4[r5] = (byte) ((i >> 6) | 192);
            r4[r5 + 1] = (byte) ((i & 63) | 128);
            r3.limit = r5 + 2;
            setSize$okio(size() + 2);
        } else {
            if (55296 <= i) {
                if (57343 >= i) {
                    writeByte(63);
                }
            }
            if (i < 65536) {
                r3 = writableSegment$okio(3);
                r4 = r3.data;
                r5 = r3.limit;
                r4[r5] = (byte) ((i >> 12) | 224);
                r4[r5 + 1] = (byte) (((i >> 6) & 63) | 128);
                r4[r5 + 2] = (byte) ((i & 63) | 128);
                r3.limit = r5 + 3;
                setSize$okio(size() + 3);
            } else if (i <= 1114111) {
                r3 = writableSegment$okio(4);
                r4 = r3.data;
                r5 = r3.limit;
                r4[r5] = (byte) ((i >> 18) | 240);
                r4[r5 + 1] = (byte) (((i >> 12) & 63) | 128);
                r4[r5 + 2] = (byte) (((i >> 6) & 63) | 128);
                r4[r5 + 3] = (byte) ((i & 63) | 128);
                r3.limit = r5 + 4;
                setSize$okio(size() + 4);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected code point: 0x");
                stringBuilder.append(-Util.toHexString(i));
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return this;
    }

    @NotNull
    public Buffer write(@NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, LogConstants.ENTER_SOURCE);
        return write(bArr, 0, bArr.length);
    }

    @NotNull
    public Buffer write(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(bArr, LogConstants.ENTER_SOURCE);
        long j = (long) i2;
        -Util.checkOffsetAndCount((long) bArr.length, (long) i, j);
        i2 += i;
        while (i < i2) {
            Segment writableSegment$okio = writableSegment$okio(1);
            int min = Math.min(i2 - i, 8192 - writableSegment$okio.limit);
            int i3 = i + min;
            ArraysKt.copyInto(bArr, writableSegment$okio.data, writableSegment$okio.limit, i, i3);
            writableSegment$okio.limit += min;
            i = i3;
        }
        setSize$okio(size() + j);
        return this;
    }

    public long writeAll(@NotNull Source source) throws IOException {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        long j = 0;
        while (true) {
            long read = source.read(this, (long) 8192);
            if (read == -1) {
                return j;
            }
            j += read;
        }
    }

    @NotNull
    public Buffer write(@NotNull Source source, long j) throws IOException {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        while (j > 0) {
            long read = source.read(this, j);
            if (read != -1) {
                j -= read;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @NotNull
    public Buffer writeByte(int i) {
        Segment writableSegment$okio = writableSegment$okio(1);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        writableSegment$okio.limit = i2 + 1;
        bArr[i2] = (byte) i;
        setSize$okio(size() + 1);
        return this;
    }

    @NotNull
    public Buffer writeShort(int i) {
        Segment writableSegment$okio = writableSegment$okio(2);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        i2 = i3 + 1;
        bArr[i3] = (byte) (i & 255);
        writableSegment$okio.limit = i2;
        setSize$okio(size() + 2);
        return this;
    }

    @NotNull
    public Buffer writeInt(int i) {
        Segment writableSegment$okio = writableSegment$okio(4);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        i2 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        i2 = i3 + 1;
        bArr[i3] = (byte) (i & 255);
        writableSegment$okio.limit = i2;
        setSize$okio(size() + 4);
        return this;
    }

    @NotNull
    public Buffer writeLong(long j) {
        Segment writableSegment$okio = writableSegment$okio(8);
        byte[] bArr = writableSegment$okio.data;
        int i = writableSegment$okio.limit;
        int i2 = i + 1;
        bArr[i] = (byte) ((int) ((j >>> 56) & 255));
        i = i2 + 1;
        bArr[i2] = (byte) ((int) ((j >>> 48) & 255));
        i2 = i + 1;
        bArr[i] = (byte) ((int) ((j >>> 40) & 255));
        i = i2 + 1;
        bArr[i2] = (byte) ((int) ((j >>> 32) & 255));
        i2 = i + 1;
        bArr[i] = (byte) ((int) ((j >>> 24) & 255));
        i = i2 + 1;
        bArr[i2] = (byte) ((int) ((j >>> 16) & 255));
        i2 = i + 1;
        bArr[i] = (byte) ((int) ((j >>> 8) & 255));
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((int) (j & 255));
        writableSegment$okio.limit = i3;
        setSize$okio(size() + 8);
        return this;
    }

    @NotNull
    public Buffer writeDecimalLong(long j) {
        if (j == 0) {
            return writeByte((int) 48);
        }
        Object obj = null;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return writeUtf8("-9223372036854775808");
            }
            obj = 1;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (obj != null) {
            i++;
        }
        Segment writableSegment$okio = writableSegment$okio(i);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit + i;
        while (j != 0) {
            long j2 = (long) 10;
            i2--;
            bArr[i2] = BufferKt.getHEX_DIGIT_BYTES()[(int) (j % j2)];
            j /= j2;
        }
        if (obj != null) {
            bArr[i2 - 1] = (byte) 45;
        }
        writableSegment$okio.limit += i;
        setSize$okio(size() + ((long) i));
        return this;
    }

    @NotNull
    public Buffer writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            return writeByte((int) 48);
        }
        long j2 = (j >>> 1) | j;
        j2 |= j2 >>> 2;
        j2 |= j2 >>> 4;
        j2 |= j2 >>> 8;
        j2 |= j2 >>> 16;
        j2 |= j2 >>> 32;
        j2 -= (j2 >>> 1) & 6148914691236517205L;
        long j3 = ((j2 >>> 2) & 3689348814741910323L) + (j2 & 3689348814741910323L);
        j2 = ((j3 >>> 4) + j3) & 1085102592571150095L;
        j2 += j2 >>> 8;
        j2 += j2 >>> 16;
        int i = (int) ((((j2 & 63) + ((j2 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment writableSegment$okio = writableSegment$okio(i);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = BufferKt.getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        writableSegment$okio.limit += i;
        setSize$okio(size() + ((long) i));
        return this;
    }

    @NotNull
    public final Segment writableSegment$okio(int i) {
        Object obj = 1;
        if (i < 1 || i > 8192) {
            obj = null;
        }
        if (obj != null) {
            Segment segment = this.head;
            if (segment == null) {
                i = SegmentPool.INSTANCE.take();
                this.head = i;
                i.prev = i;
                i.next = i;
                return i;
            }
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            segment = segment.prev;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            if (segment.limit + i <= 8192) {
                if (segment.owner != 0) {
                    return segment;
                }
            }
            return segment.push(SegmentPool.INSTANCE.take());
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    public void write(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, LogConstants.ENTER_SOURCE);
        if ((buffer != this ? 1 : null) != null) {
            -Util.checkOffsetAndCount(buffer.size(), 0, j);
            while (j > 0) {
                Segment segment = buffer.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                int i = segment.limit;
                Segment segment2 = buffer.head;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                if (j < ((long) (i - segment2.pos))) {
                    segment = this.head;
                    if (segment != null) {
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        segment = segment.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((((long) segment.limit) + j) - ((long) (segment.shared ? 0 : segment.pos)) <= ((long) 8192)) {
                            Segment segment3 = buffer.head;
                            if (segment3 == null) {
                                Intrinsics.throwNpe();
                            }
                            segment3.writeTo(segment, (int) j);
                            buffer.setSize$okio(buffer.size() - j);
                            setSize$okio(size() + j);
                            return;
                        }
                    }
                    segment = buffer.head;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    buffer.head = segment.split((int) j);
                }
                segment = buffer.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                long j2 = (long) (segment.limit - segment.pos);
                buffer.head = segment.pop();
                Segment segment4 = this.head;
                if (segment4 == null) {
                    this.head = segment;
                    segment.prev = segment;
                    segment.next = segment.prev;
                } else {
                    if (segment4 == null) {
                        Intrinsics.throwNpe();
                    }
                    segment4 = segment4.prev;
                    if (segment4 == null) {
                        Intrinsics.throwNpe();
                    }
                    segment4.push(segment).compact();
                }
                buffer.setSize$okio(buffer.size() - j2);
                setSize$okio(size() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public long read(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "sink");
        if ((j >= 0 ? 1 : null) == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount < 0: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (size() == 0) {
            return -1;
        } else {
            if (j > size()) {
                j = size();
            }
            buffer.write(this, j);
            return j;
        }
    }

    public long indexOf(byte b, long j, long j2) {
        Object obj;
        int min;
        long j3;
        long j4 = 0;
        Segment segment;
        byte[] bArr;
        if (0 <= j) {
            if (j2 >= j) {
                obj = 1;
                if (obj == null) {
                    if (j2 > size()) {
                        j2 = size();
                    }
                    if (j == j2) {
                        return -1;
                    }
                    segment = this.head;
                    if (segment != null) {
                        return -1;
                    }
                    if (size() - j >= j) {
                        j4 = size();
                        while (j4 > j) {
                            segment = segment.prev;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j4 -= (long) (segment.limit - segment.pos);
                        }
                        if (segment != null) {
                            return -1;
                        }
                        while (j4 < j2) {
                            bArr = segment.data;
                            min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j4);
                            j = (int) ((((long) segment.pos) + j) - j4);
                            while (j < min) {
                                if (bArr[j] == b) {
                                    j++;
                                }
                            }
                            j = ((long) (segment.limit - segment.pos)) + j4;
                            segment = segment.next;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j4 = j;
                        }
                        return -1;
                    }
                    while (true) {
                        j3 = ((long) (segment.limit - segment.pos)) + j4;
                        if (j3 > j) {
                            break;
                        }
                        segment = segment.next;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j4 = j3;
                    }
                    if (segment != null) {
                        return -1;
                    }
                    while (j4 < j2) {
                        bArr = segment.data;
                        min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j4);
                        j = (int) ((((long) segment.pos) + j) - j4);
                        while (j < min) {
                            if (bArr[j] == b) {
                                j++;
                            }
                        }
                        j = ((long) (segment.limit - segment.pos)) + j4;
                        segment = segment.next;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j4 = j;
                    }
                    return -1;
                    return ((long) (j - segment.pos)) + j4;
                }
                b = new StringBuilder();
                b.append("size=");
                b.append(size());
                b.append(" fromIndex=");
                b.append(j);
                b.append(" toIndex=");
                b.append(j2);
                throw new IllegalArgumentException(b.toString().toString());
            }
        }
        obj = null;
        if (obj == null) {
            b = new StringBuilder();
            b.append("size=");
            b.append(size());
            b.append(" fromIndex=");
            b.append(j);
            b.append(" toIndex=");
            b.append(j2);
            throw new IllegalArgumentException(b.toString().toString());
        }
        if (j2 > size()) {
            j2 = size();
        }
        if (j == j2) {
            return -1;
        }
        segment = this.head;
        if (segment != null) {
            return -1;
        }
        if (size() - j >= j) {
            while (true) {
                j3 = ((long) (segment.limit - segment.pos)) + j4;
                if (j3 > j) {
                    break;
                }
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j4 = j3;
            }
            if (segment != null) {
                return -1;
            }
            while (j4 < j2) {
                bArr = segment.data;
                min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j4);
                j = (int) ((((long) segment.pos) + j) - j4);
                while (j < min) {
                    if (bArr[j] == b) {
                        j++;
                    }
                }
                j = ((long) (segment.limit - segment.pos)) + j4;
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j4 = j;
            }
            return -1;
        }
        j4 = size();
        while (j4 > j) {
            segment = segment.prev;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            j4 -= (long) (segment.limit - segment.pos);
        }
        if (segment != null) {
            return -1;
        }
        while (j4 < j2) {
            bArr = segment.data;
            min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j4);
            j = (int) ((((long) segment.pos) + j) - j4);
            while (j < min) {
                if (bArr[j] == b) {
                    j++;
                }
            }
            j = ((long) (segment.limit - segment.pos)) + j4;
            segment = segment.next;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            j4 = j;
        }
        return -1;
        return ((long) (j - segment.pos)) + j4;
    }

    public long indexOf(@NotNull ByteString byteString, long j) throws IOException {
        long j2 = j;
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        if ((byteString.size() > 0 ? 1 : null) != null) {
            long j3 = 0;
            if ((j2 >= 0 ? 1 : null) != null) {
                Segment segment = this.head;
                if (segment != null) {
                    long j4;
                    byte[] internalArray$okio;
                    byte b;
                    int size;
                    long size2;
                    int i;
                    if (size() - j2 < j2) {
                        j3 = size();
                        while (j3 > j2) {
                            segment = segment.prev;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j3 -= (long) (segment.limit - segment.pos);
                        }
                        if (segment != null) {
                            internalArray$okio = byteString.internalArray$okio();
                            b = internalArray$okio[0];
                            size = byteString.size();
                            size2 = (size() - ((long) size)) + 1;
                            while (j3 < size2) {
                                byte[] bArr = segment.data;
                                byteString = j3;
                                int min = (int) Math.min((long) segment.limit, (((long) segment.pos) + size2) - j3);
                                i = (int) ((((long) segment.pos) + j2) - byteString);
                                while (i < min) {
                                    if (bArr[i] == b && BufferKt.rangeEquals(segment, i + 1, internalArray$okio, 1, size)) {
                                        j4 = ((long) (i - segment.pos)) + byteString;
                                    } else {
                                        i++;
                                    }
                                }
                                j2 = byteString + ((long) (segment.limit - segment.pos));
                                segment = segment.next;
                                if (segment == null) {
                                    Intrinsics.throwNpe();
                                }
                                j3 = j2;
                            }
                        }
                    } else {
                        while (true) {
                            j4 = ((long) (segment.limit - segment.pos)) + j3;
                            if (j4 > j2) {
                                break;
                            }
                            segment = segment.next;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j3 = j4;
                        }
                        if (segment != null) {
                            byte[] internalArray$okio2 = byteString.internalArray$okio();
                            b = internalArray$okio2[0];
                            size = byteString.size();
                            j4 = (size() - ((long) size)) + 1;
                            while (j3 < j4) {
                                internalArray$okio = segment.data;
                                size2 = j4;
                                int min2 = (int) Math.min((long) segment.limit, (((long) segment.pos) + j4) - j3);
                                for (i = (int) ((((long) segment.pos) + j2) - j3); i < min2; i++) {
                                    if (internalArray$okio[i] == b) {
                                        if (BufferKt.rangeEquals(segment, i + 1, internalArray$okio2, 1, size)) {
                                            j4 = ((long) (i - segment.pos)) + j3;
                                        }
                                    }
                                }
                                j2 = ((long) (segment.limit - segment.pos)) + j3;
                                segment = segment.next;
                                if (segment == null) {
                                    Intrinsics.throwNpe();
                                }
                                j3 = j2;
                                j4 = size2;
                            }
                        }
                    }
                    return j4;
                }
                return -1;
            }
            Buffer buffer = this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fromIndex < 0: ");
            stringBuilder.append(j2);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
        buffer = this;
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    public long indexOfElement(@NotNull ByteString byteString, long j) {
        Intrinsics.checkParameterIsNotNull(byteString, "targetBytes");
        long j2 = 0;
        if ((j >= 0 ? 1 : null) != null) {
            Segment segment = this.head;
            if (segment == null) {
                return -1;
            }
            byte b;
            byte[] bArr;
            int i;
            byte b2;
            if (size() - j < j) {
                j2 = size();
                while (j2 > j) {
                    segment = segment.prev;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j2 -= (long) (segment.limit - segment.pos);
                }
                if (segment == null) {
                    return -1;
                }
                if (byteString.size() == 2) {
                    b = byteString.getByte(0);
                    byteString = byteString.getByte(1);
                    while (j2 < size()) {
                        bArr = segment.data;
                        j = (int) ((((long) segment.pos) + j) - j2);
                        i = segment.limit;
                        while (j < i) {
                            b2 = bArr[j];
                            if (b2 != b) {
                                if (b2 != byteString) {
                                    j++;
                                }
                            }
                        }
                        j = ((long) (segment.limit - segment.pos)) + j2;
                        segment = segment.next;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j2 = j;
                    }
                    return -1;
                }
                byteString = byteString.internalArray$okio();
                while (j2 < size()) {
                    bArr = segment.data;
                    j = (int) ((((long) segment.pos) + j) - j2);
                    i = segment.limit;
                    while (j < i) {
                        b2 = bArr[j];
                        for (byte b3 : byteString) {
                            if (b2 == b3) {
                                byteString = segment.pos;
                                return ((long) (j - byteString)) + j2;
                            }
                        }
                        j++;
                    }
                    j = ((long) (segment.limit - segment.pos)) + j2;
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j2 = j;
                }
                return -1;
            }
            while (true) {
                long j3 = ((long) (segment.limit - segment.pos)) + j2;
                if (j3 > j) {
                    break;
                }
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j2 = j3;
            }
            if (segment == null) {
                return -1;
            }
            if (byteString.size() == 2) {
                b = byteString.getByte(0);
                byteString = byteString.getByte(1);
                while (j2 < size()) {
                    bArr = segment.data;
                    j = (int) ((((long) segment.pos) + j) - j2);
                    i = segment.limit;
                    while (j < i) {
                        b2 = bArr[j];
                        if (b2 != b) {
                            if (b2 != byteString) {
                                j++;
                            }
                        }
                    }
                    j = ((long) (segment.limit - segment.pos)) + j2;
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j2 = j;
                }
                return -1;
            }
            byteString = byteString.internalArray$okio();
            while (j2 < size()) {
                bArr = segment.data;
                j = (int) ((((long) segment.pos) + j) - j2);
                i = segment.limit;
                while (j < i) {
                    b2 = bArr[j];
                    for (byte b32 : byteString) {
                        if (b2 == b32) {
                            byteString = segment.pos;
                            return ((long) (j - byteString)) + j2;
                        }
                    }
                    j++;
                }
                j = ((long) (segment.limit - segment.pos)) + j2;
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j2 = j;
            }
            return -1;
            byteString = segment.pos;
            return ((long) (j - byteString)) + j2;
        }
        byteString = new StringBuilder();
        byteString.append("fromIndex < 0: ");
        byteString.append(j);
        throw new IllegalArgumentException(byteString.toString().toString());
    }

    public boolean rangeEquals(long j, @NotNull ByteString byteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        if (j < 0 || i < 0 || i2 < 0 || size() - j < ((long) i2)) {
            return false;
        }
        if (byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (getByte(((long) i3) + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(@Nullable Object obj) {
        Buffer buffer = obj;
        if (this != buffer) {
            if (!(buffer instanceof Buffer)) {
                return false;
            }
            buffer = buffer;
            if (size() != buffer.size()) {
                return false;
            }
            if (size() != 0) {
                Segment segment = r0.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                Segment segment2 = buffer.head;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                int i = segment.pos;
                int i2 = segment2.pos;
                Segment segment3 = segment2;
                segment2 = segment;
                int i3 = i2;
                i2 = i;
                long j = 0;
                while (j < size()) {
                    long min = (long) Math.min(segment2.limit - i2, segment3.limit - i3);
                    long j2 = 0;
                    while (j2 < min) {
                        int i4 = i2 + 1;
                        int i5 = i3 + 1;
                        if (segment2.data[i2] != segment3.data[i3]) {
                            return false;
                        }
                        j2++;
                        i2 = i4;
                        i3 = i5;
                    }
                    if (i2 == segment2.limit) {
                        segment2 = segment2.next;
                        if (segment2 == null) {
                            Intrinsics.throwNpe();
                        }
                        i2 = segment2.pos;
                    }
                    if (i3 == segment3.limit) {
                        segment3 = segment3.next;
                        if (segment3 == null) {
                            Intrinsics.throwNpe();
                        }
                        i3 = segment3.pos;
                    }
                    j += min;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        Segment segment = this.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            for (int i2 = segment.pos; i2 < segment.limit; i2++) {
                i = (i * 31) + segment.data[i2];
            }
            segment = segment.next;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
        } while (segment != this.head);
        return i;
    }

    @NotNull
    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (size() != 0) {
            Segment segment = this.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            Segment sharedCopy = segment.sharedCopy();
            buffer.head = sharedCopy;
            sharedCopy.prev = buffer.head;
            sharedCopy.next = sharedCopy.prev;
            for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
                Segment segment3 = sharedCopy.prev;
                if (segment3 == null) {
                    Intrinsics.throwNpe();
                }
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                segment3.push(segment2.sharedCopy());
            }
            buffer.setSize$okio(size());
        }
        return buffer;
    }

    @NotNull
    public final ByteString snapshot() {
        if ((size() <= ((long) Integer.MAX_VALUE) ? 1 : null) != null) {
            return snapshot((int) size());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("size > Int.MAX_VALUE: ");
        stringBuilder.append(size());
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    @NotNull
    public final ByteString snapshot(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        -Util.checkOffsetAndCount(size(), 0, (long) i);
        int i2 = 0;
        Segment segment = this.head;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i5 = segment.limit;
            int i6 = segment.pos;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[(i4 * 2)];
        Segment segment2 = this.head;
        int i7 = 0;
        while (i2 < i) {
            if (segment2 == null) {
                Intrinsics.throwNpe();
            }
            bArr[i7] = segment2.data;
            i2 += segment2.limit - segment2.pos;
            iArr[i7] = Math.min(i2, i);
            iArr[bArr.length + i7] = segment2.pos;
            segment2.shared = true;
            i7++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }
}
