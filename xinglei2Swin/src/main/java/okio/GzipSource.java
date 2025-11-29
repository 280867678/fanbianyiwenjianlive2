package okio;

import com.slzhibo.library.utils.LogConstants;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lokio/GzipSource;", "Lokio/Source;", "source", "(Lokio/Source;)V", "crc", "Ljava/util/zip/CRC32;", "inflater", "Ljava/util/zip/Inflater;", "inflaterSource", "Lokio/InflaterSource;", "section", "", "Lokio/RealBufferedSource;", "checkEqual", "", "name", "", "expected", "", "actual", "close", "consumeHeader", "consumeTrailer", "read", "", "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/Timeout;", "updateCrc", "buffer", "offset", "okio"}, k = 1, mv = {1, 1, 16})
public final class GzipSource implements Source {
    private final CRC32 crc = new CRC32();
    private final Inflater inflater = new Inflater(true);
    private final InflaterSource inflaterSource = new InflaterSource(this.source, this.inflater);
    private byte section;
    private final RealBufferedSource source;

    public GzipSource(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        this.source = new RealBufferedSource(source);
    }

    public long read(@NotNull Buffer buffer, long j) throws IOException {
        Intrinsics.checkParameterIsNotNull(buffer, "sink");
        if ((j >= 0 ? 1 : null) == null) {
            buffer = new StringBuilder();
            buffer.append("byteCount < 0: ");
            buffer.append(j);
            throw new IllegalArgumentException(buffer.toString().toString());
        } else if (j == 0) {
            return 0;
        } else {
            if (this.section == (byte) 0) {
                consumeHeader();
                this.section = (byte) 1;
            }
            if (this.section == (byte) 1) {
                long size = buffer.size();
                j = this.inflaterSource.read(buffer, j);
                if (j != -1) {
                    updateCrc(buffer, size, j);
                    return j;
                }
                this.section = (byte) 2;
            }
            if (this.section == 2) {
                consumeTrailer();
                this.section = (byte) 3;
                if (this.source.exhausted() == null) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    private final void consumeHeader() throws IOException {
        this.source.require(10);
        byte b = this.source.bufferField.getByte(3);
        int i = 1;
        Object obj = ((b >> 1) & 1) == 1 ? 1 : null;
        if (obj != null) {
            updateCrc(r6.source.bufferField, 0, 10);
        }
        checkEqual("ID1ID2", 8075, r6.source.readShort());
        r6.source.skip(8);
        if ((((b >> 2) & 1) == 1 ? 1 : null) != null) {
            r6.source.require(2);
            if (obj != null) {
                updateCrc(r6.source.bufferField, 0, 2);
            }
            long readShortLe = (long) r6.source.bufferField.readShortLe();
            r6.source.require(readShortLe);
            if (obj != null) {
                updateCrc(r6.source.bufferField, 0, readShortLe);
            }
            r6.source.skip(readShortLe);
        }
        if ((((b >> 3) & 1) == 1 ? 1 : null) != null) {
            long indexOf = r6.source.indexOf((byte) 0);
            if (indexOf != -1) {
                if (obj != null) {
                    updateCrc(r6.source.bufferField, 0, indexOf + 1);
                }
                r6.source.skip(indexOf + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((b >> 4) & 1) != 1) {
            i = 0;
        }
        if (i != 0) {
            long indexOf2 = r6.source.indexOf((byte) 0);
            if (indexOf2 != -1) {
                if (obj != null) {
                    updateCrc(r6.source.bufferField, 0, indexOf2 + 1);
                }
                r6.source.skip(indexOf2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (obj != null) {
            checkEqual("FHCRC", r6.source.readShortLe(), (short) ((int) r6.crc.getValue()));
            r6.crc.reset();
        }
    }

    private final void consumeTrailer() throws IOException {
        checkEqual("CRC", this.source.readIntLe(), (int) this.crc.getValue());
        checkEqual("ISIZE", this.source.readIntLe(), (int) this.inflater.getBytesWritten());
    }

    @NotNull
    public Timeout timeout() {
        return this.source.timeout();
    }

    public void close() throws IOException {
        this.inflaterSource.close();
    }

    private final void updateCrc(Buffer buffer, long j, long j2) {
        buffer = buffer.head;
        if (buffer == null) {
            Intrinsics.throwNpe();
        }
        while (true) {
            int i = buffer.limit;
            int i2 = buffer.pos;
            if (j < ((long) (i - i2))) {
                break;
            }
            j -= (long) (i - i2);
            buffer = buffer.next;
            if (buffer == null) {
                Intrinsics.throwNpe();
            }
        }
        while (j2 > 0) {
            j = (int) (((long) buffer.pos) + j);
            int min = (int) Math.min((long) (buffer.limit - j), j2);
            this.crc.update(buffer.data, j, min);
            j2 -= (long) min;
            buffer = buffer.next;
            if (buffer == null) {
                Intrinsics.throwNpe();
            }
            j = 0;
        }
    }

    private final void checkEqual(String str, int i, int i2) {
        if (i2 != i) {
            Object[] objArr = new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)};
            str = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
            throw new IOException(str);
        }
    }
}
