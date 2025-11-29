package com.tencent.cos.xml.model.tag.eventstreaming;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.s3.Base64;
import e.u.b.a.a.b.a.a;
import e.u.b.a.a.b.a.b;
import e.u.b.a.a.b.a.c;
import e.u.b.a.a.b.a.d;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;

/* loaded from: classes2.dex */
public class Message {
    public static final int MESSAGE_OVERHEAD = 16;
    public static final int TRAILING_CRC_LENGTH = 4;
    public final Map<String, HeaderValue> headers;
    public final byte[] payload;

    public Message(Map<String, HeaderValue> map, byte[] bArr) {
        this.headers = map;
        this.payload = (byte[]) bArr.clone();
    }

    public static Message decode(ByteBuffer byteBuffer) throws CosXmlServiceException {
        c b2 = c.b(byteBuffer);
        int b3 = b2.b();
        validateMessageCrc(byteBuffer, b3);
        byteBuffer.position(byteBuffer.position() + 12);
        long a2 = b2.a();
        byte[] bArr = new byte[d.a(a2)];
        byteBuffer.get(bArr);
        Map<String, HeaderValue> decodeHeaders = decodeHeaders(ByteBuffer.wrap(bArr));
        byte[] bArr2 = new byte[d.a((b3 - 16) - a2)];
        byteBuffer.get(bArr2);
        byteBuffer.getInt();
        return new Message(decodeHeaders, bArr2);
    }

    public static Map<String, HeaderValue> decodeHeaders(ByteBuffer byteBuffer) {
        HashMap hashMap = new HashMap();
        while (byteBuffer.hasRemaining()) {
            b a2 = b.a(byteBuffer);
            hashMap.put(a2.a(), a2.b());
        }
        return Collections.unmodifiableMap(hashMap);
    }

    private void encodeOrThrow(OutputStream outputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        for (Map.Entry<String, HeaderValue> entry : this.headers.entrySet()) {
            b.a(entry, dataOutputStream);
        }
        dataOutputStream.write(this.payload);
        dataOutputStream.flush();
        byte[] prelude = getPrelude(byteArrayOutputStream.size() + 12 + 4);
        CRC32 crc32 = new CRC32();
        crc32.update(prelude, 0, prelude.length);
        DataOutputStream dataOutputStream2 = new DataOutputStream(outputStream);
        dataOutputStream2.write(prelude);
        dataOutputStream2.writeInt((int) crc32.getValue());
        dataOutputStream2.flush();
        byteArrayOutputStream.writeTo(outputStream);
    }

    private byte[] getPrelude(int i2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(i2);
        dataOutputStream.writeInt((i2 - 16) - this.payload.length);
        dataOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static void validateMessageCrc(ByteBuffer byteBuffer, int i2) throws CosXmlServiceException {
        CRC32 crc32 = new CRC32();
        a.a(crc32, (ByteBuffer) byteBuffer.duplicate().limit((byteBuffer.position() + i2) - 4));
        long value = crc32.getValue();
        long b2 = d.b(byteBuffer.getInt((byteBuffer.position() + i2) - 4));
        if (b2 != value) {
            throw new CosXmlServiceException("CRC failed", new ArithmeticException(String.format("Message checksum failure: expected 0x%x, computed 0x%x", Long.valueOf(b2), Long.valueOf(value))));
        }
    }

    public void encode(OutputStream outputStream) {
        try {
            CheckedOutputStream checkedOutputStream = new CheckedOutputStream(outputStream, new CRC32());
            encodeOrThrow(checkedOutputStream);
            long value = checkedOutputStream.getChecksum().getValue();
            outputStream.write((int) ((value >> 24) & 255));
            outputStream.write((int) ((value >> 16) & 255));
            outputStream.write((int) ((value >> 8) & 255));
            outputStream.write((int) (value & 255));
            outputStream.flush();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Message.class != obj.getClass()) {
            return false;
        }
        Message message = (Message) obj;
        if (!this.headers.equals(message.headers)) {
            return false;
        }
        return Arrays.equals(this.payload, message.payload);
    }

    public Map<String, HeaderValue> getHeaders() {
        return this.headers;
    }

    public byte[] getPayload() {
        return (byte[]) this.payload.clone();
    }

    public int hashCode() {
        return (this.headers.hashCode() * 31) + Arrays.hashCode(this.payload);
    }

    public ByteBuffer toByteBuffer() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            encode(byteArrayOutputStream);
            byteArrayOutputStream.close();
            return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, HeaderValue> entry : this.headers.entrySet()) {
            sb.append(entry.getKey());
            sb.append(": ");
            sb.append(entry.getValue().toString());
            sb.append('\n');
        }
        sb.append('\n');
        HeaderValue headerValue = this.headers.get("content-type");
        if (headerValue == null) {
            headerValue = HeaderValue.fromString(COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        }
        String string = headerValue.getString();
        if (string.contains("json") || string.contains("text")) {
            try {
                sb.append(new String(this.payload, "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        } else {
            sb.append(Base64.encodeAsString(this.payload));
        }
        sb.append('\n');
        return sb.toString();
    }
}
