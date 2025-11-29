package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.io.IOException;
import okio.ByteString;

/* loaded from: classes6.dex */
public final class s70 {
    public static final ByteString OooO00o = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] OooO0O0 = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] OooO0OO = new String[64];
    public static final String[] OooO0Oo = new String[256];

    static {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr = OooO0Oo;
            if (i3 >= strArr.length) {
                break;
            }
            strArr[i3] = j60.OooOOOo("%8s", Integer.toBinaryString(i3)).replace(WebvttCueParser.CHAR_SPACE, '0');
            i3++;
        }
        String[] strArr2 = OooO0OO;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i4 = 0; i4 < 1; i4++) {
            OooO0OO[iArr[i4] | 8] = OooO0OO[i] + "|PADDED";
        }
        String[] strArr3 = OooO0OO;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 < 1; i7++) {
                int i8 = iArr[i7];
                int i9 = i8 | i6;
                OooO0OO[i9] = OooO0OO[i8] + '|' + OooO0OO[i6];
                OooO0OO[i9 | 8] = OooO0OO[i8] + '|' + OooO0OO[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = OooO0OO;
            if (i2 < strArr4.length) {
                if (strArr4[i2] == null) {
                    strArr4[i2] = OooO0Oo[i2];
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public static String OooO00o(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (!(b == 2 || b == 3)) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : OooO0Oo[b2];
            }
            if (!(b == 7 || b == 8)) {
                String[] strArr = OooO0OO;
                String str = b2 < strArr.length ? strArr[b2] : OooO0Oo[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & Cea608Decoder.CTRL_RESUME_CAPTION_LOADING) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return OooO0Oo[b2];
    }

    public static String OooO0O0(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = OooO0O0;
        String OooOOOo = b < strArr.length ? strArr[b] : j60.OooOOOo("0x%02x", Byte.valueOf(b));
        String OooO00o2 = OooO00o(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = OooOOOo;
        objArr[4] = OooO00o2;
        return j60.OooOOOo("%s 0x%08x %5d %-13s %s", objArr);
    }

    public static IllegalArgumentException OooO0OO(String str, Object... objArr) {
        throw new IllegalArgumentException(j60.OooOOOo(str, objArr));
    }

    public static IOException OooO0Oo(String str, Object... objArr) throws IOException {
        throw new IOException(j60.OooOOOo(str, objArr));
    }
}
