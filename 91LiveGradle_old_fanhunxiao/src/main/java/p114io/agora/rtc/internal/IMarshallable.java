package p114io.agora.rtc.internal;

import java.nio.ByteBuffer;

/* renamed from: io.agora.rtc.internal.IMarshallable */
interface IMarshallable {
    void marshall(ByteBuffer byteBuffer);

    byte[] marshall();

    void unmarshall(ByteBuffer byteBuffer);

    void unmarshall(byte[] bArr);
}
