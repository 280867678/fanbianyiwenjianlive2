package org.apache.mina.filter.codec.serialization;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.StreamCorruptedException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes2.dex */
public class ObjectSerializationInputStream extends InputStream implements ObjectInput {
    private final ClassLoader classLoader;

    /* renamed from: in */
    private final DataInputStream f26401in;
    private int maxObjectSize;

    public ObjectSerializationInputStream(InputStream inputStream) {
        this(inputStream, null);
    }

    public ObjectSerializationInputStream(InputStream inputStream, ClassLoader classLoader) {
        this.maxObjectSize = NTLMConstants.FLAG_UNIDENTIFIED_4;
        if (inputStream != null) {
            classLoader = classLoader == null ? Thread.currentThread().getContextClassLoader() : classLoader;
            if (inputStream instanceof DataInputStream) {
                this.f26401in = (DataInputStream) inputStream;
            } else {
                this.f26401in = new DataInputStream(inputStream);
            }
            this.classLoader = classLoader;
            return;
        }
        throw new IllegalArgumentException("in");
    }

    public int getMaxObjectSize() {
        return this.maxObjectSize;
    }

    public void setMaxObjectSize(int i) {
        if (i > 0) {
            this.maxObjectSize = i;
            return;
        }
        throw new IllegalArgumentException("maxObjectSize: " + i);
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public int read() throws IOException {
        return this.f26401in.read();
    }

    @Override // java.io.ObjectInput
    public Object readObject() throws ClassNotFoundException, IOException {
        int readInt = this.f26401in.readInt();
        if (readInt <= 0) {
            throw new StreamCorruptedException("Invalid objectSize: " + readInt);
        } else if (readInt <= this.maxObjectSize) {
            int i = readInt + 4;
            IoBuffer allocate = IoBuffer.allocate(i, false);
            allocate.putInt(readInt);
            this.f26401in.readFully(allocate.array(), 4, readInt);
            allocate.position(0);
            allocate.limit(i);
            return allocate.getObject(this.classLoader);
        } else {
            throw new StreamCorruptedException("ObjectSize too big: " + readInt + " (expected: <= " + this.maxObjectSize + ')');
        }
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        return this.f26401in.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        return this.f26401in.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return this.f26401in.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return this.f26401in.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return this.f26401in.readFloat();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.f26401in.readFully(bArr);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.f26401in.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        return this.f26401in.readInt();
    }

    @Override // java.io.DataInput
    @Deprecated
    public String readLine() throws IOException {
        return this.f26401in.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        return this.f26401in.readLong();
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        return this.f26401in.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        return this.f26401in.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        return this.f26401in.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return this.f26401in.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws IOException {
        return this.f26401in.skipBytes(i);
    }
}
