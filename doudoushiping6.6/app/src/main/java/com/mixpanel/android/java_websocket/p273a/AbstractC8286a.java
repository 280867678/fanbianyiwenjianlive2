package com.mixpanel.android.java_websocket.p273a;

import com.mixpanel.android.java_websocket.C8285a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* renamed from: com.mixpanel.android.java_websocket.a.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8286a extends C8285a {

    /* renamed from: a */
    protected final ByteBuffer f26570a;

    /* renamed from: e */
    public abstract String m43257e();

    public AbstractC8286a(ByteChannel byteChannel) {
        super(byteChannel);
        try {
            this.f26570a = ByteBuffer.wrap(m43257e().getBytes("ASCII"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.mixpanel.android.java_websocket.C8285a, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f26570a.hasRemaining()) {
            return super.write(byteBuffer);
        }
        return super.write(this.f26570a);
    }
}
