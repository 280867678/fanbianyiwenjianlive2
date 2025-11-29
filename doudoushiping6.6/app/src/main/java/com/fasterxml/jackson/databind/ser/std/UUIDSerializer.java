package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes3.dex */
public class UUIDSerializer extends StdScalarSerializer<UUID> {
    static final char[] HEX_CHARS = "0123456789abcdef".toCharArray();

    public UUIDSerializer() {
        super(UUID.class);
    }

    public boolean isEmpty(AbstractC5020l lVar, UUID uuid) {
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    public void serialize(UUID uuid, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (!jsonGenerator.mo52596n() || (jsonGenerator instanceof C5122t)) {
            char[] cArr = new char[36];
            long mostSignificantBits = uuid.getMostSignificantBits();
            m52871a((int) (mostSignificantBits >> 32), cArr, 0);
            cArr[8] = '-';
            int i = (int) mostSignificantBits;
            m52869b(i >>> 16, cArr, 9);
            cArr[13] = '-';
            m52869b(i, cArr, 14);
            cArr[18] = '-';
            long leastSignificantBits = uuid.getLeastSignificantBits();
            m52869b((int) (leastSignificantBits >>> 48), cArr, 19);
            cArr[23] = '-';
            m52869b((int) (leastSignificantBits >>> 32), cArr, 24);
            m52871a((int) leastSignificantBits, cArr, 28);
            jsonGenerator.mo52629a(cArr, 0, 36);
            return;
        }
        jsonGenerator.m54820a(m52870a(uuid));
    }

    /* renamed from: a */
    private static void m52871a(int i, char[] cArr, int i2) {
        m52869b(i >> 16, cArr, i2);
        m52869b(i, cArr, i2 + 4);
    }

    /* renamed from: b */
    private static void m52869b(int i, char[] cArr, int i2) {
        char[] cArr2 = HEX_CHARS;
        cArr[i2] = cArr2[(i >> 12) & 15];
        int i3 = i2 + 1;
        cArr[i3] = cArr2[(i >> 8) & 15];
        int i4 = i3 + 1;
        cArr[i4] = cArr2[(i >> 4) & 15];
        cArr[i4 + 1] = cArr2[i & 15];
    }

    /* renamed from: a */
    private static final byte[] m52870a(UUID uuid) {
        byte[] bArr = new byte[16];
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m52872a((int) (mostSignificantBits >> 32), bArr, 0);
        m52872a((int) mostSignificantBits, bArr, 4);
        m52872a((int) (leastSignificantBits >> 32), bArr, 8);
        m52872a((int) leastSignificantBits, bArr, 12);
        return bArr;
    }

    /* renamed from: a */
    private static final void m52872a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >> 24);
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >> 16);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >> 8);
        bArr[i4 + 1] = (byte) i;
    }
}
