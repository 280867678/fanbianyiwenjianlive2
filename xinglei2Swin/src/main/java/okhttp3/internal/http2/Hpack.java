package okhttp3.internal.http2;

import com.alipay.sdk.cons.c;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.widget.j;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LogConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;
import org.eclipse.jetty.http.HttpMethods;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/http2/Hpack;", "", "()V", "NAME_TO_FIRST_INDEX", "", "Lokio/ByteString;", "", "getNAME_TO_FIRST_INDEX", "()Ljava/util/Map;", "PREFIX_4_BITS", "PREFIX_5_BITS", "PREFIX_6_BITS", "PREFIX_7_BITS", "SETTINGS_HEADER_TABLE_SIZE", "SETTINGS_HEADER_TABLE_SIZE_LIMIT", "STATIC_HEADER_TABLE", "", "Lokhttp3/internal/http2/Header;", "getSTATIC_HEADER_TABLE", "()[Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "checkLowercase", "name", "nameToFirstIndex", "Reader", "Writer", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Hpack {
    public static final Hpack INSTANCE;
    @NotNull
    private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    @NotNull
    private static final Header[] STATIC_HEADER_TABLE;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010!\u001a\u00020\u0005H\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0005H\u0002J\b\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0013H\u0002R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006@\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lokhttp3/internal/http2/Hpack$Reader;", "", "source", "Lokio/Source;", "headerTableSizeSetting", "", "maxDynamicTableByteCount", "(Lokio/Source;II)V", "dynamicTable", "", "Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "dynamicTableByteCount", "headerCount", "headerList", "", "nextHeaderIndex", "Lokio/BufferedSource;", "adjustDynamicTableByteCount", "", "clearDynamicTable", "dynamicTableIndex", "index", "evictToRecoverBytes", "bytesToRecover", "getAndResetHeaderList", "", "getName", "Lokio/ByteString;", "insertIntoDynamicTable", "entry", "isStaticHeader", "", "readByte", "readByteString", "readHeaders", "readIndexedHeader", "readInt", "firstByte", "prefixMask", "readLiteralHeaderWithIncrementalIndexingIndexedName", "nameIndex", "readLiteralHeaderWithIncrementalIndexingNewName", "readLiteralHeaderWithoutIndexingIndexedName", "readLiteralHeaderWithoutIndexingNewName", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Reader {
        @NotNull
        @JvmField
        public Header[] dynamicTable;
        @JvmField
        public int dynamicTableByteCount;
        @JvmField
        public int headerCount;
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        private final BufferedSource source;

        @JvmOverloads
        public Reader(@NotNull Source source, int i) {
            this(source, i, 0, 4, null);
        }

        @JvmOverloads
        public Reader(@NotNull Source source, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
            this.headerTableSizeSetting = i;
            this.maxDynamicTableByteCount = i2;
            this.headerList = new ArrayList();
            this.source = Okio.buffer(source);
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
        }

        public /* synthetic */ Reader(Source source, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i3 & 4) != 0) {
                i2 = i;
            }
            this(source, i, i2);
        }

        @NotNull
        public final List<Header> getAndResetHeaderList() {
            List<Header> toList = CollectionsKt___CollectionsKt.toList(this.headerList);
            this.headerList.clear();
            return toList;
        }

        public final int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        private final void adjustDynamicTableByteCount() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                clearDynamicTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }

        private final void clearDynamicTable() {
            ArraysKt___ArraysJvmKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int evictToRecoverBytes(int i) {
            int i2 = 0;
            if (i > 0) {
                int length;
                for (length = this.dynamicTable.length - 1; length >= this.nextHeaderIndex && i > 0; length--) {
                    Header header = this.dynamicTable[length];
                    if (header == null) {
                        Intrinsics.throwNpe();
                    }
                    int i3 = header.hpackSize;
                    i -= i3;
                    this.dynamicTableByteCount -= i3;
                    this.headerCount--;
                    i2++;
                }
                i = this.dynamicTable;
                length = this.nextHeaderIndex;
                System.arraycopy(i, length + 1, i, (length + 1) + i2, this.headerCount);
                this.nextHeaderIndex += i2;
            }
            return i2;
        }

        public final void readHeaders() throws IOException {
            while (!this.source.exhausted()) {
                int and = Util.and(this.source.readByte(), 255);
                if (and == 128) {
                    throw new IOException("index == 0");
                } else if ((and & 128) == 128) {
                    readIndexedHeader(readInt(and, 127) - 1);
                } else if (and == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((and & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(and, 63) - 1);
                } else if ((and & 32) == 32) {
                    this.maxDynamicTableByteCount = readInt(and, 31);
                    and = this.maxDynamicTableByteCount;
                    if (and < 0 || and > this.headerTableSizeSetting) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid dynamic table size update ");
                        stringBuilder.append(this.maxDynamicTableByteCount);
                        throw new IOException(stringBuilder.toString());
                    }
                    adjustDynamicTableByteCount();
                } else {
                    if (and != 16) {
                        if (and != 0) {
                            readLiteralHeaderWithoutIndexingIndexedName(readInt(and, 15) - 1);
                        }
                    }
                    readLiteralHeaderWithoutIndexingNewName();
                }
            }
        }

        private final void readIndexedHeader(int i) throws IOException {
            if (isStaticHeader(i)) {
                this.headerList.add(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i]);
                return;
            }
            int dynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (dynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (dynamicTableIndex < headerArr.length) {
                    i = this.headerList;
                    Object obj = headerArr[dynamicTableIndex];
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    i.add(obj);
                    return;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Header index too large ");
            stringBuilder.append(i + 1);
            throw new IOException(stringBuilder.toString());
        }

        private final int dynamicTableIndex(int i) {
            return (this.nextHeaderIndex + 1) + i;
        }

        private final void readLiteralHeaderWithoutIndexingIndexedName(int i) throws IOException {
            this.headerList.add(new Header(getName(i), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.headerList.add(new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        private final void readLiteralHeaderWithIncrementalIndexingIndexedName(int i) throws IOException {
            insertIntoDynamicTable(-1, new Header(getName(i), readByteString()));
        }

        private final void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        private final ByteString getName(int i) throws IOException {
            if (isStaticHeader(i)) {
                return Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i].name;
            }
            int dynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (dynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (dynamicTableIndex < headerArr.length) {
                    i = headerArr[dynamicTableIndex];
                    if (i == 0) {
                        Intrinsics.throwNpe();
                    }
                    return i.name;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Header index too large ");
            stringBuilder.append(i + 1);
            throw new IOException(stringBuilder.toString());
        }

        private final boolean isStaticHeader(int i) {
            return i >= 0 && i <= Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1;
        }

        private final void insertIntoDynamicTable(int i, Header header) {
            this.headerList.add(header);
            int i2 = header.hpackSize;
            if (i != -1) {
                Header header2 = this.dynamicTable[dynamicTableIndex(i)];
                if (header2 == null) {
                    Intrinsics.throwNpe();
                }
                i2 -= header2.hpackSize;
            }
            int i3 = this.maxDynamicTableByteCount;
            if (i2 > i3) {
                clearDynamicTable();
                return;
            }
            i3 = evictToRecoverBytes((this.dynamicTableByteCount + i2) - i3);
            if (i == -1) {
                i = this.headerCount + 1;
                Object obj = this.dynamicTable;
                if (i > obj.length) {
                    i = new Header[(obj.length * 2)];
                    System.arraycopy(obj, 0, i, obj.length, obj.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = i;
                }
                i = this.nextHeaderIndex;
                this.nextHeaderIndex = i - 1;
                this.dynamicTable[i] = header;
                this.headerCount++;
            } else {
                this.dynamicTable[i + (dynamicTableIndex(i) + i3)] = header;
            }
            this.dynamicTableByteCount += i2;
        }

        private final int readByte() throws IOException {
            return Util.and(this.source.readByte(), 255);
        }

        public final int readInt(int i, int i2) throws IOException {
            i &= i2;
            if (i < i2) {
                return i;
            }
            i = 0;
            while (true) {
                int readByte = readByte();
                if ((readByte & 128) == 0) {
                    return i2 + (readByte << i);
                }
                i2 += (readByte & 127) << i;
                i += 7;
            }
        }

        @NotNull
        public final ByteString readByteString() throws IOException {
            int readByte = readByte();
            long readInt = (long) readInt(readByte, 127);
            if (((readByte & 128) == 128 ? 1 : null) == null) {
                return this.source.readByteString(readInt);
            }
            Object buffer = new Buffer();
            Huffman.INSTANCE.decode(this.source, readInt, buffer);
            return buffer.readByteString();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 J\u001e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006@\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lokhttp3/internal/http2/Hpack$Writer;", "", "headerTableSizeSetting", "", "useCompression", "", "out", "Lokio/Buffer;", "(IZLokio/Buffer;)V", "dynamicTable", "", "Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "dynamicTableByteCount", "emitDynamicTableSizeUpdate", "headerCount", "maxDynamicTableByteCount", "nextHeaderIndex", "smallestHeaderTableSizeSetting", "adjustDynamicTableByteCount", "", "clearDynamicTable", "evictToRecoverBytes", "bytesToRecover", "insertIntoDynamicTable", "entry", "resizeHeaderTable", "writeByteString", "data", "Lokio/ByteString;", "writeHeaders", "headerBlock", "", "writeInt", "value", "prefixMask", "bits", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Writer {
        @NotNull
        @JvmField
        public Header[] dynamicTable;
        @JvmField
        public int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        @JvmField
        public int headerCount;
        @JvmField
        public int headerTableSizeSetting;
        @JvmField
        public int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        @JvmOverloads
        public Writer(int i, @NotNull Buffer buffer) {
            this(i, false, buffer, 2, null);
        }

        @JvmOverloads
        public Writer(@NotNull Buffer buffer) {
            this(0, false, buffer, 3, null);
        }

        @JvmOverloads
        public Writer(int i, boolean z, @NotNull Buffer buffer) {
            Intrinsics.checkParameterIsNotNull(buffer, "out");
            this.headerTableSizeSetting = i;
            this.useCompression = z;
            this.out = buffer;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = this.headerTableSizeSetting;
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
        }

        public /* synthetic */ Writer(int i, boolean z, Buffer buffer, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i2 & 1) != null) {
                i = 4096;
            }
            if ((i2 & 2) != 0) {
                z = true;
            }
            this(i, z, buffer);
        }

        private final void clearDynamicTable() {
            ArraysKt___ArraysJvmKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int evictToRecoverBytes(int i) {
            int i2 = 0;
            if (i > 0) {
                int length;
                for (length = this.dynamicTable.length - 1; length >= this.nextHeaderIndex && i > 0; length--) {
                    Header header = this.dynamicTable[length];
                    if (header == null) {
                        Intrinsics.throwNpe();
                    }
                    i -= header.hpackSize;
                    int i3 = this.dynamicTableByteCount;
                    Header header2 = this.dynamicTable[length];
                    if (header2 == null) {
                        Intrinsics.throwNpe();
                    }
                    this.dynamicTableByteCount = i3 - header2.hpackSize;
                    this.headerCount--;
                    i2++;
                }
                i = this.dynamicTable;
                length = this.nextHeaderIndex;
                System.arraycopy(i, length + 1, i, (length + 1) + i2, this.headerCount);
                i = this.dynamicTable;
                length = this.nextHeaderIndex;
                Arrays.fill(i, length + 1, (length + 1) + i2, null);
                this.nextHeaderIndex += i2;
            }
            return i2;
        }

        private final void insertIntoDynamicTable(Header header) {
            int i = header.hpackSize;
            int i2 = this.maxDynamicTableByteCount;
            if (i > i2) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i) - i2);
            i2 = this.headerCount + 1;
            Object obj = this.dynamicTable;
            if (i2 > obj.length) {
                Object obj2 = new Header[(obj.length * 2)];
                System.arraycopy(obj, 0, obj2, obj.length, obj.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = obj2;
            }
            i2 = this.nextHeaderIndex;
            this.nextHeaderIndex = i2 - 1;
            this.dynamicTable[i2] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i;
        }

        public final void writeHeaders(@NotNull List<Header> list) throws IOException {
            int i;
            Intrinsics.checkParameterIsNotNull(list, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                i = this.smallestHeaderTableSizeSetting;
                if (i < this.maxDynamicTableByteCount) {
                    writeInt(i, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            i = list.size();
            for (int i2 = 0; i2 < i; i2++) {
                int intValue;
                int i3;
                Header header = (Header) list.get(i2);
                Object toAsciiLowercase = header.name.toAsciiLowercase();
                Object obj = header.value;
                Integer num = (Integer) Hpack.INSTANCE.getNAME_TO_FIRST_INDEX().get(toAsciiLowercase);
                if (num != null) {
                    intValue = num.intValue() + 1;
                    if (2 <= intValue) {
                        if (7 >= intValue) {
                            if (Intrinsics.areEqual(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[intValue - 1].value, obj)) {
                                i3 = intValue;
                            } else if (Intrinsics.areEqual(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[intValue].value, obj)) {
                                i3 = intValue;
                                intValue++;
                            }
                        }
                    }
                    i3 = intValue;
                    intValue = -1;
                } else {
                    intValue = -1;
                    i3 = -1;
                }
                if (intValue == -1) {
                    int length = this.dynamicTable.length;
                    for (int i4 = this.nextHeaderIndex + 1; i4 < length; i4++) {
                        Header header2 = this.dynamicTable[i4];
                        if (header2 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (Intrinsics.areEqual(header2.name, toAsciiLowercase)) {
                            header2 = this.dynamicTable[i4];
                            if (header2 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (Intrinsics.areEqual(header2.value, obj)) {
                                intValue = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (i4 - this.nextHeaderIndex);
                                break;
                            } else if (i3 == -1) {
                                i3 = (i4 - this.nextHeaderIndex) + Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length;
                            }
                        }
                    }
                }
                if (intValue != -1) {
                    writeInt(intValue, 127, 128);
                } else if (i3 == -1) {
                    this.out.writeByte(64);
                    writeByteString(toAsciiLowercase);
                    writeByteString(obj);
                    insertIntoDynamicTable(header);
                } else if (!toAsciiLowercase.startsWith(Header.PSEUDO_PREFIX) || (Intrinsics.areEqual(Header.TARGET_AUTHORITY, toAsciiLowercase) ^ 1) == 0) {
                    writeInt(i3, 63, 64);
                    writeByteString(obj);
                    insertIntoDynamicTable(header);
                } else {
                    writeInt(i3, 15, 0);
                    writeByteString(obj);
                }
            }
        }

        public final void writeInt(int i, int i2, int i3) {
            if (i < i2) {
                this.out.writeByte(i | i3);
                return;
            }
            this.out.writeByte(i3 | i2);
            i -= i2;
            while (i >= 128) {
                this.out.writeByte(128 | (i & 127));
                i >>>= 7;
            }
            this.out.writeByte(i);
        }

        public final void writeByteString(@NotNull ByteString byteString) throws IOException {
            Intrinsics.checkParameterIsNotNull(byteString, "data");
            if (!this.useCompression || Huffman.INSTANCE.encodedLength(byteString) >= byteString.size()) {
                writeInt(byteString.size(), 127, 0);
                this.out.write(byteString);
                return;
            }
            Object buffer = new Buffer();
            Huffman.INSTANCE.encode(byteString, buffer);
            byteString = buffer.readByteString();
            writeInt(byteString.size(), 127, 128);
            this.out.write(byteString);
        }

        public final void resizeHeaderTable(int i) {
            this.headerTableSizeSetting = i;
            i = Math.min(i, 16384);
            int i2 = this.maxDynamicTableByteCount;
            if (i2 != i) {
                if (i < i2) {
                    this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, i);
                }
                this.emitDynamicTableSizeUpdate = true;
                this.maxDynamicTableByteCount = i;
                adjustDynamicTableByteCount();
            }
        }

        private final void adjustDynamicTableByteCount() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                clearDynamicTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }
    }

    static {
        Hpack hpack = new Hpack();
        INSTANCE = hpack;
        r1 = new Header[61];
        String str = "";
        r1[0] = new Header(Header.TARGET_AUTHORITY, str);
        r1[1] = new Header(Header.TARGET_METHOD, HttpMethods.GET);
        r1[2] = new Header(Header.TARGET_METHOD, HttpMethods.POST);
        r1[3] = new Header(Header.TARGET_PATH, "/");
        r1[4] = new Header(Header.TARGET_PATH, "/index.html");
        r1[5] = new Header(Header.TARGET_SCHEME, "http");
        r1[6] = new Header(Header.TARGET_SCHEME, "https");
        r1[7] = new Header(Header.RESPONSE_STATUS, "200");
        r1[8] = new Header(Header.RESPONSE_STATUS, ConstantUtils.QM_TASK_STATUS_204);
        r1[9] = new Header(Header.RESPONSE_STATUS, "206");
        r1[10] = new Header(Header.RESPONSE_STATUS, "304");
        r1[11] = new Header(Header.RESPONSE_STATUS, "400");
        r1[12] = new Header(Header.RESPONSE_STATUS, "404");
        r1[13] = new Header(Header.RESPONSE_STATUS, "500");
        r1[14] = new Header("accept-charset", str);
        r1[15] = new Header("accept-encoding", "gzip, deflate");
        r1[16] = new Header("accept-language", str);
        r1[17] = new Header("accept-ranges", str);
        r1[18] = new Header("accept", str);
        r1[19] = new Header("access-control-allow-origin", str);
        r1[20] = new Header("age", str);
        r1[21] = new Header("allow", str);
        r1[22] = new Header("authorization", str);
        r1[23] = new Header("cache-control", str);
        r1[24] = new Header("content-disposition", str);
        r1[25] = new Header("content-encoding", str);
        r1[26] = new Header("content-language", str);
        r1[27] = new Header("content-length", str);
        r1[28] = new Header("content-location", str);
        r1[29] = new Header("content-range", str);
        r1[30] = new Header(e.d, str);
        r1[31] = new Header("cookie", str);
        r1[32] = new Header("date", str);
        r1[33] = new Header("etag", str);
        r1[34] = new Header("expect", str);
        r1[35] = new Header("expires", str);
        r1[36] = new Header(ApiConstant.FROM, str);
        r1[37] = new Header(c.f, str);
        r1[38] = new Header("if-match", str);
        r1[39] = new Header("if-modified-since", str);
        r1[40] = new Header("if-none-match", str);
        r1[41] = new Header("if-range", str);
        r1[42] = new Header("if-unmodified-since", str);
        r1[43] = new Header("last-modified", str);
        r1[44] = new Header("link", str);
        r1[45] = new Header("location", str);
        r1[46] = new Header("max-forwards", str);
        r1[47] = new Header("proxy-authenticate", str);
        r1[48] = new Header("proxy-authorization", str);
        r1[49] = new Header("range", str);
        r1[50] = new Header("referer", str);
        r1[51] = new Header(j.l, str);
        r1[52] = new Header("retry-after", str);
        r1[53] = new Header("server", str);
        r1[54] = new Header("set-cookie", str);
        r1[55] = new Header("strict-transport-security", str);
        r1[56] = new Header("transfer-encoding", str);
        r1[57] = new Header("user-agent", str);
        r1[58] = new Header("vary", str);
        r1[59] = new Header("via", str);
        r1[60] = new Header("www-authenticate", str);
        STATIC_HEADER_TABLE = r1;
        NAME_TO_FIRST_INDEX = hpack.nameToFirstIndex();
    }

    private Hpack() {
    }

    @NotNull
    public final Header[] getSTATIC_HEADER_TABLE() {
        return STATIC_HEADER_TABLE;
    }

    @NotNull
    public final Map<ByteString, Integer> getNAME_TO_FIRST_INDEX() {
        return NAME_TO_FIRST_INDEX;
    }

    private final Map<ByteString, Integer> nameToFirstIndex() {
        Map linkedHashMap = new LinkedHashMap(STATIC_HEADER_TABLE.length);
        int length = STATIC_HEADER_TABLE.length;
        for (int i = 0; i < length; i++) {
            if (!linkedHashMap.containsKey(STATIC_HEADER_TABLE[i].name)) {
                linkedHashMap.put(STATIC_HEADER_TABLE[i].name, Integer.valueOf(i));
            }
        }
        Map<ByteString, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkExpressionValueIsNotNull(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    @NotNull
    public final ByteString checkLowercase(@NotNull ByteString byteString) throws IOException {
        Intrinsics.checkParameterIsNotNull(byteString, "name");
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b = (byte) 65;
            byte b2 = (byte) 90;
            byte b3 = byteString.getByte(i);
            if (b <= b3) {
                if (b2 >= b3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("PROTOCOL_ERROR response malformed: mixed case name: ");
                    stringBuilder.append(byteString.utf8());
                    throw new IOException(stringBuilder.toString());
                }
            }
        }
        return byteString;
    }
}
