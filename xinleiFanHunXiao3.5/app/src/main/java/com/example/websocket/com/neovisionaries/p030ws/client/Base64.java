package com.example.websocket.com.neovisionaries.p030ws.client;

import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.Base64 */
/* loaded from: classes7.dex */
class Base64 {
    private static final byte[] INDEX_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, 77, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TarConstants.LF_NORMAL, 49, 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 43, 47};

    Base64() {
    }

    public static String encode(String str) {
        if (str == null) {
            return null;
        }
        return encode(Misc.getBytesUTF8(str));
    }

    public static String encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = (((((bArr.length * 8) + 5) / 6) + 3) / 4) * 4;
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (true) {
            int extractBits = extractBits(bArr, i);
            if (extractBits < 0) {
                break;
            }
            sb.append((char) INDEX_TABLE[extractBits]);
            i += 6;
        }
        for (int length2 = sb.length(); length2 < length; length2++) {
            sb.append('=');
        }
        return sb.toString();
    }

    private static int extractBits(byte[] bArr, int i) {
        int i2 = i / 8;
        if (bArr.length <= i2) {
            return -1;
        }
        byte b = bArr.length - 1 == i2 ? (byte) 0 : bArr[i2 + 1];
        int i3 = (i % 24) / 6;
        if (i3 == 0) {
            return (bArr[i2] >> 2) & 63;
        }
        if (i3 == 1) {
            return ((bArr[i2] << 4) & 48) | ((b >> 4) & 15);
        }
        if (i3 == 2) {
            return ((bArr[i2] << 2) & 60) | ((b >> 6) & 3);
        }
        if (i3 != 3) {
            return 0;
        }
        return bArr[i2] & Utf8.REPLACEMENT_BYTE;
    }
}
