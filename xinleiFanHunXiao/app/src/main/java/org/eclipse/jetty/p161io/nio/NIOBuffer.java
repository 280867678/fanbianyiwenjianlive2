package org.eclipse.jetty.p161io.nio;

import java.nio.ByteBuffer;
import org.eclipse.jetty.p161io.Buffer;

/* renamed from: org.eclipse.jetty.io.nio.NIOBuffer */
/* loaded from: classes6.dex */
public interface NIOBuffer extends Buffer {
    ByteBuffer getByteBuffer();

    boolean isDirect();
}
