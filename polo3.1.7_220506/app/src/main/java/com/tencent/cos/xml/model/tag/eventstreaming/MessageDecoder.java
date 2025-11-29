package com.tencent.cos.xml.model.tag.eventstreaming;

import com.tencent.cos.xml.exception.CosXmlServiceException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p067e.p452u.p455b.p456a.p457a.p459b.p460a.C6077d;
import p067e.p452u.p455b.p456a.p457a.p459b.p460a.Prelude;

/* loaded from: classes2.dex */
public final class MessageDecoder {
    public static int defaultDecoderCapacity = 1053696;
    public static int incrementDecoderCapacity = 524288;
    public ByteBuffer buf = ByteBuffer.allocate(defaultDecoderCapacity);

    private void byteBufferCopy(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        System.arraycopy(byteBuffer2.array(), 0, byteBuffer.array(), 0, byteBuffer2.position());
        byteBuffer.position(byteBuffer2.position());
    }

    private ByteBuffer safePut(ByteBuffer byteBuffer, byte[] bArr, int i, int i2) {
        if (byteBuffer.remaining() < i2) {
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.capacity() + incrementDecoderCapacity);
            byteBufferCopy(allocate, byteBuffer);
            allocate.put(bArr, i, i2);
            return allocate;
        }
        byteBuffer.put(bArr, i, i2);
        return byteBuffer;
    }

    public List<Message> feed(byte[] bArr) throws CosXmlServiceException {
        return feed(bArr, 0, bArr.length);
    }

    public boolean hasPendingContent() {
        return this.buf.position() != 0;
    }

    public List<Message> feed(byte[] bArr, int i, int i2) throws CosXmlServiceException {
        int a;
        this.buf = safePut(this.buf, bArr, i, i2);
        ByteBuffer byteBuffer = (ByteBuffer) this.buf.duplicate().flip();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (byteBuffer.remaining() >= 15 && byteBuffer.remaining() >= (a = C6077d.m963a(Prelude.m966b(byteBuffer.duplicate()).m967b()))) {
            arrayList.add(Message.decode(byteBuffer));
            i3 += a;
        }
        if (i3 > 0) {
            this.buf.flip();
            ByteBuffer byteBuffer2 = this.buf;
            byteBuffer2.position(byteBuffer2.position() + i3);
            this.buf.compact();
        }
        return arrayList;
    }
}
