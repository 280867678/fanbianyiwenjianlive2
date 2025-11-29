package okio;

import java.io.Closeable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "()V", "buffer", "Lokio/Buffer;", "data", "", "end", "", "offset", "", "readWrite", "", "segment", "Lokio/Segment;", "start", "close", "", "expandBuffer", "minByteCount", "next", "resizeBuffer", "newSize", "seek", "okio"}, k = 1, mv = {1, 1, 16})
public final class Buffer$UnsafeCursor implements Closeable {
    @Nullable
    @JvmField
    public Buffer buffer;
    @Nullable
    @JvmField
    public byte[] data;
    @JvmField
    public int end = -1;
    @JvmField
    public long offset = -1;
    @JvmField
    public boolean readWrite;
    private Segment segment;
    @JvmField
    public int start = -1;

    public final int next() {
        long j = this.offset;
        Buffer buffer = this.buffer;
        if (buffer == null) {
            Intrinsics.throwNpe();
        }
        if ((j != buffer.size() ? 1 : null) != null) {
            j = this.offset;
            return seek(j == -1 ? 0 : j + ((long) (this.end - this.start)));
        }
        throw new IllegalStateException("no more bytes".toString());
    }

    public final int seek(long j) {
        Buffer buffer = this.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        } else if (j < ((long) -1) || j > buffer.size()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[]{Long.valueOf(j), Long.valueOf(buffer.size())};
            j = String.format("offset=%s > size=%s", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkExpressionValueIsNotNull(j, "java.lang.String.format(format, *args)");
            throw new ArrayIndexOutOfBoundsException(j);
        } else {
            if (j != -1) {
                if (j != buffer.size()) {
                    long j2 = 0;
                    long size = buffer.size();
                    Segment segment = buffer.head;
                    Segment segment2 = this.segment;
                    if (segment2 != null) {
                        long j3 = this.offset;
                        int i = this.start;
                        if (segment2 == null) {
                            Intrinsics.throwNpe();
                        }
                        j3 -= (long) (i - segment2.pos);
                        if (j3 > j) {
                            segment2 = segment;
                            segment = this.segment;
                            size = j3;
                        } else {
                            segment2 = this.segment;
                            j2 = j3;
                        }
                    } else {
                        segment2 = segment;
                    }
                    if (size - j > j - j2) {
                        while (true) {
                            if (segment2 == null) {
                                Intrinsics.throwNpe();
                            }
                            int i2 = segment2.limit;
                            int i3 = segment2.pos;
                            if (j < ((long) (i2 - i3)) + j2) {
                                break;
                            }
                            j2 += (long) (i2 - i3);
                            segment2 = segment2.next;
                        }
                    } else {
                        j2 = size;
                        segment2 = segment;
                        while (j2 > j) {
                            if (segment2 == null) {
                                Intrinsics.throwNpe();
                            }
                            segment2 = segment2.prev;
                            if (segment2 == null) {
                                Intrinsics.throwNpe();
                            }
                            j2 -= (long) (segment2.limit - segment2.pos);
                        }
                    }
                    if (this.readWrite) {
                        if (segment2 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (segment2.shared) {
                            Segment unsharedCopy = segment2.unsharedCopy();
                            if (buffer.head == segment2) {
                                buffer.head = unsharedCopy;
                            }
                            segment2 = segment2.push(unsharedCopy);
                            Segment segment3 = segment2.prev;
                            if (segment3 == null) {
                                Intrinsics.throwNpe();
                            }
                            segment3.pop();
                        }
                    }
                    this.segment = segment2;
                    this.offset = j;
                    if (segment2 == null) {
                        Intrinsics.throwNpe();
                    }
                    this.data = segment2.data;
                    this.start = segment2.pos + ((int) (j - j2));
                    this.end = segment2.limit;
                    return this.end - this.start;
                }
            }
            this.segment = null;
            this.offset = j;
            this.data = null;
            this.start = -1;
            this.end = -1;
            return -1;
        }
    }

    public final long resizeBuffer(long j) {
        long j2 = j;
        Buffer buffer = this.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        } else if (r0.readWrite) {
            long size = buffer.size();
            int i = 1;
            if (j2 <= size) {
                if ((j2 >= 0 ? 1 : null) != null) {
                    long j3 = size - j2;
                    while (j3 > 0) {
                        Segment segment = buffer.head;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        segment = segment.prev;
                        if (segment == null) {
                            Intrinsics.throwNpe();
                        }
                        int i2 = segment.limit;
                        long j4 = (long) (i2 - segment.pos);
                        if (j4 > j3) {
                            segment.limit = i2 - ((int) j3);
                            break;
                        }
                        buffer.head = segment.pop();
                        SegmentPool.INSTANCE.recycle(segment);
                        j3 -= j4;
                    }
                    r0.segment = null;
                    r0.offset = j2;
                    r0.data = null;
                    r0.start = -1;
                    r0.end = -1;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("newSize < 0: ");
                    stringBuilder.append(j2);
                    throw new IllegalArgumentException(stringBuilder.toString().toString());
                }
            } else if (j2 > size) {
                long j5 = j2 - size;
                Object obj = 1;
                while (j5 > 0) {
                    Segment writableSegment$okio = buffer.writableSegment$okio(i);
                    int min = (int) Math.min(j5, (long) (8192 - writableSegment$okio.limit));
                    writableSegment$okio.limit += min;
                    j5 -= (long) min;
                    if (obj != null) {
                        r0.segment = writableSegment$okio;
                        r0.offset = size;
                        r0.data = writableSegment$okio.data;
                        int i3 = writableSegment$okio.limit;
                        r0.start = i3 - min;
                        r0.end = i3;
                        obj = null;
                    }
                    i = 1;
                }
            }
            buffer.setSize$okio(j2);
            return size;
        } else {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
    }

    public final long expandBuffer(int i) {
        Object obj = 1;
        if ((i > 0 ? 1 : null) != null) {
            if (i > 8192) {
                obj = null;
            }
            if (obj != null) {
                Buffer buffer = this.buffer;
                if (buffer == null) {
                    throw new IllegalStateException("not attached to a buffer".toString());
                } else if (this.readWrite) {
                    long size = buffer.size();
                    i = buffer.writableSegment$okio(i);
                    int i2 = 8192 - i.limit;
                    i.limit = 8192;
                    long j = (long) i2;
                    buffer.setSize$okio(size + j);
                    this.segment = i;
                    this.offset = size;
                    this.data = i.data;
                    this.start = 8192 - i2;
                    this.end = 8192;
                    return j;
                } else {
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("minByteCount > Segment.SIZE: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("minByteCount <= 0: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    public void close() {
        if ((this.buffer != null ? 1 : null) != null) {
            this.buffer = null;
            this.segment = null;
            this.offset = -1;
            this.data = null;
            this.start = -1;
            this.end = -1;
            return;
        }
        throw new IllegalStateException("not attached to a buffer".toString());
    }
}
