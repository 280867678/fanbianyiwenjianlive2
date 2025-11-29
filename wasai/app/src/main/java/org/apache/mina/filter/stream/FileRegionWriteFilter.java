package org.apache.mina.filter.stream;

import java.io.IOException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;

/* loaded from: classes2.dex */
public class FileRegionWriteFilter extends AbstractStreamWriteFilter<FileRegion> {
    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    protected Class<FileRegion> getMessageClass() {
        return FileRegion.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IoBuffer getNextBuffer(FileRegion fileRegion) throws IOException {
        if (fileRegion.getRemainingBytes() <= 0) {
            return null;
        }
        IoBuffer allocate = IoBuffer.allocate((int) Math.min(getWriteBufferSize(), fileRegion.getRemainingBytes()));
        fileRegion.update(fileRegion.getFileChannel().read(allocate.buf(), fileRegion.getPosition()));
        allocate.flip();
        return allocate;
    }
}
