package com.mixpanel.android.java_websocket.p275c;

import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.tencent.tinker.android.dex.DexFormat;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* renamed from: com.mixpanel.android.java_websocket.c.b */
/* loaded from: classes3.dex */
public class C8305b {

    /* renamed from: a */
    public static CodingErrorAction f26631a = CodingErrorAction.REPORT;

    /* renamed from: a */
    public static byte[] m43192a(String str) {
        try {
            return str.getBytes("UTF8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public static byte[] m43187b(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static String m43190a(byte[] bArr) {
        return m43189a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static String m43189a(byte[] bArr, int i, int i2) {
        try {
            return new String(bArr, i, i2, "ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public static String m43186b(byte[] bArr) throws InvalidDataException {
        return m43191a(ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    public static String m43191a(ByteBuffer byteBuffer) throws InvalidDataException {
        CharsetDecoder newDecoder = Charset.forName("UTF8").newDecoder();
        newDecoder.onMalformedInput(f26631a);
        newDecoder.onUnmappableCharacter(f26631a);
        try {
            byteBuffer.mark();
            String charBuffer = newDecoder.decode(byteBuffer).toString();
            byteBuffer.reset();
            return charBuffer;
        } catch (CharacterCodingException e) {
            throw new InvalidDataException(1007, e);
        }
    }

    /* renamed from: a */
    public static void m43188a(String[] strArr) throws InvalidDataException {
        m43186b(m43192a(DexFormat.MAGIC_SUFFIX));
        m43190a(m43187b(DexFormat.MAGIC_SUFFIX));
    }
}
