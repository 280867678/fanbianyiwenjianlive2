package com.github.penfeizhou.animation.gif.p322io;

import com.github.penfeizhou.animation.p323io.C4325c;
import com.github.penfeizhou.animation.p323io.Reader;

/* renamed from: com.github.penfeizhou.animation.gif.io.GifReader */
/* loaded from: classes.dex */
public class GifReader extends C4325c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f16073b = new ThreadLocal<>();

    public GifReader(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    private static byte[] m13181a() {
        byte[] bArr = f16073b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f16073b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int m13180b() {
        byte[] m13181a = m13181a();
        read(m13181a, 0, 2);
        return ((m13181a[1] & 255) << 8) | (m13181a[0] & 255);
    }
}
