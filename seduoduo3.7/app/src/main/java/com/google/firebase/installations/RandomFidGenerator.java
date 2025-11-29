package com.google.firebase.installations;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* loaded from: classes2.dex */
public class RandomFidGenerator {

    /* renamed from: a */
    public static final byte f27551a = Byte.parseByte("01110000", 2);

    /* renamed from: b */
    public static final byte f27552b = Byte.parseByte("00001111", 2);

    @NonNull
    /* renamed from: a */
    public String m15564a() {
        byte[] a = m15563a(UUID.randomUUID(), new byte[17]);
        a[16] = a[0];
        a[0] = (byte) ((f27552b & a[0]) | f27551a);
        return m15562a(a);
    }

    /* renamed from: a */
    public static String m15562a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* renamed from: a */
    public static byte[] m15563a(UUID uuid, byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.putLong(uuid.getMostSignificantBits());
        wrap.putLong(uuid.getLeastSignificantBits());
        return wrap.array();
    }
}
