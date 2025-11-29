package org.java_websocket.p582a;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import org.java_websocket.C21134b;

@Deprecated
/* renamed from: org.java_websocket.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC21130a extends C21134b {

    /* renamed from: a */
    protected final ByteBuffer f65623a;

    @Deprecated
    /* renamed from: e */
    public abstract String m2785e();

    @Deprecated
    public AbstractC21130a(ByteChannel byteChannel) {
        super(byteChannel);
        try {
            this.f65623a = ByteBuffer.wrap(m2785e().getBytes("ASCII"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.java_websocket.C21134b, java.nio.channels.WritableByteChannel
    @Deprecated
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f65623a.hasRemaining()) {
            return super.write(byteBuffer);
        }
        return super.write(this.f65623a);
    }
}
