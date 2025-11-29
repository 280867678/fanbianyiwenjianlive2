package com.github.penfeizhou.animation.gif.p317io;

import com.github.penfeizhou.animation.p318io.C4252c;
import com.github.penfeizhou.animation.p318io.Reader;

/* renamed from: com.github.penfeizhou.animation.gif.io.GifReader */
/* loaded from: classes.dex */
public class GifReader extends C4252c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f15900b = new ThreadLocal<>();

    public GifReader(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    private static byte[] m12271a() {
        byte[] bArr = f15900b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f15900b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int m12270b() {
        byte[] m12271a = m12271a();
        read(m12271a, 0, 2);
        return ((m12271a[1] & 255) << 8) | (m12271a[0] & 255);
    }
}
