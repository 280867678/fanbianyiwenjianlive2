package com.tencent.cos.xml.model.tag.eventstreaming;

import com.tencent.cos.xml.exception.CosXmlServiceException;
import e.u.b.a.a.b.a.c;
import e.u.b.a.a.b.a.d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class MessageDecoder {
    public static int defaultDecoderCapacity = 1053696;
    public static int incrementDecoderCapacity = 524288;
    public ByteBuffer buf = ByteBuffer.allocate(defaultDecoderCapacity);

    private void byteBufferCopy(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        System.arraycopy(byteBuffer2.array(), 0, byteBuffer.array(), 0, byteBuffer2.position());
        byteBuffer.position(byteBuffer2.position());
    }

    private ByteBuffer safePut(ByteBuffer byteBuffer, byte[] bArr, int i2, int i3) {
        if (byteBuffer.remaining() < i3) {
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.capacity() + incrementDecoderCapacity);
            byteBufferCopy(allocate, byteBuffer);
            allocate.put(bArr, i2, i3);
            return allocate;
        }
        byteBuffer.put(bArr, i2, i3);
        return byteBuffer;
    }

    public List<Message> feed(byte[] bArr) throws CosXmlServiceException {
        return feed(bArr, 0, bArr.length);
    }

    public boolean hasPendingContent() {
        return this.buf.position() != 0;
    }

    public List<Message> feed(byte[] bArr, int i2, int i3) throws CosXmlServiceException {
        int a2;
        this.buf = safePut(this.buf, bArr, i2, i3);
        ByteBuffer byteBuffer = (ByteBuffer) this.buf.duplicate().flip();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (byteBuffer.remaining() >= 15 && byteBuffer.remaining() >= (a2 = d.a(c.b(byteBuffer.duplicate()).b()))) {
            arrayList.add(Message.decode(byteBuffer));
            i4 += a2;
        }
        if (i4 > 0) {
            this.buf.flip();
            ByteBuffer byteBuffer2 = this.buf;
            byteBuffer2.position(byteBuffer2.position() + i4);
            this.buf.compact();
        }
        return arrayList;
    }
}
