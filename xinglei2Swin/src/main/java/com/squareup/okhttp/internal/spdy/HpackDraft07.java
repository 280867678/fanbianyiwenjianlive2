package com.squareup.okhttp.internal.spdy;

import com.alipay.sdk.cons.c;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.widget.j;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.ConstantUtils;
import com.squareup.okhttp.internal.BitArray;
import com.squareup.okhttp.internal.BitArray.FixedCapacity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;
import org.eclipse.jetty.http.HttpMethods;

final class HpackDraft07 {
    private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX = nameToFirstIndex();
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final Header[] STATIC_HEADER_TABLE;

    static final class Reader {
        private final List<Header> emittedHeaders = new ArrayList();
        BitArray emittedReferencedHeaders = new FixedCapacity();
        int headerCount = 0;
        Header[] headerTable = new Header[8];
        int headerTableByteCount = 0;
        private int maxHeaderTableByteCount;
        private int maxHeaderTableByteCountSetting;
        int nextHeaderIndex = (this.headerTable.length - 1);
        BitArray referencedHeaders = new FixedCapacity();
        private final BufferedSource source;

        Reader(int i, Source source) {
            this.maxHeaderTableByteCountSetting = i;
            this.maxHeaderTableByteCount = i;
            this.source = Okio.buffer(source);
        }

        int maxHeaderTableByteCount() {
            return this.maxHeaderTableByteCount;
        }

        void maxHeaderTableByteCountSetting(int i) {
            this.maxHeaderTableByteCountSetting = i;
            this.maxHeaderTableByteCount = this.maxHeaderTableByteCountSetting;
            adjustHeaderTableByteCount();
        }

        private void adjustHeaderTableByteCount() {
            int i = this.maxHeaderTableByteCount;
            int i2 = this.headerTableByteCount;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                clearHeaderTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }

        private void clearHeaderTable() {
            clearReferenceSet();
            Arrays.fill(this.headerTable, null);
            this.nextHeaderIndex = this.headerTable.length - 1;
            this.headerCount = 0;
            this.headerTableByteCount = 0;
        }

        private int evictToRecoverBytes(int i) {
            int i2 = 0;
            if (i > 0) {
                int length;
                for (length = this.headerTable.length - 1; length >= this.nextHeaderIndex && i > 0; length--) {
                    Header[] headerArr = this.headerTable;
                    i -= headerArr[length].hpackSize;
                    this.headerTableByteCount -= headerArr[length].hpackSize;
                    this.headerCount--;
                    i2++;
                }
                this.referencedHeaders.shiftLeft(i2);
                this.emittedReferencedHeaders.shiftLeft(i2);
                i = this.headerTable;
                length = this.nextHeaderIndex;
                System.arraycopy(i, length + 1, i, (length + 1) + i2, this.headerCount);
                this.nextHeaderIndex += i2;
            }
            return i2;
        }

        void readHeaders() throws IOException {
            while (!this.source.exhausted()) {
                int readByte = this.source.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    readIndexedHeader(readInt(readByte, 127) - 1);
                } else if (readByte == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((readByte & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(readByte, 63) - 1);
                } else if ((readByte & 32) != 32) {
                    if (readByte != 16) {
                        if (readByte != 0) {
                            readLiteralHeaderWithoutIndexingIndexedName(readInt(readByte, 15) - 1);
                        }
                    }
                    readLiteralHeaderWithoutIndexingNewName();
                } else if ((readByte & 16) != 16) {
                    this.maxHeaderTableByteCount = readInt(readByte, 15);
                    readByte = this.maxHeaderTableByteCount;
                    if (readByte < 0 || readByte > this.maxHeaderTableByteCountSetting) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid header table byte count ");
                        stringBuilder.append(this.maxHeaderTableByteCount);
                        throw new IOException(stringBuilder.toString());
                    }
                    adjustHeaderTableByteCount();
                } else if ((readByte & 15) == 0) {
                    clearReferenceSet();
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Invalid header table state change ");
                    stringBuilder2.append(readByte);
                    throw new IOException(stringBuilder2.toString());
                }
            }
        }

        private void clearReferenceSet() {
            this.referencedHeaders.clear();
            this.emittedReferencedHeaders.clear();
        }

        void emitReferenceSet() {
            int length = this.headerTable.length - 1;
            while (length != this.nextHeaderIndex) {
                if (this.referencedHeaders.get(length) && !this.emittedReferencedHeaders.get(length)) {
                    this.emittedHeaders.add(this.headerTable[length]);
                }
                length--;
            }
        }

        List<Header> getAndReset() {
            List arrayList = new ArrayList(this.emittedHeaders);
            this.emittedHeaders.clear();
            this.emittedReferencedHeaders.clear();
            return arrayList;
        }

        private void readIndexedHeader(int i) throws IOException {
            if (isStaticHeader(i)) {
                i -= this.headerCount;
                if (i <= HpackDraft07.STATIC_HEADER_TABLE.length - 1) {
                    i = HpackDraft07.STATIC_HEADER_TABLE[i];
                    if (this.maxHeaderTableByteCount == 0) {
                        this.emittedHeaders.add(i);
                        return;
                    } else {
                        insertIntoHeaderTable(-1, i);
                        return;
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Header index too large ");
                stringBuilder.append(i + 1);
                throw new IOException(stringBuilder.toString());
            }
            i = headerTableIndex(i);
            if (!this.referencedHeaders.get(i)) {
                this.emittedHeaders.add(this.headerTable[i]);
                this.emittedReferencedHeaders.set(i);
            }
            this.referencedHeaders.toggle(i);
        }

        private int headerTableIndex(int i) {
            return (this.nextHeaderIndex + 1) + i;
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int i) throws IOException {
            this.emittedHeaders.add(new Header(getName(i), readByteString()));
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.emittedHeaders.add(new Header(HpackDraft07.checkLowercase(readByteString()), readByteString()));
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int i) throws IOException {
            insertIntoHeaderTable(-1, new Header(getName(i), readByteString()));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoHeaderTable(-1, new Header(HpackDraft07.checkLowercase(readByteString()), readByteString()));
        }

        private ByteString getName(int i) {
            if (isStaticHeader(i)) {
                return HpackDraft07.STATIC_HEADER_TABLE[i - this.headerCount].name;
            }
            return this.headerTable[headerTableIndex(i)].name;
        }

        private boolean isStaticHeader(int i) {
            return i >= this.headerCount;
        }

        private void insertIntoHeaderTable(int i, Header header) {
            int i2 = header.hpackSize;
            if (i != -1) {
                i2 -= this.headerTable[headerTableIndex(i)].hpackSize;
            }
            int i3 = this.maxHeaderTableByteCount;
            if (i2 > i3) {
                clearHeaderTable();
                this.emittedHeaders.add(header);
                return;
            }
            i3 = evictToRecoverBytes((this.headerTableByteCount + i2) - i3);
            if (i == -1) {
                i = this.headerCount + 1;
                Object obj = this.headerTable;
                if (i > obj.length) {
                    i = new Header[(obj.length * 2)];
                    System.arraycopy(obj, 0, i, obj.length, obj.length);
                    if (i.length == 64) {
                        this.referencedHeaders = ((FixedCapacity) this.referencedHeaders).toVariableCapacity();
                        this.emittedReferencedHeaders = ((FixedCapacity) this.emittedReferencedHeaders).toVariableCapacity();
                    }
                    this.referencedHeaders.shiftLeft(this.headerTable.length);
                    this.emittedReferencedHeaders.shiftLeft(this.headerTable.length);
                    this.nextHeaderIndex = this.headerTable.length - 1;
                    this.headerTable = i;
                }
                i = this.nextHeaderIndex;
                this.nextHeaderIndex = i - 1;
                this.referencedHeaders.set(i);
                this.headerTable[i] = header;
                this.headerCount++;
            } else {
                i += headerTableIndex(i) + i3;
                this.referencedHeaders.set(i);
                this.headerTable[i] = header;
            }
            this.headerTableByteCount += i2;
        }

        private int readByte() throws IOException {
            return this.source.readByte() & 255;
        }

        int readInt(int i, int i2) throws IOException {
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

        ByteString readByteString() throws IOException {
            int readByte = readByte();
            Object obj = (readByte & 128) == 128 ? 1 : null;
            readByte = readInt(readByte, 127);
            if (obj != null) {
                return ByteString.of(Huffman.get().decode(this.source.readByteArray((long) readByte)));
            }
            return this.source.readByteString((long) readByte);
        }
    }

    static final class Writer {
        private final Buffer out;

        Writer(Buffer buffer) {
            this.out = buffer;
        }

        void writeHeaders(List<Header> list) throws IOException {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ByteString toAsciiLowercase = ((Header) list.get(i)).name.toAsciiLowercase();
                Integer num = (Integer) HpackDraft07.NAME_TO_FIRST_INDEX.get(toAsciiLowercase);
                if (num != null) {
                    writeInt(num.intValue() + 1, 15, 0);
                    writeByteString(((Header) list.get(i)).value);
                } else {
                    this.out.writeByte(0);
                    writeByteString(toAsciiLowercase);
                    writeByteString(((Header) list.get(i)).value);
                }
            }
        }

        void writeInt(int i, int i2, int i3) throws IOException {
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

        void writeByteString(ByteString byteString) throws IOException {
            writeInt(byteString.size(), 127, 0);
            this.out.write(byteString);
        }
    }

    static {
        r0 = new Header[61];
        String str = "";
        r0[0] = new Header(Header.TARGET_AUTHORITY, str);
        r0[1] = new Header(Header.TARGET_METHOD, HttpMethods.GET);
        r0[2] = new Header(Header.TARGET_METHOD, HttpMethods.POST);
        r0[3] = new Header(Header.TARGET_PATH, "/");
        r0[4] = new Header(Header.TARGET_PATH, "/index.html");
        r0[5] = new Header(Header.TARGET_SCHEME, "http");
        r0[6] = new Header(Header.TARGET_SCHEME, "https");
        r0[7] = new Header(Header.RESPONSE_STATUS, "200");
        r0[8] = new Header(Header.RESPONSE_STATUS, ConstantUtils.QM_TASK_STATUS_204);
        r0[9] = new Header(Header.RESPONSE_STATUS, "206");
        r0[10] = new Header(Header.RESPONSE_STATUS, "304");
        r0[11] = new Header(Header.RESPONSE_STATUS, "400");
        r0[12] = new Header(Header.RESPONSE_STATUS, "404");
        r0[13] = new Header(Header.RESPONSE_STATUS, "500");
        r0[14] = new Header("accept-charset", str);
        r0[15] = new Header("accept-encoding", str);
        r0[16] = new Header("accept-language", str);
        r0[17] = new Header("accept-ranges", str);
        r0[18] = new Header("accept", str);
        r0[19] = new Header("access-control-allow-origin", str);
        r0[20] = new Header("age", str);
        r0[21] = new Header("allow", str);
        r0[22] = new Header("authorization", str);
        r0[23] = new Header("cache-control", str);
        r0[24] = new Header("content-disposition", str);
        r0[25] = new Header("content-encoding", str);
        r0[26] = new Header("content-language", str);
        r0[27] = new Header("content-length", str);
        r0[28] = new Header("content-location", str);
        r0[29] = new Header("content-range", str);
        r0[30] = new Header(e.d, str);
        r0[31] = new Header("cookie", str);
        r0[32] = new Header("date", str);
        r0[33] = new Header("etag", str);
        r0[34] = new Header("expect", str);
        r0[35] = new Header("expires", str);
        r0[36] = new Header(ApiConstant.FROM, str);
        r0[37] = new Header(c.f, str);
        r0[38] = new Header("if-match", str);
        r0[39] = new Header("if-modified-since", str);
        r0[40] = new Header("if-none-match", str);
        r0[41] = new Header("if-range", str);
        r0[42] = new Header("if-unmodified-since", str);
        r0[43] = new Header("last-modified", str);
        r0[44] = new Header("link", str);
        r0[45] = new Header("location", str);
        r0[46] = new Header("max-forwards", str);
        r0[47] = new Header("proxy-authenticate", str);
        r0[48] = new Header("proxy-authorization", str);
        r0[49] = new Header("range", str);
        r0[50] = new Header("referer", str);
        r0[51] = new Header(j.l, str);
        r0[52] = new Header("retry-after", str);
        r0[53] = new Header("server", str);
        r0[54] = new Header("set-cookie", str);
        r0[55] = new Header("strict-transport-security", str);
        r0[56] = new Header("transfer-encoding", str);
        r0[57] = new Header("user-agent", str);
        r0[58] = new Header("vary", str);
        r0[59] = new Header("via", str);
        r0[60] = new Header("www-authenticate", str);
        STATIC_HEADER_TABLE = r0;
    }

    private HpackDraft07() {
    }

    private static Map<ByteString, Integer> nameToFirstIndex() {
        Map linkedHashMap = new LinkedHashMap(STATIC_HEADER_TABLE.length);
        int i = 0;
        while (true) {
            Header[] headerArr = STATIC_HEADER_TABLE;
            if (i >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i].name)) {
                linkedHashMap.put(STATIC_HEADER_TABLE[i].name, Integer.valueOf(i));
            }
            i++;
        }
    }

    private static ByteString checkLowercase(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b = byteString.getByte(i);
            if (b >= (byte) 65) {
                if (b <= (byte) 90) {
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
