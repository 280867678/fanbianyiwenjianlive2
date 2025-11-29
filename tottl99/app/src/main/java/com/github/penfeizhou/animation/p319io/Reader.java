package com.github.penfeizhou.animation.p319io;

import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.Reader */
/* loaded from: classes.dex */
public interface Reader {
    int available();

    void close();

    byte peek();

    int position();

    int read(byte[] bArr, int i, int i2);

    void reset();

    long skip(long j);

    InputStream toInputStream();
}
