package tencent.p251ha;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* renamed from: tencent.ha.i */
/* loaded from: classes.dex */
public class RandomFidGenerator {

    /* renamed from: a */
    public static final byte f10196a = Byte.parseByte("01110000", 2);

    /* renamed from: b */
    public static final byte f10197b = Byte.parseByte("00001111", 2);

    /* renamed from: a */
    public String m8306a() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        array[16] = array[0];
        array[0] = (byte) ((f10197b & array[0]) | f10196a);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }
}
