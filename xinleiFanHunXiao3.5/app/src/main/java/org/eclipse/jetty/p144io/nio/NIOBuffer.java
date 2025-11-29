package org.eclipse.jetty.p144io.nio;

import java.nio.ByteBuffer;
import org.eclipse.jetty.p144io.Buffer;

/* renamed from: org.eclipse.jetty.io.nio.NIOBuffer */
/* loaded from: classes12.dex */
public interface NIOBuffer extends Buffer {
    ByteBuffer getByteBuffer();

    boolean isDirect();
}
