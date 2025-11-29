package org.apache.mina.filter.stream;

import java.io.IOException;
import java.io.InputStream;
import org.apache.mina.core.buffer.IoBuffer;

/* loaded from: classes2.dex */
public class StreamWriteFilter extends AbstractStreamWriteFilter<InputStream> {
    /* JADX INFO: Access modifiers changed from: protected */
    public IoBuffer getNextBuffer(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[getWriteBufferSize()];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length && (i2 = inputStream.read(bArr, i, bArr.length - i)) != -1) {
            i += i2;
        }
        if (i2 == -1 && i == 0) {
            return null;
        }
        return IoBuffer.wrap(bArr, 0, i);
    }

    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    protected Class<InputStream> getMessageClass() {
        return InputStream.class;
    }
}
