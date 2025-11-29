package okhttp3.internal.p393ws;

import okio.Buffer;

/* renamed from: okhttp3.internal.ws.WebSocketProtocol */
/* loaded from: classes3.dex */
public final class WebSocketProtocol {
    public WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static void m2585a(Buffer.UnsafeCursor unsafeCursor, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = unsafeCursor.f42180e;
            int i2 = unsafeCursor.f42181f;
            int i3 = unsafeCursor.f42182g;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (unsafeCursor.m2531a() != -1);
    }

    /* renamed from: a */
    public static String m2586a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): " + i;
        } else if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        } else {
            return "Code " + i + " is reserved and may not be used.";
        }
    }
}
