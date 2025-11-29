package p465f.p466a.p467a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: Checker.java */
/* renamed from: f.a.a.a */
/* loaded from: classes2.dex */
enum EnumC6838a {
    SINGLE;
    

    /* renamed from: b */
    private static List<String> f26280b = new ArrayList();

    /* renamed from: c */
    private final byte[] f26282c = {-1, -40, -1};

    EnumC6838a() {
    }

    static {
        f26280b.add(".jpg");
        f26280b.add(".jpeg");
        f26280b.add(".png");
        f26280b.add(".webp");
        f26280b.add(".gif");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m157a(InputStream inputStream) {
        return m156a(m152c(inputStream));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m154b(InputStream inputStream) {
        return m153b(m152c(inputStream));
    }

    /* renamed from: a */
    private boolean m156a(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.f26282c, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
        r1 = r2;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006b, code lost:
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006c, code lost:
        if (r2 <= 8) goto L_0x00de;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006e, code lost:
        r3 = m155a(r11, r1, 4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
        if (r3 == 1229531648) goto L_0x0084;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
        if (r3 == 1296891946) goto L_0x0084;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007c, code lost:
        android.util.Log.e("Luban", "Invalid byte order");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
        if (r3 != 1229531648) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0086, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0088, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0089, code lost:
        r4 = m155a(r11, r1 + 4, 4, r3) + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0092, code lost:
        if (r4 < 10) goto L_0x00d6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0094, code lost:
        if (r4 <= r2) goto L_0x0097;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
        r1 = r1 + r4;
        r2 = r2 - r4;
        r4 = m155a(r11, r1 - 2, 2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009f, code lost:
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a1, code lost:
        if (r4 <= 0) goto L_0x00de;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a5, code lost:
        if (r2 < 12) goto L_0x00de;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ad, code lost:
        if (m155a(r11, r1, 2, r3) != 274) goto L_0x00d0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
        r11 = m155a(r11, r1 + 8, 2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b4, code lost:
        if (r11 == 1) goto L_0x00cf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b7, code lost:
        if (r11 == 3) goto L_0x00cc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ba, code lost:
        if (r11 == 6) goto L_0x00c9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bc, code lost:
        if (r11 == 8) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
        android.util.Log.e("Luban", "Unsupported orientation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00c5, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c6, code lost:
        return com.tencent.openqq.protocol.imsdk.im_common.WPA_QZONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c9, code lost:
        return 90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00cc, code lost:
        return 180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00cf, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d0, code lost:
        r1 = r1 + 12;
        r2 = r2 - 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d6, code lost:
        android.util.Log.e("Luban", "Invalid offset");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00dd, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00de, code lost:
        android.util.Log.e("Luban", "Orientation not found");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e5, code lost:
        return 0;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m153b(byte[] r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p465f.p466a.p467a.EnumC6838a.m153b(byte[]):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m158a(InputStreamProvider dVar) {
        try {
            Bitmap decodeStream = BitmapFactory.decodeStream(dVar.mo124a(), null, new BitmapFactory.Options());
            String substring = TextUtils.isEmpty(dVar.mo123b()) ? "" : dVar.mo123b().substring(dVar.mo123b().lastIndexOf("."), dVar.mo123b().length());
            return decodeStream.hasAlpha() ? ".png" : TextUtils.isEmpty(substring) ? ".jpg" : !f26280b.contains(substring) ? ".jpg" : substring;
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m159a(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i << 10));
    }

    /* renamed from: a */
    private int m155a(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            i2--;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | (i4 << 8);
            i += i3;
        }
    }

    /* renamed from: c */
    private byte[] m152c(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    byte[] bArr2 = new byte[0];
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused3) {
                    }
                    return bArr2;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                throw th;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }
}
