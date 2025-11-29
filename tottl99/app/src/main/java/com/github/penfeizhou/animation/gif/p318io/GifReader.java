package com.github.penfeizhou.animation.gif.p318io;

import com.github.penfeizhou.animation.p319io.C4230c;
import com.github.penfeizhou.animation.p319io.Reader;

/* renamed from: com.github.penfeizhou.animation.gif.io.GifReader */
/* loaded from: classes.dex */
public class GifReader extends C4230c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f15887b = new ThreadLocal<>();

    public GifReader(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    private static byte[] m18191a() {
        byte[] bArr = f15887b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f15887b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int mo15009b() {
        byte[] m18191a = m18191a();
        read(m18191a, 0, 2);
        return ((m18191a[1] & 255) << 8) | (m18191a[0] & 255);
    }
}
