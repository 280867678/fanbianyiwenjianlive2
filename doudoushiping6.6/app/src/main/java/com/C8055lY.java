package com;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* compiled from: ۖۢۢۢۢۢۢۖۢۢۢۖۖۢۢۢۢۢۖۢۢۢۢۖۢۢۢۖۢۖ */
/* renamed from: com.lY */
/* loaded from: classes6.dex */
public class C8055lY extends InputStream implements DataInput {

    /* renamed from: e */
    public static final ByteOrder f26195e = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: f */
    public static final ByteOrder f26196f = ByteOrder.BIG_ENDIAN;

    /* renamed from: a */
    public DataInputStream f26197a;

    /* renamed from: b */
    public ByteOrder f26198b;

    /* renamed from: c */
    public final int f26199c;

    /* renamed from: d */
    public int f26200d;

    public C8055lY(InputStream inputStream) {
        this.f26198b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f26197a = dataInputStream;
        int available = dataInputStream.available();
        this.f26199c = available;
        this.f26200d = 0;
        this.f26197a.mark(available);
    }

    public C8055lY(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f26197a.available();
    }

    /* renamed from: e */
    public void m43543e(long j) {
        int i = this.f26200d;
        if (i > j) {
            this.f26200d = 0;
            this.f26197a.reset();
            this.f26197a.mark(this.f26199c);
        } else {
            j -= i;
        }
        int i2 = (int) j;
        if (skipBytes(i2) != i2) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    /* renamed from: j */
    public long m43542j() {
        return readInt() & 4294967295L;
    }

    @Override // java.io.InputStream
    public int read() {
        this.f26200d++;
        return this.f26197a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int read = this.f26197a.read(bArr, i, i2);
        this.f26200d += read;
        return read;
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        this.f26200d++;
        return this.f26197a.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() {
        int i = this.f26200d + 1;
        this.f26200d = i;
        if (i <= this.f26199c) {
            int read = this.f26197a.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() {
        this.f26200d += 2;
        return this.f26197a.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) {
        int length = this.f26200d + bArr.length;
        this.f26200d = length;
        if (length > this.f26199c) {
            throw new EOFException();
        } else if (this.f26197a.read(bArr, 0, bArr.length) != bArr.length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) {
        int i3 = this.f26200d + i2;
        this.f26200d = i3;
        if (i3 > this.f26199c) {
            throw new EOFException();
        } else if (this.f26197a.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() {
        int i = this.f26200d + 4;
        this.f26200d = i;
        if (i <= this.f26199c) {
            int read = this.f26197a.read();
            int read2 = this.f26197a.read();
            int read3 = this.f26197a.read();
            int read4 = this.f26197a.read();
            if ((read | read2 | read3 | read4) >= 0) {
                ByteOrder byteOrder = this.f26198b;
                if (byteOrder == f26195e) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f26196f) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                StringBuilder a = C7565hQ.m44562a("Invalid byte order: ");
                a.append(this.f26198b);
                throw new IOException(a.toString());
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public long readLong() {
        int i = this.f26200d + 8;
        this.f26200d = i;
        if (i <= this.f26199c) {
            int read = this.f26197a.read();
            int read2 = this.f26197a.read();
            int read3 = this.f26197a.read();
            int read4 = this.f26197a.read();
            int read5 = this.f26197a.read();
            int read6 = this.f26197a.read();
            int read7 = this.f26197a.read();
            int read8 = this.f26197a.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                ByteOrder byteOrder = this.f26198b;
                if (byteOrder == f26195e) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f26196f) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                StringBuilder a = C7565hQ.m44562a("Invalid byte order: ");
                a.append(this.f26198b);
                throw new IOException(a.toString());
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public short readShort() {
        int i = this.f26200d + 2;
        this.f26200d = i;
        if (i <= this.f26199c) {
            int read = this.f26197a.read();
            int read2 = this.f26197a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f26198b;
                if (byteOrder == f26195e) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f26196f) {
                    return (short) ((read << 8) + read2);
                }
                StringBuilder a = C7565hQ.m44562a("Invalid byte order: ");
                a.append(this.f26198b);
                throw new IOException(a.toString());
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        this.f26200d += 2;
        return this.f26197a.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        this.f26200d++;
        return this.f26197a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        int i = this.f26200d + 2;
        this.f26200d = i;
        if (i <= this.f26199c) {
            int read = this.f26197a.read();
            int read2 = this.f26197a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f26198b;
                if (byteOrder == f26195e) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f26196f) {
                    return (read << 8) + read2;
                }
                StringBuilder a = C7565hQ.m44562a("Invalid byte order: ");
                a.append(this.f26198b);
                throw new IOException(a.toString());
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        int min = Math.min(i, this.f26199c - this.f26200d);
        int i2 = 0;
        while (i2 < min) {
            i2 += this.f26197a.skipBytes(min - i2);
        }
        this.f26200d += i2;
        return i2;
    }
}
