package com.example.websocket.com.neovisionaries.ws.client;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;

/* loaded from: classes.dex */
public class Base64 {
    public static final byte[] INDEX_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 57, 43, 47};

    public static String encode(String str) {
        if (str == null) {
            return null;
        }
        return encode(Misc.getBytesUTF8(str));
    }

    public static int extractBits(byte[] bArr, int i2) {
        int i3 = i2 / 8;
        if (bArr.length <= i3) {
            return -1;
        }
        byte b2 = bArr.length - 1 == i3 ? (byte) 0 : bArr[i3 + 1];
        int i4 = (i2 % 24) / 6;
        if (i4 == 0) {
            return (bArr[i3] >> 2) & 63;
        }
        if (i4 == 1) {
            return ((bArr[i3] << 4) & 48) | ((b2 >> 4) & 15);
        }
        if (i4 == 2) {
            return ((bArr[i3] << 2) & 60) | ((b2 >> 6) & 3);
        }
        if (i4 != 3) {
            return 0;
        }
        return bArr[i3] & 63;
    }

    public static String encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = (((((bArr.length * 8) + 5) / 6) + 3) / 4) * 4;
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (true) {
            int extractBits = extractBits(bArr, i2);
            if (extractBits < 0) {
                break;
            }
            sb.append((char) INDEX_TABLE[extractBits]);
            i2 += 6;
        }
        for (int length2 = sb.length(); length2 < length; length2++) {
            sb.append('=');
        }
        return sb.toString();
    }
}
