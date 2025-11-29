package org.apache.commons.compress.archivers.sevenz;

import com.facebook.stetho.dumpapp.Framer;
import java.util.Arrays;

public enum SevenZMethod {
    COPY(new byte[]{(byte) 0}),
    LZMA(new byte[]{(byte) 3, (byte) 1, (byte) 1}),
    LZMA2(new byte[]{Framer.ENTER_FRAME_PREFIX}),
    DEFLATE(new byte[]{(byte) 4, (byte) 1, (byte) 8}),
    BZIP2(new byte[]{(byte) 4, (byte) 2, (byte) 2}),
    AES256SHA256(new byte[]{(byte) 6, (byte) -15, (byte) 7, (byte) 1}),
    BCJ_X86_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 1, (byte) 3}),
    BCJ_PPC_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 2, (byte) 5}),
    BCJ_IA64_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 4, (byte) 1}),
    BCJ_ARM_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 5, (byte) 1}),
    BCJ_ARM_THUMB_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 7, (byte) 1}),
    BCJ_SPARC_FILTER(new byte[]{(byte) 3, (byte) 3, (byte) 8, (byte) 5}),
    DELTA_FILTER(new byte[]{(byte) 3});
    
    private final byte[] id;

    private SevenZMethod(byte[] bArr) {
        this.id = bArr;
    }

    byte[] getId() {
        Object obj = this.id;
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        return obj2;
    }

    static SevenZMethod byId(byte[] bArr) {
        for (SevenZMethod sevenZMethod : (SevenZMethod[]) SevenZMethod.class.getEnumConstants()) {
            if (Arrays.equals(sevenZMethod.id, bArr)) {
                return sevenZMethod;
            }
        }
        return null;
    }
}
