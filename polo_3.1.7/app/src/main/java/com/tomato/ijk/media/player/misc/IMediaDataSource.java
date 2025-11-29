package com.tomato.ijk.media.player.misc;

import java.io.IOException;

/* loaded from: classes2.dex */
public interface IMediaDataSource {
    void close() throws IOException;

    long getSize() throws IOException;

    int readAt(long j, byte[] bArr, int i2, int i3) throws IOException;
}
