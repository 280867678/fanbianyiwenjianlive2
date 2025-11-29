package com.hex.wanshiwu.v2.nidongde.hongxing.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.util.HXBase64Decoder */
/* loaded from: classes2.dex */
public class HXBase64Decoder extends FilterInputStream {

    /* renamed from: a */
    public static final char[] f29973a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    public static final int[] f29974b = new int[128];

    /* renamed from: c */
    public int f29975c;

    /* renamed from: d */
    public int f29976d;

    static {
        for (int i = 0; i < 64; i++) {
            f29974b[f29973a[i]] = i;
        }
    }

    public HXBase64Decoder(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: a */
    public static byte[] m13300a(String str) {
        byte[] bArr;
        try {
            bArr = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bArr = null;
        }
        HXBase64Decoder hXBase64Decoder = new HXBase64Decoder(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) (bArr.length * 0.67d));
        try {
            byte[] bArr2 = new byte[4096];
            while (true) {
                int read = hXBase64Decoder.read(bArr2);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read;
        do {
            read = ((FilterInputStream) this).in.read();
            if (read == -1) {
                return -1;
            }
        } while (Character.isWhitespace((char) read));
        this.f29976d++;
        if (read == 61) {
            return -1;
        }
        int i = f29974b[read];
        int i2 = (this.f29976d - 1) % 4;
        if (i2 == 0) {
            this.f29975c = i & 63;
            return read();
        } else if (i2 == 1) {
            int i3 = ((this.f29975c << 2) + (i >> 4)) & 255;
            this.f29975c = i & 15;
            return i3;
        } else if (i2 == 2) {
            int i4 = ((this.f29975c << 4) + (i >> 2)) & 255;
            this.f29975c = i & 3;
            return i4;
        } else if (i2 == 3) {
            return ((this.f29975c << 6) + i) & 255;
        } else {
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr.length >= (i2 + i) - 1) {
            int i3 = 0;
            while (i3 < i2) {
                int read = read();
                if (read == -1 && i3 == 0) {
                    return -1;
                }
                if (read == -1) {
                    break;
                }
                bArr[i + i3] = (byte) read;
                i3++;
            }
            return i3;
        }
        throw new IOException("The input buffer is too small: " + i2 + " bytes requested starting at offset " + i + " while the buffer  is only " + bArr.length + " bytes long.");
    }
}
