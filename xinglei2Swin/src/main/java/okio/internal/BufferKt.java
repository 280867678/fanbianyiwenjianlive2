package okio.internal;

import com.google.android.exoplayer2.C;
import com.slzhibo.library.utils.LogConstants;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okio.-Platform;
import okio.-Util;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\b\u001a\r\u0010\u0014\u001a\u00020\u0005*\u00020\u0013H\b\u001a\r\u0010\u0015\u001a\u00020\u0013*\u00020\u0013H\b\u001a%\u0010\u0016\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\u0017\u0010\u001a\u001a\u00020\n*\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\b\u001a\u0015\u0010\u001d\u001a\u00020\u001e*\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0005H\b\u001a\r\u0010 \u001a\u00020\b*\u00020\u0013H\b\u001a%\u0010!\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\b\u001a\u001d\u0010!\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0005H\b\u001a\u001d\u0010&\u001a\u00020\u0005*\u00020\u00132\u0006\u0010'\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0005H\b\u001a-\u0010(\u001a\u00020\n*\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\b\u001a\u0015\u0010)\u001a\u00020\b*\u00020\u00132\u0006\u0010*\u001a\u00020\u0001H\b\u001a%\u0010)\u001a\u00020\b*\u00020\u00132\u0006\u0010*\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\b\u001a\u001d\u0010)\u001a\u00020\u0005*\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\u0015\u0010+\u001a\u00020\u0005*\u00020\u00132\u0006\u0010*\u001a\u00020,H\b\u001a\r\u0010-\u001a\u00020\u001e*\u00020\u0013H\b\u001a\r\u0010.\u001a\u00020\u0001*\u00020\u0013H\b\u001a\u0015\u0010.\u001a\u00020\u0001*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\r\u0010/\u001a\u00020%*\u00020\u0013H\b\u001a\u0015\u0010/\u001a\u00020%*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\r\u00100\u001a\u00020\u0005*\u00020\u0013H\b\u001a\u0015\u00101\u001a\u00020\u0012*\u00020\u00132\u0006\u0010*\u001a\u00020\u0001H\b\u001a\u001d\u00101\u001a\u00020\u0012*\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\r\u00102\u001a\u00020\u0005*\u00020\u0013H\b\u001a\r\u00103\u001a\u00020\b*\u00020\u0013H\b\u001a\r\u00104\u001a\u00020\u0005*\u00020\u0013H\b\u001a\r\u00105\u001a\u000206*\u00020\u0013H\b\u001a\u0015\u00107\u001a\u000208*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\r\u00109\u001a\u00020\b*\u00020\u0013H\b\u001a\u000f\u0010:\u001a\u0004\u0018\u000108*\u00020\u0013H\b\u001a\u0015\u0010;\u001a\u000208*\u00020\u00132\u0006\u0010<\u001a\u00020\u0005H\b\u001a\u0015\u0010=\u001a\u00020\b*\u00020\u00132\u0006\u0010>\u001a\u00020?H\b\u001a\u0015\u0010@\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\r\u0010A\u001a\u00020%*\u00020\u0013H\b\u001a\u0015\u0010A\u001a\u00020%*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\bH\b\u001a\u0015\u0010B\u001a\u00020\f*\u00020\u00132\u0006\u0010C\u001a\u00020\bH\b\u001a\u0015\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020\u0001H\b\u001a%\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\b\u001a\u001d\u0010D\u001a\u00020\u0012*\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a)\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010F\u001a\u00020%2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bH\b\u001a\u001d\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020G2\u0006\u0010\u0019\u001a\u00020\u0005H\b\u001a\u0015\u0010H\u001a\u00020\u0005*\u00020\u00132\u0006\u0010E\u001a\u00020GH\b\u001a\u0015\u0010I\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\"\u001a\u00020\bH\b\u001a\u0015\u0010J\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\b\u001a\u0015\u0010L\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\b\u001a\u0015\u0010M\u001a\u00020\u0013*\u00020\u00132\u0006\u0010N\u001a\u00020\bH\b\u001a\u0015\u0010O\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\b\u001a\u0015\u0010P\u001a\u00020\u0013*\u00020\u00132\u0006\u0010Q\u001a\u00020\bH\b\u001a%\u0010R\u001a\u00020\u0013*\u00020\u00132\u0006\u0010S\u001a\u0002082\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\b\u001a\u0015\u0010V\u001a\u00020\u0013*\u00020\u00132\u0006\u0010W\u001a\u00020\bH\b\u001a\u0014\u0010X\u001a\u000208*\u00020\u00132\u0006\u0010Y\u001a\u00020\u0005H\u0000\u001a<\u0010Z\u001a\u0002H[\"\u0004\b\u0000\u0010[*\u00020\u00132\u0006\u0010#\u001a\u00020\u00052\u001a\u0010\\\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H[0]H\b¢\u0006\u0002\u0010^\u001a\u001e\u0010_\u001a\u00020\b*\u00020\u00132\u0006\u0010>\u001a\u00020?2\b\b\u0002\u0010`\u001a\u00020\nH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", "segment", "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lokio/Buffer;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", "", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonSelect", "options", "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", "T", "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"}, k = 2, mv = {1, 1, 16})
public final class BufferKt {
    @NotNull
    private static final byte[] HEX_DIGIT_BYTES = -Platform.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(@NotNull Segment segment, int i, @NotNull byte[] bArr, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(segment, "segment");
        Intrinsics.checkParameterIsNotNull(bArr, HttpHeaderValues.BYTES);
        int i4 = segment.limit;
        byte[] bArr2 = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                i = segment.data;
                i4 = segment.pos;
                bArr2 = i;
                i = i4;
                i4 = segment.limit;
            }
            if (bArr2[i] != bArr[i2]) {
                return null;
            }
            i++;
            i2++;
        }
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$readUtf8Line");
        if (j > 0) {
            long j2 = j - 1;
            if (buffer.getByte(j2) == ((byte) 13)) {
                j = buffer.readUtf8(j2);
                buffer.skip(2);
                return j;
            }
        }
        j = buffer.readUtf8(j);
        buffer.skip(1);
        return j;
    }

    public static final <T> T seek(@NotNull Buffer buffer, long j, @NotNull Function2<? super Segment, ? super Long, ? extends T> function2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$seek");
        Intrinsics.checkParameterIsNotNull(function2, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return function2.invoke(null, Long.valueOf(-1));
        }
        long size;
        if (buffer.size() - j < j) {
            size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                size -= (long) (segment.limit - segment.pos);
            }
            return function2.invoke(segment, Long.valueOf(size));
        }
        size = 0;
        while (true) {
            long j2 = ((long) (segment.limit - segment.pos)) + size;
            if (j2 > j) {
                return function2.invoke(segment, Long.valueOf(size));
            }
            segment = segment.next;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            size = j2;
        }
    }

    public static /* synthetic */ int selectPrefix$default(Buffer buffer, Options options, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return selectPrefix(buffer, options, z);
    }

    public static final int selectPrefix(@NotNull Buffer buffer, @NotNull Options options, boolean z) {
        Buffer buffer2 = buffer;
        Intrinsics.checkParameterIsNotNull(buffer2, "$this$selectPrefix");
        Intrinsics.checkParameterIsNotNull(options, "options");
        Segment segment = buffer2.head;
        int i = -2;
        if (segment != null) {
            byte[] bArr = segment.data;
            int i2 = segment.pos;
            int i3 = segment.limit;
            int[] trie$okio = options.getTrie$okio();
            int i4 = i2;
            int i5 = i3;
            int i6 = -1;
            Segment segment2 = segment;
            byte[] bArr2 = bArr;
            int i7 = 0;
            loop0:
            while (true) {
                int i8 = i7 + 1;
                i7 = trie$okio[i7];
                int i9 = i8 + 1;
                i8 = trie$okio[i8];
                if (i8 != -1) {
                    i6 = i8;
                }
                if (segment2 == null) {
                    break;
                }
                int i10;
                int i11;
                Segment segment3;
                if (i7 < 0) {
                    i10 = i9 + (i7 * -1);
                    while (true) {
                        i7 = i4 + 1;
                        i11 = i9 + 1;
                        if ((bArr2[i4] & 255) != trie$okio[i9]) {
                            return i6;
                        }
                        Object obj = i11 == i10 ? 1 : null;
                        if (i7 == i5) {
                            if (segment2 == null) {
                                Intrinsics.throwNpe();
                            }
                            segment3 = segment2.next;
                            if (segment3 == null) {
                                Intrinsics.throwNpe();
                            }
                            i2 = segment3.pos;
                            bArr2 = segment3.data;
                            i5 = segment3.limit;
                            if (segment3 != segment) {
                                int i12 = i2;
                                segment2 = segment3;
                                i7 = i12;
                            } else if (obj == null) {
                                break loop0;
                            } else {
                                i7 = i2;
                                segment2 = null;
                            }
                        }
                        if (obj != null) {
                            break;
                        }
                        i4 = i7;
                        i9 = i11;
                    }
                    i4 = trie$okio[i11];
                    i10 = i7;
                } else {
                    i10 = i4 + 1;
                    i4 = bArr2[i4] & 255;
                    i11 = i9 + i7;
                    while (i9 != i11) {
                        if (i4 == trie$okio[i9]) {
                            i4 = trie$okio[i9 + i7];
                            if (i10 == i5) {
                                segment3 = segment2.next;
                                if (segment3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                i2 = segment3.pos;
                                bArr2 = segment3.data;
                                i5 = segment3.limit;
                                i10 = i2;
                                segment2 = segment3 == segment ? null : segment3;
                            }
                        } else {
                            i9++;
                        }
                    }
                    return i6;
                }
                if (i4 >= 0) {
                    return i4;
                }
                i7 = -i4;
                i4 = i10;
            }
            if (z) {
                return -2;
            }
            return i6;
        }
        if (!z) {
            i = -1;
        }
        return i;
    }

    @NotNull
    public static final Buffer commonCopyTo(@NotNull Buffer buffer, @NotNull Buffer buffer2, long j, long j2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonCopyTo");
        Intrinsics.checkParameterIsNotNull(buffer2, "out");
        -Util.checkOffsetAndCount(buffer.size(), j, j2);
        if (j2 == 0) {
            return buffer;
        }
        buffer2.setSize$okio(buffer2.size() + j2);
        Segment segment = buffer.head;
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
            j = buffer2.head;
            if (j == null) {
                sharedCopy.prev = sharedCopy;
                sharedCopy.next = sharedCopy.prev;
                buffer2.head = sharedCopy.next;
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
        return buffer;
    }

    public static final long commonCompleteSegmentByteCount(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonCompleteSegmentByteCount");
        long size = buffer.size();
        if (size == 0) {
            return 0;
        }
        buffer = buffer.head;
        if (buffer == null) {
            Intrinsics.throwNpe();
        }
        buffer = buffer.prev;
        if (buffer == null) {
            Intrinsics.throwNpe();
        }
        int i = buffer.limit;
        if (i < 8192 && buffer.owner) {
            size -= (long) (i - buffer.pos);
        }
        return size;
    }

    public static final byte commonReadByte(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadByte");
        if (buffer.size() != 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            int i3 = i + 1;
            byte b = segment.data[i];
            buffer.setSize$okio(buffer.size() - 1);
            if (i3 == i2) {
                buffer.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    public static final short commonReadShort(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadShort");
        if (buffer.size() >= 2) {
            Segment segment = buffer.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 2) {
                return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = i3 + 1;
            i = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            buffer.setSize$okio(buffer.size() - 2);
            if (i4 == i2) {
                buffer.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i4;
            }
            return (short) i;
        }
        throw new EOFException();
    }

    public static final int commonReadInt(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadInt");
        if (buffer.size() >= 4) {
            Segment segment = buffer.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (((long) (i2 - i)) < 4) {
                return (buffer.readByte() & 255) | ((((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16)) | ((buffer.readByte() & 255) << 8));
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = i3 + 1;
            i = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            i3 = i4 + 1;
            i |= (bArr[i4] & 255) << 8;
            i4 = i3 + 1;
            i |= bArr[i3] & 255;
            buffer.setSize$okio(buffer.size() - 4);
            if (i4 == i2) {
                buffer.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i4;
            }
            return i;
        }
        throw new EOFException();
    }

    public static final long commonReadLong(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadLong");
        if (buffer.size() >= 8) {
            Segment segment = buffer.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            int i2 = segment.limit;
            if (((long) (i2 - i)) < 8) {
                return ((((long) buffer.readInt()) & BodyPartID.bodyIdMax) << 32) | (BodyPartID.bodyIdMax & ((long) buffer.readInt()));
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
            buffer.setSize$okio(buffer.size() - 8);
            if (i == i2) {
                buffer.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            } else {
                segment.pos = i;
            }
            return j2;
        }
        throw new EOFException();
    }

    public static final byte commonGet(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonGet");
        -Util.checkOffsetAndCount(buffer.size(), j, 1);
        Segment segment = buffer.head;
        if (segment == null) {
            Intrinsics.throwNpe();
            return null.data[(int) ((((long) null.pos) + j) - -1)];
        } else if (buffer.size() - j < j) {
            r1 = buffer.size();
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

    public static final void commonClear(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonClear");
        buffer.skip(buffer.size());
    }

    public static final void commonSkip(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonSkip");
        while (j > 0) {
            Segment segment = buffer.head;
            if (segment != null) {
                int min = (int) Math.min(j, (long) (segment.limit - segment.pos));
                long j2 = (long) min;
                buffer.setSize$okio(buffer.size() - j2);
                j -= j2;
                segment.pos += min;
                if (segment.pos == segment.limit) {
                    buffer.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer buffer, ByteString byteString, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != null) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = byteString.size();
        }
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer buffer, @NotNull ByteString byteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteDecimalLong(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteDecimalLong");
        if (j == 0) {
            return buffer.writeByte(48);
        }
        Object obj = null;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return buffer.writeUtf8("-9223372036854775808");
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
        Segment writableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit + i;
        while (j != 0) {
            long j2 = (long) 10;
            i2--;
            bArr[i2] = getHEX_DIGIT_BYTES()[(int) (j % j2)];
            j /= j2;
        }
        if (obj != null) {
            bArr[i2 - 1] = (byte) 45;
        }
        writableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + ((long) i));
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteHexadecimalUnsignedLong(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteHexadecimalUnsignedLong");
        if (j == 0) {
            return buffer.writeByte(48);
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
        Segment writableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        writableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + ((long) i));
        return buffer;
    }

    @NotNull
    public static final Segment commonWritableSegment(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWritableSegment");
        Object obj = 1;
        if (i < 1 || i > 8192) {
            obj = null;
        }
        if (obj != null) {
            Segment segment = buffer.head;
            if (segment == null) {
                i = SegmentPool.INSTANCE.take();
                buffer.head = i;
                i.prev = i;
                i.next = i;
                return i;
            }
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            buffer = segment.prev;
            if (buffer == null) {
                Intrinsics.throwNpe();
            }
            if (buffer.limit + i > 8192 || buffer.owner == 0) {
                buffer = buffer.push(SegmentPool.INSTANCE.take());
            }
            return buffer;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer buffer, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(bArr, LogConstants.ENTER_SOURCE);
        return buffer.write(bArr, 0, bArr.length);
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer buffer, @NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(bArr, LogConstants.ENTER_SOURCE);
        long j = (long) i2;
        -Util.checkOffsetAndCount((long) bArr.length, (long) i, j);
        i2 += i;
        while (i < i2) {
            Segment writableSegment$okio = buffer.writableSegment$okio(1);
            int min = Math.min(i2 - i, 8192 - writableSegment$okio.limit);
            int i3 = i + min;
            ArraysKt___ArraysJvmKt.copyInto(bArr, writableSegment$okio.data, writableSegment$okio.limit, i, i3);
            writableSegment$okio.limit += min;
            i = i3;
        }
        buffer.setSize$okio(buffer.size() + j);
        return buffer;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadByteArray");
        return buffer.readByteArray(buffer.size());
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadByteArray");
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (buffer.size() >= j) {
            j = new byte[((int) j)];
            buffer.readFully(j);
            return j;
        } else {
            throw new EOFException();
        }
    }

    public static final int commonRead(@NotNull Buffer buffer, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonRead");
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        return buffer.read(bArr, 0, bArr.length);
    }

    public static final void commonReadFully(@NotNull Buffer buffer, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadFully");
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int read = buffer.read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public static final int commonRead(@NotNull Buffer buffer, @NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonRead");
        Intrinsics.checkParameterIsNotNull(bArr, "sink");
        -Util.checkOffsetAndCount((long) bArr.length, (long) i, (long) i2);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        i2 = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i3 = segment.pos;
        ArraysKt___ArraysJvmKt.copyInto(bArr2, bArr, i, i3, i3 + i2);
        segment.pos += i2;
        buffer.setSize$okio(buffer.size() - ((long) i2));
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.INSTANCE.recycle(segment);
        }
        return i2;
    }

    public static final long commonReadDecimalLong(@NotNull Buffer buffer) {
        Buffer buffer2 = buffer;
        Intrinsics.checkParameterIsNotNull(buffer2, "$this$commonReadDecimalLong");
        long j = 0;
        if (buffer.size() != 0) {
            int i = 0;
            long j2 = -7;
            Object obj = null;
            Object obj2 = null;
            do {
                Segment segment;
                Segment segment2 = buffer2.head;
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
                                buffer2.head = segment.pop();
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
                    if (j >= OVERFLOW_ZONE) {
                        segment = segment2;
                        bArr2 = bArr;
                        if (j != OVERFLOW_ZONE || ((long) i4) >= j2) {
                            j = (j * 10) + ((long) i4);
                        }
                    }
                    buffer2 = new Buffer().writeDecimalLong(j).writeByte(b);
                    if (obj == null) {
                        buffer2.readByte();
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Number too large: ");
                    stringBuilder2.append(buffer2.readUtf8());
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
                    buffer2.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
                if (obj2 == null) {
                    break;
                }
            } while (buffer2.head != null);
            buffer2.setSize$okio(buffer.size() - ((long) i));
            return obj != null ? j : -j;
        } else {
            throw new EOFException();
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadHexadecimalUnsignedLong");
        if (buffer.size() != 0) {
            int i = 0;
            long j = 0;
            Object obj = null;
            do {
                Segment segment = buffer.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                byte[] bArr = segment.data;
                int i2 = segment.pos;
                int i3 = segment.limit;
                while (i2 < i3) {
                    int i4;
                    byte b = bArr[i2];
                    byte b2 = (byte) 48;
                    if (b < b2 || b > ((byte) 57)) {
                        i4 = (byte) 97;
                        if (b < i4 || b > ((byte) 102)) {
                            b2 = (byte) 65;
                            if (b < b2 || b > ((byte) 70)) {
                                if (i != 0) {
                                    obj = 1;
                                    if (i2 != i3) {
                                        buffer.head = segment.pop();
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
                                    stringBuilder.append(-Util.toHexString(b));
                                    throw new NumberFormatException(stringBuilder.toString());
                                }
                            }
                        }
                        i4 = (b - i4) + 10;
                    } else {
                        i4 = b - b2;
                    }
                    if ((-1152921504606846976L & j) == 0) {
                        j = (j << 4) | ((long) i4);
                        i2++;
                        i++;
                    } else {
                        buffer = new Buffer().writeHexadecimalUnsignedLong(j).writeByte(b);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Number too large: ");
                        stringBuilder2.append(buffer.readUtf8());
                        throw new NumberFormatException(stringBuilder2.toString());
                    }
                }
                if (i2 != i3) {
                    segment.pos = i2;
                } else {
                    buffer.head = segment.pop();
                    SegmentPool.INSTANCE.recycle(segment);
                }
                if (obj == null) {
                    break;
                }
            } while (buffer.head != null);
            buffer.setSize$okio(buffer.size() - ((long) i));
            return j;
        }
        throw new EOFException();
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadByteString");
        return buffer.readByteString(buffer.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadByteString");
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (buffer.size() < j) {
            throw new EOFException();
        } else if (j < ((long) 4096)) {
            return new ByteString(buffer.readByteArray(j));
        } else {
            ByteString snapshot = buffer.snapshot((int) j);
            buffer.skip(j);
            return snapshot;
        }
    }

    public static final int commonSelect(@NotNull Buffer buffer, @NotNull Options options) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonSelect");
        Intrinsics.checkParameterIsNotNull(options, "options");
        int selectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (selectPrefix$default == -1) {
            return -1;
        }
        buffer.skip((long) options.getByteStrings$okio()[selectPrefix$default].size());
        return selectPrefix$default;
    }

    public static final void commonReadFully(@NotNull Buffer buffer, @NotNull Buffer buffer2, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadFully");
        Intrinsics.checkParameterIsNotNull(buffer2, "sink");
        if (buffer.size() >= j) {
            buffer2.write(buffer, j);
        } else {
            buffer2.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    public static final long commonReadAll(@NotNull Buffer buffer, @NotNull Sink sink) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadAll");
        Intrinsics.checkParameterIsNotNull(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadUtf8");
        Object obj = (j < 0 || j > ((long) Integer.MAX_VALUE)) ? null : 1;
        if (obj == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (buffer.size() < j) {
            throw new EOFException();
        } else if (j == 0) {
            return "";
        } else {
            Segment segment = buffer.head;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            int i = segment.pos;
            if (((long) i) + j > ((long) segment.limit)) {
                return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j), 0, 0, 3, null);
            }
            int i2 = (int) j;
            String commonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i, i + i2);
            segment.pos += i2;
            buffer.setSize$okio(buffer.size() - j);
            if (segment.pos == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.INSTANCE.recycle(segment);
            }
            return commonToUtf8String;
        }
    }

    @Nullable
    public static final String commonReadUtf8Line(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadUtf8Line");
        long indexOf = buffer.indexOf((byte) 10);
        if (indexOf != -1) {
            return readUtf8Line(buffer, indexOf);
        }
        return buffer.size() != 0 ? buffer.readUtf8(buffer.size()) : null;
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadUtf8LineStrict");
        if ((j >= 0 ? 1 : null) != null) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            byte b = (byte) 10;
            long indexOf = buffer.indexOf(b, 0, j2);
            if (indexOf != -1) {
                return readUtf8Line(buffer, indexOf);
            }
            if (j2 < buffer.size() && buffer.getByte(j2 - 1) == ((byte) 13) && buffer.getByte(j2) == b) {
                return readUtf8Line(buffer, j2);
            }
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0, Math.min((long) 32, buffer.size()));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\\n not found: limit=");
            stringBuilder.append(Math.min(buffer.size(), j));
            stringBuilder.append(" content=");
            stringBuilder.append(buffer2.readByteString().hex());
            stringBuilder.append(Typography.ellipsis);
            throw new EOFException(stringBuilder.toString());
        }
        buffer = new StringBuilder();
        buffer.append("limit < 0: ");
        buffer.append(j);
        throw new IllegalArgumentException(buffer.toString().toString());
    }

    public static final int commonReadUtf8CodePoint(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonReadUtf8CodePoint");
        if (buffer.size() != 0) {
            int i;
            int i2;
            byte b = buffer.getByte(0);
            int i3 = b & 128;
            int i4 = 1;
            int i5 = Utf8.REPLACEMENT_CODE_POINT;
            if (i3 == 0) {
                i3 = b & 127;
                i = 1;
                i2 = 0;
            } else if ((b & 224) == 192) {
                i3 = b & 31;
                i = 2;
                i2 = 128;
            } else if ((b & 240) == 224) {
                i3 = b & 15;
                i = 3;
                i2 = 2048;
            } else if ((b & 248) == 240) {
                i3 = b & 7;
                i = 4;
                i2 = 65536;
            } else {
                buffer.skip(1);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            long j = (long) i;
            if (buffer.size() >= j) {
                while (i4 < i) {
                    long j2 = (long) i4;
                    b = buffer.getByte(j2);
                    if ((b & 192) == 128) {
                        i3 = (i3 << 6) | (b & 63);
                        i4++;
                    } else {
                        buffer.skip(j2);
                        return Utf8.REPLACEMENT_CODE_POINT;
                    }
                }
                buffer.skip(j);
                if (i3 <= 1114111) {
                    if (55296 <= i3) {
                        if (57343 >= i3) {
                        }
                    }
                    if (i3 >= i2) {
                        i5 = i3;
                    }
                }
                return i5;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("size < ");
            stringBuilder.append(i);
            stringBuilder.append(": ");
            stringBuilder.append(buffer.size());
            stringBuilder.append(" (to read code point prefixed 0x");
            stringBuilder.append(-Util.toHexString(b));
            stringBuilder.append(')');
            throw new EOFException(stringBuilder.toString());
        }
        throw new EOFException();
    }

    @NotNull
    public static final Buffer commonWriteUtf8(@NotNull Buffer buffer, @NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteUtf8");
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
                            Segment writableSegment$okio = buffer.writableSegment$okio(1);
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
                            buffer.setSize$okio(buffer.size() + ((long) i3));
                            i = i4;
                        } else {
                            if (charAt < 'ࠀ') {
                                Segment writableSegment$okio2 = buffer.writableSegment$okio(2);
                                byte[] bArr2 = writableSegment$okio2.data;
                                min = writableSegment$okio2.limit;
                                bArr2[min] = (byte) ((charAt >> 6) | 192);
                                bArr2[min + 1] = (byte) ((charAt & 63) | 128);
                                writableSegment$okio2.limit = min + 2;
                                buffer.setSize$okio(buffer.size() + 2);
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
                                                writableSegment$okio3 = buffer.writableSegment$okio(4);
                                                bArr3 = writableSegment$okio3.data;
                                                i4 = writableSegment$okio3.limit;
                                                bArr3[i4] = (byte) ((i5 >> 18) | 240);
                                                bArr3[i4 + 1] = (byte) (((i5 >> 12) & 63) | 128);
                                                bArr3[i4 + 2] = (byte) (((i5 >> 6) & 63) | 128);
                                                bArr3[i4 + 3] = (byte) ((i5 & 63) | 128);
                                                writableSegment$okio3.limit = i4 + 4;
                                                buffer.setSize$okio(buffer.size() + 4);
                                                i += 2;
                                            }
                                        }
                                        buffer.writeByte(63);
                                        i = i3;
                                    }
                                }
                                writableSegment$okio3 = buffer.writableSegment$okio(3);
                                bArr3 = writableSegment$okio3.data;
                                i4 = writableSegment$okio3.limit;
                                bArr3[i4] = (byte) ((charAt >> 12) | 224);
                                bArr3[i4 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                                bArr3[i4 + 2] = (byte) ((charAt & 63) | 128);
                                writableSegment$okio3.limit = i4 + 3;
                                buffer.setSize$okio(buffer.size() + 3);
                            }
                            i++;
                        }
                    }
                    return buffer;
                }
                buffer = new StringBuilder();
                buffer.append("endIndex > string.length: ");
                buffer.append(i2);
                buffer.append(" > ");
                buffer.append(str.length());
                throw new IllegalArgumentException(buffer.toString().toString());
            }
            buffer = new StringBuilder();
            buffer.append("endIndex < beginIndex: ");
            buffer.append(i2);
            buffer.append(" < ");
            buffer.append(i);
            throw new IllegalArgumentException(buffer.toString().toString());
        }
        buffer = new StringBuilder();
        buffer.append("beginIndex < 0: ");
        buffer.append(i);
        throw new IllegalArgumentException(buffer.toString().toString());
    }

    @NotNull
    public static final Buffer commonWriteUtf8CodePoint(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteUtf8CodePoint");
        if (i < 128) {
            buffer.writeByte(i);
        } else if (i < 2048) {
            r3 = buffer.writableSegment$okio(2);
            r4 = r3.data;
            r5 = r3.limit;
            r4[r5] = (byte) ((i >> 6) | 192);
            r4[r5 + 1] = (byte) ((i & 63) | 128);
            r3.limit = r5 + 2;
            buffer.setSize$okio(buffer.size() + 2);
        } else {
            if (55296 <= i) {
                if (57343 >= i) {
                    buffer.writeByte(63);
                }
            }
            if (i < 65536) {
                r3 = buffer.writableSegment$okio(3);
                r4 = r3.data;
                r5 = r3.limit;
                r4[r5] = (byte) ((i >> 12) | 224);
                r4[r5 + 1] = (byte) (((i >> 6) & 63) | 128);
                r4[r5 + 2] = (byte) ((i & 63) | 128);
                r3.limit = r5 + 3;
                buffer.setSize$okio(buffer.size() + 3);
            } else if (i <= 1114111) {
                r3 = buffer.writableSegment$okio(4);
                r4 = r3.data;
                r5 = r3.limit;
                r4[r5] = (byte) ((i >> 18) | 240);
                r4[r5 + 1] = (byte) (((i >> 12) & 63) | 128);
                r4[r5 + 2] = (byte) (((i >> 6) & 63) | 128);
                r4[r5 + 3] = (byte) ((i & 63) | 128);
                r3.limit = r5 + 4;
                buffer.setSize$okio(buffer.size() + 4);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected code point: 0x");
                stringBuilder.append(-Util.toHexString(i));
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return buffer;
    }

    public static final long commonWriteAll(@NotNull Buffer buffer, @NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteAll");
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        long j = 0;
        while (true) {
            long read = source.read(buffer, (long) 8192);
            if (read == -1) {
                return j;
            }
            j += read;
        }
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer buffer, @NotNull Source source, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        while (j > 0) {
            long read = source.read(buffer, j);
            if (read != -1) {
                j -= read;
            } else {
                throw new EOFException();
            }
        }
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteByte(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteByte");
        Segment writableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        writableSegment$okio.limit = i2 + 1;
        bArr[i2] = (byte) i;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteShort(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteShort");
        Segment writableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = writableSegment$okio.data;
        int i2 = writableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        i2 = i3 + 1;
        bArr[i3] = (byte) (i & 255);
        writableSegment$okio.limit = i2;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteInt(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteInt");
        Segment writableSegment$okio = buffer.writableSegment$okio(4);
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
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    @NotNull
    public static final Buffer commonWriteLong(@NotNull Buffer buffer, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWriteLong");
        Segment writableSegment$okio = buffer.writableSegment$okio(8);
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
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    public static final void commonWrite(@NotNull Buffer buffer, @NotNull Buffer buffer2, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(buffer2, LogConstants.ENTER_SOURCE);
        if ((buffer2 != buffer ? 1 : null) != null) {
            -Util.checkOffsetAndCount(buffer2.size(), 0, j);
            while (j > 0) {
                Segment segment = buffer2.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                int i = segment.limit;
                Segment segment2 = buffer2.head;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                if (j < ((long) (i - segment2.pos))) {
                    segment = buffer.head;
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
                            Segment segment3 = buffer2.head;
                            if (segment3 == null) {
                                Intrinsics.throwNpe();
                            }
                            segment3.writeTo(segment, (int) j);
                            buffer2.setSize$okio(buffer2.size() - j);
                            buffer.setSize$okio(buffer.size() + j);
                            return;
                        }
                    }
                    segment = buffer2.head;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    buffer2.head = segment.split((int) j);
                }
                segment = buffer2.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                long j2 = (long) (segment.limit - segment.pos);
                buffer2.head = segment.pop();
                Segment segment4 = buffer.head;
                if (segment4 == null) {
                    buffer.head = segment;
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
                buffer2.setSize$okio(buffer2.size() - j2);
                buffer.setSize$okio(buffer.size() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public static final long commonRead(@NotNull Buffer buffer, @NotNull Buffer buffer2, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonRead");
        Intrinsics.checkParameterIsNotNull(buffer2, "sink");
        if ((j >= 0 ? 1 : null) == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount < 0: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (buffer.size() == 0) {
            return -1;
        } else {
            if (j > buffer.size()) {
                j = buffer.size();
            }
            buffer2.write(buffer, j);
            return j;
        }
    }

    public static final long commonIndexOf(@NotNull Buffer buffer, byte b, long j, long j2) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonIndexOf");
        long j3 = 0;
        Segment segment;
        int min;
        long j4;
        if (0 <= j) {
            if (j2 >= j) {
                obj = 1;
                if (obj == null) {
                    if (j2 > buffer.size()) {
                        j2 = buffer.size();
                    }
                    if (j == j2) {
                        return -1;
                    }
                    segment = buffer.head;
                    if (segment != null) {
                        return -1;
                    }
                    if (buffer.size() - j >= j) {
                        j3 = buffer.size();
                        while (j3 > j) {
                            segment = segment.prev;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j3 -= (long) (segment.limit - segment.pos);
                        }
                        if (segment != null) {
                            while (j3 < j2) {
                                buffer = segment.data;
                                min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j3);
                                j = (int) ((((long) segment.pos) + j) - j3);
                                while (j < min) {
                                    if (buffer[j] == b) {
                                        j++;
                                    }
                                }
                                j = ((long) (segment.limit - segment.pos)) + j3;
                                segment = segment.next;
                                if (segment == null) {
                                    Intrinsics.throwNpe();
                                }
                                j3 = j;
                            }
                        }
                        return -1;
                    }
                    while (true) {
                        j4 = ((long) (segment.limit - segment.pos)) + j3;
                        if (j4 > j) {
                            break;
                        }
                        segment = segment.next;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j3 = j4;
                    }
                    if (segment != null) {
                        while (j3 < j2) {
                            buffer = segment.data;
                            min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j3);
                            j = (int) ((((long) segment.pos) + j) - j3);
                            while (j < min) {
                                if (buffer[j] == b) {
                                    j++;
                                }
                            }
                            j = ((long) (segment.limit - segment.pos)) + j3;
                            segment = segment.next;
                            if (segment == null) {
                                Intrinsics.throwNpe();
                            }
                            j3 = j;
                        }
                    }
                    return -1;
                    return ((long) (j - segment.pos)) + j3;
                }
                b = new StringBuilder();
                b.append("size=");
                b.append(buffer.size());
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
            b.append(buffer.size());
            b.append(" fromIndex=");
            b.append(j);
            b.append(" toIndex=");
            b.append(j2);
            throw new IllegalArgumentException(b.toString().toString());
        }
        if (j2 > buffer.size()) {
            j2 = buffer.size();
        }
        if (j == j2) {
            return -1;
        }
        segment = buffer.head;
        if (segment != null) {
            return -1;
        }
        if (buffer.size() - j >= j) {
            while (true) {
                j4 = ((long) (segment.limit - segment.pos)) + j3;
                if (j4 > j) {
                    break;
                }
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j3 = j4;
            }
            if (segment != null) {
                while (j3 < j2) {
                    buffer = segment.data;
                    min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j3);
                    j = (int) ((((long) segment.pos) + j) - j3);
                    while (j < min) {
                        if (buffer[j] == b) {
                            j++;
                        }
                    }
                    j = ((long) (segment.limit - segment.pos)) + j3;
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j3 = j;
                }
            }
            return -1;
        }
        j3 = buffer.size();
        while (j3 > j) {
            segment = segment.prev;
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            j3 -= (long) (segment.limit - segment.pos);
        }
        if (segment != null) {
            while (j3 < j2) {
                buffer = segment.data;
                min = (int) Math.min((long) segment.limit, (((long) segment.pos) + j2) - j3);
                j = (int) ((((long) segment.pos) + j) - j3);
                while (j < min) {
                    if (buffer[j] == b) {
                        j++;
                    }
                }
                j = ((long) (segment.limit - segment.pos)) + j3;
                segment = segment.next;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                j3 = j;
            }
        }
        return -1;
        return ((long) (j - segment.pos)) + j3;
    }

    public static final long commonIndexOf(@NotNull Buffer buffer, @NotNull ByteString byteString, long j) {
        Buffer buffer2 = buffer;
        long j2 = j;
        Intrinsics.checkParameterIsNotNull(buffer2, "$this$commonIndexOf");
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        if ((byteString.size() > 0 ? 1 : null) != null) {
            long j3 = 0;
            if ((j2 >= 0 ? 1 : null) != null) {
                Segment segment = buffer2.head;
                if (segment == null) {
                    return -1;
                }
                byte b;
                int size;
                long size2;
                byte[] bArr;
                int i;
                long j4;
                if (buffer.size() - j2 < j2) {
                    j3 = buffer.size();
                    while (j3 > j2) {
                        segment = segment.prev;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j3 -= (long) (segment.limit - segment.pos);
                    }
                    if (segment == null) {
                        return -1;
                    }
                    byte[] internalArray$okio = byteString.internalArray$okio();
                    b = internalArray$okio[0];
                    size = byteString.size();
                    size2 = (buffer.size() - ((long) size)) + 1;
                    while (j3 < size2) {
                        bArr = segment.data;
                        int min = (int) Math.min((long) segment.limit, (((long) segment.pos) + size2) - j3);
                        i = (int) ((((long) segment.pos) + j2) - j3);
                        while (i < min) {
                            if (bArr[i] == b && rangeEquals(segment, i + 1, internalArray$okio, 1, size)) {
                                return ((long) (i - segment.pos)) + j3;
                            }
                            i++;
                        }
                        j4 = ((long) (segment.limit - segment.pos)) + j3;
                        segment = segment.next;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        j3 = j4;
                        j2 = j3;
                    }
                    return -1;
                }
                while (true) {
                    long j5 = ((long) (segment.limit - segment.pos)) + j3;
                    if (j5 > j2) {
                        break;
                    }
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j3 = j5;
                }
                if (segment == null) {
                    return -1;
                }
                byte[] internalArray$okio2 = byteString.internalArray$okio();
                b = internalArray$okio2[0];
                size = byteString.size();
                size2 = j3;
                long size3 = (buffer.size() - ((long) size)) + 1;
                while (size2 < size3) {
                    bArr = segment.data;
                    int min2 = (int) Math.min((long) segment.limit, (((long) segment.pos) + size3) - size2);
                    for (i = (int) ((((long) segment.pos) + j2) - size2); i < min2; i++) {
                        if (bArr[i] == b) {
                            if (rangeEquals(segment, i + 1, internalArray$okio2, 1, size)) {
                                return ((long) (i - segment.pos)) + size2;
                            }
                        }
                    }
                    j4 = ((long) (segment.limit - segment.pos)) + size2;
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    size2 = j4;
                    j2 = size2;
                }
                return -1;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fromIndex < 0: ");
            stringBuilder.append(j2);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    public static final boolean commonRangeEquals(@NotNull Buffer buffer, long j, @NotNull ByteString byteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonRangeEquals");
        Intrinsics.checkParameterIsNotNull(byteString, HttpHeaderValues.BYTES);
        if (j >= 0 && i >= 0 && i2 >= 0 && buffer.size() - j >= ((long) i2)) {
            if (byteString.size() - i >= i2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (buffer.getByte(((long) i3) + j) != byteString.getByte(i + i3)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean commonEquals(@NotNull Buffer buffer, @Nullable Object obj) {
        Buffer buffer2 = buffer;
        Buffer buffer3 = obj;
        Intrinsics.checkParameterIsNotNull(buffer2, "$this$commonEquals");
        if (buffer2 == buffer3) {
            return true;
        }
        if (!(buffer3 instanceof Buffer)) {
            return false;
        }
        buffer3 = buffer3;
        if (buffer.size() != buffer3.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer2.head;
        if (segment == null) {
            Intrinsics.throwNpe();
        }
        Segment segment2 = buffer3.head;
        if (segment2 == null) {
            Intrinsics.throwNpe();
        }
        int i = segment.pos;
        int i2 = segment2.pos;
        Segment segment3 = segment2;
        int i3 = i;
        int i4 = i2;
        long j = 0;
        while (j < buffer.size()) {
            long min = (long) Math.min(segment.limit - i3, segment3.limit - i4);
            long j2 = 0;
            while (j2 < min) {
                int i5 = i3 + 1;
                int i6 = i4 + 1;
                if (segment.data[i3] != segment3.data[i4]) {
                    return false;
                }
                j2++;
                i3 = i5;
                i4 = i6;
            }
            if (i3 == segment.limit) {
                segment2 = segment.next;
                if (segment2 == null) {
                    Intrinsics.throwNpe();
                }
                segment = segment2;
                i3 = segment2.pos;
            }
            if (i4 == segment3.limit) {
                segment3 = segment3.next;
                if (segment3 == null) {
                    Intrinsics.throwNpe();
                }
                i4 = segment3.pos;
            }
            j += min;
        }
        return true;
    }

    public static final int commonHashCode(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonHashCode");
        Segment segment = buffer.head;
        if (segment == null) {
            return null;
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
        } while (segment != buffer.head);
        return i;
    }

    @NotNull
    public static final Buffer commonCopy(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonCopy");
        Buffer buffer2 = new Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        if (segment == null) {
            Intrinsics.throwNpe();
        }
        Segment sharedCopy = segment.sharedCopy();
        buffer2.head = sharedCopy;
        sharedCopy.prev = buffer2.head;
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
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull Buffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonSnapshot");
        if ((buffer.size() <= ((long) Integer.MAX_VALUE) ? 1 : null) != null) {
            return buffer.snapshot((int) buffer.size());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("size > Int.MAX_VALUE: ");
        stringBuilder.append(buffer.size());
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull Buffer buffer, int i) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonSnapshot");
        if (i == 0) {
            return ByteString.EMPTY;
        }
        -Util.checkOffsetAndCount(buffer.size(), 0, (long) i);
        int i2 = 0;
        Segment segment = buffer.head;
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
        segment = buffer.head;
        buffer = null;
        while (i2 < i) {
            if (segment == null) {
                Intrinsics.throwNpe();
            }
            bArr[buffer] = segment.data;
            i2 += segment.limit - segment.pos;
            iArr[buffer] = Math.min(i2, i);
            iArr[bArr.length + buffer] = segment.pos;
            segment.shared = true;
            buffer += 1;
            segment = segment.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public static final long commonIndexOfElement(@NotNull Buffer buffer, @NotNull ByteString byteString, long j) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$commonIndexOfElement");
        Intrinsics.checkParameterIsNotNull(byteString, "targetBytes");
        long j2 = 0;
        if ((j >= 0 ? 1 : null) != null) {
            Segment segment = buffer.head;
            if (segment == null) {
                return -1;
            }
            byte b;
            byte[] bArr;
            int i;
            byte b2;
            if (buffer.size() - j < j) {
                j2 = buffer.size();
                while (j2 > j) {
                    segment = segment.prev;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                    j2 -= (long) (segment.limit - segment.pos);
                }
                if (segment != null) {
                    if (byteString.size() == 2) {
                        b = byteString.getByte(0);
                        byteString = byteString.getByte(1);
                        while (j2 < buffer.size()) {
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
                    } else {
                        byteString = byteString.internalArray$okio();
                        while (j2 < buffer.size()) {
                            bArr = segment.data;
                            j = (int) ((((long) segment.pos) + j) - j2);
                            i = segment.limit;
                            while (j < i) {
                                b2 = bArr[j];
                                for (byte b3 : byteString) {
                                    if (b2 == b3) {
                                        buffer = segment.pos;
                                        return ((long) (j - buffer)) + j2;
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
                    }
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
            if (segment != null) {
                if (byteString.size() == 2) {
                    b = byteString.getByte(0);
                    byteString = byteString.getByte(1);
                    while (j2 < buffer.size()) {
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
                } else {
                    byteString = byteString.internalArray$okio();
                    while (j2 < buffer.size()) {
                        bArr = segment.data;
                        j = (int) ((((long) segment.pos) + j) - j2);
                        i = segment.limit;
                        while (j < i) {
                            b2 = bArr[j];
                            for (byte b32 : byteString) {
                                if (b2 == b32) {
                                    buffer = segment.pos;
                                    return ((long) (j - buffer)) + j2;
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
                }
            }
            return -1;
            buffer = segment.pos;
            return ((long) (j - buffer)) + j2;
        }
        buffer = new StringBuilder();
        buffer.append("fromIndex < 0: ");
        buffer.append(j);
        throw new IllegalArgumentException(buffer.toString().toString());
    }
}
