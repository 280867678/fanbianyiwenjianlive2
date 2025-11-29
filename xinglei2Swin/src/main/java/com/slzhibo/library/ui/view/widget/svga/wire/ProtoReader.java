package com.slzhibo.library.ui.view.widget.svga.wire;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;
import okio.ByteString;

public final class ProtoReader {
    private static final int FIELD_ENCODING_MASK = 7;
    private static final int RECURSION_LIMIT = 65;
    private static final int STATE_END_GROUP = 4;
    private static final int STATE_FIXED32 = 5;
    private static final int STATE_FIXED64 = 1;
    private static final int STATE_LENGTH_DELIMITED = 2;
    private static final int STATE_PACKED_TAG = 7;
    private static final int STATE_START_GROUP = 3;
    private static final int STATE_TAG = 6;
    private static final int STATE_VARINT = 0;
    static final int TAG_FIELD_ENCODING_BITS = 3;
    private long limit = Long.MAX_VALUE;
    private FieldEncoding nextFieldEncoding;
    private long pos = 0;
    private long pushedLimit = -1;
    private int recursionDepth;
    private final BufferedSource source;
    private int state = 2;
    private int tag = -1;

    public ProtoReader(BufferedSource bufferedSource) {
        this.source = bufferedSource;
    }

    public long beginMessage() throws IOException {
        if (this.state == 2) {
            int i = this.recursionDepth + 1;
            this.recursionDepth = i;
            if (i <= 65) {
                long j = this.pushedLimit;
                this.pushedLimit = -1;
                this.state = 6;
                return j;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    public void endMessage(long j) throws IOException {
        if (this.state == 6) {
            int i = this.recursionDepth - 1;
            this.recursionDepth = i;
            if (i < 0 || this.pushedLimit != -1) {
                throw new IllegalStateException("No corresponding call to beginMessage()");
            }
            if (this.pos != this.limit) {
                if (this.recursionDepth != 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Expected to end at ");
                    stringBuilder.append(this.limit);
                    stringBuilder.append(" but was ");
                    stringBuilder.append(this.pos);
                    throw new IOException(stringBuilder.toString());
                }
            }
            this.limit = j;
            return;
        }
        throw new IllegalStateException("Unexpected call to endMessage()");
    }

    public int nextTag() throws IOException {
        int i = this.state;
        if (i == 7) {
            this.state = 2;
            return this.tag;
        } else if (i == 6) {
            while (this.pos < this.limit && !this.source.exhausted()) {
                i = internalReadVarint32();
                if (i != 0) {
                    this.tag = i >> 3;
                    i &= 7;
                    if (i == 0) {
                        this.nextFieldEncoding = FieldEncoding.VARINT;
                        this.state = 0;
                        return this.tag;
                    } else if (i == 1) {
                        this.nextFieldEncoding = FieldEncoding.FIXED64;
                        this.state = 1;
                        return this.tag;
                    } else if (i == 2) {
                        this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
                        this.state = 2;
                        i = internalReadVarint32();
                        if (i < 0) {
                            r2 = new StringBuilder();
                            r2.append("Negative length: ");
                            r2.append(i);
                            throw new ProtocolException(r2.toString());
                        } else if (this.pushedLimit == -1) {
                            this.pushedLimit = this.limit;
                            this.limit = this.pos + ((long) i);
                            if (this.limit <= this.pushedLimit) {
                                return this.tag;
                            }
                            throw new EOFException();
                        } else {
                            throw new IllegalStateException();
                        }
                    } else if (i == 3) {
                        skipGroup(this.tag);
                    } else if (i == 4) {
                        throw new ProtocolException("Unexpected end group");
                    } else if (i == 5) {
                        this.nextFieldEncoding = FieldEncoding.FIXED32;
                        this.state = 5;
                        return this.tag;
                    } else {
                        r2 = new StringBuilder();
                        r2.append("Unexpected field encoding: ");
                        r2.append(i);
                        throw new ProtocolException(r2.toString());
                    }
                }
                throw new ProtocolException("Unexpected tag 0");
            }
            return -1;
        } else {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
    }

    public FieldEncoding peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    public void skip() throws IOException {
        int i = this.state;
        if (i == 0) {
            readVarint64();
        } else if (i == 1) {
            readFixed64();
        } else if (i == 2) {
            this.source.skip(beforeLengthDelimitedScalar());
        } else if (i == 5) {
            readFixed32();
        } else {
            throw new IllegalStateException("Unexpected call to skip()");
        }
    }

    private void skipGroup(int i) throws IOException {
        while (this.pos < this.limit && !this.source.exhausted()) {
            int internalReadVarint32 = internalReadVarint32();
            if (internalReadVarint32 != 0) {
                int i2 = internalReadVarint32 >> 3;
                internalReadVarint32 &= 7;
                if (internalReadVarint32 == 0) {
                    this.state = 0;
                    readVarint64();
                } else if (internalReadVarint32 == 1) {
                    this.state = 1;
                    readFixed64();
                } else if (internalReadVarint32 == 2) {
                    long internalReadVarint322 = (long) internalReadVarint32();
                    this.pos += internalReadVarint322;
                    this.source.skip(internalReadVarint322);
                } else if (internalReadVarint32 == 3) {
                    skipGroup(i2);
                } else if (internalReadVarint32 != 4) {
                    if (internalReadVarint32 == 5) {
                        this.state = 5;
                        readFixed32();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected field encoding: ");
                        stringBuilder.append(internalReadVarint32);
                        throw new ProtocolException(stringBuilder.toString());
                    }
                } else if (i2 != i) {
                    throw new ProtocolException("Unexpected end group");
                } else {
                    return;
                }
            }
            throw new ProtocolException("Unexpected tag 0");
        }
        throw new EOFException();
    }

    public ByteString readBytes() throws IOException {
        long beforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(beforeLengthDelimitedScalar);
        return this.source.readByteString(beforeLengthDelimitedScalar);
    }

    public String readString() throws IOException {
        long beforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(beforeLengthDelimitedScalar);
        return this.source.readUtf8(beforeLengthDelimitedScalar);
    }

    public int readVarint32() throws IOException {
        int i = this.state;
        if (i != 0) {
            if (i != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected VARINT or LENGTH_DELIMITED but was ");
                stringBuilder.append(this.state);
                throw new ProtocolException(stringBuilder.toString());
            }
        }
        i = internalReadVarint32();
        afterPackableScalar(0);
        return i;
    }

    private int internalReadVarint32() throws IOException {
        this.source.require(1);
        this.pos++;
        byte readByte = this.source.readByte();
        if (readByte >= (byte) 0) {
            return readByte;
        }
        int i;
        int i2 = readByte & 127;
        this.source.require(1);
        this.pos++;
        byte readByte2 = this.source.readByte();
        if (readByte2 >= (byte) 0) {
            i = readByte2 << 7;
        } else {
            i2 |= (readByte2 & 127) << 7;
            this.source.require(1);
            this.pos++;
            readByte2 = this.source.readByte();
            if (readByte2 >= (byte) 0) {
                i = readByte2 << 14;
            } else {
                i2 |= (readByte2 & 127) << 14;
                this.source.require(1);
                this.pos++;
                readByte2 = this.source.readByte();
                if (readByte2 >= (byte) 0) {
                    i = readByte2 << 21;
                } else {
                    i2 |= (readByte2 & 127) << 21;
                    this.source.require(1);
                    this.pos++;
                    readByte2 = this.source.readByte();
                    i2 |= readByte2 << 28;
                    if (readByte2 < (byte) 0) {
                        for (int i3 = 0; i3 < 5; i3++) {
                            this.source.require(1);
                            this.pos++;
                            if (this.source.readByte() >= (byte) 0) {
                                return i2;
                            }
                        }
                        throw new ProtocolException("Malformed VARINT");
                    }
                    return i2;
                }
            }
        }
        i2 |= i;
        return i2;
    }

    public long readVarint64() throws IOException {
        int i = this.state;
        if (i != 0) {
            if (i != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected VARINT or LENGTH_DELIMITED but was ");
                stringBuilder.append(this.state);
                throw new ProtocolException(stringBuilder.toString());
            }
        }
        long j = 0;
        for (i = 0; i < 64; i += 7) {
            this.source.require(1);
            this.pos++;
            byte readByte = this.source.readByte();
            j |= ((long) (readByte & 127)) << i;
            if ((readByte & 128) == 0) {
                afterPackableScalar(0);
                return j;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public int readFixed32() throws IOException {
        int i = this.state;
        if (i != 5) {
            if (i != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected FIXED32 or LENGTH_DELIMITED but was ");
                stringBuilder.append(this.state);
                throw new ProtocolException(stringBuilder.toString());
            }
        }
        this.source.require(4);
        this.pos += 4;
        i = this.source.readIntLe();
        afterPackableScalar(5);
        return i;
    }

    public long readFixed64() throws IOException {
        int i = this.state;
        if (i != 1) {
            if (i != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected FIXED64 or LENGTH_DELIMITED but was ");
                stringBuilder.append(this.state);
                throw new ProtocolException(stringBuilder.toString());
            }
        }
        this.source.require(8);
        this.pos += 8;
        long readLongLe = this.source.readLongLe();
        afterPackableScalar(1);
        return readLongLe;
    }

    private void afterPackableScalar(int i) throws IOException {
        if (this.state == i) {
            this.state = 6;
            return;
        }
        long j = this.pos;
        long j2 = this.limit;
        if (j > j2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expected to end at ");
            stringBuilder.append(this.limit);
            stringBuilder.append(" but was ");
            stringBuilder.append(this.pos);
            throw new IOException(stringBuilder.toString());
        } else if (j == j2) {
            this.limit = this.pushedLimit;
            this.pushedLimit = -1;
            this.state = 6;
        } else {
            this.state = 7;
        }
    }

    private long beforeLengthDelimitedScalar() throws IOException {
        if (this.state == 2) {
            long j = this.limit - this.pos;
            this.source.require(j);
            this.state = 6;
            this.pos = this.limit;
            this.limit = this.pushedLimit;
            this.pushedLimit = -1;
            return j;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected LENGTH_DELIMITED but was ");
        stringBuilder.append(this.state);
        throw new ProtocolException(stringBuilder.toString());
    }
}
