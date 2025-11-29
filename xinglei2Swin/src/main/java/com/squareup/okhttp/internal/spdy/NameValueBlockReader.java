package com.squareup.okhttp.internal.spdy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;
import okio.InflaterSource;
import okio.Okio;

class NameValueBlockReader {
    private int compressedLimit;
    private final InflaterSource inflaterSource;
    private final BufferedSource source = Okio.buffer(this.inflaterSource);

    static /* synthetic */ int access$022(NameValueBlockReader nameValueBlockReader, long j) {
        j = (int) (((long) nameValueBlockReader.compressedLimit) - j);
        nameValueBlockReader.compressedLimit = j;
        return j;
    }

    public NameValueBlockReader(BufferedSource bufferedSource) {
        this.inflaterSource = new InflaterSource(new ForwardingSource(bufferedSource) {
            public long read(Buffer buffer, long j) throws IOException {
                if (NameValueBlockReader.this.compressedLimit == 0) {
                    return -1;
                }
                buffer = super.read(buffer, Math.min(j, (long) NameValueBlockReader.this.compressedLimit));
                if (buffer == -1) {
                    return -1;
                }
                NameValueBlockReader.access$022(NameValueBlockReader.this, buffer);
                return buffer;
            }
        }, new Inflater() {
            public int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
                int inflate = super.inflate(bArr, i, i2);
                if (inflate != 0 || !needsDictionary()) {
                    return inflate;
                }
                setDictionary(Spdy3.DICTIONARY);
                return super.inflate(bArr, i, i2);
            }
        });
    }

    public List<Header> readNameValueBlock(int i) throws IOException {
        this.compressedLimit += i;
        i = this.source.readInt();
        StringBuilder stringBuilder;
        if (i < 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("numberOfPairs < 0: ");
            stringBuilder.append(i);
            throw new IOException(stringBuilder.toString());
        } else if (i <= 1024) {
            List<Header> arrayList = new ArrayList(i);
            int i2 = 0;
            while (i2 < i) {
                ByteString toAsciiLowercase = readByteString().toAsciiLowercase();
                ByteString readByteString = readByteString();
                if (toAsciiLowercase.size() != 0) {
                    arrayList.add(new Header(toAsciiLowercase, readByteString));
                    i2++;
                } else {
                    throw new IOException("name.size == 0");
                }
            }
            doneReading();
            return arrayList;
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("numberOfPairs > 1024: ");
            stringBuilder.append(i);
            throw new IOException(stringBuilder.toString());
        }
    }

    private ByteString readByteString() throws IOException {
        return this.source.readByteString((long) this.source.readInt());
    }

    private void doneReading() throws IOException {
        if (this.compressedLimit > 0) {
            this.inflaterSource.refill();
            if (this.compressedLimit != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("compressedLimit > 0: ");
                stringBuilder.append(this.compressedLimit);
                throw new IOException(stringBuilder.toString());
            }
        }
    }

    public void close() throws IOException {
        this.source.close();
    }
}
